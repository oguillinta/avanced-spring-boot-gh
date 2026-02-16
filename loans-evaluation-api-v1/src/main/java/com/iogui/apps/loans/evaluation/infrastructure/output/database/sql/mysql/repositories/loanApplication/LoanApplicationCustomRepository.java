package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.repositories.loanApplication;

import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.LoanApplicationEntity;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.filters.LoanApplicationSearchFilter;

import java.util.List;

public interface LoanApplicationCustomRepository {
    List<LoanApplicationEntity> searchWithCriteria(LoanApplicationSearchFilter filter);
}
