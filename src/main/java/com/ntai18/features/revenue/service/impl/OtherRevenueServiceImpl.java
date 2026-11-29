package com.ntai18.features.revenue.service.impl;


import com.ntai18.features.contract.domain.Contract;
import com.ntai18.features.revenue.converter.OtherRevenueConverter;
import com.ntai18.features.revenue.domain.OtherRevenue;
import com.ntai18.features.revenue.mapper.OtherRevenueMapper;
import com.ntai18.features.revenue.service.OtherRevenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * @author NguyenTai
 * @date 19-11-2026 16:57
 */
@Service
@RequiredArgsConstructor
public class OtherRevenueServiceImpl implements OtherRevenueService {
    private final OtherRevenueMapper otherRevenueMapper;
    private final OtherRevenueConverter otherRevenueConverter;


    @Override
    public void revenueCancelContract(Contract contract) {
        OtherRevenue otherRevenue = otherRevenueConverter.contractToOther(contract);
        otherRevenue.setRevenueCode(generateCode("REVENUE"));
        otherRevenue.setSourceType("FORFEITED_RESERVATION_DEPOSIT");
        otherRevenue.setRevenueDate(LocalDate.now(ZoneId.of("Asia/Ho_Chi_Minh")));
        otherRevenueMapper.insertContractRevenue(otherRevenue);
    }

    private String generateCode(String typeCode) {
        LocalDate today = LocalDate.now();
        String dateStr = today.format(DateTimeFormatter.ofPattern("ddMMyyyy"));
        String randomPart = UUID.randomUUID().toString()
                .replace("-", "")
                .substring(0, 6)
                .toUpperCase();
        return typeCode + dateStr + "-" + randomPart;
    }
}
