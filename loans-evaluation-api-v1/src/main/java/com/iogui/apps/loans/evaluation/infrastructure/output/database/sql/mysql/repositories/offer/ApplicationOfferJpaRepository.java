package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.repositories.offer;

import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.ApplicationOfferEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationOfferJpaRepository extends JpaRepository<ApplicationOfferEntity, Integer> {
}
