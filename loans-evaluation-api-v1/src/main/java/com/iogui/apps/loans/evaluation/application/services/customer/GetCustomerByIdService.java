package com.iogui.apps.loans.evaluation.application.services.customer;

import com.iogui.apps.loans.evaluation.application.dto.results.CustomerResult;
import com.iogui.apps.loans.evaluation.application.exceptions.CustomerNotFoundException;
import com.iogui.apps.loans.evaluation.application.mappers.customer.CustomerAppMapper;
import com.iogui.apps.loans.evaluation.application.ports.input.customer.GetCustomerByIdUseCase;
import com.iogui.apps.loans.evaluation.application.ports.output.CustomerOutputPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class GetCustomerByIdService implements GetCustomerByIdUseCase {
    private static final Logger logger = LoggerFactory.getLogger(GetCustomerByIdService.class);

    CustomerOutputPort customerOutputPort;
    CustomerAppMapper customerAppMapper;

    public GetCustomerByIdService(CustomerOutputPort customerOutputPort, CustomerAppMapper customerAppMapper) {
        this.customerOutputPort = customerOutputPort;
        this.customerAppMapper = customerAppMapper;
    }

    @Override
    public CustomerResult getCustomerById(UUID customerId) {
        logger.debug("Retrieving customer by id: {}", customerId );

        return customerOutputPort.getCustomerById(customerId)
                .map(customer ->
                {   logger.debug("Customer found with id: {}", customerId);
                    return customerAppMapper.mapToCustomerResponse(customer);
                })
                .orElseThrow(() -> {
                    logger.warn("Customer not found with id: {}", customerId);
                    return new CustomerNotFoundException("Customer not found with id:" + customerId);
                });
    }
}
