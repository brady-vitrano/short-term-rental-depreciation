package com.example.strdepreciation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST surface for query GetDepreciationProjection.
 */
@RestController
public class GetDepreciationProjectionQueryController {

    private final GetDepreciationProjectionQueryService service;

    @Autowired
    public GetDepreciationProjectionQueryController(GetDepreciationProjectionQueryService service) {
        this.service = service;
    }

    @GetMapping("/depreciation/projections/{projectionId}")
    public DepreciationProjection handle(
        @PathVariable String projectionId
    ) {
        return service.handle(new GetDepreciationProjectionQueryRequest(projectionId));
    }

}
