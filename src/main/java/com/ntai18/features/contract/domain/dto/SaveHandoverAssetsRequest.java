package com.ntai18.features.contract.domain.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

/**
 * @author NguyenTai
 * @date 02-12-2026 01:39
 */
public record SaveHandoverAssetsRequest(
        @NotEmpty @Valid List<HandoverAssetItemRequest> assets
) {}

