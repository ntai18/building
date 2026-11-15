package com.ntai18.features.home.domain.dto;

/**
 * @author NguyenTai
 * @date 10-11-2026 15:38
 */
public record BuildingResponse(
        Long id,
        String name,
        String address,
        Boolean isActive,
        int totalRooms,
        int availableRooms,
        int reservedRooms,
        int occupiedRooms,
        int maintenanceRooms
) {}
