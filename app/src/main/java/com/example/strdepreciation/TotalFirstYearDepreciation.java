package com.example.strdepreciation;

import java.math.BigDecimal;
import java.math.MathContext;

/**
 * Total first-year projection across real-property straight-line depreciation, bonus depreciation, and accelerated MACRS on remaining short-life basis.
 */
public final class TotalFirstYearDepreciation {
    private TotalFirstYearDepreciation() {
    }

    public static BigDecimal apply(BigDecimal realPropertyBasis, BigDecimal realPropertyRecoveryYears, BigDecimal firstYearProration, BigDecimal qualifiedShortLifeBasis, BigDecimal bonusPercentage, BigDecimal acceleratedMacrsRate) {
        BigDecimal realPropertyBasisValue = toBigDecimal(realPropertyBasis);
        BigDecimal realPropertyRecoveryYearsValue = toBigDecimal(realPropertyRecoveryYears);
        BigDecimal firstYearProrationValue = toBigDecimal(firstYearProration);
        BigDecimal qualifiedShortLifeBasisValue = toBigDecimal(qualifiedShortLifeBasis);
        BigDecimal bonusPercentageValue = toBigDecimal(bonusPercentage);
        BigDecimal acceleratedMacrsRateValue = toBigDecimal(acceleratedMacrsRate);
        return realPropertyBasisValue.divide(realPropertyRecoveryYearsValue, MathContext.DECIMAL128).multiply(firstYearProrationValue).add(qualifiedShortLifeBasisValue.multiply(bonusPercentageValue)).add(qualifiedShortLifeBasisValue.multiply(new BigDecimal("1").subtract(bonusPercentageValue)).multiply(acceleratedMacrsRateValue));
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
