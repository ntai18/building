package com.ntai18.features.contract.mapper;

import com.ntai18.common.type.ContractStatus;
import com.ntai18.common.type.VehicleStatus;
import com.ntai18.features.contract.domain.Contract;
import com.ntai18.features.contract.domain.ContractHandoverAsset;
import com.ntai18.features.contract.domain.ContractMember;
import com.ntai18.features.contract.domain.ContractVehicle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

/**
 * @author NguyenTai
 * @date 19-11-2026 09:05
 */
@Mapper
public interface ContractMapper {
    void insertContract(Contract contract);

    Contract getContractByIdAndStatus(Long contractId, ContractStatus status);
    void updateStatus(Long contractId, ContractStatus status);

    void updateContractById(Contract contract);
    Contract getContractById(Long contractId);

    Integer sumMemberIsContract(Long contractId);//SELECT COUNT(*)FROM contract_membersWHERE contract_id = #{contractId}AND is_active = TRUE

    void insertContractMember(ContractMember contractMember);// isRepresentative deafult false

    void leaveContractMember(Long contractId, Long memberId, LocalDate leaveDate); // vừa query(id, với cả isRepresentative = false ), vừa set leavedate, isActvice = false
                                                                                    // k cho chủ hợp động rời, phải thanh lí hợp đồng

    Boolean existsByContractAndTenant(Long tenatId, Long contract, Boolean isActive);// query check 3 filed

    void batchInsert(@Param("list") List<ContractHandoverAsset> list);

    Boolean checkContractMemberByIdAndContractIdAndStatus(Long tenantId, Long ContractId, boolean statusMember);

    void insertContractVehicle(ContractVehicle contractVehicle);// luuw thì lấy lên cả id và registeredAt  để lấy thông tin trả về response

    void updateContractVehicle(Long contractId, Long vehicleId, VehicleStatus status);//upodate status, upate cột time

}
