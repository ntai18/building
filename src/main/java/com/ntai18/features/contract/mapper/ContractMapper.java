package com.ntai18.features.contract.mapper;

import com.ntai18.features.contract.domain.Contract;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author NguyenTai
 * @date 19-11-2026 09:05
 */
@Mapper
public interface ContractMapper {
    void insertContract(Contract contract);
}
