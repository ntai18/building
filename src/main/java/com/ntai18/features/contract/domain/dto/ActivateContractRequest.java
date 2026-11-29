package com.ntai18.features.contract.domain.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * @author NguyenTai
 * @date 21-11-2026 00:59
 */
public record ActivateContractRequest(
        @NotNull LocalDate endDate,
        @NotNull LocalDate actualMoveInDate,
        @NotNull @PositiveOrZero BigDecimal securityDepositAmount,
        @NotNull @PositiveOrZero BigDecimal electricIndex,
        @NotNull @PositiveOrZero BigDecimal waterIndex
) {}


