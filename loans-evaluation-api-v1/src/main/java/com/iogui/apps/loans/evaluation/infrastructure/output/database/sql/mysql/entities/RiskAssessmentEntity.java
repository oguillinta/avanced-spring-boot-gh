package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "risk_assessments")
public class RiskAssessmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;

    @Column(name = "model_version")
    public String modelVersion;

    @Column(name = "credit_score")
    public int creditScore;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="loan_application_id", nullable = false, columnDefinition = "BINARY(16)")
    private LoanApplicationEntity loanApplication;

    @Column(name="is_eligible")
    private boolean isEligible;

    @Column(name="risk_level")
    private String riskLevel;

    @Column(name="debt_to_income")
    public BigDecimal debtToIncome;

    @Column(name="probability_of_default")
    public BigDecimal probabilityOfDefault;

    @Column(name="risk_flags")
    public String riskFlags;

    @Column(name="assessment_notes")
    public String assessmentNotes;

    @Column(name="assessed_at")
    public LocalDateTime assessedAt;

    @Column(name="assessed_by")
    public String assessedBy;

    public RiskAssessmentEntity() {}

    public RiskAssessmentEntity(
            int id,
            String modelVersion,
            int creditScore,
            boolean isEligible,
            String riskLevel,
            BigDecimal probabilityOfDefault,
            BigDecimal debtToIncome,
            String riskFlags,
            String assessmentNotes,
            LocalDateTime assessedAt,
            String assessedBy) {
        this.id = id;
        this.modelVersion = modelVersion;
        this.creditScore = creditScore;
        this.isEligible = isEligible;
        this.riskLevel = riskLevel;
        this.probabilityOfDefault = probabilityOfDefault;
        this.debtToIncome = debtToIncome;
        this.riskFlags = riskFlags;
        this.assessmentNotes = assessmentNotes;
        this.assessedAt = assessedAt;
        this.assessedBy = assessedBy;
    }

    public int getId() {
        return id;
    }

    public String getModelVersion() {
        return modelVersion;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public BigDecimal getDebtToIncome() {
        return debtToIncome;
    }

    public BigDecimal getProbabilityOfDefault() {
        return probabilityOfDefault;
    }

    public String getRiskFlags() {
        return riskFlags;
    }

    public LocalDateTime getAssessedAt() {
        return assessedAt;
    }

    public String getAssessmentNotes() {
        return assessmentNotes;
    }

    public String getAssessedBy() {
        return assessedBy;
    }

    public boolean isEligible() {
        return isEligible;
    }

    public LoanApplicationEntity getLoanApplication() {
        return loanApplication;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setLoanApplication(LoanApplicationEntity loanApplication) {
        this.loanApplication = loanApplication;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public void setEligible(boolean eligible) {
        isEligible = eligible;
    }

    public void setRiskFlags(String riskFlags) {
        this.riskFlags = riskFlags;
    }


}
