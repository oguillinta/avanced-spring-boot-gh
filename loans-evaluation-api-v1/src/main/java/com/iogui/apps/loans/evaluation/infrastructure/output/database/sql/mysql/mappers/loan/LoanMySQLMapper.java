package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.mappers.loan;

import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.LoanApplicationEntity;

public interface LoanMySQLMapper {
    LoanApplication mapToLoanApplicationDomain(LoanApplicationEntity entity);
    LoanApplicationEntity mapToLoanApplicationEntity(LoanApplication domain);
}
