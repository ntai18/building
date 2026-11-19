package com.ntai18.features.contract.service.impl;

import com.ntai18.features.contract.converter.TenantConverter;
import com.ntai18.features.contract.domain.Tenant;
import com.ntai18.features.contract.domain.dto.CreateTenantRequest;
import com.ntai18.features.contract.domain.dto.TenantResponse;
import com.ntai18.features.contract.domain.dto.UpdateTempResidenceRequest;
import com.ntai18.features.contract.mapper.TenantMapper;
import com.ntai18.features.contract.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author NguyenTai
 * @date 17-11-2026 16:44
 */
@Service
@RequiredArgsConstructor
public class TenantServiceImpl implements TenantService {
    private final TenantMapper tenantMapper;
    private final TenantConverter tenantConverter;

    @Override
    public void createTenant(Long accountId, CreateTenantRequest req) {
        Tenant tenant = tenantConverter.createTenant(req, accountId);
        tenantMapper.createTenant(tenant);
    }

    @Override
    public TenantResponse updateTempResidenceTenant(Long tenantId, UpdateTempResidenceRequest req) {
        Tenant tenant = tenantMapper.getTenantById(tenantId);
        tenantConverter.updateTempResidenceTenant(req, tenant);
        tenantMapper.updateTempResidenceTenant(tenantId, tenant);
        return tenantConverter.tenantToResponse(tenant);
    }

    @Override
    public boolean checkTenantById(Long tenantId) {
        return tenantMapper.getTenantById(tenantId) != null;
    }
}
