package com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v1.customer;

import com.iogui.apps.loans.evaluation.application.common.pagination.PagedResult;
import com.iogui.apps.loans.evaluation.application.dto.commands.CustomerCommand;
import com.iogui.apps.loans.evaluation.application.dto.commands.FinancialProfileCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.*;
import com.iogui.apps.loans.evaluation.model.v1.*;
import org.springframework.beans.BeanUtils;
import org.springframework.hateoas.EntityModel;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

public class CustomerApiMapperImpl implements CustomerApiMapper {
    @Override
    public CustomerResponse mapToCustomerResponse(CustomerResult customerResult) {
        return new CustomerResponse()
                .id(customerResult.id())
                .firstName(customerResult.firstName())
                .lastName(customerResult.lastName())
                .email(customerResult.email())
                .phoneNumber(customerResult.phoneNumber())
                .street(customerResult.street())
                .city(customerResult.city())
                .state(customerResult.state())
                .zipCode(customerResult.zipCode())
                .country(customerResult.country())
                .monthlyIncome(customerResult.monthlyIncome())
                .monthlyExpenses(customerResult.monthlyExpenses())
                .existingDebt(customerResult.existingDebt())
                .yearsOfEmployment(customerResult.yearsOfEmployment())
                .debtToIncomeRatio(customerResult.debtToIncomeRatio()
                );
    }

    @Override
    public LoanApplicationDetailedResponse mapToLoanApplicationDetailedResponse(
            LoanApplicationDetailedResult result) {
        return new LoanApplicationDetailedResponse()
                .id(result.id())
                .customerId(result.customerId())
                .requestedAmount(result.requestedAmount())
                .loanType(result.loanType())
                .purpose(result.purpose())
                .status(result.status())
                .submittedAt(result.submittedAt())
                .riskAssessments(
                        result.riskAssessments()
                                .stream()
                                .map(this::mapToRiskAssessmentResponse)
                                .toList())
                .decisions(result.decisions()
                        .stream()
                        .map(this::mapToDecisionResponse)
                        .toList())
                .loanOffers(result.loanOffers()
                        .stream()
                        .map(this::mapToLoanOfferResponse)
                        .toList());
    }

    @Override
    public PagedResult<CustomerResponse> mapToPagedResultCustomerResponse(PagedResult<CustomerResult> result) {
        return new PagedResult<CustomerResponse>(
                result.getContent()
                        .stream()
                        .map(this::mapToCustomerResponse)
                        .toList(),
                result.getPageNumber(),
                result.getPageSize(),
                result.getTotalElements()
        );
    }

    @Override
    public CustomerCommand mapToCustomerCommand(CustomerRequest request) {
        return new CustomerCommand(
                request.getId(),
                request.getFirstName(),
                request.getLastName(),
                request.getEmail(),
                request.getPhoneNumber(),
                request.getStreet(),
                request.getCity(),
                request.getState(),
                request.getZipCode(),
                request.getCountry(),
                request.getMonthlyIncome(),
                request.getMonthlyExpenses(),
                request.getExistingDebt(),
                request.getYearsOfEmployment(),
                request.getDebtToIncomeRatio()
        );
    }

    @Override
    public FinancialProfileCommand mapToFinancialProfileCommand(FinancialProfileRequest request) {
        return new FinancialProfileCommand(
                request.getMonthlyIncome(),
                request.getMonthlyExpenses(),
                request.getExistingDebt(),
                request.getYearsOfEmployment(),
                request.getDebtToIncomeRatio()
        );
    }

    private RiskAssessmentResponse mapToRiskAssessmentResponse(RiskAssessmentResult result) {
        return new RiskAssessmentResponse()
                .creditScore(result.creditScore())
                .riskLevel(result.riskLevel())
                .isEligible(result.isEligible())
                .assessedAt(result.assessedAt()
                );

    }

    private DecisionResponse mapToDecisionResponse(DecisionResult result) {
        return new DecisionResponse()
                .id(result.id())
                .decisionType(DecisionResponse.DecisionTypeEnum.valueOf(result.decisionType()))
                .notes(result.notes())
                .decidedBy(result.decidedBy())
                .decidedAt(result.decidedAt()
                );
    }

    private LoanOfferResponse mapToLoanOfferResponse(LoanOfferResult result) {
        return new LoanOfferResponse()
                .offeredAmount(result.offeredAmount())
                .interestRate(result.interestRate())
                .termMonths(result.termMonths())
                .status(result.status()
                );
    }

    @Override
    public CustomerResourceModel mapToCustomerResourceModel(
            EntityModel<CustomerResponse> entityModel) {

        CustomerResponse content = entityModel.getContent();

        CustomerResourceModel model = new CustomerResourceModel();
        BeanUtils.copyProperties(content, model);

        Map<String, Link> links = new HashMap<>();
        entityModel.getLinks().forEach(hateoasLink -> {
            Link link = new Link();
            link.setHref(URI.create(hateoasLink.getHref()));
            link.setTemplated(hateoasLink.isTemplated());
            links.put(hateoasLink.getRel().value(), link);
        });
        model.setLinks(links);

        return model;

    }

}
