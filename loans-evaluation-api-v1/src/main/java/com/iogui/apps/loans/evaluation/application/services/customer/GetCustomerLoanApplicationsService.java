package com.iogui.apps.loans.evaluation.application.services.customer;

import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationDetailedResult;
import com.iogui.apps.loans.evaluation.application.mappers.loan.LoanAppMapper;
import com.iogui.apps.loans.evaluation.application.ports.input.customer.GetCustomerLoanApplicationsUseCase;
import com.iogui.apps.loans.evaluation.application.ports.output.LoanApplicationOutputPort;
import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class GetCustomerLoanApplicationsService implements GetCustomerLoanApplicationsUseCase {
    private static final Logger logger = LoggerFactory.getLogger(GetCustomerLoanApplicationsService.class);

    private final LoanApplicationOutputPort loanApplicationOutputPort;
    private final LoanAppMapper loanAppMapper;

    public GetCustomerLoanApplicationsService(
            LoanApplicationOutputPort loanApplicationOutputPort,
            LoanAppMapper loanAppMapper) {
        this.loanApplicationOutputPort = loanApplicationOutputPort;
        this.loanAppMapper = loanAppMapper;
    }

    @Override
    public List<LoanApplicationDetailedResult> getCustomerLoanApplications(UUID customerId) {
        logger.info("Retrieving loan application for customer: {}", customerId);

        List<LoanApplication> loanApplicationList = loanApplicationOutputPort.getLoanApplicationsByCustomer(customerId);

        logger.info("Found {} loan application for customer: {}", loanApplicationList.size(), customerId);

        return loanApplicationList
                .stream()
                .map(loanAppMapper::mapToLoanApplicationDetailedResponse)
                .collect(Collectors.toList());
    }
}
