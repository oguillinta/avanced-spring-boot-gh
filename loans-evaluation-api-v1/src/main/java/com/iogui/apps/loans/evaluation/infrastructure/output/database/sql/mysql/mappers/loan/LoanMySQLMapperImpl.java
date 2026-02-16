package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.mappers.loan;

import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;
import com.iogui.apps.loans.evaluation.domain.entities.Decision;
import com.iogui.apps.loans.evaluation.domain.entities.LoanApplicationOffer;
import com.iogui.apps.loans.evaluation.domain.entities.RiskAssessment;
import com.iogui.apps.loans.evaluation.domain.vo.*;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.ApplicationOfferEntity;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.DecisionEntity;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.LoanApplicationEntity;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.RiskAssessmentEntity;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class LoanMySQLMapperImpl implements LoanMySQLMapper {
    @Override
    public LoanApplication mapToLoanApplicationDomain(LoanApplicationEntity entity) {
        if (entity == null) {
            throw new IllegalArgumentException("LoanApplicationEntity cannot be null");
        }

        // Create the loan application
        LoanApplication loanApplication = new LoanApplication(
                entity.getId(),
                entity.getCustomerId(),
                Money.of(entity.getRequestedAmount(), "USD"),
                entity.getPurpose(),
                entity.getLoanType() != null ? LoanType.valueOf(entity.getLoanType()) : LoanType.PERSONAL,
                entity.getStatus() != null ? ApplicationStatus.valueOf(entity.getStatus()) : ApplicationStatus.SUBMITTED,
                entity.getSubmittedAt()
        );

        for (RiskAssessmentEntity riskEntity : entity.getRiskAssessments()) {
            RiskAssessment risk = mapToRiskAssessmentDomain(riskEntity);
            loanApplication.getRiskAssessments().add(risk);
        }

        for (DecisionEntity decisionEntity : entity.getDecisions()) {
            Decision decision = mapToDecisionDomain(decisionEntity);
            loanApplication.getLoanDecisions().add(decision);
        }

        for (ApplicationOfferEntity offerEntity : entity.getOffers()) {
            LoanApplicationOffer offer = mapToOfferDomain(offerEntity);
            loanApplication.getLoanOffers().add(offer);
        }

        return loanApplication;
    }

    @Override
    public LoanApplicationEntity mapToLoanApplicationEntity(LoanApplication domain) {
        if (domain == null) {
            throw new IllegalArgumentException("LoanApplication domain cannot be null");
        }

        LoanApplicationEntity entity = new LoanApplicationEntity();
        if (domain.getLoanApplicationId() != null) {
            entity.setId(domain.getLoanApplicationId());
        }

        entity.setCustomerId(domain.getCustomerId());
        entity.setRequestedAmount(domain.getRequestedAmount().getAmount());
        entity.setCurrency(domain.getRequestedAmount().getCurrency().getCurrencyCode());
        entity.setPurpose(domain.getPurpose());
        entity.setLoanType(domain.getType().value());
        entity.setStatus(domain.getStatus().value());
        entity.setSubmittedAt(domain.getSubmittedAt());

        entity.getRiskAssessments().clear();

        for (RiskAssessment riskAssessment : domain.getRiskAssessments()) {
            RiskAssessmentEntity child = toEntity(riskAssessment);
            child.setLoanApplication(entity);
            entity.getRiskAssessments().add(child);

        }

        for (Decision decision : domain.getLoanDecisions()) {
            DecisionEntity child = mapToDecisionEntity(decision);
            child.setLoanApplication(entity);
            entity.getDecisions().add(child);
        }

        for (LoanApplicationOffer offer : domain.getLoanOffers()) {
            ApplicationOfferEntity child = mapToApplicationOfferEntity(offer);
            child.setLoanApplication(entity);
            entity.getOffers().add(child);
        }

        return entity;
    }

    private RiskAssessmentEntity toEntity(RiskAssessment domain) {
        RiskAssessmentEntity entity = new RiskAssessmentEntity();
        entity.modelVersion = domain.getModelVersion();
        entity.creditScore = domain.getCreditScore();
        entity.setEligible(domain.isEligible());
        entity.setRiskLevel(domain.getRiskLevel().value());
        entity.debtToIncome = domain.getDebtToIncome();
        entity.probabilityOfDefault = domain.getProbabilityOfDefault();
        entity.assessmentNotes = domain.getAssessmentNotes();
        entity.assessedAt = domain.getAssessedAt();
        entity.assessedBy = domain.getAssessedBy();
        entity.setRiskFlags(domain.getRiskFlags() != null && !domain.getRiskFlags().isEmpty() ?
                String.join(",", domain.getRiskFlags()) : null);
        return entity;
    }

    private DecisionEntity mapToDecisionEntity(Decision domain) {
        return new DecisionEntity(
                domain.getType().value(),
                domain.getNotes(),
                domain.getDecidedAt(),
                domain.getDecidedBy()
        );
    }

    private ApplicationOfferEntity mapToApplicationOfferEntity(LoanApplicationOffer loanApplicationOffer) {
        return new ApplicationOfferEntity(
                loanApplicationOffer.getId(),
                loanApplicationOffer.getOfferedAmount(),
                loanApplicationOffer.getInterestRate(),
                loanApplicationOffer.getTermMonths(),
                loanApplicationOffer.getOriginationFee(),
                loanApplicationOffer.getValidUntil(),
                loanApplicationOffer.getAcceptedAt(),
                loanApplicationOffer.getAcceptedBy(),
                loanApplicationOffer.getStatus().toString(),
                loanApplicationOffer.getRejectedAt(),
                loanApplicationOffer.getRejectedBy(),
                loanApplicationOffer.getRejectionReason(),
                loanApplicationOffer.getCreatedAt()
        );
    }

    private RiskAssessment mapToRiskAssessmentDomain(RiskAssessmentEntity entity) {
        List<String> riskFlags = entity.getRiskFlags() != null && !entity.getRiskFlags().isEmpty()
                ? Arrays.asList(entity.getRiskFlags().split(","))
                : Collections.emptyList();

        return new RiskAssessment(
                entity.getId(),
                entity.getModelVersion(),
                entity.getCreditScore(),
                RiskLevel.valueOf(entity.getRiskLevel()),
                entity.getDebtToIncome(),
                entity.isEligible(),
                entity.getProbabilityOfDefault(),
                riskFlags,
                entity.getAssessmentNotes(),
                entity.getAssessedBy()
        );
    }

    private Decision mapToDecisionDomain(DecisionEntity entity) {
        return new Decision(
                entity.getId(),
                DecisionType.valueOf(entity.getDecisionType()),
                entity.getDecisionNotes(),
                entity.getDecidedBy(),
                entity.getDecidedAt(),
                Money.of(entity.getApprovedAmount(), "USD")
        );
    }

    private LoanApplicationOffer mapToOfferDomain(ApplicationOfferEntity entity) {
        return new LoanApplicationOffer(
                entity.getId(),
                entity.getOfferedAmount(),
                entity.getInterestRate(),
                entity.getTermMonths(),
                entity.getOriginationFee(),
                entity.getValidUntil(),
                entity.getAcceptedAt(),
                entity.getAcceptedBy(),
                entity.getRejectedAt(),
                entity.getRejectedBy(),
                entity.getRejectionReason(),
                OfferStatus.valueOf(entity.getStatus()),
                entity.getCreatedAt()
        );
    }
}