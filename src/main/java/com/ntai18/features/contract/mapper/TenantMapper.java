package com.ntai18.features.contract.mapper;

import com.ntai18.features.contract.domain.Tenant;
import com.ntai18.features.contract.domain.dto.UpdateTempResidenceRequest;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author NguyenTai
 * @date 18-11-2026 05:24
 */
@Mapper
public interface TenantMapper {
    void createTenant(Tenant tenant);// cần lưu ý câu query cần update ngày tháng

    Tenant getTenantById(Long tenantId);
    void updateTempResidenceTenant(Long tenantId, Tenant tenant);// luu y update update_at


}
