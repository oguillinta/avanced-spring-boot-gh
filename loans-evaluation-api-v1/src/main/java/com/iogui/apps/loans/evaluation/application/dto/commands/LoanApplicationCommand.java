package com.iogui.apps.loans.evaluation.application.dto.commands;

import java.math.BigDecimal;
import java.util.UUID;

public record LoanApplicationCommand(
        UUID customerId,
        BigDecimal requestedAmount,
        String loanType,
        String purpose
) {
}
