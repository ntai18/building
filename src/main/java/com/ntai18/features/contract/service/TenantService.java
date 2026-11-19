package com.ntai18.features.contract.service;

import com.ntai18.features.contract.domain.dto.CreateTenantRequest;
import com.ntai18.features.contract.domain.dto.TenantResponse;
import com.ntai18.features.contract.domain.dto.UpdateTempResidenceRequest;

/**
 * @author NguyenTai
 * @date 17-11-2026 16:44
 */
public interface TenantService {
    void createTenant(Long accountId, CreateTenantRequest req);
    TenantResponse updateTempResidenceTenant(Long tenantId, UpdateTempResidenceRequest req);

    boolean checkTenantById(Long tenantId);
}
