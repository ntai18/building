package com.ntai18.features.contract.domain.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * @author NguyenTai
 * @date 19-11-2026 01:54
 */
public record ReserveContractRequest(
        @NotNull Long buildingId,
        @NotNull Long roomId,
        @NotNull Long tenantId,
        @NotNull @Positive BigDecimal depositAmount,
        @NotNull LocalDate startDate,
        @NotNull @Positive BigDecimal rentPrice,
        String handoverNote
) {
}
