
package com.ClaimFlow.ClaimCore.controller;

import com.ClaimFlow.ClaimCore.claims.StageTransitionRequest;
import com.ClaimFlow.ClaimCore.dto.StageTransitionResponse;
import com.ClaimFlow.ClaimCore.entity.Claim;
import com.ClaimFlow.ClaimCore.security.ClaimFlowUser;
import com.ClaimFlow.ClaimCore.service.ClaimService;
import com.ClaimFlow.ClaimCore.service.StageTransitionService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {

    private final ClaimService claimService;
    private final StageTransitionService stageTransitionService;

    public ClaimController(
            ClaimService claimService,
            StageTransitionService stageTransitionService) {

        this.claimService = claimService;
        this.stageTransitionService = stageTransitionService;
    }

    @PostMapping
    public ResponseEntity<Claim> createClaim(@RequestBody Claim claim) {

        Claim savedClaim = claimService.createClaim(claim);

        return new ResponseEntity<>(savedClaim, HttpStatus.CREATED);
    }

    @PatchMapping("/{claimId}/stage")
    public ResponseEntity<StageTransitionResponse> updateStage(
            @PathVariable Long claimId,
            @RequestBody StageTransitionRequest request,
            @AuthenticationPrincipal ClaimFlowUser currentUser) {

        Claim updatedClaim = stageTransitionService.transition(
                claimId,
                request,
                currentUser
        );

        StageTransitionResponse response = new StageTransitionResponse(
                updatedClaim.getId(),
                updatedClaim.getClaimNumber(),
                updatedClaim.getStatus(),
                "Claim stage updated successfully"
        );

        return ResponseEntity.ok(response);
    }
}
