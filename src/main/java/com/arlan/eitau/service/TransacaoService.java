package com.arlan.eitau.service;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.arlan.eitau.entities.Conta;
import com.arlan.eitau.entities.Transacao;
import com.arlan.eitau.model.TipoTransacao;
import com.arlan.eitau.repository.ContaRepository;
import com.arlan.eitau.repository.TransacaoRepository;

@Component
public class TransacaoService {

	@Autowired
	private ContaRepository contaRepository;

	@Autowired
	private TransacaoRepository transacaoRepository;

	@Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = Exception.class)
	public void logarTransacao(TipoTransacao tipo, BigDecimal valor, Long idContaOrigem, Long idContaDestino) {

		Conta contaOrigem = contaRepository.findById(idContaOrigem).orElse(null);
		Conta contaDestino = idContaDestino == null ? null : contaRepository.findById(idContaDestino).orElse(null);

		Transacao transacao = new Transacao();
		transacao.setOrigem(contaOrigem);
		transacao.setDestino(contaDestino);
		transacao.setValor(valor);
		transacao.setTipo(tipo);

		transacaoRepository.save(transacao);

	}

}
