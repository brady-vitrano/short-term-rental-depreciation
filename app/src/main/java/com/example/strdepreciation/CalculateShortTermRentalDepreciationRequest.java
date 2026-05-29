package com.example.strdepreciation;

/**
 * Request DTO for command CalculateShortTermRentalDepreciation.
 */
public record CalculateShortTermRentalDepreciationRequest(
    java.math.BigDecimal acceleratedMacrsRate,
    java.math.BigDecimal bonusPercentage,
    java.math.BigDecimal firstYearProration,
    String projectionId,
    String propertyId,
    java.math.BigDecimal qualifiedShortLifeBasis,
    java.math.BigDecimal realPropertyBasis,
    java.math.BigDecimal realPropertyRecoveryYears,
    String taxYear
) {}
