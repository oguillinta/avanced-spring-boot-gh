package com.iogui.apps.loans.evaluation.application.ports.input.loan;


import com.iogui.apps.loans.evaluation.application.dto.commands.LoanApplicationCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;

@FunctionalInterface
public interface SubmitLoanApplicationUseCase {
    LoanApplicationResult submitLoanApplication(LoanApplicationCommand command);
}
