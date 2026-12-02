package com.ntai18.features.home.mapper;

import com.ntai18.common.type.RoomStatus;
import com.ntai18.features.home.domain.Room;
import com.ntai18.features.home.domain.RoomAsset;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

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

    boolean isRoomAvailable(Long roomId, Long buildingId, RoomStatus status);//UPDATE room SET status = 'stauts',updated_at = NOW() WHERE id = #{roomId} AND building_id = #{buildingId} AND status = 'AVAILABLE'

    boolean cancelReserved(Long roomId, Long buildingId, RoomStatus status);//update thành status với đk là RESERVED

    void updateStatusRoom(Long roomId, RoomStatus status);

    Room getRoomByIdAndBuildingId(Long roomId, Long buildingId);

    Room getRoomByIdAndBuildingIdSetStatusRoom(Long roomId, Long buildingId, RoomStatus status);// vừa get vừa set stautus

    Room getRoomByIdAngBuildingIdAndStatusSetStatus(Long roomId, Long buildingId, RoomStatus status);// vừa where status = avaiable set statusRoom = 'OCCUPIED'

    List<RoomAsset> getListRoomAssetByIdAndRoomId(@Param("roomId") Long roomId, @Param("roomAssetId") Set<Long> roomAssetId);
    //query bằng roomId và list id của room asset
}
