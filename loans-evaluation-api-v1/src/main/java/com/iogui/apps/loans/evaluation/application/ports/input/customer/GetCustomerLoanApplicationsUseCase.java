package com.iogui.apps.loans.evaluation.application.ports.input.customer;

import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationDetailedResult;

import java.util.List;
import java.util.UUID;

@FunctionalInterface
public interface GetCustomerLoanApplicationsUseCase {
    List<LoanApplicationDetailedResult> getCustomerLoanApplications(UUID customerId);
}
