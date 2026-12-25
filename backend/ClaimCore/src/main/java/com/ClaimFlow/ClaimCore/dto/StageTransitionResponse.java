
package com.ClaimFlow.ClaimCore.dto;

public record StageTransitionResponse(
        Long claimId,
        String claimNumber,
        String status,
        String message
) {
}
