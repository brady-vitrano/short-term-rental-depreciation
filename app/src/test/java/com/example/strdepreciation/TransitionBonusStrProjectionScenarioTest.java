package com.example.strdepreciation;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Scenario test for TransitionBonusStrProjection.
 *
 * Exercises CalculateShortTermRentalDepreciationService against the given inputs and
 * expected depreciation outputs for this scenario.
 */
public class TransitionBonusStrProjectionScenarioTest {

    @Test
    void transition_bonus_str_projection_scenario_holds() {
    // Scenario: TransitionBonusStrProjection
    DepreciationProjectionRepository stubRepository = new DepreciationProjectionRepository() {
        @Override
        public DepreciationProjection saveProjection(DepreciationProjection projection) {
            return projection;
        }
        @Override
        public DepreciationProjection findProjection(String projectionId) {
            return null;
        }
        @Override
        public java.util.List<DepreciationProjection> listByProperty(String propertyId) {
            return java.util.Collections.emptyList();
        }
    };
    CalculateShortTermRentalDepreciationService service =
            new CalculateShortTermRentalDepreciationService(stubRepository);
    CalculateShortTermRentalDepreciationRequest request = new CalculateShortTermRentalDepreciationRequest(
            new BigDecimal("0.2"),
            new BigDecimal("0.4"),
            new BigDecimal("0.5"),
            "str-proj-40",
            "str-cabin-1",
            new BigDecimal("120000.00"),
            new BigDecimal("500000.00"),
            new BigDecimal("27.5"),
            "2025");
    DepreciationProjection result = service.handle(request);
    assertEquals("str-proj-40", result.projectionId(), "projectionId");
    assertEquals("str-cabin-1", result.propertyId(), "propertyId");
    assertEquals(0, new BigDecimal("14400.00").compareTo(result.acceleratedMacrsDepreciation().setScale(2, java.math.RoundingMode.HALF_UP)), "acceleratedMacrsDepreciation");
    assertEquals(0, new BigDecimal("48000.00").compareTo(result.bonusDepreciation().setScale(2, java.math.RoundingMode.HALF_UP)), "bonusDepreciation");
    assertEquals(0, new BigDecimal("9090.91").compareTo(result.realPropertyDepreciation().setScale(2, java.math.RoundingMode.HALF_UP)), "realPropertyDepreciation");
    assertEquals(0, new BigDecimal("72000.00").compareTo(result.remainingShortLifeBasis().setScale(2, java.math.RoundingMode.HALF_UP)), "remainingShortLifeBasis");
    assertEquals(0, new BigDecimal("71490.91").compareTo(result.totalFirstYearDepreciation().setScale(2, java.math.RoundingMode.HALF_UP)), "totalFirstYearDepreciation");
    }
}
