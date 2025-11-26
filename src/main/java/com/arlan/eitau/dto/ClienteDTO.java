package com.arlan.eitau.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ClienteDTO extends BaseDTO {

	private UsuarioDTO usuario;
	private ContaDTO conta;
	private String nome;
	private String email;
	private String documento;

}
