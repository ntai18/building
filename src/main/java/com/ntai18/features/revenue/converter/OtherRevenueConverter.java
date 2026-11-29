package com.ntai18.features.revenue.converter;

import com.ntai18.features.contract.domain.Contract;
import com.ntai18.features.revenue.domain.OtherRevenue;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * @author NguyenTai
 * @date 20-11-2026 19:05
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface OtherRevenueConverter {

    @Mapping(source = "id", target = "contractId")
    @Mapping(source = "depositAmount", target = "amount")
    OtherRevenue contractToOther(Contract contract);
}
