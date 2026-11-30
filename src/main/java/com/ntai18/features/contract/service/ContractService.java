package com.ntai18.features.contract.service;

import com.ntai18.features.contract.domain.dto.*;

/**
 * @author NguyenTai
 * @date 19-11-2026 09:00
 */
public interface ContractService {
    ContractSummaryResponse contractReserve(ReserveContractRequest reserveContractRequest);

    ContractSummaryResponse contractCancelReserve(Long contractId, CancelReservationRequest req);

    ContractSummaryResponse activeContract(Long contractId, ActivateContractRequest req);

    ContractSummaryResponse createActiveContract(CreateActiveContractRequest req);

    ContractMemberResponse addMember (Long contractId, AddContractMemberRequest req);

    void leaveMember (Long contractId, Long memberId, LeaveContractMemberRequest req);
}
