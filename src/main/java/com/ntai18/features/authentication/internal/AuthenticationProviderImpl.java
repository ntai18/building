package com.ntai18.features.authentication.internal;

import com.ntai18.features.authentication.service.AuthenticationService;
import com.ntai18.features.contact.AuthenticationProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationProviderImpl implements AuthenticationProvider {
    private final AuthenticationService authenticationService;

    @Override
    public boolean validAccount(Long accountId) {
        return authenticationService.existsById(accountId);
    }
}
