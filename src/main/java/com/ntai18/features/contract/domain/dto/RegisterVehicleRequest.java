package com.ntai18.features.contract.domain.dto;

import com.ntai18.common.type.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * @author NguyenTai
 * @date 02-12-2026 13:42
 */
public record RegisterVehicleRequest(
        Long ownerTenantId,
        @NotNull VehicleType vehicleType,
        @NotBlank @Size(max = 30) String licensePlate,
        @NotBlank @Size(max = 150) String vehicleNameColor,
        String imageUrl,
        boolean isFreeParking,
        @PositiveOrZero BigDecimal monthlyFeeOverride
) {}
