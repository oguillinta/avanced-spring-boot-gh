package com.iogui.apps.loans.evaluation.application.ports.input.customer;
import com.iogui.apps.loans.evaluation.application.dto.results.CustomerResult;

import java.util.List;

@FunctionalInterface
public interface GetAllCustomersUseCase {
    List<CustomerResult> getAllCustomers();
}
