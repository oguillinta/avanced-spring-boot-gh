package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.repositories.riskAssessment;

import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.RiskAssessmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RiskAssessmentJpaRepository extends JpaRepository<RiskAssessmentEntity, Integer> {
}
