package com.iogui.apps.loans.evaluation.application.ports.input.loan;

import com.iogui.apps.loans.evaluation.application.dto.results.RiskAssessmentResult;

import java.util.UUID;

@FunctionalInterface
public interface PerformRiskAssessmentUseCase {
    RiskAssessmentResult performRiskAssessment(UUID loanApplicationId);
}
