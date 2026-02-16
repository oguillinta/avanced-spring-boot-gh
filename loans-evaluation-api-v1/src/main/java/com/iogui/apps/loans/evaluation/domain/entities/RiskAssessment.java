package com.iogui.apps.loans.evaluation.domain.entities;

import com.iogui.apps.loans.evaluation.domain.vo.RiskLevel;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class RiskAssessment {
    public Integer id;
    private String modelVersion;
    private Integer creditScore;
    private RiskLevel riskLevel;
    private BigDecimal probabilityOfDefault;
    public BigDecimal debtToIncome;
    private boolean isEligible;
    private List<String> riskFlags;
    private String assessmentNotes;
    public LocalDateTime assessedAt;
    public String assessedBy;

    public RiskAssessment(
            String modelVersion,
            Integer creditScore,
            RiskLevel riskLevel,
            BigDecimal debtToIncome,
            boolean isEligible,
            List<String> riskFlags,
            String assessmentNotes,
            String assessedBy) {
        this.modelVersion = modelVersion;
        this.creditScore = creditScore;
        this.isEligible = isEligible;
        this.debtToIncome = debtToIncome;
        this.riskLevel = riskLevel;
        this.riskFlags = riskFlags;
        this.assessmentNotes = assessmentNotes;
        this.assessedAt = LocalDateTime.now();
        this.assessedBy = assessedBy;
    }

    public RiskAssessment(
            Integer id,
            String modelVersion,
            Integer creditScore,
            RiskLevel riskLevel,
            BigDecimal debtToIncome,
            boolean isEligible,
            BigDecimal probabilityOfDefault,
            List<String> riskFlags,
            String assessmentNotes,
            String assessedBy) {
        this.id = id;
        this.modelVersion = modelVersion;
        this.creditScore = creditScore;
        this.riskLevel = riskLevel;
        this.debtToIncome = debtToIncome;
        this.isEligible = isEligible;
        this.probabilityOfDefault = probabilityOfDefault;
        this.riskFlags = riskFlags;
        this.assessmentNotes = assessmentNotes;
        this.assessedAt = LocalDateTime.now();
        this.assessedBy = assessedBy;
    }

    public String getModelVersion() {
        return modelVersion;
    }

    public boolean hasFlag(String flag) {
        return riskFlags.contains(flag);
    }

    public Integer getId() {
        return id;
    }

    public Integer getCreditScore() {
        return creditScore;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    public BigDecimal getDebtToIncome() {
        return debtToIncome;
    }

    public boolean isEligible() {
        return isEligible;
    }

    public List<String> getRiskFlags() {
        return riskFlags;
    }

    public LocalDateTime getAssessedAt() {
        return assessedAt;
    }

    public String getAssessedBy() {
        return assessedBy;
    }

    public String getAssessmentNotes() {
        return assessmentNotes;
    }

    public BigDecimal getProbabilityOfDefault() {
        return probabilityOfDefault;
    }

    public void setProbabilityOfDefault(BigDecimal probabilityOfDefault) {
        this.probabilityOfDefault = probabilityOfDefault;
    }
}
