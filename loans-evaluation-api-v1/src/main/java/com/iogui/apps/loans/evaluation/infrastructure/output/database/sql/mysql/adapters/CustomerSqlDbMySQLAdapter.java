package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.adapters;

import com.iogui.apps.loans.evaluation.application.common.pagination.PagedRequest;
import com.iogui.apps.loans.evaluation.application.common.pagination.PagedResult;
import com.iogui.apps.loans.evaluation.application.ports.output.CustomerOutputPort;
import com.iogui.apps.loans.evaluation.domain.aggregate.Customer;
import com.iogui.apps.loans.evaluation.domain.vo.*;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.CustomerEntity;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.mappers.customer.CustomerMySQLMapper;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.repositories.customer.CustomerJpaRepository;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.specifications.CustomerSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;


public class CustomerSqlDbMySQLAdapter implements CustomerOutputPort {
    private final CustomerJpaRepository customerRepository;
    private final CustomerMySQLMapper customerMySQLMapper;

    public CustomerSqlDbMySQLAdapter(
            CustomerJpaRepository customerRepository,
            CustomerMySQLMapper customerMySQLMapper) {
        this.customerRepository = customerRepository;
        this.customerMySQLMapper = customerMySQLMapper;
    }

    @Override
    public List<Customer> getAll() {
        return customerRepository.findAll()
                .stream()
                .map(customerMySQLMapper::mapToCustomerDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Customer> getCustomerById(UUID id) {

        Optional<CustomerEntity> customerDb = customerRepository.findById(id);

        if (customerDb.isPresent()) {
            Customer customer = customerMySQLMapper.mapToCustomerDomain(customerDb.get());
            return Optional.of(customer);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public Customer createCustomer(Customer customer) {
        CustomerEntity customerEntity = customerMySQLMapper.mapToCustomerEntity(customer);
        return customerMySQLMapper.mapToCustomerDomain(customerRepository.save(customerEntity));
    }

    @Override
    public PagedResult<Customer> searchCustomers(
            String name,
            String email,
            String city,
            String state,
            String country,
            BigDecimal minIncome,
            BigDecimal maxIncome,
            PagedRequest pagedRequest) {

        Specification<CustomerEntity> spec = Specification
                .where(CustomerSpecifications.nameContains(name))
                .and(CustomerSpecifications.emailContains(email))
                .and(CustomerSpecifications.hasCity(city))
                .and(CustomerSpecifications.hasState(state))
                .and(CustomerSpecifications.hasCountry(country))
                .and(CustomerSpecifications.incomeGreaterThanOrEqual(minIncome))
                .and(CustomerSpecifications.incomeLessThanOrEqual(maxIncome));

        Pageable pageable = mapToSpringPageable(pagedRequest);

        Page<CustomerEntity> pagedCustomerEntities = customerRepository.findAll(spec, pageable);

        return mapToPagedResult(pagedCustomerEntities);

    }

    private Pageable mapToSpringPageable(PagedRequest pageRequest) {
        Sort sort = Sort.unsorted();

        if (pageRequest.getSortBy() != null) {
            Sort.Direction direction = pageRequest.getSortDirection() == SortDirection.ASC
                    ? Sort.Direction.ASC
                    : Sort.Direction.DESC;
            sort = Sort.by(direction, pageRequest.getSortBy());
        }

        return PageRequest.of(
                pageRequest.getPageNumber(),
                pageRequest.getPageSize(),
                sort
        );
    }

    private PagedResult<Customer> mapToPagedResult(Page<CustomerEntity> entityPage) {
        List<Customer> customers = entityPage.getContent().stream()
                .map(customerMySQLMapper::mapToCustomerDomain)
                .collect(Collectors.toList());

        return new PagedResult<>(
                customers,
                entityPage.getNumber(),
                entityPage.getSize(),
                entityPage.getTotalElements()
        );
    }

    @Override
    public Optional<Customer> updateCustomerFinancialProfile(UUID customerId, FinancialProfile financialProfile) {
        Optional<CustomerEntity> customerDb = customerRepository.findById(customerId);
        if (customerDb.isEmpty()) {
            return Optional.empty();
        }
        CustomerEntity customerDbToUpdate = customerDb.get();
        customerDbToUpdate.setMonthlyIncome(financialProfile.getMonthlyIncome().getAmount());
        customerDbToUpdate.setMonthlyExpenses(financialProfile.getMonthlyExpenses().getAmount());
        customerDbToUpdate.setExistingDebt(financialProfile.getExistingDebt().getAmount());
        customerDbToUpdate.setYearsOfEmployment(financialProfile.getYearsOfEmployment());
        customerDbToUpdate.setDebtToIncomeRatio(financialProfile.getDebtToIncomeRatio());

        CustomerEntity updatedCustomerDb = customerRepository.save(customerDbToUpdate);

        return Optional.of(customerMySQLMapper.mapToCustomerDomain(updatedCustomerDb));

    }
}
