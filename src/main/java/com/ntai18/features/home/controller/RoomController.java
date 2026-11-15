package com.ntai18.features.home.controller;

import com.ntai18.features.ApiResponse;
import com.ntai18.features.home.domain.dto.RoomResponse;
import com.ntai18.features.home.domain.dto.UpdateRoomRequest;
import com.ntai18.features.home.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @author NguyenTai
 * @date 15-11-2026 03:39
 */
@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomService;

    @PostMapping("/{roomId}")
    public ResponseEntity<ApiResponse<RoomResponse>> updateRoom(@Valid @RequestBody UpdateRoomRequest updateRoomRequest, @PathVariable(name = "roomId") Long roomId){
        return ResponseEntity.ok().body(ApiResponse.successMessData("room update success", roomService.updateRoom(roomId, updateRoomRequest)));
    }

    @PostMapping("/rooms/{roomId}/maintenance-status")
    public ResponseEntity<ApiResponse<RoomResponse>> maintenanceStatusRoom(@Valid @RequestBody UpdateRoomRequest updateRoomRequest, @PathVariable(name = "roomId") Long roomId){
        return ResponseEntity.ok().body(ApiResponse.success("room update success"));
    }// chưa làm xong do cần query tới bảng contract



}
