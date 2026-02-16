package com.iogui.apps.loans.evaluation.application.dto.commands;

import java.math.BigDecimal;

public record DecideOnLoanApplicationCommand(
         String decisionType,
         String notes,
         String decidedBy,
         BigDecimal approvedAmount
) {
}
