package com.arlan.eitau.mapper;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.arlan.eitau.dto.UsuarioDTO;
import com.arlan.eitau.entities.Usuario;
import com.arlan.eitau.model.Role;
import com.arlan.eitau.repository.UsuarioRepository;

@Component
public class UsuarioMapper {

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private UsuarioRepository usuarioRepository;

	public Usuario parse(UsuarioDTO dto) {

		if (dto == null)
			return null;

		Usuario usuario = null;

		if (dto.getId() == null) {

			usuario = new Usuario();
			usuario.setRole(Role.CLIENTE);
		} else {
			usuario = usuarioRepository.findById(dto.getId())
					.orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado: " + dto.getId()));
		}

		usuario.setUsername(dto.getUsername());

		if (StringUtils.isNotBlank(dto.getPassword()))
			usuario.setPassword(passwordEncoder.encode(dto.getPassword()));

		return usuario;
	}

	public UsuarioDTO parse(Usuario usuario) {

		UsuarioDTO dto = new UsuarioDTO();
		dto.setId(usuario.getId());
		dto.setUsername(usuario.getUsername());

		return dto;
	}

}
