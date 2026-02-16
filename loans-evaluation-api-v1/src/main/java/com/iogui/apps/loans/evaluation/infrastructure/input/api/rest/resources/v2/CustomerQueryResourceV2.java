package com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.resources.v2;

import com.iogui.apps.loans.evaluation.api.v2.CustomersQueryApi;
import com.iogui.apps.loans.evaluation.application.common.pagination.PagedRequest;
import com.iogui.apps.loans.evaluation.application.common.pagination.PagedResult;
import com.iogui.apps.loans.evaluation.application.dto.results.CustomerResult;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationDetailedResult;
import com.iogui.apps.loans.evaluation.application.ports.input.customer.GetAllCustomersUseCase;
import com.iogui.apps.loans.evaluation.application.ports.input.customer.GetCustomerByIdUseCase;
import com.iogui.apps.loans.evaluation.application.ports.input.customer.GetCustomerLoanApplicationsUseCase;
import com.iogui.apps.loans.evaluation.application.ports.input.customer.SearchCustomersUseCase;
import com.iogui.apps.loans.evaluation.application.ports.input.loan.GetLoanApplicationsByCustomerUseCase;
import com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v2.CustomerApiMapperV2;
import com.iogui.apps.loans.evaluation.model.v2.CustomerResourceModel;
import com.iogui.apps.loans.evaluation.model.v2.LoanApplicationDetailedResponse;
import com.iogui.apps.loans.evaluation.model.v2.CustomerResponse;
import com.iogui.apps.loans.evaluation.model.v2.PagedCustomerResponse;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.constants.ApiConstants.BASE_API_URL_V2;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;


@RestController
@RequestMapping(BASE_API_URL_V2)
public class CustomerQueryResourceV2 implements CustomersQueryApi {
    private final GetAllCustomersUseCase getAllCustomersUseCase;
    private final GetCustomerByIdUseCase getCustomerByIdUseCase;
    private final SearchCustomersUseCase searchCustomersByNameUseCase;
    private final GetCustomerLoanApplicationsUseCase getCustomerLoanApplicationsUseCase;
    private final CustomerApiMapperV2 customerApiMapper;

    public CustomerQueryResourceV2(
            GetAllCustomersUseCase getAllCustomersUseCase,
            GetLoanApplicationsByCustomerUseCase getLoanApplicationsByCustomerUseCase,
            GetCustomerByIdUseCase getCustomerByIdUseCase,
            SearchCustomersUseCase searchCustomersByNameUseCase,
            GetCustomerLoanApplicationsUseCase getCustomerLoanApplicationsUseCase, CustomerApiMapperV2 customerApiMapper
    ) {
        this.getAllCustomersUseCase = getAllCustomersUseCase;
        this.getCustomerByIdUseCase = getCustomerByIdUseCase;
        this.searchCustomersByNameUseCase = searchCustomersByNameUseCase;
        this.getCustomerLoanApplicationsUseCase = getCustomerLoanApplicationsUseCase;
        this.customerApiMapper = customerApiMapper;
    }

    /**
     * GET /customers : Get all customers
     * Return a list with all customers.
     *
     * @return List of customers retrieved (status code 200)
     * or Insufficient permissions to get customer (status code 403)
     * or Error when getting customers (status code 500)
     */
    public ResponseEntity<List<CustomerResponse>> getAllCustomers() {
        List<CustomerResponse> response = getAllCustomersUseCase
                .getAllCustomers()
                .stream()
                .map(customerApiMapper::mapToCustomerResponse)
                .toList();

        if (response.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(response);
    }

    /**
     * GET /customers/{customerId} : Get customer by id
     * Return a customer based on a given id
     *
     * @param customerId The customer id (required)
     * @return Customer found (status code 200)
     * or Insufficient permissions to get customer (status code 403)
     * or No customer found (status code 404)
     * or Error when retrieving customer (status code 500)
     */
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable UUID customerId) {
        CustomerResult customer = getCustomerByIdUseCase.getCustomerById(customerId);
        return ResponseEntity.ok(customerApiMapper.mapToCustomerResponse(customer));
    }

    /**
     * GET /customers/{customerId}/hateoas : Get customer by with hahteoas links
     * Return a customer based on a given id
     *
     * @param customerId The customer id (required)
     * @return Customer found (status code 200)
     * or Insufficient permissions to get customer (status code 403)
     * or No customer found (status code 404)
     * or Error when retrieving customer (status code 500)
     */
    @Override
    public ResponseEntity<CustomerResourceModel> getCustomerByIdWithHateoas(UUID customerId) {
        CustomerResult customer = getCustomerByIdUseCase.getCustomerById(customerId);
        CustomerResponse response = customerApiMapper.mapToCustomerResponse(customer);

        EntityModel<CustomerResponse> entityModel = EntityModel.of(response,
                linkTo(methodOn(CustomerQueryResourceV2.class)
                        .getCustomerByIdWithHateoas(customerId))
                        .withSelfRel(),

                linkTo(methodOn(CustomerQueryResourceV2.class)
                        .getLoanApplicationsByCustomer(customerId))
                        .withRel("loanApplications")
        );

        return ResponseEntity.ok(customerApiMapper.mapToCustomerResourceModel(entityModel));

    }

    /**
     * GET /customers/{customerId}/loan-applications : Get loan applications by customer id
     * Return a list of loan applications for a given customer id
     *
     * @param customerId The customer id (required)
     * @return Loan applications found (status code 200)
     * or Insufficient permissions to get loan applications (status code 403)
     * or Customer not found (status code 404)
     * or Error when retrieving loan applications (status code 500)
     */
    @Override
    public ResponseEntity<List<LoanApplicationDetailedResponse>> getLoanApplicationsByCustomer(UUID customerId) {
        List<LoanApplicationDetailedResult> loanApplications = getCustomerLoanApplicationsUseCase
                .getCustomerLoanApplications(customerId);

        List<LoanApplicationDetailedResponse> response = loanApplications
                .stream()
                .map(customerApiMapper::mapToLoanApplicationDetailedResponse)
                .toList();

        return ResponseEntity.ok(response);
    }


    /**
     * GET /customers/search : Search paged customers with filters
     * Return a paginated list of customers filtered by name.
     *
     * @param name      Name to search (firstName or lastName) (optional)
     * @param email     Email to search (optional)
     * @param city      City filter (optional)
     * @param state     State filter (optional)
     * @param country   Country filter (optional)
     * @param minIncome Minimum monthly income (optional)
     * @param maxIncome Maximum monthly income (optional)
     * @param page      Page number (starting from 0) (optional, default to 0)
     * @param size      Page size (optional, default to 10)
     * @return Customers found (status code 200)
     * or Invalid search parameters (status code 400)
     * or Internal server error (status code 500)
     */
    @Override
    public ResponseEntity<PagedCustomerResponse> searchCustomersByName(
            String name,
            String email,
            String city,
            String state,
            String country,
            BigDecimal minIncome,
            BigDecimal maxIncome,
            Integer page,
            Integer size) {

        PagedRequest pagedRequest = new PagedRequest(
                page != null ? page : 0,
                size != null ? size : 10
        );

        PagedResult<CustomerResult> pagedCustomers = searchCustomersByNameUseCase.searchCustomers(
                name,
                email,
                city,
                state,
                country,
                minIncome,
                maxIncome,
                pagedRequest
        );

        PagedResult<CustomerResponse> pagedCustomerResponse = customerApiMapper
                .mapToPagedResultCustomerResponse(pagedCustomers);

        PagedCustomerResponse apiResponse = mapToPagedCustomerResponse(pagedCustomerResponse);

        return ResponseEntity.ok(apiResponse);
    }


    private PagedCustomerResponse mapToPagedCustomerResponse(PagedResult<CustomerResponse> pagedResult) {
        PagedCustomerResponse response = new PagedCustomerResponse();

        response.setContent(pagedResult.getContent());
        response.setPageNumber(pagedResult.getPageNumber());
        response.setPageSize(pagedResult.getPageSize());
        response.setTotalElements(pagedResult.getTotalElements());
        response.setTotalPages(pagedResult.getTotalPages());
        response.setHasNext(pagedResult.hasNext());
        response.setHasPrevious(pagedResult.hasPrevious());

        return response;
    }


}
