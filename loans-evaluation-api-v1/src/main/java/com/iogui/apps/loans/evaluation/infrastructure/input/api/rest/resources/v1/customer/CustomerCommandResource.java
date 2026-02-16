package com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.resources.v1.customer;


import com.iogui.apps.loans.evaluation.api.v1.CustomersCommandApi;
import com.iogui.apps.loans.evaluation.application.dto.commands.CustomerCommand;
import com.iogui.apps.loans.evaluation.application.dto.commands.FinancialProfileCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.CustomerResult;
import com.iogui.apps.loans.evaluation.application.ports.input.customer.*;
import com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v1.customer.CustomerApiMapper;
import com.iogui.apps.loans.evaluation.model.v1.CustomerRequest;
import com.iogui.apps.loans.evaluation.model.v1.CustomerResponse;
import com.iogui.apps.loans.evaluation.model.v1.FinancialProfileRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

import static com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.constants.ApiConstants.BASE_API_URL_V1;

@RestController
@RequestMapping(BASE_API_URL_V1)
public class CustomerCommandResource implements CustomersCommandApi {

    private final CreateCustomerUseCase createCustomerUseCase;
    private final UpdateCustomerFinancialProfileUseCase updateCustomerFinancialProfileUseCase;
    private final CustomerApiMapper customerApiMapper;

    public CustomerCommandResource(
            CreateCustomerUseCase createCustomerUseCase,
            UpdateCustomerFinancialProfileUseCase updateCustomerFinancialProfileUseCase,
            CustomerApiMapper customerApiMapper) {
        this.createCustomerUseCase = createCustomerUseCase;
        this.updateCustomerFinancialProfileUseCase = updateCustomerFinancialProfileUseCase;
        this.customerApiMapper = customerApiMapper;
    }

    /**
     * POST /customers : Create customer
     * Create a new customer
     *
     * @param customerRequest (required)
     * @return Customer created successfully (status code 201)
     * or Insufficient permissions to get customer (status code 403)
     * or Error when creating customer (status code 500)
     */
    @Override
    public ResponseEntity<CustomerResponse> createCustomer(CustomerRequest customerRequest) {
        CustomerCommand command = customerApiMapper.mapToCustomerCommand(customerRequest);
        CustomerResult customerResponse = createCustomerUseCase.createCustomer(command);

        return ResponseEntity.ok(customerApiMapper.mapToCustomerResponse(customerResponse));
    }

    /**
     * PUT /customers/{customerId}/financial-profile : Update customer financial profile
     * Update the financial profile of a customer.
     *
     * @param customerId              Customer ID to update (required)
     * @param financialProfileRequest (required)
     * @return Customer financial profile updated successfully (status code 204)
     * or Insufficient permissions to update customer (status code 403)
     * or Customer not found (status code 404)
     * or Error when updating the customer financial profile (status code 500)
     */
    @Override
    public ResponseEntity<Void> updateCustomerFinancialProfile(UUID customerId, FinancialProfileRequest financialProfileRequest) {
        FinancialProfileCommand financialProfileCommand = customerApiMapper.mapToFinancialProfileCommand(financialProfileRequest);
        updateCustomerFinancialProfileUseCase.updateCustomerFinancialProfile(customerId, financialProfileCommand);
        return ResponseEntity.ok().build();
    }


}
