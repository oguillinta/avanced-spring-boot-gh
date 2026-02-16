package com.iogui.apps.loans.evaluation.application.mappers.loan;

import com.iogui.apps.loans.evaluation.application.dto.commands.DecideOnLoanApplicationCommand;
import com.iogui.apps.loans.evaluation.application.dto.results.*;
import com.iogui.apps.loans.evaluation.domain.entities.Decision;
import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;
import com.iogui.apps.loans.evaluation.domain.entities.LoanApplicationOffer;
import com.iogui.apps.loans.evaluation.domain.entities.RiskAssessment;
import com.iogui.apps.loans.evaluation.domain.vo.DecisionType;
import com.iogui.apps.loans.evaluation.domain.vo.Money;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.stream.Collectors;

public class LoanAppMapperImpl implements LoanAppMapper {
    @Override
    public LoanApplicationResult mapToLoanApplicationResponse(LoanApplication loanApplication) {
       return new LoanApplicationResult(
               loanApplication.getLoanApplicationId(),
               loanApplication.getCustomerId(),
               loanApplication.getRequestedAmount().getAmount(),
               loanApplication.getType().toString(),
               loanApplication.getPurpose(),
               loanApplication.getStatus().toString(),
               loanApplication.getSubmittedAt().toString()
       );
    }

    @Override
    public LoanApplicationDetailedResult mapToLoanApplicationDetailedResponse(LoanApplication loanApplication) {
        return new LoanApplicationDetailedResult(
                loanApplication.getLoanApplicationId(),
                loanApplication.getCustomerId(),
                loanApplication.getRequestedAmount().getAmount(),
                loanApplication.getType().value(),
                loanApplication.getPurpose(),
                loanApplication.getStatus().value(),
                loanApplication.getSubmittedAt().atOffset(ZoneOffset.UTC),
                loanApplication.getRiskAssessments().stream()
                        .map(this::toRiskAssessmentResponse)
                        .collect(Collectors.toList()),
                loanApplication.getLoanDecisions().stream()
                        .map(this::toDecisionResponse)
                        .collect(Collectors.toList()),
                loanApplication.getLoanOffers().stream()
                        .map(this::toLoanOfferResponse)
                        .collect(Collectors.toList())
        );
    }

    @Override
    public Decision mapToDecisionDomain(DecideOnLoanApplicationCommand request) {
        return new Decision(
                DecisionType.valueOf(request.decisionType()),
                request.notes(),
                request.decidedBy(),
                LocalDateTime.now(),
                Money.usd(request.approvedAmount())
        );
    }

    @Override
    public RiskAssessmentResult mapToRiskAssessmentResult(RiskAssessment riskAssessment) {
        return new RiskAssessmentResult(
                riskAssessment.getCreditScore(),
                riskAssessment.getRiskLevel().value(),
                riskAssessment.isEligible(),
                OffsetDateTime.of(riskAssessment.getAssessedAt(), ZoneOffset.UTC)
        );
    }

    @Override
    public LoanOfferResult mapToLoanOfferResult(LoanApplicationOffer loanApplicationOffer) {
        return new LoanOfferResult(
                loanApplicationOffer.getOfferedAmount(),
                loanApplicationOffer.getInterestRate(),
                loanApplicationOffer.getTermMonths(),
                loanApplicationOffer.getStatus().value()
        );
    }

    private RiskAssessmentResult toRiskAssessmentResponse(RiskAssessment riskAssessment) {
        return new RiskAssessmentResult(
                riskAssessment.getCreditScore(),
                riskAssessment.getRiskLevel().value(),
                riskAssessment.isEligible(),
                riskAssessment.getAssessedAt().atOffset(ZoneOffset.UTC)
        );
    }

    private DecisionResult toDecisionResponse(Decision decision) {
        return new DecisionResult(
                decision.getId().toString(),
                decision.getType().value(),
                decision.getNotes(),
                decision.getDecidedBy(),
                decision.getDecidedAt().atOffset(ZoneOffset.UTC)
        );
    }

    private LoanOfferResult toLoanOfferResponse(LoanApplicationOffer loanOffer) {
        return new LoanOfferResult(
                loanOffer.getOfferedAmount(),
                loanOffer.getInterestRate(),
                loanOffer.getTermMonths(),
                loanOffer.getStatus().value()
        );
    }
}

