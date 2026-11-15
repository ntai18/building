package com.ntai18.features.home.domain.dto;

import com.ntai18.common.type.AssetCondition;

import java.math.BigDecimal;

/**
 * @author NguyenTai
 * @date 15-11-2026 14:14
 */
public record RoomAssetResponse(
        Long id,
        Long roomId,
        String assetCode,
        String assetName,
        String category,
        Integer quantity,
        BigDecimal unitValue,
        AssetCondition conditionStatus,
        String serialNumber,
        String notes
) {}
