package com.ntai18.features.home.converter;

import com.ntai18.features.home.domain.Room;
import com.ntai18.features.home.domain.dto.RoomResponse;
import com.ntai18.features.home.domain.dto.UpdateRoomRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * @author NguyenTai
 * @date 15-11-2026 03:47
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface RoomConverter {

    void updateToRoom(UpdateRoomRequest updateRoomRequest, @MappingTarget Room room);
    RoomResponse roomToResponse(Room room);
}
