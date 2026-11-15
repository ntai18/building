package com.ntai18.features.authentication.service;

import com.ntai18.features.authentication.domain.dto.LoginRequest;
import com.ntai18.features.authentication.domain.dto.RegisterRequest;
import com.nimbusds.jose.JOSEException;
import com.ntai18.features.authentication.domain.dto.TokenResponse;

public interface AuthenticationService {
    void register(RegisterRequest registerRequest);

    TokenResponse login(LoginRequest loginRequest) throws JOSEException;

    void deleteAccount(Long accountId);

    void banedAccount(Long accountId);

    void unBanedAccount(Long accountId);

    boolean existsById(Long accountId);
}
