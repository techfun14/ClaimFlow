
package com.ClaimFlow.ClaimCore.service;

import com.ClaimFlow.ClaimCore.claims.StageTransitionRequest;
import com.ClaimFlow.ClaimCore.entity.AppUser;
import com.ClaimFlow.ClaimCore.entity.Claim;
import com.ClaimFlow.ClaimCore.entity.ClaimStage;
import com.ClaimFlow.ClaimCore.entity.StageHistory;
import com.ClaimFlow.ClaimCore.repository.AppUserRepository;
import com.ClaimFlow.ClaimCore.repository.ClaimRepository;
import com.ClaimFlow.ClaimCore.security.ClaimFlowUser;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.Set;

@Service
public class StageTransitionService {

    private final ClaimRepository claimRepository;
    private final AppUserRepository appUserRepository;
    private final StageHistoryService stageHistoryService;

    private static final Map<ClaimStage, Set<ClaimStage>> ALLOWED_TRANSITIONS =
            Map.of(
                    ClaimStage.REGISTERED,
                    Set.of(ClaimStage.UNDER_REVIEW),

                    ClaimStage.UNDER_REVIEW,
                    Set.of(ClaimStage.QUERY_RAISED),

                    ClaimStage.INITIALLY_APPROVED,
                    Set.of(ClaimStage.ENHANCEMENT_REQUESTED),

                    ClaimStage.ENHANCEMENT_REQUESTED,
                    Set.of(ClaimStage.FINAL_BILL_RECEIVED),

                    ClaimStage.FINAL_BILL_RECEIVED,
                    Set.of(ClaimStage.FINALLY_APPROVED),

                    ClaimStage.FINALLY_APPROVED,
                    Set.of(ClaimStage.CLOSED),

                    ClaimStage.DENIED,
                    Set.of(ClaimStage.CLOSED)
            );

    public StageTransitionService(
            ClaimRepository claimRepository,
            AppUserRepository appUserRepository,
            StageHistoryService stageHistoryService) {

        this.claimRepository = claimRepository;
        this.appUserRepository = appUserRepository;
        this.stageHistoryService = stageHistoryService;
    }

    @Transactional
    public Claim transition(
            Long claimId,
            StageTransitionRequest request,
            ClaimFlowUser currentUser) {

        if (request == null || request.newStage() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "New stage is required"
            );
        }

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Claim not found"
                ));

        // Enforce organisation isolation.
        if (!claim.getOrganisation().getId()
                .equals(currentUser.companyId())) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Claim not found"
            );
        }

        AppUser actor = appUserRepository.findById(currentUser.userId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Authenticated user not found"
                ));

        if (!actor.getOrganisation().getId()
                .equals(currentUser.companyId())) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid authenticated user"
            );
        }

        ClaimStage currentStage;

        try {
            currentStage = ClaimStage.valueOf(claim.getStatus());
        } catch (IllegalArgumentException | NullPointerException ex) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Claim has an invalid current stage"
            );
        }

        ClaimStage requestedStage = request.newStage();

        Set<ClaimStage> allowedNextStages =
                ALLOWED_TRANSITIONS.getOrDefault(
                        currentStage,
                        Set.of()
                );

        if (!allowedNextStages.contains(requestedStage)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Stage transition not allowed: "
                            + currentStage + " -> " + requestedStage
            );
        }

        // Update the claim stage.
        claim.setStatus(requestedStage.name());
        Claim savedClaim = claimRepository.save(claim);

        // Record who changed it and when.
        StageHistory history = StageHistory.builder()
                .organisation(claim.getOrganisation())
                .claim(claim)
                .stage(requestedStage.name())
                .changedByUser(actor)
                .remarks(request.remarks())
                .build();

        stageHistoryService.createStageHistory(history);

        return savedClaim;
    }
}
