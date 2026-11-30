package com.ntai18.features.contract.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * @author NguyenTai
 * @date 30-11-2026 08:57
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractMember {
    private Long id;                      // id BIGSERIAL PRIMARY KEY
    private Long contractId;              // contract_id BIGINT NOT NULL REFERENCES contracts(id)
    private Long tenantId;                // tenant_id BIGINT NOT NULL REFERENCES tenants(id)
    private Boolean isRepresentative;     // is_representative BOOLEAN NOT NULL DEFAULT FALSE
    private LocalDate joinDate;           // join_date DATE NOT NULL
    private LocalDate leaveDate;          // leave_date DATE
    private Boolean isActive;             // is_active BOOLEAN NOT NULL DEFAULT TRUE
}

