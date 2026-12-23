package com.ClaimFlow.ClaimCore.controller;

import com.ClaimFlow.ClaimCore.entity.AppRole;
import com.ClaimFlow.ClaimCore.service.AppRoleService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/roles")
public class AppRoleController {

    private final AppRoleService appRoleService;

    public AppRoleController(AppRoleService appRoleService) {
        this.appRoleService = appRoleService;
    }

    @PostMapping
    public ResponseEntity<AppRole> createRole(@RequestBody AppRole appRole) {

        AppRole savedRole = appRoleService.createRole(appRole);

        return new ResponseEntity<>(savedRole, HttpStatus.CREATED);
    }
}