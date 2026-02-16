package com.iogui.apps.loans.evaluation.configuration;

import com.iogui.apps.loans.evaluation.application.mappers.customer.CustomerAppMapper;
import com.iogui.apps.loans.evaluation.application.mappers.customer.CustomerAppMapperImpl;
import com.iogui.apps.loans.evaluation.application.mappers.loan.LoanAppMapper;
import com.iogui.apps.loans.evaluation.application.mappers.loan.LoanAppMapperImpl;
import com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v1.customer.CustomerApiMapper;
import com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v1.customer.CustomerApiMapperImpl;
import com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v1.loan.LoanApiMapper;
import com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v1.loan.LoanApiMapperImpl;
import com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v2.CustomerApiMapperV2;
import com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v2.CustomerApiMapperV2Impl;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.mappers.customer.CustomerMySQLMapper;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.mappers.customer.CustomerMySQLMapperImpl;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.mappers.loan.LoanMySQLMapper;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.mappers.loan.LoanMySQLMapperImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {
    @Bean
    CustomerAppMapper customerAppMapper() {
        return new CustomerAppMapperImpl();
    }

    @Bean
    CustomerApiMapper customerApiMapper() {
        return new CustomerApiMapperImpl();
    }

    @Bean
    CustomerApiMapperV2 customerApiMapperV2() {
        return new CustomerApiMapperV2Impl();
    }

    @Bean
    CustomerMySQLMapper customerMySQLMapper() {
        return new CustomerMySQLMapperImpl();
    }

    @Bean
    LoanAppMapper loanAppMapper() {
        return new LoanAppMapperImpl();
    }

    @Bean
    LoanMySQLMapper loanMySQLMapper() {
        return new LoanMySQLMapperImpl();
    }

    @Bean
    LoanApiMapper loanApiMapper() {
        return new LoanApiMapperImpl();
    }

}
