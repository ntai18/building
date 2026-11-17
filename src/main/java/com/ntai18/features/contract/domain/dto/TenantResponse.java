package com.ntai18.features.contract.domain.dto;

import com.ntai18.common.type.TempResidenceStatus;
import java.time.LocalDate;

/**
 * @author NguyenTai
 * @date 16-11-2026 18:53
 */
public record TenantResponse(
        Long id,
        Long userId,
        String fullName,
        String cccdNumber,
        String cccdFrontUrl,
        String cccdBackUrl,
        String address,
        TempResidenceStatus tempResidenceStatus,
        LocalDate tempResidenceExpiry,
        String currentRoomName,
        String currentBuildingName
) {}

