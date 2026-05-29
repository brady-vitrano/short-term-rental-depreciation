package com.example.strdepreciation;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Scenario test for Transient39YearStrProjection.
 *
 * Exercises CalculateShortTermRentalDepreciationService against the given inputs and
 * expected depreciation outputs for this scenario.
 */
public class Transient39YearStrProjectionScenarioTest {

    @Test
    void transient39_year_str_projection_scenario_holds() {
    DepreciationProjectionRepository repo = new DepreciationProjectionRepository() {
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
            return java.util.List.of();
        }
    };
    CalculateShortTermRentalDepreciationService service =
            new CalculateShortTermRentalDepreciationService(repo);
    CalculateShortTermRentalDepreciationRequest request = new CalculateShortTermRentalDepreciationRequest(
            new BigDecimal("0.2"),
            new BigDecimal("1.0"),
            new BigDecimal("0.5"),
            "str-proj-39yr",
            "str-cabin-2",
            new BigDecimal("120000.00"),
            new BigDecimal("500000.00"),
            new BigDecimal("39"),
            "2026");
    DepreciationProjection result = service.handle(request);
    assertEquals("str-proj-39yr", result.projectionId(), "projectionId");
    assertEquals("str-cabin-2", result.propertyId(), "propertyId");
    assertEquals(0, new BigDecimal("0.00").compareTo(result.acceleratedMacrsDepreciation()), "acceleratedMacrsDepreciation");
    assertEquals(0, new BigDecimal("120000.00").compareTo(result.bonusDepreciation()), "bonusDepreciation");
    assertTrue(result.realPropertyDepreciation().subtract(new BigDecimal("6410.26")).abs().compareTo(new BigDecimal("0.01")) <= 0, "realPropertyDepreciation");
    assertEquals(0, new BigDecimal("0.00").compareTo(result.remainingShortLifeBasis()), "remainingShortLifeBasis");
    assertTrue(result.totalFirstYearDepreciation().subtract(new BigDecimal("126410.26")).abs().compareTo(new BigDecimal("0.01")) <= 0, "totalFirstYearDepreciation");
    }
}
