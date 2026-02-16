package com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v1.customer;

import com.iogui.apps.loans.evaluation.application.common.pagination.PagedResult;
import com.iogui.apps.loans.evaluation.application.dto.commands.CustomerCommand;
import com.iogui.apps.loans.evaluation.application.dto.commands.FinancialProfileCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.CustomerResult;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationDetailedResult;
import com.iogui.apps.loans.evaluation.model.v1.*;
import org.springframework.hateoas.EntityModel;

public interface CustomerApiMapper {
    CustomerResponse mapToCustomerResponse(CustomerResult customerResult);
    LoanApplicationDetailedResponse mapToLoanApplicationDetailedResponse(
            LoanApplicationDetailedResult result);
    PagedResult<CustomerResponse> mapToPagedResultCustomerResponse(PagedResult<CustomerResult> result);
    CustomerCommand mapToCustomerCommand(CustomerRequest request);
    FinancialProfileCommand mapToFinancialProfileCommand(FinancialProfileRequest request);
    CustomerResourceModel mapToCustomerResourceModel(EntityModel<CustomerResponse> entityModel);

}
