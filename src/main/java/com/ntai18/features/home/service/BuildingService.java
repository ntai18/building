package com.ntai18.features.home.service;

import com.ntai18.common.type.RoomStatus;
import com.ntai18.features.home.domain.dto.*;

/**
 * @author NguyenTai
 * @date 10-11-2026 16:23
 */
public interface BuildingService {

    void createBuilding(CreateBuildingRequest createBuildingRequest);
    void updateBuilding(Long buildingId, UpdateBuildingRequest updateBuildingRequest);
    BuildingResponse getBuilding(Long buildingId);

    void createRoom(Long buildingId, CreateRoomRequest createRoomRequest);

}
