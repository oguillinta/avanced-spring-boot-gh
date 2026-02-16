package com.iogui.apps.loans.evaluation.application.ports.input.loan;

import com.iogui.apps.loans.evaluation.application.dto.commands.DecideOnLoanApplicationCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;


import java.util.UUID;

@FunctionalInterface
public interface DecideOnLoanApplicationUseCase {
    LoanApplicationResult decideOnLoanApplication(UUID loanApplicationId, DecideOnLoanApplicationCommand command);

}
