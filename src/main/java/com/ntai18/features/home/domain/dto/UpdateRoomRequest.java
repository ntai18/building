package com.ntai18.features.home.domain.dto;

import com.ntai18.common.type.RoomType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

/**
 * @author NguyenTai
 * @date 11-11-2026 17:50
 */
public record UpdateRoomRequest(
        @NotBlank @Size(max = 30) String roomName,
        @NotNull Integer floorNumber,
        @NotNull RoomType roomType,
        @Positive BigDecimal areaM2,
        @NotNull @Min(1) Integer maxOccupants,
        @NotNull @PositiveOrZero BigDecimal price,
        String description
) {}
