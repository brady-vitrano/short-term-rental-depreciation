package com.example.strdepreciation;

import java.math.BigDecimal;
import java.math.MathContext;

/**
 * Straight-line real-property depreciation for the first tax year after caller-supplied proration.
 */
public final class RealPropertyDepreciation {
    private RealPropertyDepreciation() {
    }

    public static BigDecimal apply(BigDecimal realPropertyBasis, BigDecimal realPropertyRecoveryYears, BigDecimal firstYearProration) {
        BigDecimal realPropertyBasisValue = toBigDecimal(realPropertyBasis);
        BigDecimal realPropertyRecoveryYearsValue = toBigDecimal(realPropertyRecoveryYears);
        BigDecimal firstYearProrationValue = toBigDecimal(firstYearProration);
        return realPropertyBasisValue.divide(realPropertyRecoveryYearsValue, MathContext.DECIMAL128).multiply(firstYearProrationValue);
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
