package com.ntai18.features.home.domain.dto;

import com.ntai18.common.type.RoomStatus;
import jakarta.validation.constraints.NotNull;

/**
 * @author NguyenTai
 * @date 15-11-2026 03:29
 */
public record UpdateRoomMaintenanceRequest(@NotNull RoomStatus targetStatus,
                                           String description) {
}
// chưa đụng do chưa làm xong
