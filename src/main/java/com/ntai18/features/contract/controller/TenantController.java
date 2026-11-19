package com.ntai18.features.contract.controller;

import com.ntai18.common.security.UserInformation;
import com.ntai18.features.ApiResponse;
import com.ntai18.features.contract.domain.dto.CreateTenantRequest;
import com.ntai18.features.contract.domain.dto.TenantResponse;
import com.ntai18.features.contract.domain.dto.TenantSearchRequest;
import com.ntai18.features.contract.domain.dto.UpdateTempResidenceRequest;
import com.ntai18.features.contract.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author NguyenTai
 * @date 16-11-2026 16:53
 */
@RestController
@RequestMapping("/tenants")
@RequiredArgsConstructor
public class TenantController {
    private final TenantService tenantService;

    @GetMapping()
    public ResponseEntity<ApiResponse<List<TenantResponse>>> searchTenants(TenantSearchRequest req){
        return ResponseEntity.ok().body(ApiResponse.success(""));// get tenant phân trang
    }

    @PostMapping()
    public ResponseEntity<ApiResponse> createTenants(@AuthenticationPrincipal UserInformation userInformation,@RequestBody CreateTenantRequest req){
        tenantService.createTenant(userInformation.getUserId(), req);
        return ResponseEntity.ok().body(ApiResponse.success("creat tenant success"));
    }

    @PatchMapping("/{tenantId}/temp-residence ")
    public ResponseEntity<ApiResponse<TenantResponse>> updateTempResidenceTenant(@PathVariable(name = "tenantId") Long tenantId , @RequestBody UpdateTempResidenceRequest req){
        return ResponseEntity.ok().body(ApiResponse.successMessData("creat tenant success", tenantService.updateTempResidenceTenant(tenantId, req)));
    }


}
