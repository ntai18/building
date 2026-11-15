package com.ntai18.features.home.domain.dto;

import com.ntai18.common.type.RoomStatus;
import com.ntai18.common.type.RoomType;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * @author NguyenTai
 * @date 11-11-2026 17:52
 */
public record RoomResponse(
        Long id,
        Long buildingId,
        String roomName,
        Integer floorNumber,
        RoomType roomType,
        BigDecimal areaM2,
        Integer maxOccupants,
        BigDecimal price,
        BigDecimal currentElectric,
        BigDecimal currentWater,
        RoomStatus status,
        String description,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {
}
