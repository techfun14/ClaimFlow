package com.ClaimFlow.ClaimCore.controller;

import com.ClaimFlow.ClaimCore.entity.StageHistory;
import com.ClaimFlow.ClaimCore.service.StageHistoryService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stage-history")
public class StageHistoryController {

    private final StageHistoryService stageHistoryService;

    public StageHistoryController(StageHistoryService stageHistoryService) {
        this.stageHistoryService = stageHistoryService;
    }

    @PostMapping
    public ResponseEntity<StageHistory> createStageHistory(
            @RequestBody StageHistory stageHistory) {

        StageHistory savedHistory =
                stageHistoryService.createStageHistory(stageHistory);

        return new ResponseEntity<>(savedHistory, HttpStatus.CREATED);
    }
}