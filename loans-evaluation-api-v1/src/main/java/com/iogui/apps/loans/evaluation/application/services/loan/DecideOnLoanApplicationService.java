package com.iogui.apps.loans.evaluation.application.services.loan;

import com.iogui.apps.loans.evaluation.application.dto.commands.DecideOnLoanApplicationCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;
import com.iogui.apps.loans.evaluation.application.exceptions.LoanApplicationNotFoundException;
import com.iogui.apps.loans.evaluation.application.mappers.loan.LoanAppMapper;
import com.iogui.apps.loans.evaluation.application.ports.input.loan.DecideOnLoanApplicationUseCase;
import com.iogui.apps.loans.evaluation.application.ports.output.LoanApplicationOutputPort;
import com.iogui.apps.loans.evaluation.domain.entities.Decision;
import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;
import com.iogui.apps.loans.evaluation.domain.vo.DecisionType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class DecideOnLoanApplicationService implements DecideOnLoanApplicationUseCase {
    private static final Logger logger = LoggerFactory.getLogger(DecideOnLoanApplicationService.class);

    private final LoanApplicationOutputPort loanApplicationOutputPort;
    private final LoanAppMapper loanAppMapper;

    public DecideOnLoanApplicationService(LoanApplicationOutputPort loanApplicationOutputPort, LoanAppMapper loanAppMapper) {
        this.loanApplicationOutputPort = loanApplicationOutputPort;
        this.loanAppMapper = loanAppMapper;
    }

    @Override
    public LoanApplicationResult decideOnLoanApplication(UUID loanApplicationId, DecideOnLoanApplicationCommand command) {
        logger.info("Processing loan decision for application: {} with decision type: {}",
                loanApplicationId, command.decisionType());

        LoanApplication loanApplication = loanApplicationOutputPort.getLoanApplicationById(loanApplicationId)
                .orElseThrow(() -> {
                    logger.warn("Loan application not found for decision: {}", loanApplicationId);
                            return new LoanApplicationNotFoundException("Loan application not found with id:" + loanApplicationId);
                        }
                );

        Decision decision = loanAppMapper.mapToDecisionDomain(command);

        if (decision.getType() == DecisionType.APPROVED) {
            loanApplication.approve(decision);
            logger.info("Loan application {} approve with amount: {}", loanApplicationId, decision.getApprovedAmount());
        } else {
            loanApplication.reject(decision);
            logger.info("Loan application {} rejected. Reason: {}", loanApplicationId, decision.getNotes());
        }

        loanApplicationOutputPort.save(loanApplication);

        logger.info("Successfully processed decision for loan application: {}", loanApplicationId);

        return loanAppMapper.mapToLoanApplicationResponse(loanApplicationOutputPort.save(loanApplication));

    }
}
