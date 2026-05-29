package com.example.strdepreciation;

import com.example.strdepreciation.error.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * List depreciation projections calculated for a property.
 */
@Service
public class ListPropertyDepreciationProjectionsQueryService {

    private final DepreciationProjectionRepository depreciationProjectionRepository;

    public ListPropertyDepreciationProjectionsQueryService(DepreciationProjectionRepository depreciationProjectionRepository) {
        this.depreciationProjectionRepository = depreciationProjectionRepository;
    }

    @Transactional(readOnly = true)
    public java.util.List<DepreciationProjection> handle(ListPropertyDepreciationProjectionsQueryRequest request) {
        return depreciationProjectionRepository.listByProperty(request.propertyId());
    }
}
