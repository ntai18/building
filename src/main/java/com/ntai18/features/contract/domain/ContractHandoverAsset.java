package com.ntai18.features.contract.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author NguyenTai
 * @date 02-12-2026 01:35
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractHandoverAsset {
    private Long id;                              // id BIGSERIAL PRIMARY KEY
    private Long contractId;                      // contract_id BIGINT NOT NULL REFERENCES contracts(id)
    private Long roomAssetId;                     // room_asset_id BIGINT NOT NULL REFERENCES room_assets(id)
    private String assetNameSnapshot;             // asset_name_snapshot VARCHAR(150) NOT NULL
    private Integer quantity;                     // quantity INT NOT NULL DEFAULT 1
    private String checkinCondition;              // checkin_condition VARCHAR(20) NOT NULL
    private String checkoutCondition;             // checkout_condition VARCHAR(20)
    private BigDecimal damageCompensationAmount;  // damage_compensation_amount NUMERIC(15,2) NOT NULL DEFAULT 0
    private String note;                          // note TEXT
}
