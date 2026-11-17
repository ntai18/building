package com.ntai18.features.contract.domain.dto;

import com.ntai18.common.type.TempResidenceStatus;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/**
 * @author NguyenTai
 * @date 18-11-2026 05:51
 */
public record UpdateTempResidenceRequest(
        @NotNull TempResidenceStatus tempResidenceStatus,
        LocalDate tempResidenceExpiry
) {}
