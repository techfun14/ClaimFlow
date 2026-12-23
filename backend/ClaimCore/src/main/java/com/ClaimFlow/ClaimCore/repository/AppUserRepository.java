package com.ClaimFlow.ClaimCore.repository;

import com.ClaimFlow.ClaimCore.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository
        extends JpaRepository<AppUser, Long> {
}