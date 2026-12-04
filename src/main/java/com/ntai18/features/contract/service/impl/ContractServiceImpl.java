package com.ntai18.features.contract.service.impl;

import com.ntai18.common.exception.ApartmentManagementException;
import com.ntai18.common.exception.ErrorCode;
import com.ntai18.common.type.ContractStatus;
import com.ntai18.common.type.RoomStatus;
import com.ntai18.common.type.VehicleStatus;
import com.ntai18.features.contract.converter.ContractConverter;
import com.ntai18.features.contract.domain.Contract;
import com.ntai18.features.contract.domain.ContractHandoverAsset;
import com.ntai18.features.contract.domain.ContractMember;
import com.ntai18.features.contract.domain.ContractVehicle;
import com.ntai18.features.contract.domain.dto.*;
import com.ntai18.features.contract.mapper.ContractMapper;
import com.ntai18.features.contract.service.ContractService;
import com.ntai18.features.contract.service.TenantService;
import com.ntai18.features.home.domain.Room;
import com.ntai18.features.home.domain.RoomAsset;
import com.ntai18.features.home.service.RoomService;
import com.ntai18.features.revenue.service.OtherRevenueService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.ntai18.common.type.ContractStatus.ACTIVE;
import static com.ntai18.common.type.ContractStatus.RESERVED;

/**
 * @author NguyenTai
 * @date 19-11-2026 09:00
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ContractServiceImpl implements ContractService {
    private final RoomService roomService;
    private final ContractConverter contractConverter;
    private final ContractMapper contractMapper;
    private final TenantService tenantService;
    private final OtherRevenueService otherRevenueService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public ContractSummaryResponse contractReserve(ReserveContractRequest reserveContractRequest) {
        if (!roomService.confirmRoomAvalibale(reserveContractRequest.roomId(), reserveContractRequest.buildingId()) && !tenantService.checkTenantById(reserveContractRequest.tenantId()))
            throw new ApartmentManagementException(ErrorCode.AUTH_01);
        Contract contract = contractConverter.reqToContract(reserveContractRequest);
        contract.setStatus(RESERVED);
        contract.setContractCode(generateCode("HD"));
        contractMapper.insertContract(contract);
        return contractConverter.contractToResponse(contract);
    }

    @Transactional
    @Override
    public ContractSummaryResponse contractCancelReserve(Long contractId, CancelReservationRequest req) {
        Contract contract = contractMapper.getContractByIdAndStatus(contractId, RESERVED);
        contractMapper.updateStatus(contract.getId(), ContractStatus.CANCELLED);
        if(!roomService.cancelReserved(contract.getRoomId(), contract.getBuildingId()))
            throw new ApartmentManagementException(ErrorCode.AUTH_01);
        if(!req.forfeitDepositToRevenue())
            return contractConverter.contractToResponse(contract);
        otherRevenueService.revenueCancelContract(contract);
        return contractConverter.contractToResponse(contract);
    }

    @Transactional
    @Override
    public ContractSummaryResponse activeContract(Long contractId, ActivateContractRequest req) {
        Contract contract = contractMapper.getContractById(contractId);
        contractConverter.activeToContract(req, contract);
        Room room = roomService.getRoomByIdAndBuildingIdSetStatusRoom(contract.getRoomId(), contract.getBuildingId(), RoomStatus.OCCUPIED);
        contract.setWaterIndex(room.getCurrentWater());
        contract.setElectricIndex(room.getCurrentElectric());
        contractMapper.updateContractById(contract);
        ContractMember contractMember = ContractMember.builder()
                .contractId(contract.getId())
                .isRepresentative(Boolean.TRUE)
                .tenantId(contract.getTenantId())
                .joinDate(LocalDate.now(ZoneId.of("Asia/Ho_Chi_Minh")))
                .build();
        contractMapper.insertContractMember(contractMember);
        return contractConverter.contractToResponse(contract);
    }

    @Transactional
    @Override
    public ContractSummaryResponse createActiveContract(CreateActiveContractRequest req) {
        Room room = roomService.getRoomByIdAngBuildingIdAndStatusSetStatus(req.roomId(), req.buildingId(), RoomStatus.AVAILABLE);// set luôn bằng 'OCCUPIED' rồi
        Contract contract = contractConverter.createActiveContract(req);
        contractConverter.activeToContract(req.activation(), contract);
        contract.setStatus(ACTIVE);
        contract.setContractCode(generateCode("HD"));
        contract.setElectricIndex(room.getCurrentElectric());
        contract.setWaterIndex(room.getCurrentWater());
        contractMapper.insertContract(contract);
        ContractMember contractMember = ContractMember.builder()
                .contractId(contract.getId())
                .isRepresentative(Boolean.TRUE)
                .tenantId(req.tenantId())
                .joinDate(LocalDate.now(ZoneId.of("Asia/Ho_Chi_Minh")))
                .build();
        contractMapper.insertContractMember(contractMember);
        return contractConverter.contractToResponse(contract);
    }

    private String generateCode(String typeCode) {
        LocalDate today = LocalDate.now();
        String dateStr = today.format(DateTimeFormatter.ofPattern("ddMMyyyy"));
        String randomPart = UUID.randomUUID().toString()
                .replace("-", "")
                .substring(0, 6)
                .toUpperCase();
        return typeCode + dateStr + "-" + randomPart;
    }

    @Transactional
    @Override
    public ContractMemberResponse addMember(Long contractId, AddContractMemberRequest req) {
        if (contractMapper.existsByContractAndTenant(req.tenantId(), contractId, Boolean.TRUE))
            throw new ApartmentManagementException(ErrorCode.AUTH_01);
        Contract contract = contractMapper.getContractByIdAndStatus(contractId, ACTIVE);
        Room room = roomService.getRoom(contract.getRoomId());
        if(contractMapper.sumMemberIsContract(contractId) > room.getMaxOccupants())
            throw new ApartmentManagementException(ErrorCode.AUTH_01);
        ContractMember contractMember = contractConverter.reqToContractMember(req);
        contractMember.setContractId(contractId);
        contractMapper.insertContractMember(contractMember);
        return contractConverter.reqToResponse(contractMember);
    }

    @Transactional
    @Override
    public void leaveMember(Long contractId, Long memberId, LeaveContractMemberRequest req) {
        contractMapper.leaveContractMember(contractId, memberId, req.leaveDate());// k cho chủ contract rời bằng method này
    }

    @Transactional
    @Override
    public List<HandoverAssetResponse> saveHandoverAsset(Long contractId, SaveHandoverAssetsRequest req) {
        Contract contract = contractMapper.getContractByIdAndStatus(contractId, ACTIVE);
        if (contract == null)
            throw new ApartmentManagementException(ErrorCode.AUTH_01);
        Set<Long> requestedIds = new HashSet<>();
        for (HandoverAssetItemRequest item : req.assets()) {
            if (!requestedIds.add(item.roomAssetId()))
                throw new ApartmentManagementException(ErrorCode.AUTH_01);
        }
        List<RoomAsset> roomAssets = roomService.getListRoomAssetByIdAndRoomId(contract.getRoomId(), requestedIds);
        if(roomAssets.size() != requestedIds.size())
            throw new ApartmentManagementException(ErrorCode.AUTH_01);
        Map<Long, RoomAsset> roomAssetMap = roomAssets.stream().collect(Collectors.toMap(RoomAsset::getId, Function.identity()));
        List<ContractHandoverAsset> toInsert = req.assets().stream().map(item -> {
            RoomAsset roomAsset = roomAssetMap.get(item.roomAssetId());
            if (item.quantity() > roomAsset.getQuantity())
                throw new ApartmentManagementException(ErrorCode.AUTH_01);
            return ContractHandoverAsset.builder()
                    .contractId(contractId)
                    .roomAssetId(roomAsset.getId())
                    .assetNameSnapshot(roomAsset.getAssetName())
                    .quantity(item.quantity())
                    .checkinCondition(item.checkinCondition().name())
                    .damageCompensationAmount(BigDecimal.ZERO)
                    .note(item.note())
                    .build();
        }).toList();
        contractMapper.batchInsert(toInsert);
        return contractConverter.toResponseListContractHandoverAsset(toInsert);
    }

    @Transactional
    @Override
    public ContractVehicleResponse vehicle(Long contractId, RegisterVehicleRequest req) {
        Contract contract = contractMapper.getContractByIdAndStatus(contractId, ACTIVE);
        if (contract == null)
            throw new ApartmentManagementException(ErrorCode.AUTH_01);
        ContractVehicle contractVehicle = contractConverter.reqToVehicle(req);
        contractVehicle.setContractId(contractId);
        if (req.ownerTenantId() == null)
            contractVehicle.setOwnerTenantId(contract.getTenantId());
        if (req.isFreeParking())
            contractVehicle.setMonthlyFeeOverride(BigDecimal.ZERO);
        //còn 2 trường hợp isFreeParking = false nhma MonthlyFeeOverride == null and != null thì tự lấy giá ở dịch vụ(chưa code dịch vụ nên chưa lấy được)
        contractMapper.insertContractVehicle(contractVehicle);
        return contractConverter.vehicleToResponse(contractVehicle);
    }

    @Override
    public void deleteSoftVehicle(Long contractId, Long vehicleId) {
        contractMapper.updateContractVehicle(contractId, vehicleId, VehicleStatus.INACTIVE);
    }


}
