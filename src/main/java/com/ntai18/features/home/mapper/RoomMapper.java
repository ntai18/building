package com.ntai18.features.home.mapper;

import com.ntai18.features.home.domain.Room;
import com.ntai18.features.home.domain.RoomAsset;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author NguyenTai
 * @date 15-11-2026 03:44
 */
@Mapper
public interface RoomMapper {
    Room getRoom(Long roomId);
    void updateRoom(Room room, Long roomId);

    void createRoomAsset(RoomAsset roomAsset);

    RoomAsset getRoomAssetByRoomIdAndRoomAssetId(Long roomId, Long roomAssetId);
    void updateRoomAsset(Long roomAssetId, RoomAsset roomAsset);// khi viết query nhớ viết thêm trường update_up

    boolean isRoomAvailable(Long roomId, Long buildingId);//UPDATE room SET status = 'RESERVED',updated_at = NOW() WHERE id = #{roomId} AND building_id = #{buildingId} AND status = 'AVAILABLE'
}
