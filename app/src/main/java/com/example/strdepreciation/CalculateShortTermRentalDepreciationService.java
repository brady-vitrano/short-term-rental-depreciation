package com.example.strdepreciation;

import com.example.strdepreciation.error.ConflictException;
import com.example.strdepreciation.error.NotFoundException;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.strdepreciation.AcceleratedMacrsDepreciation;
import com.example.strdepreciation.BonusDepreciation;
import com.example.strdepreciation.DepreciationTaxRuleBaseline2026;
import com.example.strdepreciation.RealPropertyDepreciation;
import com.example.strdepreciation.RemainingShortLifeBasis;
import com.example.strdepreciation.TotalFirstYearDepreciation;

/**
 * Calculate a first-year depreciation projection for a short-term rental after the caller has reviewed asset classification, eligibility, and applicable recovery-period assumptions.
 */
@Service
public class CalculateShortTermRentalDepreciationService {

    private final DepreciationProjectionRepository depreciationProjectionRepository;

    public CalculateShortTermRentalDepreciationService(DepreciationProjectionRepository depreciationProjectionRepository) {
        this.depreciationProjectionRepository = depreciationProjectionRepository;
    }

    @Transactional
    public DepreciationProjection handle(CalculateShortTermRentalDepreciationRequest request) {
        BigDecimal realPropertyDepreciation = RealPropertyDepreciation.apply(
                request.realPropertyBasis(),
                request.realPropertyRecoveryYears(),
                request.firstYearProration());
        BigDecimal bonusDepreciation = BonusDepreciation.apply(
                request.qualifiedShortLifeBasis(),
                request.bonusPercentage());
        BigDecimal remainingShortLifeBasis = RemainingShortLifeBasis.apply(
                request.qualifiedShortLifeBasis(),
                request.bonusPercentage());
        BigDecimal acceleratedMacrsDepreciation = AcceleratedMacrsDepreciation.apply(
                request.qualifiedShortLifeBasis(),
                request.bonusPercentage(),
                request.acceleratedMacrsRate());
        BigDecimal totalFirstYearDepreciation = TotalFirstYearDepreciation.apply(
                request.realPropertyBasis(),
                request.realPropertyRecoveryYears(),
                request.firstYearProration(),
                request.qualifiedShortLifeBasis(),
                request.bonusPercentage(),
                request.acceleratedMacrsRate());
        DepreciationProjection projection = new DepreciationProjection(
                request.projectionId(),
                request.propertyId(),
                request.taxYear(),
                request.realPropertyBasis(),
                request.realPropertyRecoveryYears(),
                request.firstYearProration(),
                request.qualifiedShortLifeBasis(),
                request.bonusPercentage(),
                request.acceleratedMacrsRate(),
                realPropertyDepreciation,
                bonusDepreciation,
                remainingShortLifeBasis,
                acceleratedMacrsDepreciation,
                totalFirstYearDepreciation);
        return depreciationProjectionRepository.saveProjection(projection);
    }
}
