package com.ntai18.features.home.service;

import com.ntai18.common.type.RoomStatus;
import com.ntai18.features.home.domain.Room;
import com.ntai18.features.home.domain.RoomAsset;
import com.ntai18.features.home.domain.dto.RoomAssetRequest;
import com.ntai18.features.home.domain.dto.RoomResponse;
import com.ntai18.features.home.domain.dto.UpdateRoomRequest;

import java.util.List;
import java.util.Set;

/**
 * @author NguyenTai
 * @date 15-11-2026 03:46
 */
public interface RoomService {
    RoomResponse updateRoom(Long roomId, UpdateRoomRequest updateRoomRequest);

    void createRoomAsset(Long roomId, RoomAssetRequest roomAssetRequest);

    void updateRoomAsset(Long roomId, Long roomAsset, RoomAssetRequest roomAssetRequest);

    Boolean confirmRoomAvalibale(Long roomId, Long buildingId);

    Boolean cancelReserved(Long roomId, Long buildingId);


    void updateStatusRoom(Long roomId, RoomStatus status);

    Room getRoomById(Long roomId, Long buildingId);
    Room getRoom(Long roomId);

    Room getRoomByIdAndBuildingIdSetStatusRoom(Long roomId, Long buildingId, RoomStatus status);

    Room getRoomByIdAngBuildingIdAndStatusSetStatus(Long roomId, Long buildingId, RoomStatus status);

    List<RoomAsset> getListRoomAssetByIdAndRoomId(Long roomId, Set<Long> roomAssetId);


}
