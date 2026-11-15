package com.ntai18.features.authentication.domain;

import com.ntai18.common.type.AccountStatus;
import com.ntai18.common.type.UserRole;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.sql.Timestamp;
import java.util.Collection;
import java.util.List;

@Getter
@Setter
public class Account implements UserDetails {
    private Long id;
    private String email;
    private String phone;
    private String username;
    private String password;
    private UserRole role;
    private AccountStatus status;
    private Timestamp createAt;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_"+role));
    }
    @Override
    public boolean isAccountNonLocked() {
        return this.status != AccountStatus.LOCKED;
    }
    @Override
    public boolean isEnabled() {
        return this.status == AccountStatus.ACTIVE;
    }
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }
}
