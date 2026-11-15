package com.ntai18.features.home.mapper;

import com.ntai18.features.home.domain.Room;

/**
 * @author NguyenTai
 * @date 15-11-2026 03:44
 */
public interface RoomMapper {
    Room getRoom(Long roomId);
    void updateRoom(Room room, Long roomId);

}
