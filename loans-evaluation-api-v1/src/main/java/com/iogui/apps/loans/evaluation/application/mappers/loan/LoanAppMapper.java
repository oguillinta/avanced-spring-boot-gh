package com.iogui.apps.loans.evaluation.application.mappers.loan;

import com.iogui.apps.loans.evaluation.application.dto.commands.DecideOnLoanApplicationCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationDetailedResult;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanOfferResult;
import com.iogui.apps.loans.evaluation.application.dto.results.RiskAssessmentResult;
import com.iogui.apps.loans.evaluation.domain.entities.Decision;
import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;
import com.iogui.apps.loans.evaluation.domain.entities.LoanApplicationOffer;
import com.iogui.apps.loans.evaluation.domain.entities.RiskAssessment;

public interface LoanAppMapper {
    LoanApplicationResult mapToLoanApplicationResponse(LoanApplication loanApplication);
    LoanApplicationDetailedResult mapToLoanApplicationDetailedResponse(LoanApplication loanApplication);
    Decision mapToDecisionDomain(DecideOnLoanApplicationCommand request);
    RiskAssessmentResult mapToRiskAssessmentResult(RiskAssessment riskAssessment);
    LoanOfferResult mapToLoanOfferResult(LoanApplicationOffer loanApplicationOffer);
}
