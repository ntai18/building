package com.ntai18.features.contract.controller;

import com.ntai18.features.ApiResponse;
import com.ntai18.features.contract.domain.dto.*;
import com.ntai18.features.contract.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author NguyenTai
 * @date 19-11-2026 01:51
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/contracts")
public class ContractController {
    private final ContractService contractService;


    //admin, manager
    @PostMapping("/reserve")
    public ResponseEntity<ApiResponse<ContractSummaryResponse>> contractReserve (@RequestBody ReserveContractRequest req){
        return ResponseEntity.ok().body(ApiResponse.successMessData("success", contractService.contractReserve(req)));
    }

    @PostMapping("/{contractId}/cancel-reservation")
    public ResponseEntity<ApiResponse<ContractSummaryResponse>> contractCancelReserve (@PathVariable Long contractId, @RequestBody CancelReservationRequest req){
        return ResponseEntity.ok().body(ApiResponse.successMessData("success", contractService.contractCancelReserve(contractId, req)));
    }

    @PostMapping("/{contractId}/active")
    public ResponseEntity<ApiResponse<ContractSummaryResponse>> activeContract (@PathVariable Long contractId, @RequestBody ActivateContractRequest req){
        return ResponseEntity.ok().body(ApiResponse.successMessData("success", contractService.activeContract(contractId, req)));
    }

    @PostMapping("/{contractId}/create-active")
    public ResponseEntity<ApiResponse<ContractSummaryResponse>> createActiveContract (@RequestBody CreateActiveContractRequest req){
        return ResponseEntity.ok().body(ApiResponse.successMessData("success", contractService.createActiveContract(req)));
    }
    // work 4.3.7
    @PostMapping("/{contractId}/member")
    public ResponseEntity<ApiResponse<ContractMemberResponse>> addMember (@PathVariable Long contractId, @RequestBody AddContractMemberRequest req){
        return ResponseEntity.ok().body(ApiResponse.successMessData("success", contractService.addMember(contractId, req)));
    }

    @PatchMapping("/{contractId}/member/{memberId}/leave")
    public ResponseEntity<ApiResponse> leaveMember (@PathVariable Long contractId, @PathVariable Long memberId, @RequestBody LeaveContractMemberRequest req){
        contractService.leaveMember(contractId, memberId, req);
        return ResponseEntity.ok().body(ApiResponse.success("leave member !!!"));
    }

}
