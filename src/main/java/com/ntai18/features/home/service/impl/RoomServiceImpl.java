package com.ntai18.features.home.service.impl;

import com.ntai18.common.type.RoomStatus;
import com.ntai18.features.home.converter.RoomConverter;
import com.ntai18.features.home.domain.Room;
import com.ntai18.features.home.domain.RoomAsset;
import com.ntai18.features.home.domain.dto.RoomAssetRequest;
import com.ntai18.features.home.domain.dto.RoomResponse;
import com.ntai18.features.home.domain.dto.UpdateRoomRequest;
import com.ntai18.features.home.mapper.RoomMapper;
import com.ntai18.features.home.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

/**
 * @author NguyenTai
 * @date 15-11-2026 03:47
 */
@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {
    private final RoomMapper roomMapper;
    private final RoomConverter roomConverter;

    @Override
    public RoomResponse updateRoom(Long roomId, UpdateRoomRequest updateRoomRequest) {
        Room room = roomMapper.getRoom(roomId);
        roomConverter.updateToRoom(updateRoomRequest, room);
        roomMapper.updateRoom(room, roomId);
        return roomConverter.roomToResponse(room);
    }

    @Override
    public void createRoomAsset(Long roomId, RoomAssetRequest roomAssetRequest) {
        RoomAsset roomAsset = roomConverter.createRoomAsset(roomAssetRequest, roomId);
        roomMapper.createRoomAsset(roomAsset);
    }

    @Override
    public void updateRoomAsset(Long roomId, Long roomAssetId, RoomAssetRequest roomAssetRequest) {
        RoomAsset asset = roomMapper.getRoomAssetByRoomIdAndRoomAssetId(roomId, roomAssetId);
        roomConverter.updateRoomAsset(roomAssetRequest, asset);
        roomMapper.updateRoomAsset(roomAssetId, asset);
    }

    @Override
    public Boolean confirmRoomAvalibale(Long roomId, Long buildingId) {
        return roomMapper.isRoomAvailable(roomId, buildingId, RoomStatus.RESERVED);
    }

    @Override
    public Boolean cancelReserved(Long roomId, Long buildingId) {
        return roomMapper.cancelReserved(roomId, buildingId, RoomStatus.AVAILABLE);
    }

    @Override
    public void updateStatusRoom(Long roomId, RoomStatus status) {
        roomMapper.updateStatusRoom(roomId, status);
    }

    @Override
    public Room getRoomById(Long roomId, Long buildingId) {
        return roomMapper.getRoomByIdAndBuildingId(roomId, buildingId);
    }

    @Override
    public Room getRoom(Long roomId) {
        return roomMapper.getRoom(roomId);
    }

    @Override
    public Room getRoomByIdAndBuildingIdSetStatusRoom(Long roomId, Long buildingId, RoomStatus status) {
        return roomMapper.getRoomByIdAndBuildingIdSetStatusRoom(roomId, buildingId, status);
    }

    @Override
    public Room getRoomByIdAngBuildingIdAndStatusSetStatus(Long roomId, Long buildingId, RoomStatus status) {
        return roomMapper.getRoomByIdAngBuildingIdAndStatusSetStatus(roomId, buildingId, status);
    }

    @Override
    public List<RoomAsset> getListRoomAssetByIdAndRoomId(Long roomId, Set<Long> roomAssetId) {
        return roomMapper.getListRoomAssetByIdAndRoomId(roomId, roomAssetId);
    }


}
