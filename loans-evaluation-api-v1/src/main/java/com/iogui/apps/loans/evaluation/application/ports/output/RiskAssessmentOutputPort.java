package com.iogui.apps.loans.evaluation.application.ports.output;

import com.iogui.apps.loans.evaluation.domain.aggregate.Customer;
import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;
import com.iogui.apps.loans.evaluation.domain.entities.RiskAssessment;

public interface RiskAssessmentOutputPort {
    RiskAssessment assessRisk(Customer customer, LoanApplication loanApplication);
}
