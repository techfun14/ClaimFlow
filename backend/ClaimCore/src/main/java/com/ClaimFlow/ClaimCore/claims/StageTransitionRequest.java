
package com.ClaimFlow.ClaimCore.claims;

import com.ClaimFlow.ClaimCore.entity.ClaimStage;

public record StageTransitionRequest(
        ClaimStage newStage,
        String remarks
) {
}
