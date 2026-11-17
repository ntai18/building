package com.ntai18.features.authentication.domain.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    @Email(message = "false format!!")
    @Size(max = 120)
    private String email;
    @NotBlank
    @Size(max = 20) @Pattern(regexp = "^\\+?\\d{9,15}$")
    private String phone;
    private String username;
    private String password;
}
