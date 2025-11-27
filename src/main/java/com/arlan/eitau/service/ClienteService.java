package com.arlan.eitau.service;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.arlan.eitau.dto.ClienteDTO;
import com.arlan.eitau.dto.UsuarioDTO;
import com.arlan.eitau.entities.Cliente;
import com.arlan.eitau.entities.Conta;
import com.arlan.eitau.entities.Usuario;
import com.arlan.eitau.mapper.ClienteMapper;
import com.arlan.eitau.mapper.UsuarioMapper;
import com.arlan.eitau.repository.ClienteRepository;
import com.arlan.eitau.repository.ContaRepository;
import com.arlan.eitau.repository.UsuarioRepository;
import com.arlan.eitau.utils.DocumentoUtils;
import com.arlan.eitau.utils.EmailUtils;

@Component
@Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class ClienteService {

	@Autowired
	private ClienteRepository clienteRepository;

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private ContaRepository contaRepository;

	@Autowired
	private ClienteMapper clienteMapper;

	@Autowired
	private UsuarioMapper usuarioMapper;

	public List<Cliente> pesquisar() {
		return this.clienteRepository.findAll();

	}

	public void salvar(ClienteDTO dto) throws Exception {

		if (dto == null)
			throw new IllegalArgumentException("Dados inválidos para cadastro.");

		boolean isCriacao = dto.getId() == null;

		UsuarioDTO usuarioDto = dto.getUsuario();

		Usuario usuario = usuarioMapper.parse(usuarioDto);
		this.validarUsuario(usuario);

		Cliente cliente = clienteMapper.parse(dto);
		this.validarCliente(cliente);

		usuario = usuarioRepository.save(usuario);
		cliente.setUsuario(usuario);

		cliente = clienteRepository.save(cliente);

		if (isCriacao) {

			Conta conta = new Conta();
			conta.setCliente(cliente);
			conta = contaRepository.save(conta);

		}

	}

	public Cliente getClienteLogado() {

		Authentication autenticacao = SecurityContextHolder.getContext().getAuthentication();

		if (autenticacao == null || autenticacao.getPrincipal() == null) {
			throw new IllegalStateException("Nenhum usuário autenticado encontrado! 🚨");
		}

		Object principal = autenticacao.getPrincipal();

		if (principal instanceof Usuario) {

			Usuario usuario = (Usuario) principal;
			Cliente cliente = clienteRepository.findByUsuario(usuario);

			if (cliente == null) {
				throw new IllegalStateException("Usuário autenticado não possui cliente vinculado!");
			}

			return cliente;
		}

		throw new IllegalStateException("Principal inválido ao recuperar usuário autenticado!");
	}

	public ClienteDTO getClienteLogadoDto() {

		return clienteMapper.parse(getClienteLogado());
	}

	public ClienteDTO getClienteDto(Long clienteId) throws Exception {

		Cliente cliente = clienteRepository.findById(clienteId)
				.orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado: " + clienteId));

		return clienteMapper.parse(cliente);
	}

	private void validarCliente(Cliente cliente) {

		if (cliente == null)
			throw new IllegalArgumentException("Dados inválidos para cadastro.");

		this.validarEmail(cliente.getId(), cliente.getEmail());

		this.validarDocumento(cliente.getId(), cliente.getDocumento());

	}

	private void validarEmail(Long clienteId, String email) {

		EmailUtils.validarEmail(email);

		Cliente existente;

		if (clienteId == null)
			existente = clienteRepository.findByEmail(email);
		else
			existente = clienteRepository.existByEmailAndNotId(email, clienteId);

		if (existente != null)
			throw new IllegalArgumentException("Email já está sendo utilizado.");

	}

	private void validarDocumento(Long clienteId, String documento) {

		DocumentoUtils.validateCpfOrCnpj(documento);

		Cliente existente;

		if (clienteId == null)
			existente = clienteRepository.findByDocumento(documento);
		else
			existente = clienteRepository.existByDocumentoAndNotId(documento, clienteId);

		if (existente != null)
			throw new IllegalArgumentException("Documento já está sendo utilizado.");

	}

	private void validarUsuario(Usuario usuario) {

		if (usuario == null || StringUtils.isBlank(usuario.getPassword()) || StringUtils.isBlank(usuario.getUsername()))
			throw new IllegalArgumentException("Os dados do usuário não foram preenchidos corretamente");

	}

//	public void inativar(Long id) {
//
//		Cliente cliente = clienteRepository.findById(id)
//				.orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado por id " + id));
//
//	}

}
