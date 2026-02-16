package com.iogui.apps.loans.evaluation.application.ports.output;

import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoanApplicationOutputPort {

    Optional<LoanApplication> getLoanApplicationById(UUID id);

    List<LoanApplication> getLoanApplicationsByCustomer(UUID customerId);

    List<LoanApplication> getLoanApplicationsByStatus(String status);

    LoanApplication save(LoanApplication loanApplication);

    List<LoanApplication> searchLoanApplications(
            String status,
            UUID customerId,
            String customerName,
            BigDecimal minAmount,
            BigDecimal maxAmount,
            LocalDateTime submittedAfter,
            LocalDateTime submittedBefore);

}
