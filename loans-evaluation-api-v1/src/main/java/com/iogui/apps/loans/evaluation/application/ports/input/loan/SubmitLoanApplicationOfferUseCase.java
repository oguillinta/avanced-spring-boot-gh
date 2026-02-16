package com.iogui.apps.loans.evaluation.application.ports.input.loan;

import com.iogui.apps.loans.evaluation.application.dto.commands.LoanApplicationOfferCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanOfferResult;

import java.util.UUID;

@FunctionalInterface
public interface SubmitLoanApplicationOfferUseCase {
    LoanOfferResult submitLoanApplicationOffer(UUID loanApplicationId, LoanApplicationOfferCommand command);
}
