package com.example.strdepreciation;

/**
 * First-year depreciation projection for a short-term rental under reviewed tax assumptions.
 *
 * Identity field: projectionId
 */
public record DepreciationProjection(
    String projectionId,
    String propertyId,
    String taxYear,
    java.math.BigDecimal realPropertyBasis,
    java.math.BigDecimal realPropertyRecoveryYears,
    java.math.BigDecimal firstYearProration,
    java.math.BigDecimal qualifiedShortLifeBasis,
    java.math.BigDecimal bonusPercentage,
    java.math.BigDecimal acceleratedMacrsRate,
    java.math.BigDecimal realPropertyDepreciation,
    java.math.BigDecimal bonusDepreciation,
    java.math.BigDecimal remainingShortLifeBasis,
    java.math.BigDecimal acceleratedMacrsDepreciation,
    java.math.BigDecimal totalFirstYearDepreciation
) {
    public DepreciationProjection {
        realPropertyBasis = normalizeScale(realPropertyBasis, 2);
        qualifiedShortLifeBasis = normalizeScale(qualifiedShortLifeBasis, 2);
        realPropertyDepreciation = normalizeScale(realPropertyDepreciation, 2);
        bonusDepreciation = normalizeScale(bonusDepreciation, 2);
        remainingShortLifeBasis = normalizeScale(remainingShortLifeBasis, 2);
        acceleratedMacrsDepreciation = normalizeScale(acceleratedMacrsDepreciation, 2);
        totalFirstYearDepreciation = normalizeScale(totalFirstYearDepreciation, 2);
    }

    private static java.math.BigDecimal normalizeScale(
            java.math.BigDecimal value, int scale) {
        return value == null ? null : value.setScale(scale, java.math.RoundingMode.HALF_UP);
    }
}
