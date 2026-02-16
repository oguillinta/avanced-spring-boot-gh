package com.iogui.apps.loans.evaluation.application.ports.input.loan;

import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;

import java.util.List;

@FunctionalInterface
public interface GetLoanApplicationsByStatusUseCase {
    List<LoanApplicationResult> getLoanApplicationsByStatus(String status);
}
