package com.ntai18.features.home.converter;

import com.ntai18.features.home.domain.Building;
import com.ntai18.features.home.domain.Room;
import com.ntai18.features.home.domain.dto.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * @author NguyenTai
 * @date 10-11-2026 16:42
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface BuildingConverter {
    Building toBuilding(CreateBuildingRequest createBuildingRequest);
    void updateBuilding(UpdateBuildingRequest updateBuildingRequest, @MappingTarget Building building);

    @Mapping(target = "buildingId", source = "buildingId")
    Room createToRoom(CreateRoomRequest request, Long buildingId);


}
