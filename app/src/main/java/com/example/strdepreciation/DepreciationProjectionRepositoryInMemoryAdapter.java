package com.example.strdepreciation;

import org.springframework.stereotype.Component;

/**
 * In-memory adapter for DepreciationProjectionRepository, backed by a ConcurrentHashMap.
 * Projections live for the lifetime of the process; swap in a JDBC-backed adapter for
 * durable storage.
 */
@Component
public class DepreciationProjectionRepositoryInMemoryAdapter implements DepreciationProjectionRepository {

    private final java.util.Map<String, DepreciationProjection> depreciationProjectionStore =
        new java.util.concurrent.ConcurrentHashMap<>();

    @Override
    public DepreciationProjection saveProjection(DepreciationProjection projection) {
        depreciationProjectionStore.put(String.valueOf(projection.projectionId()), projection);
        return projection;
    }

    @Override
    public DepreciationProjection findProjection(String projectionId) {
        return depreciationProjectionStore.get(projectionId);
    }

    @Override
    public java.util.List<DepreciationProjection> listByProperty(String propertyId) {
        return depreciationProjectionStore.values().stream()
            .filter(value -> java.util.Objects.equals(value.propertyId(), propertyId))
            .map(value -> value)
            .toList();
    }

    public java.util.Collection<DepreciationProjection> dumpDepreciationProjection() {
        return depreciationProjectionStore.values();
    }
}
