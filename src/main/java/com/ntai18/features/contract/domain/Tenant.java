package com.ntai18.features.contract.domain;

import com.ntai18.common.type.TempResidenceStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.OffsetDateTime;

/**
 * @author NguyenTai
 * @date 15-11-2026 20:06
 */
@Data
@Builder
public class Tenant {
    private Long id;
    private Long userId;
    private String fullName;
    private String cccdNumber;
    private String cccdFrontUrl;
    private String cccdBackUrl;
    private String address;
    private TempResidenceStatus tempResidenceStatus;
    private LocalDate tempResidenceExpiry;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}

