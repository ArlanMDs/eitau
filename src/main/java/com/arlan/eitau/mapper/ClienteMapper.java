package com.arlan.eitau.mapper;

import org.apache.commons.lang3.RegExUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.arlan.eitau.dto.ClienteDTO;
import com.arlan.eitau.entities.Cliente;
import com.arlan.eitau.entities.Conta;
import com.arlan.eitau.repository.ContaRepository;

@Component
public class ClienteMapper {

	@Autowired
	private UsuarioMapper usuarioMapper;

	@Autowired
	private ContaRepository contaRepository;

	@Autowired
	private ContaMapper contaMapper;

	public Cliente parse(ClienteDTO dto) {

		if (dto == null)
			return null;

		Cliente cliente = new Cliente();

		cliente.setId(dto.getId());
		cliente.setNome(StringUtils.trim(dto.getNome()));
		cliente.setEmail(StringUtils.trim(dto.getEmail()));
		cliente.setDocumento(RegExUtils.replaceAll(dto.getDocumento(), "\\D", ""));

		return cliente;
	}

	public ClienteDTO parse(Cliente cliente) {

		if (cliente == null)
			return null;

		ClienteDTO dto = new ClienteDTO();

		dto.setId(cliente.getId());
		dto.setNome(cliente.getNome());
		dto.setEmail(cliente.getEmail());
		dto.setDocumento(cliente.getDocumento());
		dto.setUsuario(usuarioMapper.parse(cliente.getUsuario()));

		Conta conta = contaRepository.findByUsuario(cliente.getUsuario());
		dto.setConta(contaMapper.parse(conta));

		return dto;
	}
}
