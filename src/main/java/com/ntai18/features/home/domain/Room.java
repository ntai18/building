package com.ntai18.features.home.domain;

import com.ntai18.common.type.RoomStatus;
import com.ntai18.common.type.RoomType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * @author NguyenTai
 * @date 10-11-2026 15:32
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Room {
    private Long id;
    private Long buildingId;
    private String roomName;
    private Integer floorNumber;
    private RoomType roomType;
    private BigDecimal areaM2;
    private Integer maxOccupants;
    private BigDecimal price;
    private BigDecimal currentElectric;
    private BigDecimal currentWater;
    private RoomStatus status;
    private String description;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}

