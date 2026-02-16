package com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.resources.v1.loan;


import com.iogui.apps.loans.evaluation.api.v1.LoanApplicationsQueryApi;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;
import com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v1.loan.LoanApiMapper;
import com.iogui.apps.loans.evaluation.model.v1.LoanApplicationResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.iogui.apps.loans.evaluation.application.ports.input.loan.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import static com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.constants.ApiConstants.BASE_API_URL_V1;

@RestController
@RequestMapping(BASE_API_URL_V1)
public class LoanApplicationQueryResource implements LoanApplicationsQueryApi {
    private final GetLoanApplicationsByStatusUseCase getLoanApplicationsByStatusUseCase;
    private final GetLoanApplicationByIdUseCase getLoanApplicationByIdUseCase;
    private final SearchLoanApplicationsUseCase searchLoanApplicationsUseCase;
    private final LoanApiMapper loanApiMapper;

    public LoanApplicationQueryResource(
            GetLoanApplicationsByStatusUseCase getLoanApplicationsByStatusUseCase,
            GetLoanApplicationByIdUseCase getLoanApplicationByIdUseCase,
            SearchLoanApplicationsUseCase searchLoanApplicationsUseCase,
            LoanApiMapper loanApiMapper) {
        this.getLoanApplicationsByStatusUseCase = getLoanApplicationsByStatusUseCase;
        this.getLoanApplicationByIdUseCase = getLoanApplicationByIdUseCase;
        this.searchLoanApplicationsUseCase = searchLoanApplicationsUseCase;
        this.loanApiMapper = loanApiMapper;
    }

    /**
     * GET /loan-applications/{loanApplicationId} : Get loan application by id
     * Return a loan application based on a given id
     *
     * @param loanApplicationId The loan application id (required)
     * @return Loan application found (status code 200)
     * or Insufficient permissions to get loan application (status code 403)
     * or No loan application found (status code 404)
     * or Error when retrieving loan application (status code 500)
     */
    @Override
    public ResponseEntity<LoanApplicationResponse> getLoanApplicationById(UUID loanApplicationId) {
        LoanApplicationResult loanApplication = getLoanApplicationByIdUseCase.getLoanApplicationById(loanApplicationId);

        return ResponseEntity.ok(loanApiMapper.mapToLoanApplicationResponse(loanApplication));
    }

    /**
     * GET /loan-applications : Get loan applications by a given status
     * Return a list with loan applications filtered by status.
     *
     * @param status Status to filter loan applications by (required)
     * @return A list of loan applications (status code 200)
     * or Insufficient permissions to get loan applications (status code 403)
     * or Error when getting loan applications for the given criteria (status code 500)
     */
    @Override
    public ResponseEntity<List<LoanApplicationResponse>> getLoanApplicationsByStatus(String status) {
        List<LoanApplicationResult> loanApplications = getLoanApplicationsByStatusUseCase.getLoanApplicationsByStatus(status);

        List<LoanApplicationResponse> response = loanApplications
                .stream()
                .map(loanApiMapper::mapToLoanApplicationResponse)
                .toList();

        return ResponseEntity.ok(response);
    }


    /**
     * GET /loan-applications/search : Search loan applications by filter
     * Return a list with loan applications filtered by fields.
     *
     * @param status          Status to filter loan applications by (optional)
     * @param customerId      Customer ID to filter by (optional)
     * @param customerName    Customer name to search (searches firstName and lastName) (optional)
     * @param minAmount       Minimum requested amount (optional)
     * @param maxAmount       Maximum requested amount (optional)
     * @param submittedAfter  Filter applications submitted after this date (optional)
     * @param submittedBefore Filter applications submitted before this date (optional)
     * @return A list of filtered loan applications (status code 200)
     * or Insufficient permissions to get loan applications (status code 403)
     * or Error when getting loan applications for the given criteria (status code 500)
     */
    @Override
    public ResponseEntity<List<LoanApplicationResponse>> searchLoanApplications(
            String status,
            UUID customerId,
            String customerName,
            BigDecimal minAmount,
            BigDecimal maxAmount,
            OffsetDateTime submittedAfter,
            OffsetDateTime submittedBefore) {

        List<LoanApplicationResult> loanApplications = searchLoanApplicationsUseCase.searchLoanApplications(
                status,
                customerId,
                customerName,
                minAmount,
                maxAmount,
                submittedAfter.toLocalDateTime(),
                submittedBefore.toLocalDateTime()
        );

        List<LoanApplicationResponse> response = loanApplications
                .stream()
                .map(loanApiMapper::mapToLoanApplicationResponse)
                .toList();

        return ResponseEntity.ok().body(response);
    }
}
