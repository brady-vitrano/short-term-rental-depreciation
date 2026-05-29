package com.example.strdepreciation;

/**
 * Persistence boundary for calculated depreciation projections.
 */
public interface DepreciationProjectionRepository {
    DepreciationProjection saveProjection(DepreciationProjection projection);
    DepreciationProjection findProjection(String projectionId);
    java.util.List<DepreciationProjection> listByProperty(String propertyId);
}
