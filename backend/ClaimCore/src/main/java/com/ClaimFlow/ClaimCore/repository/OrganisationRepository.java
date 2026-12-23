package com.ClaimFlow.ClaimCore.repository;

import com.ClaimFlow.ClaimCore.entity.Organisation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganisationRepository
        extends JpaRepository<Organisation, Long> {

    boolean existsByCode(String code);
}
