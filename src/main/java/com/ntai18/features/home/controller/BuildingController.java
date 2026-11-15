package com.ntai18.features.home.controller;

import com.ntai18.features.ApiResponse;
import com.ntai18.features.home.domain.dto.*;
import com.ntai18.features.home.service.BuildingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @author NguyenTai
 * @date 10-11-2026 16:11
 */
@RestController
@RequestMapping("/buildings")
@RequiredArgsConstructor
public class BuildingController {
    private final BuildingService buildingService;

    @PostMapping("/building")
    public ResponseEntity<ApiResponse> createBuilding(@Valid @RequestBody CreateBuildingRequest request){
        buildingService.createBuilding(request);
        return ResponseEntity.ok().body(ApiResponse.success("building create success"));
    }

    @PostMapping("/{buildingId}/")
    public ResponseEntity<ApiResponse> updateBuilding(@Valid @RequestBody UpdateBuildingRequest request, @PathVariable(name = "buildingId") Long buildingId){
        buildingService.updateBuilding(buildingId, request);
        return ResponseEntity.ok().body(ApiResponse.success("building update success"));
    }

    @GetMapping("/{buildingId}/")
    public ResponseEntity<ApiResponse<BuildingResponse>> getBuilding(@PathVariable(name = "buildingId") Long buildingId){
        return ResponseEntity.ok().body(ApiResponse.successData(buildingService.getBuilding(buildingId)));
    }

    @PostMapping("/{buildingId}/rooms")
    public ResponseEntity<ApiResponse> createRoom(@Valid @RequestBody CreateRoomRequest createRoomRequest, @PathVariable(name = "buildingId") Long buildingId){
        buildingService.createRoom(buildingId, createRoomRequest);
        return ResponseEntity.ok().body(ApiResponse.success("room create success"));
    }







}
