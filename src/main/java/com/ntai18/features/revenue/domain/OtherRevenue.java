package com.ntai18.features.revenue.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

/**
 * @author NguyenTai
 * @date 19-11-2026 16:46
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OtherRevenue {
    private Long id;
    private String revenueCode;
    private Long buildingId;
    private Long roomId;
    private Long contractId;
    private String sourceType;
    private BigDecimal amount;
    private LocalDate revenueDate;
    private String description;
    private OffsetDateTime createdAt;
}

