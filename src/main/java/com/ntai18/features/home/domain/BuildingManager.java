package com.ntai18.features.home.domain;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

/**
 * @author NguyenTai
 * @date 10-11-2026 15:31
 */
@NoArgsConstructor
@AllArgsConstructor
public class BuildingManager {
    private Long id;
    private Long buildingId;
    private Long userId;
    private Boolean isPrimary;
    private OffsetDateTime assignedAt;
}

