package com.ntai18.features.home.domain;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

/**
 * @author NguyenTai
 * @date 10-11-2026 15:02
 */

@NoArgsConstructor
@AllArgsConstructor
public class Building {
    private Long id;
    private String name;
    private String address;
    private String rulesNote;
    private Boolean isActive;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}