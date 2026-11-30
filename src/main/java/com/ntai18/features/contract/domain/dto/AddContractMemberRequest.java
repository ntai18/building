package com.ntai18.features.contract.domain.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.ZoneId;

/**
 * @author NguyenTai
 * @date 30-11-2026 09:14
 */
public record AddContractMemberRequest(
        @NotNull Long tenantId,
        LocalDate joinDate
) {
    public AddContractMemberRequest {
        if (joinDate == null) {
            joinDate = LocalDate.now(ZoneId.of("Asia/Ho_Chi_Minh"));
        }
    }
}

