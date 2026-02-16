package com.iogui.apps.loans.evaluation.application.ports.input.loan;
import com.iogui.apps.loans.evaluation.application.dto.commands.RejectLoanOfferCommand;


import java.util.UUID;

@FunctionalInterface
public interface RejectLoanOfferUseCase {
    void rejectLoanOffer(UUID loanApplicationId, Integer offerId, RejectLoanOfferCommand command);
}
