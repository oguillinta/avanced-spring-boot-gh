package com.iogui.apps.loans.evaluation.application.ports.input.loan;


import com.iogui.apps.loans.evaluation.application.dto.commands.AcceptLoanOfferCommand;

import java.util.UUID;

@FunctionalInterface
public interface AcceptLoanOfferUseCase {
    void acceptLoanOffer(UUID loanApplicationId, Integer offerId);
}
