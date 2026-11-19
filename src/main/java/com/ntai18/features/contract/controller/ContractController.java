package com.ntai18.features.contract.controller;

import com.ntai18.features.ApiResponse;
import com.ntai18.features.contract.domain.dto.ContractSummaryResponse;
import com.ntai18.features.contract.domain.dto.ReserveContractRequest;
import com.ntai18.features.contract.domain.dto.TenantSearchRequest;
import com.ntai18.features.contract.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public ResponseEntity<ApiResponse<ContractSummaryResponse>> contractReserve (ReserveContractRequest req){
        return ResponseEntity.ok().body(ApiResponse.successMessData("success", contractService.contractReserve(req)));
    }

}
