package com.iogui.apps.loans.evaluation.application.services.loan;

import com.iogui.apps.loans.evaluation.application.dto.commands.RejectLoanOfferCommand;
import com.iogui.apps.loans.evaluation.application.exceptions.LoanApplicationNotFoundException;
import com.iogui.apps.loans.evaluation.application.ports.input.loan.RejectLoanOfferUseCase;
import com.iogui.apps.loans.evaluation.application.ports.output.LoanApplicationOutputPort;
import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class RejectLoanOfferService implements RejectLoanOfferUseCase {
    private final LoanApplicationOutputPort loanApplicationOutputPort;
    private static final Logger logger = LoggerFactory.getLogger(RejectLoanOfferService.class);

    public RejectLoanOfferService(
            LoanApplicationOutputPort loanApplicationOutputPort
    ) {
        this.loanApplicationOutputPort = loanApplicationOutputPort;
    }

    @Override
    public void rejectLoanOffer(UUID loanApplicationId, Integer offerId, RejectLoanOfferCommand command) {
        logger.info("CUSTOMER {} rejecting offer {} for loan application: {}",
                command.customerId(), offerId, loanApplicationId);

        LoanApplication loanApplication = loanApplicationOutputPort.getLoanApplicationById(loanApplicationId)
                .orElseThrow(() -> {
                            logger.warn("Loan application not found for decision: {}", loanApplicationId);
                            return new LoanApplicationNotFoundException("Loan application not found with id:" + loanApplicationId);
                        }
                );

        loanApplication.rejectOffer(offerId, command.customerId(), command.reason());

        loanApplicationOutputPort.save(loanApplication);

        logger.info("Successfully accepted offer {} for loan application: {}",
                offerId, loanApplicationId);
    }
}
