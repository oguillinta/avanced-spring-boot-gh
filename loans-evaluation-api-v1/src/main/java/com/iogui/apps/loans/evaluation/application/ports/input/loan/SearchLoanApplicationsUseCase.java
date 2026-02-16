package com.iogui.apps.loans.evaluation.application.ports.input.loan;

import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@FunctionalInterface
public interface SearchLoanApplicationsUseCase {
    List<LoanApplicationResult> searchLoanApplications(
            String status,
            UUID customerId,
            String customerName,
            BigDecimal minAmount,
            BigDecimal maxAmount,
            LocalDateTime submittedAfter,
            LocalDateTime submittedBefore
    );
}
