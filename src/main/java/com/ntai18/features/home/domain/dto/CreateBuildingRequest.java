package com.ntai18.features.home.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * @author NguyenTai
 * @date 10-11-2026 16:13
 */
public record CreateBuildingRequest( @NotBlank @Size(max = 150) String name,
                                     @NotBlank String address,
                                     String rulesNote
) {}
