package com.arlan.eitau.entities;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Transacao extends BaseEntity {

	@ManyToOne
	@JoinColumn(name = "id_usuario_origem", nullable = false)
	private Usuario origem;

	@ManyToOne
	@JoinColumn(name = "id_usuario_destino", nullable = false)
	private Usuario destino;

	@Column(nullable = false)
	private BigDecimal valor;
}
