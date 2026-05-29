package com.example.strdepreciation;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Scenario test for NoBonusElectionProjection.
 *
 * Exercises CalculateShortTermRentalDepreciationService against the given inputs and
 * expected depreciation outputs for this scenario.
 */
public class NoBonusElectionProjectionScenarioTest {

    @Test
    void no_bonus_election_projection_scenario_holds() {
        // Scenario: NoBonusElectionProjection
        DepreciationProjectionRepository repo = new DepreciationProjectionRepository() {
            private final java.util.Map<String, DepreciationProjection> store = new java.util.HashMap<>();

            @Override
            public DepreciationProjection saveProjection(DepreciationProjection projection) {
                store.put(projection.projectionId(), projection);
                return projection;
            }

            @Override
            public DepreciationProjection findProjection(String projectionId) {
                return store.get(projectionId);
            }

            @Override
            public java.util.List<DepreciationProjection> listByProperty(String propertyId) {
                java.util.List<DepreciationProjection> list = new java.util.ArrayList<>();
                for (DepreciationProjection p : store.values()) {
                    if (propertyId.equals(p.propertyId())) {
                        list.add(p);
                    }
                }
                return list;
            }
        };

        CalculateShortTermRentalDepreciationService service =
                new CalculateShortTermRentalDepreciationService(repo);

        CalculateShortTermRentalDepreciationRequest request = new CalculateShortTermRentalDepreciationRequest(
                new BigDecimal("0.2"),
                new BigDecimal("0.0"),
                new BigDecimal("0.5"),
                "str-proj-00",
                "str-cabin-4",
                new BigDecimal("120000.00"),
                new BigDecimal("500000.00"),
                new BigDecimal("27.5"),
                "2025");

        DepreciationProjection result = service.handle(request);

        assertEquals("str-proj-00", result.projectionId(), "NoBonusElectionProjection: projectionId");
        assertEquals("str-cabin-4", result.propertyId(), "NoBonusElectionProjection: propertyId");
        assertEquals(0, new BigDecimal("24000.00").compareTo(result.acceleratedMacrsDepreciation()), "NoBonusElectionProjection: acceleratedMacrsDepreciation");
        assertEquals(0, new BigDecimal("0.00").compareTo(result.bonusDepreciation()), "NoBonusElectionProjection: bonusDepreciation");
        assertEquals(0, new BigDecimal("120000.00").compareTo(result.remainingShortLifeBasis()), "NoBonusElectionProjection: remainingShortLifeBasis");
        assertEquals(0, new BigDecimal("9090.91").compareTo(result.realPropertyDepreciation().setScale(2, java.math.RoundingMode.HALF_UP)), "NoBonusElectionProjection: realPropertyDepreciation");
        assertEquals(0, new BigDecimal("33090.91").compareTo(result.totalFirstYearDepreciation().setScale(2, java.math.RoundingMode.HALF_UP)), "NoBonusElectionProjection: totalFirstYearDepreciation");
    }
}
