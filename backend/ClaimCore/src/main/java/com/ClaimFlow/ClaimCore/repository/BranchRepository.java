package com.ClaimFlow.ClaimCore.repository;

import com.ClaimFlow.ClaimCore.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BranchRepository
        extends JpaRepository<Branch, Long> {
}