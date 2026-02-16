package com.iogui.apps.loans.evaluation.application.ports.input.customer;

import com.iogui.apps.loans.evaluation.application.common.pagination.PagedRequest;
import com.iogui.apps.loans.evaluation.application.common.pagination.PagedResult;
import com.iogui.apps.loans.evaluation.application.dto.results.CustomerResult;

import java.math.BigDecimal;

@FunctionalInterface
public interface SearchCustomersUseCase {
    PagedResult<CustomerResult> searchCustomers(
            String name,
            String email,
            String city,
            String state,
            String country,
            BigDecimal minIncome,
            BigDecimal maxIncome,
            PagedRequest pagedRequest);
}
