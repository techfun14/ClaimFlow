package com.ClaimFlow.ClaimCore.controller;

import com.ClaimFlow.ClaimCore.entity.Branch;
import com.ClaimFlow.ClaimCore.service.BranchService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/branches")
public class BranchController {

    private final BranchService branchService;

    public BranchController(BranchService branchService) {
        this.branchService = branchService;
    }

    @PostMapping
    public ResponseEntity<Branch> createBranch(@RequestBody Branch branch) {

        Branch savedBranch = branchService.createBranch(branch);

        return new ResponseEntity<>(savedBranch, HttpStatus.CREATED);
    }
}