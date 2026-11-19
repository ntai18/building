package com.ntai18.features.contract.domain.dto;

import com.ntai18.common.type.ContractStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * @author NguyenTai
 * @date 19-11-2026 01:56
 */
public record ContractSummaryResponse(
        Long id,
        String contractCode,
        Long buildingId,
        Long roomId,
        String roomName,
        Long tenantId,
        String tenantName,
        ContractStatus status,
        BigDecimal depositAmount,
        BigDecimal rentPrice,
        BigDecimal securityDepositAmount,
        LocalDate startDate,
        LocalDate endDate
) {}

