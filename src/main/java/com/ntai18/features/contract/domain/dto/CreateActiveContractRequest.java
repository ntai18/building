package com.ntai18.features.contract.domain.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * @author NguyenTai
 * @date 29-11-2026 23:02
 */
public record CreateActiveContractRequest(
        @NotNull Long buildingId,
        @NotNull Long roomId,
        @NotNull Long tenantId,
        @NotBlank BigDecimal depositAmount,
        @NotNull @Valid ActivateContractRequest activation
) {}

