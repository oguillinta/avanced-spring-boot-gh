package com.iogui.apps.loans.evaluation.application.services.customer;

import com.iogui.apps.loans.evaluation.application.common.pagination.PagedRequest;
import com.iogui.apps.loans.evaluation.application.common.pagination.PagedResult;
import com.iogui.apps.loans.evaluation.application.dto.results.CustomerResult;
import com.iogui.apps.loans.evaluation.application.mappers.customer.CustomerAppMapper;
import com.iogui.apps.loans.evaluation.application.ports.input.customer.SearchCustomersUseCase;
import com.iogui.apps.loans.evaluation.application.ports.output.CustomerOutputPort;
import com.iogui.apps.loans.evaluation.domain.aggregate.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;

public class SearchCustomersService implements SearchCustomersUseCase {
    private static final Logger logger = LoggerFactory.getLogger(SearchCustomersService.class);
    private final CustomerOutputPort customerOutputPort;
    private final CustomerAppMapper customerAppMapper;

    public SearchCustomersService(
            CustomerOutputPort customerOutputPort,
            CustomerAppMapper customerAppMapper) {
        this.customerOutputPort = customerOutputPort;
        this.customerAppMapper = customerAppMapper;
    }

    @Override
    public PagedResult<CustomerResult> searchCustomers(
            String name,
            String email,
            String city,
            String state,
            String country,
            BigDecimal minIncome,
            BigDecimal maxIncome,
            PagedRequest pagedRequest) {

        logger.info("Searching customers by filters: {} - page: {}, size: {}",
                name,
                pagedRequest.getPageNumber(),
                pagedRequest.getPageSize());

        PagedResult<Customer> pagedCustomers = customerOutputPort.searchCustomers(
                name,
                email,
                city,
                state,
                country,
                minIncome,
                maxIncome,
                pagedRequest);

        List<CustomerResult> customersResponse = pagedCustomers
                .getContent()
                .stream()
                .map(customerAppMapper::mapToCustomerResponse)
                .toList();

        return new PagedResult<>(
                customersResponse,
                pagedCustomers.getPageNumber(),
                pagedCustomers.getPageSize(),
                pagedCustomers.getTotalElements()
        );
    }
}
