package com.ntai18.features.contract.converter;

import com.ntai18.features.contract.domain.Tenant;
import com.ntai18.features.contract.domain.dto.CreateTenantRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * @author NguyenTai
 * @date 18-11-2026 05:25
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TenantConverter {
    @Mapping(target = "userId", source = "accountId")
    Tenant createTenant(CreateTenantRequest req, Long accountId);
}
