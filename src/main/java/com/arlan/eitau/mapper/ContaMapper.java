package com.arlan.eitau.mapper;

import org.springframework.stereotype.Component;

import com.arlan.eitau.dto.ContaDTO;
import com.arlan.eitau.entities.Conta;

@Component
public class ContaMapper {

	public ContaDTO parse(Conta conta) {

		if (conta == null)
			return null;

		ContaDTO dto = new ContaDTO();

		dto.setId(conta.getId());
		dto.setSaldo(conta.getSaldo());
		dto.setAtiva(conta.isAtiva());

		return dto;
	}
}
