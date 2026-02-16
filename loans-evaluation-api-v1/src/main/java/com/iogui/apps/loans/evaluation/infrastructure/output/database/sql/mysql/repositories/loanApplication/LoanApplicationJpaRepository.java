package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.repositories.loanApplication;

import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.LoanApplicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface LoanApplicationJpaRepository extends JpaRepository<LoanApplicationEntity, UUID> {
    List<LoanApplicationEntity> findByCustomerId(UUID id);
    List<LoanApplicationEntity> findByStatus(String status);

    @Query("""
    SELECT DISTINCT la FROM LoanApplicationEntity la
    LEFT JOIN FETCH la.riskAssessments
    LEFT JOIN FETCH la.decisions
    LEFT JOIN FETCH la.offers
    WHERE la.customerId = :customerId
    """)
    List<LoanApplicationEntity> findByCustomerIdWithDetails(@Param("customerId") UUID customerId);

}
