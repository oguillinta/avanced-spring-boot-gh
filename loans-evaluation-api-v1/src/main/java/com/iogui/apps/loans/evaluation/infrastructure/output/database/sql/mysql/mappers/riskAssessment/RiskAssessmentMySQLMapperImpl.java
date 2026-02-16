package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.mappers.riskAssessment;

public class RiskAssessmentMySQLMapperImpl implements RiskAssessmentMySQLMapper{
    /*@Override
    public RiskAssessmentEntity mapToRiskAssessmentEntity(RiskAssessment domain) {
        return new RiskAssessmentEntity(
                domain.getId(),
                domain.getModelVersion(),
                domain.getCreditScore(),
                domain.isEligible(),
                domain.getRiskLevel().value(),
                new BigDecimal(2.0),
                domain.getDebtToIncome(),
                domain.getRiskFlags(),
                domain.getAssessmentNotes(),
                domain.getAssessedAt(),
                domain.assessedBy
        );
    }

    @Override
    public RiskAssessment mapToRiskAssessment(RiskAssessmentEntity entity) {
        return new RiskAssessment(
                entity.getModelVersion(),
                entity.getCreditScore(),
                RiskLevel.valueOf(entity.getRiskLevel()),
                entity.getDebtToIncome(),
                entity.isEligible(),
                entity.getRiskFlags(),
                entity.getAssessmentNotes(),
                entity.getAssessedBy()
        );
    }*/
}
