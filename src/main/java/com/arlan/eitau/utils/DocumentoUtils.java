package com.arlan.eitau.utils;

import org.apache.commons.lang3.StringUtils;

public class DocumentoUtils {

	public static void validateCpfOrCnpj(String documento) throws IllegalArgumentException {

		if (StringUtils.isBlank(documento) || !documento.matches("\\d{11}|\\d{14}"))
			throw new IllegalArgumentException("Documento inválido: deve conter 11 dígitos (CPF) ou 14 dígitos (CNPJ)");

	}

}