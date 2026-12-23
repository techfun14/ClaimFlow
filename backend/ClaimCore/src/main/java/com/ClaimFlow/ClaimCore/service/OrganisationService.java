package com.ClaimFlow.ClaimCore.service;
// This layer contains the business logic of the application. 
import com.ClaimFlow.ClaimCore.entity.Organisation;
import com.ClaimFlow.ClaimCore.repository.OrganisationRepository;


import org.springframework.stereotype.Service; //This imports the @Service annotation from Spring Framework.

@Service
public class OrganisationService {
    private final OrganisationRepository organisationRepository;

    public OrganisationService(OrganisationRepository organisationRepository){
        this.organisationRepository = organisationRepository;
    }
    public Organisation createOrganisation(Organisation organisation){
        if(organisationRepository.existsByCode(organisation.getCode())){
            throw new RuntimeException("Organisation code already exists");
        }
        return organisationRepository.save(organisation);
    }
}
