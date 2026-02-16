package com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v1.loan;

import com.iogui.apps.loans.evaluation.application.dto.commands.*;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanOfferResult;
import com.iogui.apps.loans.evaluation.application.dto.results.RiskAssessmentResult;
import com.iogui.apps.loans.evaluation.model.v1.*;
import org.springframework.beans.BeanUtils;
import org.springframework.hateoas.EntityModel;

import java.math.BigDecimal;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

public class LoanApiMapperImpl implements LoanApiMapper{
    @Override
    public LoanApplicationResponse mapToLoanApplicationResponse(LoanApplicationResult result) {
        return new LoanApplicationResponse()
                .id(result.id())
                .customerId(result.customerId())
                .requestedAmount(result.requestedAmount())
                .loanType(result.loanType())
                .purpose(result.purpose())
                .status(result.status())
                .submittedAt(result.submittedAt());
    }

    @Override
    public LoanApplicationOfferCommand mapToLoanApplicationOfferCommand(LoanApplicationOfferRequest request) {
        return new LoanApplicationOfferCommand(
                request.getOfferedAmount(),
                request.getInterestRate(),
                request.getTermMonths(),
                request.getOriginationFee(),
                request.getValidUntil(),
                request.getAcceptedAt(),
                request.getAcceptedBy(),
                request.getStatus()
        );
    }

    @Override
    public RejectLoanOfferCommand mapToRejectLoanOfferCommand(RejectLoanOfferRequest request) {
        return new RejectLoanOfferCommand(
                request.getCustomerId(),
                request.getReason()
        );
    }

    @Override
    public LoanApplicationCommand mapToLoanApplicationCommand(LoanApplicationRequest request) {
        return new LoanApplicationCommand(
                request.getCustomerId(),
                request.getRequestedAmount(),
                request.getLoanType(),
                request.getPurpose()
        );
    }

    @Override
    public AcceptLoanOfferCommand mapToAcceptLoanOfferCommand(AcceptLoanOfferRequest request) {
        return new AcceptLoanOfferCommand(
                request.getCustomerId()
        );
    }

    @Override
    public DecideOnLoanApplicationCommand mapToDecideOnLoanApplicationCommand(DecideOnLoanApplicationRequest request) {
        return new DecideOnLoanApplicationCommand(
                request.getDecisionType().getValue(),
                request.getNotes(),
                request.getDecidedBy(),
                request.getApprovedAmount().getAmount()
        );
    }

    @Override
    public LoanApplicationResourceModel mapToLoanApplicationResourceModel(
            EntityModel<LoanApplicationResponse> entityModel) {

        LoanApplicationResponse content = entityModel.getContent();

        LoanApplicationResourceModel model = new LoanApplicationResourceModel();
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

    @Override
    public RiskAssessmentResponse mapToRiskAssessmentResponse(RiskAssessmentResult riskAssessmentResult) {
        return new RiskAssessmentResponse()
                .creditScore(riskAssessmentResult.creditScore())
                .riskLevel(riskAssessmentResult.riskLevel())
                .isEligible(riskAssessmentResult.isEligible())
                .assessedAt(riskAssessmentResult.assessedAt());
    }

    @Override
    public LoanOfferResponse mapToLoanOfferResponse(LoanOfferResult loanOfferResult) {
        return new LoanOfferResponse()
                .offeredAmount(loanOfferResult.offeredAmount())
                .interestRate(loanOfferResult.interestRate())
                .termMonths(loanOfferResult.termMonths())
                .status(loanOfferResult.status());
    }


    @Override
    public RiskAssessmentResourceModel mapToRiskAssessmentResourceModel(EntityModel<RiskAssessmentResponse> entityModel) {
        RiskAssessmentResponse content = entityModel.getContent();

        RiskAssessmentResourceModel model = new RiskAssessmentResourceModel();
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

    @Override
    public LoanOfferResourceModel mapToLoanOfferResourceModel(EntityModel<LoanOfferResponse> entityModel) {
        LoanOfferResponse content = entityModel.getContent();

        LoanOfferResourceModel model = new LoanOfferResourceModel();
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