package com.iogui.apps.loans.evaluation.application.services.loan;

import com.iogui.apps.loans.evaluation.application.dto.commands.AcceptLoanOfferCommand;
import com.iogui.apps.loans.evaluation.application.exceptions.LoanApplicationNotFoundException;
import com.iogui.apps.loans.evaluation.application.ports.input.loan.AcceptLoanOfferUseCase;
import com.iogui.apps.loans.evaluation.application.ports.output.LoanApplicationOutputPort;
import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class AcceptLoanOfferService implements AcceptLoanOfferUseCase {
    private final LoanApplicationOutputPort loanApplicationOutputPort;
    private static final Logger logger = LoggerFactory.getLogger(AcceptLoanOfferService.class);

    public AcceptLoanOfferService(LoanApplicationOutputPort loanApplicationOutputPort) {
        this.loanApplicationOutputPort = loanApplicationOutputPort;
    }

    @Override
    public void acceptLoanOffer(
            UUID loanApplicationId,
            Integer offerId) {

        logger.info("Accepting offer {} for loan application: {}", offerId, loanApplicationId);

        LoanApplication loanApplication = loanApplicationOutputPort.getLoanApplicationById(loanApplicationId)
                .orElseThrow(() -> {
                            logger.warn("Loan application not found for decision: {}", loanApplicationId);
                            return new LoanApplicationNotFoundException("Loan application not found with id:" + loanApplicationId);
                        }
                );

        loanApplication.acceptOffer(offerId, loanApplication.getCustomerId());

        loanApplicationOutputPort.save(loanApplication);

        logger.info("Successfully accepted offer {} for loan application: {}",
                offerId, loanApplicationId);
    }
}
