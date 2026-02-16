package com.iogui.apps.loans.evaluation.configuration;

import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.adapters.CustomerSqlDbMySQLAdapter;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.adapters.LoanApplicationSqlDbMySQLAdapter;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.mappers.customer.CustomerMySQLMapper;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.mappers.loan.LoanMySQLMapper;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.repositories.customer.CustomerJpaRepository;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.repositories.loanApplication.LoanApplicationCustomRepository;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.repositories.loanApplication.LoanApplicationJpaRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PersistenceConfig {
    @Bean
    CustomerSqlDbMySQLAdapter customerSqlDbMySQLAdapter(
            CustomerJpaRepository customerRepository,
            CustomerMySQLMapper customerMySQLMapper
    ) {
        return new CustomerSqlDbMySQLAdapter(customerRepository, customerMySQLMapper);
    }

    @Bean
    LoanApplicationSqlDbMySQLAdapter loanApplicationSqlDbMySQLAdapter(
            LoanApplicationJpaRepository loanApplicationRepository,
            LoanApplicationCustomRepository loanApplicationCustomRepository,
            LoanMySQLMapper loanMySQLMapper
    ) {
        return new LoanApplicationSqlDbMySQLAdapter(
                loanApplicationRepository,
                loanApplicationCustomRepository,
                loanMySQLMapper);
    }

}
