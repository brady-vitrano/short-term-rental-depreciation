package com.example.strdepreciation;

import com.example.strdepreciation.error.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Return a previously calculated short-term-rental depreciation projection.
 */
@Service
public class GetDepreciationProjectionQueryService {

    private final DepreciationProjectionRepository depreciationProjectionRepository;

    public GetDepreciationProjectionQueryService(DepreciationProjectionRepository depreciationProjectionRepository) {
        this.depreciationProjectionRepository = depreciationProjectionRepository;
    }

    @Transactional(readOnly = true)
    public DepreciationProjection handle(GetDepreciationProjectionQueryRequest request) {
        DepreciationProjection row = depreciationProjectionRepository.findProjection(request.projectionId());
        if (row == null) {
            throw new NotFoundException("DepreciationProjection not found: " + request.projectionId());
        }
        return row;
    }
}
