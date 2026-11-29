package com.ntai18.features.revenue.mapper;

import com.ntai18.features.revenue.domain.OtherRevenue;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author NguyenTai
 * @date 19-11-2026 16:56
 */
@Mapper
public interface OtherRevenueMapper {
    void insertContractRevenue(OtherRevenue otherRevenue);// tạo mới insert
}
