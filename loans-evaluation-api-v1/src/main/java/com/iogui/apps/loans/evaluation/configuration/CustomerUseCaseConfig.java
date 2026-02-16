package com.iogui.apps.loans.evaluation.configuration;

import com.iogui.apps.loans.evaluation.application.mappers.customer.CustomerAppMapper;
import com.iogui.apps.loans.evaluation.application.ports.input.customer.*;
import com.iogui.apps.loans.evaluation.application.ports.output.CustomerOutputPort;
import com.iogui.apps.loans.evaluation.application.ports.output.LoanApplicationOutputPort;
import com.iogui.apps.loans.evaluation.application.ports.output.RiskAssessmentOutputPort;
import com.iogui.apps.loans.evaluation.application.services.customer.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerUseCaseConfig {
    @Bean
    GetAllCustomersUseCase getAllCustomersUseCase(
            CustomerOutputPort customerOutputPort,
            CustomerAppMapper customerAppMapper
    ) {
        return new GetAllCustomersService(customerOutputPort, customerAppMapper);
    }

    @Bean
    GetCustomerByIdUseCase getCustomerByIdUseCase(
            CustomerOutputPort customerOutputPort,
            CustomerAppMapper customerAppMapper
    ) {
        return new GetCustomerByIdService(customerOutputPort, customerAppMapper);
    }

    @Bean
    CreateCustomerUseCase createCustomerUseCase(
            CustomerOutputPort customerOutputPort,
            CustomerAppMapper customerAppMapper
    ) {
        return new CreateCustomerService(customerOutputPort, customerAppMapper);
    }

    @Bean
    UpdateCustomerFinancialProfileUseCase updateCustomerFinancialProfileUseCase(
            CustomerOutputPort customerOutputPort,
            LoanApplicationOutputPort loanApplicationOutputPort,
            RiskAssessmentOutputPort riskAssessmentOutputPort,
            CustomerAppMapper customerAppMapper
    ) {
        return new UpdateCustomerFinancialProfileService(
                customerOutputPort,
                loanApplicationOutputPort,
                riskAssessmentOutputPort,
                customerAppMapper);
    }

    @Bean
    SearchCustomersUseCase searchCustomersByNameUseCase(
            CustomerOutputPort customerOutputPort,
            CustomerAppMapper customerAppMapper
    ) {
        return new SearchCustomersService(
                customerOutputPort,
                customerAppMapper
        );
    }
}
