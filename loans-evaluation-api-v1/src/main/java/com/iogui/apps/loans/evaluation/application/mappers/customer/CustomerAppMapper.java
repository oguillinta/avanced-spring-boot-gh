package com.iogui.apps.loans.evaluation.application.mappers.customer;

import com.iogui.apps.loans.evaluation.application.dto.commands.CustomerCommand;
import com.iogui.apps.loans.evaluation.application.dto.commands.FinancialProfileCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.CustomerResult;
import com.iogui.apps.loans.evaluation.domain.aggregate.Customer;
import com.iogui.apps.loans.evaluation.domain.vo.FinancialProfile;


import java.util.List;

public interface CustomerAppMapper {

    List<CustomerResult> mapToCustomerResponseList(List<Customer> customer);
    CustomerResult mapToCustomerResponse(Customer customer);
    Customer mapToCustomerDomain(CustomerCommand request);
    FinancialProfile mapToFinancialProfileDomain(FinancialProfileCommand request);
}
