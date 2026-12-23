package com.ClaimFlow.ClaimCore.service;

import com.ClaimFlow.ClaimCore.entity.StageHistory;
import com.ClaimFlow.ClaimCore.repository.StageHistoryRepository;
import org.springframework.stereotype.Service;

@Service //@Service tells Spring to manage this class as a Spring bean.
public class StageHistoryService {

    private final StageHistoryRepository stageHistoryRepository;

    public StageHistoryService(StageHistoryRepository stageHistoryRepository) {
        this.stageHistoryRepository = stageHistoryRepository;
    }

    public StageHistory createStageHistory(StageHistory stageHistory) {
        return stageHistoryRepository.save(stageHistory);
    }
}