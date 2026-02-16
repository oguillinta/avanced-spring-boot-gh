package com.iogui.apps.loans.evaluation.application.dto.results;

import java.time.OffsetDateTime;

public record DecisionResult(
        String id,
        String decisionType,
        String notes,
        String decidedBy,
        OffsetDateTime decidedAt
) {
}
