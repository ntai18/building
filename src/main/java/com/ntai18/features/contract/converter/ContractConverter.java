package com.ntai18.features.contract.converter;

import com.ntai18.features.contract.domain.Contract;
import com.ntai18.features.contract.domain.ContractHandoverAsset;
import com.ntai18.features.contract.domain.ContractMember;
import com.ntai18.features.contract.domain.ContractVehicle;
import com.ntai18.features.contract.domain.dto.*;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

/**
 * @author NguyenTai
 * @date 19-11-2026 09:03
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ContractConverter {
    Contract reqToContract(ReserveContractRequest req);

    ContractSummaryResponse contractToResponse(Contract contract);

    void activeToContract(ActivateContractRequest req, @MappingTarget Contract contract);

    Contract createActiveContract(CreateActiveContractRequest req);

    ContractMember reqToContractMember(AddContractMemberRequest req);

    ContractMemberResponse reqToResponse(ContractMember contractMember);

    List<HandoverAssetResponse> toResponseListContractHandoverAsset(List<ContractHandoverAsset> list);

    ContractVehicle reqToVehicle(RegisterVehicleRequest req);

    ContractVehicleResponse vehicleToResponse(ContractVehicle contractVehicle);

}
