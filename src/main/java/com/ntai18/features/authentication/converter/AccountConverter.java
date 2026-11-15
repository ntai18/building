package com.ntai18.features.authentication.converter;

import com.ntai18.features.authentication.domain.Account;
import com.ntai18.features.authentication.domain.dto.RegisterRequest;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AccountConverter {
    Account toAccount(RegisterRequest registerRequest);
}
