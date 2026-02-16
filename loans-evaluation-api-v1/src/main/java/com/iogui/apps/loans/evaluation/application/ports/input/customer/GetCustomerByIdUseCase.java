package com.iogui.apps.loans.evaluation.application.ports.input.customer;
import com.iogui.apps.loans.evaluation.application.dto.results.CustomerResult;

import java.util.UUID;

@FunctionalInterface
public interface GetCustomerByIdUseCase {
    CustomerResult getCustomerById(UUID id);
}
