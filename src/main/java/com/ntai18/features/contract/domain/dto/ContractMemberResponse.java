package com.ntai18.features.contract.domain.dto;

import java.time.LocalDate;

/**
 * @author NguyenTai
 * @date 30-11-2026 09:29
 */
public record ContractMemberResponse(
        Long id,
        Long tenantId,
        String fullName,
        Boolean isRepresentative,
        LocalDate joinDate,
        LocalDate leaveDate,
        Boolean isActive
) {}
