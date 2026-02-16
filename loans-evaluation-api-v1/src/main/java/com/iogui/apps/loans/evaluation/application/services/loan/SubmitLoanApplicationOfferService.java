package com.iogui.apps.loans.evaluation.application.services.loan;

import com.iogui.apps.loans.evaluation.application.dto.commands.LoanApplicationOfferCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanOfferResult;
import com.iogui.apps.loans.evaluation.application.exceptions.LoanApplicationNotFoundException;
import com.iogui.apps.loans.evaluation.application.mappers.loan.LoanAppMapper;
import com.iogui.apps.loans.evaluation.application.ports.input.loan.SubmitLoanApplicationOfferUseCase;
import com.iogui.apps.loans.evaluation.application.ports.output.LoanApplicationOutputPort;
import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;
import com.iogui.apps.loans.evaluation.domain.entities.LoanApplicationOffer;
import com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v1.loan.LoanApiMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class SubmitLoanApplicationOfferService implements SubmitLoanApplicationOfferUseCase {
    private static final Logger logger = LoggerFactory.getLogger(SubmitLoanApplicationOfferService.class);
    private final LoanApplicationOutputPort loanApplicationOutputPort;
    private final LoanAppMapper loanAppMapper;

    public SubmitLoanApplicationOfferService(
            LoanApplicationOutputPort loanApplicationOutputPort,
            LoanAppMapper loanAppMapper) {
        this.loanApplicationOutputPort = loanApplicationOutputPort;
        this.loanAppMapper = loanAppMapper;
    }

    @Override
    public LoanOfferResult submitLoanApplicationOffer(UUID loanApplicationId, LoanApplicationOfferCommand command) {
        LoanApplication loanApplication = loanApplicationOutputPort.getLoanApplicationById(loanApplicationId)
                .orElseThrow(() ->{
                    logger.warn("Loan application not found: {}", loanApplicationId);
                    return new LoanApplicationNotFoundException("Loan Application not found with id: "
                            + loanApplicationId);
                });

        LoanApplicationOffer loanApplicationOffer = LoanApplicationOffer.create(
                command.offeredAmount(),
                command.interestRate(),
                command.termMonths(),
                command.originationFee(),
                command.validUntil().toLocalDateTime()
        );

        loanApplication.addLoanOffer(loanApplicationOffer);

        LoanApplication savedLoanApplication = loanApplicationOutputPort.save(loanApplication);

        logger.info("Successfully submitted loan application offer for loan application id: {}",
                savedLoanApplication.getLoanApplicationId());

        return loanAppMapper.mapToLoanOfferResult(loanApplicationOffer);

    }
}
