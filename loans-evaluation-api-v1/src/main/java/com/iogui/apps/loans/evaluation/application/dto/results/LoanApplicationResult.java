package com.iogui.apps.loans.evaluation.application.dto.results;

import java.math.BigDecimal;
import java.util.UUID;

public record LoanApplicationResult(
        UUID id,
        UUID customerId,
        BigDecimal requestedAmount,
        String loanType,
        String purpose,
        String status,
        String submittedAt
) {
}
