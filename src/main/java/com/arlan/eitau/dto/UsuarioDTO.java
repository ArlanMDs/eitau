package com.arlan.eitau.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UsuarioDTO extends BaseDTO {

	private String username;
	private String password;
}
