package com.ClaimFlow.ClaimCore.controller;

import com.ClaimFlow.ClaimCore.entity.AppUser;
import com.ClaimFlow.ClaimCore.service.AppUserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class AppUserController {

    private final AppUserService appUserService;

    public AppUserController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @PostMapping
    public ResponseEntity<AppUser> createUser(@RequestBody AppUser appUser) {

        AppUser savedUser = appUserService.createUser(appUser);

        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }
}