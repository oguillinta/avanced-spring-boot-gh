package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.mappers.customer;

import com.iogui.apps.loans.evaluation.domain.aggregate.Customer;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.CustomerEntity;

public interface CustomerMySQLMapper {
    Customer mapToCustomerDomain(CustomerEntity entity);
    CustomerEntity mapToCustomerEntity(Customer domainCustomer);
}
