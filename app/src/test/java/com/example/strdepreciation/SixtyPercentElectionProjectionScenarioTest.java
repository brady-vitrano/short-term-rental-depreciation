package com.example.strdepreciation;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Scenario test for SixtyPercentElectionProjection.
 *
 * Exercises CalculateShortTermRentalDepreciationService against the given inputs and
 * expected depreciation outputs for this scenario.
 */
public class SixtyPercentElectionProjectionScenarioTest {

    @Test
    void sixty_percent_election_projection_scenario_holds() {
    // SixtyPercentElectionProjection scenario
    DepreciationProjectionRepository repository = new DepreciationProjectionRepository() {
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
            new CalculateShortTermRentalDepreciationService(repository);
    CalculateShortTermRentalDepreciationRequest request = new CalculateShortTermRentalDepreciationRequest(
            new BigDecimal("0.2"),
            new BigDecimal("0.6"),
            new BigDecimal("0.5"),
            "str-proj-60",
            "str-cabin-3",
            new BigDecimal("120000.00"),
            new BigDecimal("500000.00"),
            new BigDecimal("27.5"),
            "2025");
    DepreciationProjection result = service.handle(request);
    assertEquals("str-proj-60", result.projectionId(), "projectionId");
    assertEquals("str-cabin-3", result.propertyId(), "propertyId");
    assertEquals(0, new BigDecimal("9600.00").compareTo(result.acceleratedMacrsDepreciation()), "acceleratedMacrsDepreciation");
    assertEquals(0, new BigDecimal("72000.00").compareTo(result.bonusDepreciation()), "bonusDepreciation");
    assertEquals(0, new BigDecimal("9090.91").compareTo(result.realPropertyDepreciation()), "realPropertyDepreciation");
    assertEquals(0, new BigDecimal("48000.00").compareTo(result.remainingShortLifeBasis()), "remainingShortLifeBasis");
    assertEquals(0, new BigDecimal("90690.91").compareTo(result.totalFirstYearDepreciation()), "totalFirstYearDepreciation");
    }
}
