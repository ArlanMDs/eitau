package com.arlan.eitau.entities;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.arlan.eitau.model.TipoTransacao;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Transacao extends BaseEntity {

	@ManyToOne
	@JoinColumn(name = "id_conta_origem", nullable = false)
	private Conta origem;

	@ManyToOne
	@JoinColumn(name = "id_conta_destino", nullable = true)
	private Conta destino;

	@Column(nullable = false)
	private BigDecimal valor;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private TipoTransacao tipo;
	
}
