package com.iogui.apps.loans.evaluation.application.services.loan;

import com.iogui.apps.loans.evaluation.application.dto.commands.LoanApplicationCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;
import com.iogui.apps.loans.evaluation.application.exceptions.CustomerNotFoundException;
import com.iogui.apps.loans.evaluation.application.mappers.loan.LoanAppMapper;
import com.iogui.apps.loans.evaluation.application.ports.input.loan.SubmitLoanApplicationUseCase;
import com.iogui.apps.loans.evaluation.application.ports.output.CustomerOutputPort;
import com.iogui.apps.loans.evaluation.application.ports.output.LoanApplicationOutputPort;
import com.iogui.apps.loans.evaluation.domain.aggregate.Customer;
import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;
import com.iogui.apps.loans.evaluation.domain.vo.LoanType;
import com.iogui.apps.loans.evaluation.domain.vo.Money;

import com.iogui.apps.loans.evaluation.application.ports.output.EmailServiceOutputPort;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SubmitLoanApplicationService implements SubmitLoanApplicationUseCase {
    private static final Logger logger = LoggerFactory.getLogger(SubmitLoanApplicationService.class);

    private final LoanApplicationOutputPort loanApplicationOutputPort;
    private final CustomerOutputPort customerOutputPort;
    private final LoanAppMapper loanAppMapper;
    private final EmailServiceOutputPort emailService;

    public SubmitLoanApplicationService(
            LoanApplicationOutputPort loanApplicationOutputPort,
            CustomerOutputPort customerOutputPort,
            LoanAppMapper loanAppMapper,
            EmailServiceOutputPort emailService) {
        this.loanApplicationOutputPort = loanApplicationOutputPort;
        this.customerOutputPort = customerOutputPort;
        this.loanAppMapper = loanAppMapper;
        this.emailService = emailService;
    }

    @Override
    public LoanApplicationResult submitLoanApplication(LoanApplicationCommand command) {
        logger.info("Submitting loan application for customer: {} with amount: {}",
                command.customerId(), command.requestedAmount());

        Customer customer = customerOutputPort.getCustomerById(command.customerId())
                .orElseThrow(() -> {
                    logger.warn("Customer not found during loan submission: {}", command.customerId());
                    return new CustomerNotFoundException("Customer not found with id:" + command.customerId());
                });

        LoanApplication loanApplication = LoanApplication.create(
                command.customerId(),
                Money.of(command.requestedAmount(), "USD"),
                command.purpose(),
                LoanType.valueOf(command.loanType())
        );

        LoanApplication savedApplication = loanApplicationOutputPort.save(loanApplication);

        logger.info("Successfully submitted loan application: {} for customer: {} with amount: {}",
                savedApplication.getLoanApplicationId(),
                command.customerId(),
                command.requestedAmount());

        emailService.send(
                customer.getContactInformation().getEmail(),
                customer.getFirstName().concat(" ").concat(customer.getLastName()),
                savedApplication.getLoanApplicationId(),
                savedApplication.getStatus().value()
        );

        return loanAppMapper.mapToLoanApplicationResponse(savedApplication);
    }
}
