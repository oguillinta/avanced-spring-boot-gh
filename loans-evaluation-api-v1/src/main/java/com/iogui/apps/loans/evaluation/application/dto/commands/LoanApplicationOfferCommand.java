package com.iogui.apps.loans.evaluation.application.dto.commands;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record LoanApplicationOfferCommand(
        BigDecimal offeredAmount,
        BigDecimal interestRate,
        Integer termMonths,
        BigDecimal originationFee,
        OffsetDateTime validUntil,
        OffsetDateTime acceptedAt,
        String acceptedBy,
        String status
) {
}



