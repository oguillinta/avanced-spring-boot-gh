package com.iogui.apps.loans.evaluation.application.mappers.customer;

import com.iogui.apps.loans.evaluation.application.dto.commands.CustomerCommand;
import com.iogui.apps.loans.evaluation.application.dto.commands.FinancialProfileCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.CustomerResult;
import com.iogui.apps.loans.evaluation.domain.aggregate.Customer;
import com.iogui.apps.loans.evaluation.domain.vo.Address;
import com.iogui.apps.loans.evaluation.domain.vo.ContactInformation;
import com.iogui.apps.loans.evaluation.domain.vo.FinancialProfile;
import com.iogui.apps.loans.evaluation.domain.vo.Money;


import java.util.*;
import java.util.stream.Collectors;

public class CustomerAppMapperImpl implements CustomerAppMapper {
    @Override
    public List<CustomerResult> mapToCustomerResponseList(List<Customer> customers) {
        return customers.stream()
                .map(this::mapToCustomerResponse)
                .collect(Collectors.toList());

    }

    @Override
    public CustomerResult mapToCustomerResponse(Customer customer) {
        return new CustomerResult(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getContactInformation().getEmail(),
                customer.getContactInformation().getPhoneNumber(),
                customer.getContactInformation().getAddress().getStreet(),
                customer.getContactInformation().getAddress().getCity(),
                customer.getContactInformation().getAddress().getState(),
                customer.getContactInformation().getAddress().getZipCode(),
                customer.getContactInformation().getAddress().getCountry(),
                customer.getFinancialProfile().getMonthlyIncome().getAmount(),
                customer.getFinancialProfile().getExistingDebt().getAmount(),
                customer.getFinancialProfile().getExistingDebt().getAmount(),
                customer.getFinancialProfile().getYearsOfEmployment(),
                customer.getFinancialProfile().getDebtToIncomeRatio()
        );
    }

    @Override
    public Customer mapToCustomerDomain(CustomerCommand request) {
        return new Customer(
                request.id(),
                request.firstName(),
                request.lastName(),
                new ContactInformation(
                        request.email(),
                        request.phoneNumber(),
                        new Address(
                                request.street(),
                                request.city(),
                                request.state(),
                                request.zipCode(),
                                request.country()
                        )),
                new FinancialProfile(
                        Money.of(request.monthlyIncome(), "USD"),
                        Money.of(request.monthlyExpenses(), "USD"),
                        Money.of(request.existingDebt(), "USD"),
                        request.yearsOfEmployment(),
                        request.debtToIncomeRatio()
                )
        );
    }


    @Override
    public FinancialProfile mapToFinancialProfileDomain(FinancialProfileCommand request) {
        return new FinancialProfile(
                Money.of(request.monthlyIncome(), "USD"),
                Money.of(request.monthlyExpenses(), "USD"),
                Money.of(request.existingDebt(), "USD"),
                request.yearsOfEmployment(),
                request.debtToIncomeRatio()
        );
    }
}
