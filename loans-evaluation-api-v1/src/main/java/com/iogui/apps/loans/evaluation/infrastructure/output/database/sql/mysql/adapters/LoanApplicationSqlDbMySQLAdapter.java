package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.adapters;

import com.iogui.apps.loans.evaluation.application.ports.output.LoanApplicationOutputPort;
import com.iogui.apps.loans.evaluation.domain.aggregate.LoanApplication;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.LoanApplicationEntity;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.mappers.loan.LoanMySQLMapper;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.repositories.loanApplication.LoanApplicationCustomRepository;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.repositories.loanApplication.LoanApplicationJpaRepository;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.filters.LoanApplicationSearchFilter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class LoanApplicationSqlDbMySQLAdapter implements LoanApplicationOutputPort {
    private final LoanApplicationJpaRepository loanApplicationRepository;
    private final LoanApplicationCustomRepository loanApplicationCustomRepository;
    private final LoanMySQLMapper loanMySQLMapper;

    public LoanApplicationSqlDbMySQLAdapter(
            LoanApplicationJpaRepository loanApplicationRepository,
            LoanApplicationCustomRepository loanApplicationCustomRepository,
            LoanMySQLMapper loanMySQLMapper) {
        this.loanApplicationRepository = loanApplicationRepository;
        this.loanApplicationCustomRepository = loanApplicationCustomRepository;
        this.loanMySQLMapper = loanMySQLMapper;
    }

    @Override
    public Optional<LoanApplication> getLoanApplicationById(UUID id) {
        Optional<LoanApplicationEntity> loanApplicationDb = loanApplicationRepository.findById(id);

        if (loanApplicationDb.isPresent()) {
            LoanApplication loanApplication = loanMySQLMapper.mapToLoanApplicationDomain(loanApplicationDb.get());
            return Optional.of(loanApplication);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public LoanApplication save(LoanApplication loanApplication) {
        LoanApplicationEntity loanApplicationEntity = loanMySQLMapper.mapToLoanApplicationEntity(loanApplication);
        return loanMySQLMapper.mapToLoanApplicationDomain(loanApplicationRepository.save(loanApplicationEntity));
    }

    @Override
    public List<LoanApplication> searchLoanApplications(
            String status,
            UUID customerId,
            String customerName,
            BigDecimal minAmount,
            BigDecimal maxAmount,
            LocalDateTime submittedAfter,
            LocalDateTime submittedBefore) {

        LoanApplicationSearchFilter filter = new LoanApplicationSearchFilter();
        filter.setStatus(status);
        filter.setCustomerId(customerId);
        filter.setCustomerName(customerName);
        filter.setMinAmount(minAmount);
        filter.setMaxAmount(maxAmount);
        filter.setSubmittedAfter(submittedAfter);
        filter.setSubmittedBefore(submittedBefore);

        List<LoanApplicationEntity> entities = loanApplicationCustomRepository.searchWithCriteria(filter);

        return entities.stream()
                .map(loanMySQLMapper::mapToLoanApplicationDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<LoanApplication> getLoanApplicationsByCustomer(UUID customerId) {
        return loanApplicationRepository.findByCustomerIdWithDetails(customerId)
                .stream()
                .map(loanMySQLMapper::mapToLoanApplicationDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<LoanApplication> getLoanApplicationsByStatus(String status) {
        return loanApplicationRepository.findByStatus(status)
                .stream()
                .map(loanMySQLMapper::mapToLoanApplicationDomain)
                .collect(Collectors.toList());
    }
}
