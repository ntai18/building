package com.ntai18.features.home.domain;

import com.ntai18.common.type.TempResidenceStatus;

import java.time.LocalDate;
import java.time.OffsetDateTime;

/**
 * @author NguyenTai
 * @date 15-11-2026 20:06
 */
public class Tenants {
    private Long id;
    private Long userId;
    private String fullName;
    private String phone;
    private String email;
    private String cccdNumber;
    private String cccdFrontUrl;
    private String cccdBackUrl;
    private String address;
    private TempResidenceStatus tempResidenceStatus;
    private LocalDate tempResidenceExpiry;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

}
