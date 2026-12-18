package com.ClaimFlow.ClaimCore.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public record ClaimFlowUser(
        Long userId,
        Long companyId,
        Long branchId,
        String companyCode,
        String email,
        String fullName,
        String passwordHash,
        boolean active,
        String roleCode
) implements UserDetails {

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(() -> "ROLE_" + roleCode);
    }

    @Override public String getPassword() { return passwordHash; }
    @Override public String getUsername() { return companyCode + "|" + email; }
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return active; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return active; }
}
