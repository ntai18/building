package com.ntai18.features.home.service;

import com.ntai18.features.home.domain.dto.RoomResponse;
import com.ntai18.features.home.domain.dto.UpdateRoomRequest;

/**
 * @author NguyenTai
 * @date 15-11-2026 03:46
 */
public interface RoomService {
    RoomResponse updateRoom(Long roomId, UpdateRoomRequest updateRoomRequest);
}
