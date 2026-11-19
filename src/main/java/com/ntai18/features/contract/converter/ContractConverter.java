package com.ntai18.features.contract.converter;

import com.ntai18.features.contract.domain.Contract;
import com.ntai18.features.contract.domain.dto.ContractSummaryResponse;
import com.ntai18.features.contract.domain.dto.ReserveContractRequest;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * @author NguyenTai
 * @date 19-11-2026 09:03
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ContractConverter {
    Contract reqToContract(ReserveContractRequest req);

    ContractSummaryResponse contractToResponse(Contract contract);
}
