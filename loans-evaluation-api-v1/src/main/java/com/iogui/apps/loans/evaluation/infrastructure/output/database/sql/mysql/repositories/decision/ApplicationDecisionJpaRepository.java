package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.repositories.decision;

import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.DecisionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationDecisionJpaRepository extends JpaRepository<DecisionEntity, Integer> {
}
