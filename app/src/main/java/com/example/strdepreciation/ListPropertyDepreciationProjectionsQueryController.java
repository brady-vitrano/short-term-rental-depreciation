package com.example.strdepreciation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST surface for query ListPropertyDepreciationProjections.
 */
@RestController
public class ListPropertyDepreciationProjectionsQueryController {

    private final ListPropertyDepreciationProjectionsQueryService service;

    @Autowired
    public ListPropertyDepreciationProjectionsQueryController(ListPropertyDepreciationProjectionsQueryService service) {
        this.service = service;
    }

    @GetMapping("/depreciation/properties/{propertyId}/projections")
    public java.util.List<DepreciationProjection> handle(
        @PathVariable String propertyId
    ) {
        return service.handle(new ListPropertyDepreciationProjectionsQueryRequest(propertyId));
    }

}
