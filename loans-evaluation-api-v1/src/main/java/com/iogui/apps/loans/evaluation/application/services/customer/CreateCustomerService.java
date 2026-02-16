package com.iogui.apps.loans.evaluation.application.services.customer;

import com.iogui.apps.loans.evaluation.application.dto.commands.CustomerCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.CustomerResult;
import com.iogui.apps.loans.evaluation.application.mappers.customer.CustomerAppMapper;
import com.iogui.apps.loans.evaluation.application.ports.input.customer.CreateCustomerUseCase;
import com.iogui.apps.loans.evaluation.application.ports.output.CustomerOutputPort;
import com.iogui.apps.loans.evaluation.domain.aggregate.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CreateCustomerService implements CreateCustomerUseCase {
    private static final Logger logger = LoggerFactory.getLogger(CreateCustomerService.class);

    private final CustomerOutputPort customerOutputPort;
    private final CustomerAppMapper customerAppMapper;

    public CreateCustomerService(
            CustomerOutputPort customerOutputPort,
            CustomerAppMapper customerAppMapper) {
        this.customerOutputPort = customerOutputPort;
        this.customerAppMapper = customerAppMapper;
    }

    @Override
    public CustomerResult createCustomer(CustomerCommand request) {
        logger.info("Creating new customer with request: {}", request.email());

        Customer customer = customerAppMapper.mapToCustomerDomain(request);
        Customer savedCustomer = customerOutputPort.createCustomer(customer);

        logger.info("Successfully created customer with id: {}", savedCustomer.getId());

        return customerAppMapper.mapToCustomerResponse(savedCustomer);
    }
}
