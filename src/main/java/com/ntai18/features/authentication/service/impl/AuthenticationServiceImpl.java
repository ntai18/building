package com.ntai18.features.authentication.service.impl;

import com.ntai18.common.exception.ApartmentManagementException;
import com.ntai18.common.exception.ErrorCode;
import com.ntai18.features.authentication.converter.AccountConverter;
import com.ntai18.features.authentication.domain.Account;
import com.ntai18.features.authentication.domain.dto.LoginRequest;
import com.ntai18.features.authentication.domain.dto.RegisterRequest;
import com.ntai18.features.authentication.domain.dto.TokenResponse;
import com.ntai18.features.authentication.mapper.AccountMapper;
import com.ntai18.features.authentication.service.AuthenticationService;
import com.ntai18.features.authentication.service.JwtService;
import com.nimbusds.jose.JOSEException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {
    private final AccountConverter accountConverter;
    private final JwtService jwtService;
    private final AccountMapper accountMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Override
    public void register(RegisterRequest registerRequest) {
        if(accountMapper.validationAccount(registerRequest) != null)
            throw new ApartmentManagementException(ErrorCode.AUTH_01);
        String passwordHash = passwordEncoder.encode(registerRequest.getPassword());
        registerRequest.setPassword(passwordHash);
        accountMapper.insertAccount(accountConverter.toAccount(registerRequest));
    }

    @Override
    public TokenResponse login(LoginRequest loginRequest) throws JOSEException {
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword());
        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);
        Account account = (Account) authentication.getPrincipal();
        accountMapper.updateLastLogin(account.getId());
        return TokenResponse.builder()
                .accessToken(jwtService.generateAccessToken(account))
                .build();
    }

    @Override
    public void deleteAccount(Long accountId) {
        accountMapper.softDeleteAccount(accountId);
    }

    @Override
    public void banedAccount(Long accountId) {
        accountMapper.softBanedAccount(accountId);
    }

    @Override
    public void unBanedAccount(Long accountId) {
        accountMapper.unBanedAccount(accountId);
    }

    @Override
    public boolean existsById(Long accountId) {
        return accountMapper.existsById(accountId);
    }
}
