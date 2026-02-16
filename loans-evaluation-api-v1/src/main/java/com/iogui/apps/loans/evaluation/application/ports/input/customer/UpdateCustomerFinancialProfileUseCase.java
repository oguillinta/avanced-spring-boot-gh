package com.iogui.apps.loans.evaluation.application.ports.input.customer;


import com.iogui.apps.loans.evaluation.application.dto.commands.FinancialProfileCommand;

import java.util.UUID;

@FunctionalInterface
public interface UpdateCustomerFinancialProfileUseCase {
    void updateCustomerFinancialProfile(UUID customerId, FinancialProfileCommand request);
}
