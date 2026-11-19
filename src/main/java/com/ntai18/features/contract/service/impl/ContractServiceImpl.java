package com.ntai18.features.contract.service.impl;

import com.ntai18.common.exception.ApartmentManagementException;
import com.ntai18.common.exception.ErrorCode;
import com.ntai18.features.contract.converter.ContractConverter;
import com.ntai18.features.contract.domain.Contract;
import com.ntai18.features.contract.domain.dto.ContractSummaryResponse;
import com.ntai18.features.contract.domain.dto.ReserveContractRequest;
import com.ntai18.features.contract.mapper.ContractMapper;
import com.ntai18.features.contract.service.ContractService;
import com.ntai18.features.contract.service.TenantService;
import com.ntai18.features.home.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import static com.ntai18.common.type.ContractStatus.RESERVED;

/**
 * @author NguyenTai
 * @date 19-11-2026 09:00
 */
@Service
@RequiredArgsConstructor
public class ContractServiceImpl implements ContractService {
    private final RoomService roomService;
    private final ContractConverter contractConverter;
    private final ContractMapper contractMapper;
    private final TenantService tenantService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public ContractSummaryResponse contractReserve(ReserveContractRequest reserveContractRequest) {
        if (!roomService.confirmRoomAvalibale(reserveContractRequest.roomId(), reserveContractRequest.buildingId()) && !tenantService.checkTenantById(reserveContractRequest.tenantId()))
            throw new ApartmentManagementException(ErrorCode.AUTH_01);
        Contract contract = contractConverter.reqToContract(reserveContractRequest);
        contract.setStatus(RESERVED);
        contract.setContractCode(generateContractCode());
        contractMapper.insertContract(contract);
        return contractConverter.contractToResponse(contract);
    }

    private String generateContractCode() {
        LocalDate today = LocalDate.now();
        String dateStr = today.format(DateTimeFormatter.ofPattern("ddMMyyyy"));
        String randomPart = UUID.randomUUID().toString()
                .replace("-", "")
                .substring(0, 6)
                .toUpperCase();
        return "HD-" + dateStr + "-" + randomPart;
    }
}
