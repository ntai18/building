package com.ntai18.features.home.domain.dto;

import com.ntai18.common.type.AssetCondition;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

/**
 * @author NguyenTai
 * @date 15-11-2026 14:12
 */
public record RoomAssetRequest(@Size(max = 50) String assetCode,
                                     @NotBlank @Size(max = 150) String assetName,
                                     String category,
                                     @NotNull @Min(1) Integer quantity,
                                     @PositiveOrZero BigDecimal unitValue,
                                     @NotNull AssetCondition conditionStatus,
                                     String serialNumber,
                                     String notes
) {}
