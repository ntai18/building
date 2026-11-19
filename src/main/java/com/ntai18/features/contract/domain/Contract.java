package com.ntai18.features.contract.domain;

import com.ntai18.common.type.ContractStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

/**
 * @author NguyenTai
 * @date 18-11-2026 16:45
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Contract {
    private Long id;
    private String contractCode;
    private Long buildingId;
    private Long roomId;
    private Long tenantId;
    private ContractStatus status;
    private BigDecimal depositAmount;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate actualMoveInDate;
    private LocalDate actualTerminationDate;
    private BigDecimal rentPrice;
    private BigDecimal securityDepositAmount;
    private Integer paymentCycleMonths;
    private BigDecimal electricIndex;
    private BigDecimal waterIndex;
    private String handoverNote;
    private String cancellationReason;
    private Long createdBy;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}

