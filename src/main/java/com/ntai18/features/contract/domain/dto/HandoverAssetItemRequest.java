package com.ntai18.features.contract.domain.dto;

import com.ntai18.common.type.AssetCondition;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * @author NguyenTai
 * @date 02-12-2026 01:39
 */
public record HandoverAssetItemRequest(
        @NotNull Long roomAssetId,
        @NotNull @Min(1) Integer quantity,
        @NotNull AssetCondition checkinCondition,
        String note
){}
