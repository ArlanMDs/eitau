package com.arlan.eitau.service;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.thymeleaf.util.StringUtils;

import com.arlan.eitau.entities.Cliente;
import com.arlan.eitau.entities.Conta;
import com.arlan.eitau.model.TipoBuscaConta;
import com.arlan.eitau.model.TipoTransacao;
import com.arlan.eitau.repository.ContaRepository;
import com.arlan.eitau.utils.BigDecimalUtils;

@Component
@Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class ContaService {

	@Autowired
	private ClienteService clienteService;

	@Autowired
	private ContaRepository contaRepository;

	@Autowired
	private TransacaoService transacaoService;

	public void realizarDeposito(BigDecimal valor) {

		if (BigDecimalUtils.isZeroOrLess(valor))
			throw new IllegalArgumentException("O valor deve ser maior que zero.");

		Conta conta = contaRepository.findByCliente(clienteService.getClienteLogado());

		BigDecimal valorDeposito = BigDecimalUtils.formatarValorMonetario(valor);
		BigDecimal saldoAtual = conta.getSaldo() == null ? BigDecimal.ZERO : conta.getSaldo();

		conta.setSaldo(saldoAtual.add(valorDeposito));

		contaRepository.save(conta);
	}

	public void realizarSaque(BigDecimal valor) throws Exception {

		if (BigDecimalUtils.isZeroOrLess(valor))
			throw new IllegalArgumentException("O valor deve ser maior que zero.");

		BigDecimal valorSaque = BigDecimalUtils.formatarValorMonetario(valor);

		Conta conta = contaRepository.findByCliente(clienteService.getClienteLogado());

		BigDecimal saldoAtual = conta.getSaldo() == null ? BigDecimal.ZERO : conta.getSaldo();

		if (saldoAtual.compareTo(valorSaque) < 0)
			throw new IllegalArgumentException("Saldo insuficiente.");

		conta.setSaldo(saldoAtual.subtract(valorSaque));

		contaRepository.save(conta);

		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {

			@Override
			public void afterCommit() {
				transacaoService.logarTransacao(TipoTransacao.SAQUE, valorSaque, conta.getId(), null);
			}

		});
	}

	public void realizarTransferencia(BigDecimal valor, String destino, TipoBuscaConta tipoBusca) {

		if (BigDecimalUtils.isZeroOrLess(valor))
			throw new IllegalArgumentException("O valor deve ser maior que zero.");

		BigDecimal valorFormatado = BigDecimalUtils.formatarValorMonetario(valor);
		destino = StringUtils.trim(destino);

		Cliente clienteLogado = clienteService.getClienteLogado();
		Conta contaOrigem = contaRepository.buscarPorClienteIdParaTransferencia(clienteLogado.getId());

		if (this.isDestinoIgualOrigem(destino, tipoBusca, contaOrigem))
			throw new IllegalArgumentException("Você não pode transferir para si mesmo!");

		Conta contaDestino = this.buscarContaDestino(destino, tipoBusca);

		if (contaOrigem.getSaldo().compareTo(valorFormatado) < 0)
			throw new IllegalArgumentException("Saldo insuficiente!");

		contaOrigem.setSaldo(contaOrigem.getSaldo().subtract(valorFormatado));
		contaDestino.setSaldo(contaDestino.getSaldo().add(valorFormatado));

		contaRepository.save(contaOrigem);
		contaRepository.save(contaDestino);

		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
			@Override
			public void afterCommit() {
				transacaoService.logarTransacao(TipoTransacao.TRANSFERENCIA, valorFormatado, contaOrigem.getId(),
						contaDestino.getId());
			}
		});
	}

	private boolean isDestinoIgualOrigem(String destino, TipoBuscaConta tipo, Conta origem) {

		switch (tipo) {
		case CONTA:
			return origem.getId().toString().equals(destino);
		case EMAIL:
			return origem.getCliente().getEmail().equalsIgnoreCase(destino);
		case DOCUMENTO:
			return origem.getCliente().getDocumento().equalsIgnoreCase(destino);
		default:
			return false;
		}

	}

	private Conta buscarContaDestino(String destino, TipoBuscaConta tipo) {

		Conta conta = null;

		switch (tipo) {

		case CONTA:

			conta = contaRepository.buscarContaParaTransferencia(Long.valueOf(destino));
			break;

		case EMAIL:

			conta = contaRepository.buscarPorEmailParaTransferencia(destino);
			break;

		case DOCUMENTO:

			conta = contaRepository.buscarPorDocumentoParaTransferencia(destino);
			break;

		}

		if (conta == null)
			throw new IllegalArgumentException("Conta destino não encontrada");

		return conta;
	}
}
