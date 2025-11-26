package com.arlan.eitau.service;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.arlan.eitau.dto.ClienteDTO;
import com.arlan.eitau.dto.UsuarioDTO;
import com.arlan.eitau.entities.Cliente;
import com.arlan.eitau.entities.Usuario;
import com.arlan.eitau.model.Role;
import com.arlan.eitau.repository.ClienteRepository;
import com.arlan.eitau.repository.UsuarioRepository;

@Component
@Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class ClienteService {

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private ClienteRepository clienteRepository;

	@Autowired
	private UsuarioRepository usuarioRepository;

	public void salvar(ClienteDTO dto) throws Exception {

		this.validar(dto);
		Cliente cliente = parse(dto);
		clienteRepository.save(cliente);

	}

	private void validar(ClienteDTO dto) throws Exception {

		if (dto == null)
			throw new Exception();

		UsuarioDTO usuarioDto = dto.getUsuario();

		if (usuarioDto == null || StringUtils.isBlank(usuarioDto.getPassword())
				|| StringUtils.isBlank(usuarioDto.getUsername()))
			throw new IllegalArgumentException("Os dados do usuário não foram preenchidos corretamente");

	}

	private Cliente parse(ClienteDTO dto) {

		Usuario usuario = new Usuario();
		usuario.setUsername(dto.getUsuario().getUsername());
		usuario.setPassword(passwordEncoder.encode(dto.getUsuario().getPassword()));
		usuario.setRole(Role.CLIENTE);

		usuario = usuarioRepository.save(usuario);

		Cliente cliente = new Cliente();

		cliente.setNome(dto.getNome());
		cliente.setEmail(dto.getEmail());
		cliente.setDocumento(dto.getDocumento());
		cliente.setUsuario(usuario);

		return cliente;
	}

	private ClienteDTO parseToDTO(Cliente cliente) {

		ClienteDTO dto = new ClienteDTO();

		dto.setNome(cliente.getNome());
		dto.setEmail(cliente.getEmail());
		dto.setDocumento(cliente.getDocumento());

		return dto;
	}

	public ClienteDTO getClienteLogado() {

		Authentication autenticacao = SecurityContextHolder.getContext().getAuthentication();

		if (autenticacao == null || autenticacao.getPrincipal() == null)
			return null;

		Object principal = autenticacao.getPrincipal();

		if (principal instanceof Usuario) {

			Usuario usuario = (Usuario) principal;
			Cliente cliente = clienteRepository.findByUsuario(usuario);

			if (cliente != null)
				return parseToDTO(cliente);

		}

		return null;
	}

}
