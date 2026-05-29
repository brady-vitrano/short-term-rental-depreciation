package com.example.strdepreciation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST surface for command CalculateShortTermRentalDepreciation.
 */
@RestController
public class CalculateShortTermRentalDepreciationController {

    private final CalculateShortTermRentalDepreciationService service;


    @Autowired
    public CalculateShortTermRentalDepreciationController(CalculateShortTermRentalDepreciationService service) {
        this.service = service;
    }

    @PostMapping("/depreciation/short-term-rental-projections")
    public DepreciationProjection handle(@RequestBody CalculateShortTermRentalDepreciationRequest request) {
        return service.handle(request);
    }

}
