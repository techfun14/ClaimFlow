package com.ClaimFlow.ClaimCore.service;

import com.ClaimFlow.ClaimCore.entity.Branch;
import com.ClaimFlow.ClaimCore.repository.BranchRepository;
import org.springframework.stereotype.Service;

@Service //@Service tells Spring to manage this class as a Spring bean.
public class BranchService {

    private final BranchRepository branchRepository;

    public BranchService(BranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }

    public Branch createBranch(Branch branch) {
        return branchRepository.save(branch);
    }
}