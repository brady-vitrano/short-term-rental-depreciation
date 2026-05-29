package com.example.strdepreciation;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit test scaffold for GetDepreciationProjectionQueryService.
 */
public class GetDepreciationProjectionQueryServiceTest {

    @Test
    void get_depreciation_projection_service_class_loads() {
        assertNotNull(GetDepreciationProjectionQueryService.class, "GetDepreciationProjectionQueryService should be loadable");
    }
}
