package com.iogui.apps.loans.evaluation.application.ports.output;

import com.iogui.apps.loans.evaluation.application.common.pagination.PagedRequest;
import com.iogui.apps.loans.evaluation.application.common.pagination.PagedResult;
import com.iogui.apps.loans.evaluation.domain.aggregate.Customer;
import com.iogui.apps.loans.evaluation.domain.vo.FinancialProfile;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CustomerOutputPort {

    List<Customer> getAll();

    Optional<Customer> getCustomerById(UUID id);

    Customer createCustomer(Customer customer);

    PagedResult<Customer> searchCustomers(
            String name,
            String email,
            String city,
            String state,
            String country,
            BigDecimal minIncome,
            BigDecimal maxIncome,
            PagedRequest pagedRequest);

    Optional<Customer> updateCustomerFinancialProfile(UUID customerId, FinancialProfile financialProfile);
}
