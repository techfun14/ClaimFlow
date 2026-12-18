package com.ClaimFlow.ClaimCore.auth;

import com.ClaimFlow.ClaimCore.security.ClaimFlowUser;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @GetMapping("/me")
    public AuthResponse me(@AuthenticationPrincipal ClaimFlowUser user) {
        return new AuthResponse(user.userId(), user.fullName(), user.email(),
                user.companyId(), user.companyCode(), user.branchId(), user.roleCode());
    }

    public record AuthResponse(Long userId, String fullName, String email,
                               Long companyId, String companyCode, Long branchId, String role) {}
}
