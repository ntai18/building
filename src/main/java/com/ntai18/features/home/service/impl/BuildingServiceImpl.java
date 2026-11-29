package com.ntai18.features.home.service.impl;

import com.ntai18.common.type.RoomStatus;
import com.ntai18.features.home.converter.BuildingConverter;
import com.ntai18.features.home.domain.Building;
import com.ntai18.features.home.domain.Room;
import com.ntai18.features.home.domain.dto.*;
import com.ntai18.features.home.mapper.BuildingMapper;
import com.ntai18.features.home.service.BuildingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author NguyenTai
 * @date 10-11-2026 16:23
 */
@Service
@RequiredArgsConstructor
public class BuildingServiceImpl implements BuildingService {
    private final BuildingMapper buildingMapper;
    private final BuildingConverter buildingConverter;

    @Override
    public void createBuilding(CreateBuildingRequest createBuildingRequest) {
        buildingMapper.insertBuilding(buildingConverter.toBuilding(createBuildingRequest));
    }

    @Override
    public void updateBuilding(Long buildingId, UpdateBuildingRequest updateBuildingRequest) {
        Building building = buildingMapper.getBuilding(buildingId);
        buildingConverter.updateBuilding(updateBuildingRequest, building);
        buildingMapper.updateBuilding(buildingId, building);
    }

    @Override
    public BuildingResponse getBuilding(Long buildingId) {
        return null;
    }

    @Override
    public void createRoom(Long buildingId, CreateRoomRequest createRoomRequest) {
        Room room = buildingConverter.createToRoom(createRoomRequest, buildingId);
        buildingMapper.insertRoom(room);
    }




}
