package com.ClaimFlow.ClaimCore.repository;

import com.ClaimFlow.ClaimCore.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository
        extends JpaRepository<Claim, Long> {
}