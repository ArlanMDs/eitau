package com.arlan.eitau.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ContaDTO extends BaseDTO {

	private BigDecimal saldo;
	private boolean ativa;
}
