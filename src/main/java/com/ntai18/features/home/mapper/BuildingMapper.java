package com.ntai18.features.home.mapper;

import com.ntai18.features.home.domain.Building;
import com.ntai18.features.home.domain.Room;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author NguyenTai
 * @date 10-11-2026 16:22
 */
@Mapper
public interface BuildingMapper {
    void insertBuilding(Building building);

    Building getBuilding(Long buildingId);
    void updateBuilding(Long buildingId, Building building);//patch theo truong check null

    void insertRoom(Room room);



}
