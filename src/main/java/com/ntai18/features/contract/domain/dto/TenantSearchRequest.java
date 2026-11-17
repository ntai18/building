package com.ntai18.features.contract.domain.dto;

import com.ntai18.common.type.TempResidenceStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

/**
 * @author NguyenTai
 * @date 16-11-2026 18:50
 */
public record TenantSearchRequest(
        String keyword, //full_name, phone, cccd_number
        TempResidenceStatus tempResidenceStatus,
        Long buildingId,
        @Min(1) Integer page,
        @Min(1) @Max(100) Integer size
) {}
