package com.iogui.apps.loans.evaluation.application.services.loan;

import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;
import com.iogui.apps.loans.evaluation.application.exceptions.LoanApplicationNotFoundException;
import com.iogui.apps.loans.evaluation.application.mappers.loan.LoanAppMapper;
import com.iogui.apps.loans.evaluation.application.ports.input.loan.GetLoanApplicationByIdUseCase;
import com.iogui.apps.loans.evaluation.application.ports.output.LoanApplicationOutputPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class GetLoanApplicationByIdService implements GetLoanApplicationByIdUseCase {
    private static final Logger logger = LoggerFactory.getLogger(GetLoanApplicationByIdService.class);

    private final LoanApplicationOutputPort loanApplicationOutputPort;
    private final LoanAppMapper loanAppMapper;

    public GetLoanApplicationByIdService(
            LoanApplicationOutputPort loanApplicationOutputPort,
            LoanAppMapper loanAppMapper) {
        this.loanApplicationOutputPort = loanApplicationOutputPort;
        this.loanAppMapper = loanAppMapper;
    }

    @Override
    public LoanApplicationResult getLoanApplicationById(UUID loanApplicationId) {
        return loanApplicationOutputPort.getLoanApplicationById(loanApplicationId)
                .map(loanApplication ->
                {   logger.debug("Loan application not found with id: {}", loanApplicationId);
                    return loanAppMapper.mapToLoanApplicationResponse(loanApplication);
                })
                .orElseThrow(() -> {
                    logger.warn("Loan application not found with id: {}", loanApplicationId);
                    return new LoanApplicationNotFoundException("Loan application not found with id:" + loanApplicationId);
                });
    }
}
