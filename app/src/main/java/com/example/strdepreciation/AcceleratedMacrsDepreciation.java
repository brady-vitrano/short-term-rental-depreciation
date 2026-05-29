package com.example.strdepreciation;

import java.math.BigDecimal;
import java.math.MathContext;

/**
 * First-year accelerated MACRS depreciation on the short-life basis remaining after bonus depreciation.
 */
public final class AcceleratedMacrsDepreciation {
    private AcceleratedMacrsDepreciation() {
    }

    public static BigDecimal apply(BigDecimal qualifiedShortLifeBasis, BigDecimal bonusPercentage, BigDecimal acceleratedMacrsRate) {
        BigDecimal qualifiedShortLifeBasisValue = toBigDecimal(qualifiedShortLifeBasis);
        BigDecimal bonusPercentageValue = toBigDecimal(bonusPercentage);
        BigDecimal acceleratedMacrsRateValue = toBigDecimal(acceleratedMacrsRate);
        return qualifiedShortLifeBasisValue.multiply(new BigDecimal("1").subtract(bonusPercentageValue)).multiply(acceleratedMacrsRateValue);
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
