package com.example.strdepreciation;

import java.math.BigDecimal;
import java.math.MathContext;

/**
 * Additional first-year depreciation on caller-confirmed qualified short-life basis.
 */
public final class BonusDepreciation {
    private BonusDepreciation() {
    }

    public static BigDecimal apply(BigDecimal qualifiedShortLifeBasis, BigDecimal bonusPercentage) {
        BigDecimal qualifiedShortLifeBasisValue = toBigDecimal(qualifiedShortLifeBasis);
        BigDecimal bonusPercentageValue = toBigDecimal(bonusPercentage);
        return qualifiedShortLifeBasisValue.multiply(bonusPercentageValue);
    }

    private static BigDecimal toBigDecimal(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

    private static BigDecimal toBigDecimal(int value) {
        return BigDecimal.valueOf(value);
    }

    private static BigDecimal toBigDecimal(Integer value) {
        return value == null ? BigDecimal.ZERO : BigDecimal.valueOf(value.longValue());
    }

    private static BigDecimal toBigDecimal(long value) {
        return BigDecimal.valueOf(value);
    }

    private static BigDecimal toBigDecimal(Long value) {
        return value == null ? BigDecimal.ZERO : BigDecimal.valueOf(value);
    }

    private static BigDecimal toBigDecimal(double value) {
        return BigDecimal.valueOf(value);
    }

    private static BigDecimal toBigDecimal(Double value) {
        return value == null ? BigDecimal.ZERO : BigDecimal.valueOf(value);
    }

    private static BigDecimal toBigDecimal(String value) {
        return value == null || value.isBlank() ? BigDecimal.ZERO : new BigDecimal(value);
    }
}
