package com.ntai18.features.contract.service;

import com.ntai18.features.contract.domain.dto.ContractSummaryResponse;
import com.ntai18.features.contract.domain.dto.ReserveContractRequest;

/**
 * @author NguyenTai
 * @date 19-11-2026 09:00
 */
public interface ContractService {
    ContractSummaryResponse contractReserve(ReserveContractRequest reserveContractRequest);
}
