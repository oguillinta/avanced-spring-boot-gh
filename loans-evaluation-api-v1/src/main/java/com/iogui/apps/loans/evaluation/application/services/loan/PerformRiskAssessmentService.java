package com.iogui.apps.loans.evaluation.application.services.loan;

import com.iogui.apps.loans.evaluation.application.dto.results.RiskAssessmentResult;
import com.iogui.apps.loans.evaluation.application.exceptions.CustomerNotFoundException;
import com.iogui.apps.loans.evaluation.application.exceptions.LoanApplicationNotFoundException;
import com.iogui.apps.loans.evaluation.application.mappers.loan.LoanAppMapper;
import com.iogui.apps.loans.evaluation.application.ports.input.loan.PerformRiskAssessmentUseCase;
import com.iogui.apps.loans.evaluation.application.ports.output.CustomerOutputPort;
import com.iogui.apps.loans.evaluation.application.ports.output.LoanApplicationOutputPort;
import com.iogui.apps.loans.evaluation.application.ports.output.RiskAssessmentOutputPort;
import com.iogui.apps.loans.evaluation.domain.aggregate.Customer;
import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;
import com.iogui.apps.loans.evaluation.domain.entities.RiskAssessment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class PerformRiskAssessmentService implements PerformRiskAssessmentUseCase {
    private static final Logger logger = LoggerFactory.getLogger(PerformRiskAssessmentService.class);

    private final LoanApplicationOutputPort loanApplicationOutputPort;
    private final CustomerOutputPort customerOutputPort;
    private final RiskAssessmentOutputPort riskAssessmentOutputPort;
    private final LoanAppMapper loanAppMapper;

    public PerformRiskAssessmentService(
            LoanApplicationOutputPort loanApplicationOutputPort,
            CustomerOutputPort customerOutputPort,
            RiskAssessmentOutputPort riskAssessmentOutputPort,
            LoanAppMapper loanAppMapper) {
        this.loanApplicationOutputPort = loanApplicationOutputPort;
        this.customerOutputPort = customerOutputPort;
        this.riskAssessmentOutputPort = riskAssessmentOutputPort;
        this.loanAppMapper = loanAppMapper;
    }

    @Override
    public RiskAssessmentResult performRiskAssessment(UUID loanApplicationId) {
        logger.info("Starting risk assessment for loan application: {}", loanApplicationId);

        LoanApplication loanApplication = loanApplicationOutputPort.getLoanApplicationById(loanApplicationId)
                .orElseThrow(() ->{
                    logger.warn("Loan application not found with risk assessment: {}", loanApplicationId);
                    return new LoanApplicationNotFoundException("Loan Application not found with id: " + loanApplicationId);
                });

        Customer customer = customerOutputPort.getCustomerById(loanApplication.getCustomerId())
                .orElseThrow(() -> {
                    logger.warn("Customer not found for loan application {}: customer ID{}", loanApplicationId, loanApplication.getCustomerId());
                    return new CustomerNotFoundException("Customer not found with id: " + loanApplication.getCustomerId());
                });

        logger.info("Performing risk assessment for customer: {} with loan amount: {}",
                customer.getId(), loanApplication.getRequestedAmount().getAmount());

        RiskAssessment riskAssessment = riskAssessmentOutputPort.assessRisk(customer, loanApplication);

        logger.info("Risk assessment completed for loan application: {} - Risk Level: {}. Eligible: {}",
                    loanApplicationId, riskAssessment.getRiskLevel(), riskAssessment.isEligible());

        RiskAssessment appliedRiskAssessment = loanApplication.applyRiskAssessment(riskAssessment);

        loanApplicationOutputPort.save(loanApplication);

        logger.info("Successfully applied risk assessment to loan application: {} - New Status: {}",
                loanApplicationId, loanApplication.getStatus());

        return loanAppMapper.mapToRiskAssessmentResult(appliedRiskAssessment);
    }
}
