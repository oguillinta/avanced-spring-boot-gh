package com.iogui.apps.loans.evaluation.application.dto.results;


import java.time.OffsetDateTime;

public record RiskAssessmentResult(
        Integer creditScore,
        String riskLevel,
        Boolean isEligible,
        OffsetDateTime assessedAt
) {
}
