package com.ntai18.features.home.domain.dto;

import com.ntai18.common.type.RoomType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

/**
 * @author NguyenTai
 * @date 11-11-2026 17:33
 */
public record CreateRoomRequest(
        @NotBlank @Size(max = 30) String roomName,
        @NotNull Integer floorNumber,
        @NotNull RoomType roomType,
        @Positive BigDecimal areaM2,
        @NotNull @Min(1) Integer maxOccupants,
        @NotNull @PositiveOrZero BigDecimal price,
        @NotNull @PositiveOrZero BigDecimal currentElectric,
        @NotNull @PositiveOrZero BigDecimal currentWater,
        String description
) {}

