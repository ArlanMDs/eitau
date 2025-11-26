package com.arlan.eitau.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Cliente extends BaseEntity {

	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "id_usuario", unique = true, nullable = true)
	private Usuario usuario;
	
	@Column(nullable = false, length = 120)
	private String nome;

	@Column(nullable = false, unique = true, length = 50)
	private String documento;

	@Column(nullable = false, unique = true, length = 120)
	private String email;

}
