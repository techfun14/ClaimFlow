package com.ClaimFlow.ClaimCore.service;

import com.ClaimFlow.ClaimCore.entity.AppUser;
import com.ClaimFlow.ClaimCore.repository.AppUserRepository;
import org.springframework.stereotype.Service;

@Service
public class AppUserService {

    private final AppUserRepository appUserRepository;

    public AppUserService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    public AppUser createUser(AppUser appUser) {
        return appUserRepository.save(appUser);
    }
}