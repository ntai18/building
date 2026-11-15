package com.ntai18.features.authentication.mapper;

import com.ntai18.features.authentication.domain.Account;
import com.ntai18.features.authentication.domain.dto.RegisterRequest;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AccountMapper {
    void insertAccount(Account account);

    Account findAccountByUsername(String username);

    Account validationAccount(RegisterRequest registerRequest);

    void softDeleteAccount(Long accountId);

    void softBanedAccount(Long accountId);

    void unBanedAccount(Long accountId);

    boolean existsById(Long accountId);

    void updateLastLogin(Long accountId);

}
