package com.ntai18.features.contract.domain.dto;

import java.math.BigDecimal;

/**
 * @author NguyenTai
 * @date 02-12-2026 07:56
 */
public record HandoverAssetResponse(
        Long id,
        String assetNameSnapshot,
        Integer quantity,
        String checkinCondition,
        String checkoutCondition,
        BigDecimal damageCompensationAmount,
        String note
) {}

