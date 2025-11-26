package com.arlan.eitau.utils;

import org.apache.commons.lang3.StringUtils;

public class EmailUtils {

	public static String validarEmail(String email) {

		// Regex simples: algo@algo.com
		String regex = "^[\\w\\.-]+@[\\w\\.-]+\\.[a-zA-Z]{2,}$";

		if (StringUtils.isBlank(email) || !email.matches(regex))
			throw new IllegalArgumentException("Email inválido: " + email);

		return email;
	}
}
