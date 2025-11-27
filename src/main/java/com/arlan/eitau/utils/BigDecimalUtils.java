package com.arlan.eitau.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigDecimalUtils {

	public static boolean isZeroOrLess(BigDecimal value) {

		if (value == null)
			return true;

		return value.compareTo(BigDecimal.ZERO) <= 0;
	}

	public static BigDecimal formatarValorMonetario(BigDecimal value) {

		if (value == null)
			return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

		return value.setScale(2, RoundingMode.HALF_UP);
	}
}
