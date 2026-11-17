package com.ntai18.features.contract.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * @author NguyenTai
 * @date 16-11-2026 20:03
 */
public record CreateTenantRequest(
        @NotBlank @Size(max = 120) String fullName,
        @NotBlank @Pattern(regexp = "^(\\d{9}|\\d{12})$") String cccdNumber,
        @NotBlank String cccdFrontUrl,
        @NotBlank String cccdBackUrl,
        @NotBlank String address
) {}

