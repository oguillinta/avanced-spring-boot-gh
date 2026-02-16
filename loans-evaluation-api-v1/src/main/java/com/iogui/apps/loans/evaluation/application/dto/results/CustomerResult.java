package com.iogui.apps.loans.evaluation.application.dto.results;

import java.math.BigDecimal;
import java.util.UUID;

public record CustomerResult(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String street,
        String city,
        String state,
        String zipCode,
        String country,
        BigDecimal monthlyIncome,
        BigDecimal monthlyExpenses,
        BigDecimal existingDebt,
        Integer yearsOfEmployment,
        BigDecimal debtToIncomeRatio
) {
}
