package com.iogui.apps.loans.evaluation.application.dto.results;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public record LoanApplicationDetailedResult(
        UUID id,
        UUID customerId,
        BigDecimal requestedAmount,
        String loanType,
        String purpose,
        String status,
        OffsetDateTime submittedAt,
        List<RiskAssessmentResult> riskAssessments,
        List<DecisionResult> decisions,
        List<LoanOfferResult> loanOffers
) {
}
