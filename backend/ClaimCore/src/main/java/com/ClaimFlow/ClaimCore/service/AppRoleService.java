package com.ClaimFlow.ClaimCore.service;

import com.ClaimFlow.ClaimCore.entity.AppRole;
import com.ClaimFlow.ClaimCore.repository.AppRoleRepository;
import org.springframework.stereotype.Service;

@Service
public class AppRoleService {

    private final AppRoleRepository appRoleRepository;

    public AppRoleService(AppRoleRepository appRoleRepository) {
        this.appRoleRepository = appRoleRepository;
    }

    public AppRole createRole(AppRole appRole) {
        return appRoleRepository.save(appRole);
    }
}