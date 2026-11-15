package com.ntai18.features.home.domain;

import com.ntai18.common.type.AssetCondition;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * @author NguyenTai
 * @date 10-11-2026 15:34
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomAsset {
    private Long id;
    private Long roomId;
    private String assetCode;
    private String assetName;
    private String category;
    private Integer quantity;
    private BigDecimal unitValue;
    private AssetCondition conditionStatus;
    private String serialNumber;
    private String notes;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}

