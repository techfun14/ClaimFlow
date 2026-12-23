package com.ClaimFlow.ClaimCore;

import com.ClaimFlow.ClaimCore.service.ClaimRegistrationService;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ClaimRegistrationServiceTest {

    private final ClaimRegistrationService service =
            new ClaimRegistrationService();

    @Test
    void shouldRegisterClaimWhenCoverIsActive() {

        String result = service.registerClaim(
                "Abi",
                LocalDate.of(2026, 12, 20),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31)
        );

        assertEquals("Claim registered successfully for Abi", result);
    }

    @Test
    void shouldRejectClaimWhenCoverIsNotActive() {

        assertThrows(IllegalArgumentException.class, () -> {
            service.registerClaim(
                    "Abi",
                    LocalDate.of(2027, 1, 5),
                    LocalDate.of(2026, 1, 1),
                    LocalDate.of(2026, 12, 31)
            );
        });
    }
}