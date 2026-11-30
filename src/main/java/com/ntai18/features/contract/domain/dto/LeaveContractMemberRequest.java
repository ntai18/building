package com.ntai18.features.contract.domain.dto;

import java.time.LocalDate;
import java.time.ZoneId;

/**
 * @author NguyenTai
 * @date 01-12-2026 01:10
 */
public record LeaveContractMemberRequest(
        LocalDate leaveDate
) {
    public LeaveContractMemberRequest {
        if (leaveDate == null) {
            leaveDate = LocalDate.now(ZoneId.of("Asia/Ho_Chi_Minh"));
        }
    }
}

