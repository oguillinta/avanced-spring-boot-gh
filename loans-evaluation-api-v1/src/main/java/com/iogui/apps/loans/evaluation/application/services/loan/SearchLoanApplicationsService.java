package com.iogui.apps.loans.evaluation.application.services.loan;

import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;
import com.iogui.apps.loans.evaluation.application.mappers.loan.LoanAppMapper;
import com.iogui.apps.loans.evaluation.application.ports.input.loan.SearchLoanApplicationsUseCase;
import com.iogui.apps.loans.evaluation.application.ports.output.LoanApplicationOutputPort;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class SearchLoanApplicationsService implements SearchLoanApplicationsUseCase {
    private final LoanApplicationOutputPort loanApplicationOutputPort;
    private final LoanAppMapper loanAppMapper;

    public SearchLoanApplicationsService(LoanApplicationOutputPort loanApplicationOutputPort, LoanAppMapper loanAppMapper) {
        this.loanApplicationOutputPort = loanApplicationOutputPort;
        this.loanAppMapper = loanAppMapper;
    }

    @Override
    public List<LoanApplicationResult> searchLoanApplications(
            String status,
            UUID customerId,
            String customerName,
            BigDecimal minAmount,
            BigDecimal maxAmount,
            LocalDateTime submittedAfter,
            LocalDateTime submittedBefore) {

        return loanApplicationOutputPort.searchLoanApplications(
                status,
                customerId,
                customerName,
                minAmount,
                maxAmount,
                submittedAfter,
                submittedBefore)
                .stream()
                .map(loanAppMapper::mapToLoanApplicationResponse)
                .toList();
    }
}
