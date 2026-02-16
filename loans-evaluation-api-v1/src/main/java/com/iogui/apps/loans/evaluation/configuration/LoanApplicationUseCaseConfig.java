package com.iogui.apps.loans.evaluation.configuration;

import com.iogui.apps.loans.evaluation.application.mappers.loan.LoanAppMapper;
import com.iogui.apps.loans.evaluation.application.ports.input.customer.GetCustomerLoanApplicationsUseCase;
import com.iogui.apps.loans.evaluation.application.ports.input.loan.*;
import com.iogui.apps.loans.evaluation.application.ports.output.CustomerOutputPort;
import com.iogui.apps.loans.evaluation.application.ports.output.EmailServiceOutputPort;
import com.iogui.apps.loans.evaluation.application.ports.output.LoanApplicationOutputPort;
import com.iogui.apps.loans.evaluation.application.ports.output.RiskAssessmentOutputPort;
import com.iogui.apps.loans.evaluation.application.services.customer.GetCustomerLoanApplicationsService;
import com.iogui.apps.loans.evaluation.application.services.loan.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoanApplicationUseCaseConfig {

    @Bean
    GetLoanApplicationsByCustomerUseCase getLoanApplicationsByCustomerUseCase(
            LoanApplicationOutputPort loanApplicationOutputPort,
            LoanAppMapper loanAppMapper
    ) {
        return new GetLoanApplicationsByCustomerService(loanApplicationOutputPort, loanAppMapper);
    }

    @Bean
    GetLoanApplicationByIdUseCase getLoanApplicationByIdUseCase(
            LoanApplicationOutputPort loanApplicationOutputPort,
            LoanAppMapper loanAppMapper
    ) {
        return new GetLoanApplicationByIdService(loanApplicationOutputPort, loanAppMapper);
    }

    @Bean
    GetLoanApplicationsByStatusUseCase getLoanApplicationsByStatusUseCase(
            LoanApplicationOutputPort loanApplicationOutputPort,
            LoanAppMapper loanAppMapper
    ) {
        return new GetLoanApplicationsByStatusService(loanApplicationOutputPort, loanAppMapper);
    }

    @Bean
    DecideOnLoanApplicationUseCase decideOnLoanApplicationUseCase(
            LoanApplicationOutputPort loanApplicationOutputPort,
            LoanAppMapper loanAppMapper
    ) {
        return new DecideOnLoanApplicationService(loanApplicationOutputPort, loanAppMapper);
    }


    @Bean
    PerformRiskAssessmentUseCase performRiskAssessmentUseCase(
            LoanApplicationOutputPort loanApplicationOutputPort,
            CustomerOutputPort customerOutputPort,
            RiskAssessmentOutputPort riskAssessmentOutputPort,
            LoanAppMapper loanAppMapper
    ) {
        return new PerformRiskAssessmentService(
                loanApplicationOutputPort,
                customerOutputPort,
                riskAssessmentOutputPort,
                loanAppMapper);
    }

    @Bean
    SubmitLoanApplicationUseCase submitLoanApplicationUseCase(
            LoanApplicationOutputPort loanApplicationOutputPort,
            CustomerOutputPort customerOutputPort,
            LoanAppMapper loanAppMapper,
            EmailServiceOutputPort emailService
    ) {
        return new SubmitLoanApplicationService(
                loanApplicationOutputPort,
                customerOutputPort,
                loanAppMapper,
                emailService
        );
    }

    @Bean
    SubmitLoanApplicationOfferUseCase submitLoanApplicationOfferUseCase(
            LoanApplicationOutputPort loanApplicationOutputPort,
            LoanAppMapper loanAppMapper
    ) {
        return new SubmitLoanApplicationOfferService(loanApplicationOutputPort, loanAppMapper);
    }

    @Bean
    AcceptLoanOfferUseCase acceptLoanOfferUseCase(LoanApplicationOutputPort loanApplicationOutputPort) {
        return new AcceptLoanOfferService(loanApplicationOutputPort);
    }

    @Bean
    RejectLoanOfferUseCase rejectLoanOfferUseCase(LoanApplicationOutputPort loanApplicationOutputPort) {
        return new RejectLoanOfferService(loanApplicationOutputPort);
    }

    @Bean
    SearchLoanApplicationsUseCase searchLoanApplicationsUseCase(
            LoanApplicationOutputPort loanApplicationOutputPort,
            LoanAppMapper loanAppMapper) {
        return new SearchLoanApplicationsService(loanApplicationOutputPort, loanAppMapper);
    }

    @Bean
    GetCustomerLoanApplicationsUseCase getCustomerLoanApplicationsUseCase(
            LoanApplicationOutputPort loanApplicationOutputPort,
            LoanAppMapper loanAppMapper
    ) {
        return new GetCustomerLoanApplicationsService(loanApplicationOutputPort, loanAppMapper);
    }
}
