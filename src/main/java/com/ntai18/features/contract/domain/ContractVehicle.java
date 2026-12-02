package com.ntai18.features.contract.domain;

import com.ntai18.common.type.VehicleStatus;
import com.ntai18.common.type.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * @author NguyenTai
 * @date 02-12-2026 13:12
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractVehicle {
    private Long id;                        // id BIGSERIAL PRIMARY KEY
    private Long contractId;                // contract_id BIGINT NOT NULL
    private Long ownerTenantId;             // owner_tenant_id BIGINT
    private VehicleType vehicleType;        // vehicle_type VARCHAR(30) NOT NULL
    private String licensePlate;            // license_plate VARCHAR(30) NOT NULL
    private String vehicleNameColor;        // vehicle_name_color VARCHAR(150)
    private String imageUrl;                // image_url TEXT
    private Boolean isFreeParking;          // is_free_parking BOOLEAN NOT NULL DEFAULT FALSE
    private BigDecimal monthlyFeeOverride;  // monthly_fee_override NUMERIC(15,2)
    private VehicleStatus status;           // status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE'
    private OffsetDateTime registeredAt;    // registered_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
    private OffsetDateTime deactivatedAt;   // deactivated_at TIMESTAMPTZ
}
