package com.ClaimFlow.ClaimCore.controller;

import com.ClaimFlow.ClaimCore.entity.Claim;
import com.ClaimFlow.ClaimCore.service.ClaimService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @PostMapping
    public ResponseEntity<Claim> createClaim(@RequestBody Claim claim) {

        Claim savedClaim = claimService.createClaim(claim);

        return new ResponseEntity<>(savedClaim, HttpStatus.CREATED);
    }
}