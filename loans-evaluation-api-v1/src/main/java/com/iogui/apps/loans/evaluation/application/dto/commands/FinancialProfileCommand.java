package com.iogui.apps.loans.evaluation.application.dto.commands;

import java.math.BigDecimal;

public record FinancialProfileCommand(
        BigDecimal monthlyIncome,
        BigDecimal monthlyExpenses,
        BigDecimal existingDebt,
        Integer yearsOfEmployment,
        BigDecimal debtToIncomeRatio
) {
}
