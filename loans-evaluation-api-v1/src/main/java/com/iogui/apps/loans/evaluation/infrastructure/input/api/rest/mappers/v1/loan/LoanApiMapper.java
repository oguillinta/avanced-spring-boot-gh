package com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v1.loan;

import com.iogui.apps.loans.evaluation.application.dto.commands.*;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanOfferResult;
import com.iogui.apps.loans.evaluation.application.dto.results.RiskAssessmentResult;
import com.iogui.apps.loans.evaluation.model.v1.*;
import org.springframework.hateoas.EntityModel;

public interface LoanApiMapper {
    LoanApplicationResponse mapToLoanApplicationResponse(LoanApplicationResult result);
    LoanApplicationOfferCommand mapToLoanApplicationOfferCommand(LoanApplicationOfferRequest request);
    RejectLoanOfferCommand mapToRejectLoanOfferCommand(RejectLoanOfferRequest request);
    LoanApplicationCommand mapToLoanApplicationCommand(LoanApplicationRequest request);
    AcceptLoanOfferCommand mapToAcceptLoanOfferCommand(AcceptLoanOfferRequest request);
    DecideOnLoanApplicationCommand mapToDecideOnLoanApplicationCommand(DecideOnLoanApplicationRequest request);
    LoanApplicationResourceModel mapToLoanApplicationResourceModel(EntityModel<LoanApplicationResponse> entityModel);
    RiskAssessmentResponse mapToRiskAssessmentResponse(RiskAssessmentResult riskAssessmentResult);
    LoanOfferResponse mapToLoanOfferResponse(LoanOfferResult loanOfferResult);
    RiskAssessmentResourceModel mapToRiskAssessmentResourceModel(EntityModel<RiskAssessmentResponse> entityModel);
    LoanOfferResourceModel mapToLoanOfferResourceModel(EntityModel<LoanOfferResponse> entityModel);
}
