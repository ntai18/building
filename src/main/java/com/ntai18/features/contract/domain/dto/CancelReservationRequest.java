package com.ntai18.features.contract.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * @author NguyenTai
 * @date 19-11-2026 16:29
 */
public record CancelReservationRequest(
        @NotBlank String cancellationReason,
        @NotNull Boolean forfeitDepositToRevenue // Nếu true: ghi nhận deposit_amount vào bảng other_revenues
) {}

