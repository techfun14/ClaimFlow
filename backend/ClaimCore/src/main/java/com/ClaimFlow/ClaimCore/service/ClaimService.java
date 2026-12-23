package com.ClaimFlow.ClaimCore.service;

import com.ClaimFlow.ClaimCore.entity.Claim;
import com.ClaimFlow.ClaimCore.repository.ClaimRepository;
import org.springframework.stereotype.Service;

@Service
public class ClaimService {

    private final ClaimRepository claimRepository;

    public ClaimService(ClaimRepository claimRepository) {
        this.claimRepository = claimRepository;
    }

    public Claim createClaim(Claim claim) {
        return claimRepository.save(claim);
    }
}