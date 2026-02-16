package com.iogui.apps.loans.evaluation.application.dto.results;

import java.math.BigDecimal;

public record LoanOfferResult(
        BigDecimal offeredAmount,
        BigDecimal interestRate,
        Integer termMonths,
        String status
) {
}
