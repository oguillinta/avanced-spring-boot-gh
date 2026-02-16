package com.iogui.apps.loans.evaluation.application.ports.input.customer;

import com.iogui.apps.loans.evaluation.application.dto.commands.CustomerCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.CustomerResult;

@FunctionalInterface
public interface CreateCustomerUseCase {
    CustomerResult createCustomer(CustomerCommand customer);
}
