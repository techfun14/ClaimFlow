package com.ClaimFlow.ClaimCore.repository;

import com.ClaimFlow.ClaimCore.entity.StageHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StageHistoryRepository
        extends JpaRepository<StageHistory, Long> {
}