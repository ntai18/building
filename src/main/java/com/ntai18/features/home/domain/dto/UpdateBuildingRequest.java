package com.ntai18.features.home.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * @author NguyenTai
 * @date 10-11-2026 16:47
 */
public record UpdateBuildingRequest(
        @NotBlank @Size(max = 150) String name,
        @NotBlank String address,
        String rulesNote,
        @NotNull Boolean isActive
) {}

