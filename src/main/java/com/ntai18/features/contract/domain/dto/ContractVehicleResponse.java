package com.ntai18.features.contract.domain.dto;

import com.ntai18.common.type.VehicleStatus;
import com.ntai18.common.type.VehicleType;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * @author NguyenTai
 * @date 02-12-2026 13:56
 */
public record ContractVehicleResponse(
        Long id,
        Long contractId,
        Long ownerTenantId,
        String ownerTenantName,
        VehicleType vehicleType,
        String licensePlate,
        String vehicleNameColor,
        String imageUrl,
        boolean isFreeParking,
        BigDecimal monthlyFeeOverride,
        VehicleStatus status,
        OffsetDateTime registeredAt
) {}

