package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.repositories.loanApplication;

import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.CustomerEntity;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.LoanApplicationEntity;
import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.filters.LoanApplicationSearchFilter;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LoanApplicationCustomRepositoryImpl implements LoanApplicationCustomRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public List<LoanApplicationEntity> searchWithCriteria(LoanApplicationSearchFilter filter) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<LoanApplicationEntity> cq = cb.createQuery(LoanApplicationEntity.class);
        Root<LoanApplicationEntity> loanAppRoot = cq.from(LoanApplicationEntity.class);


        Join<LoanApplicationEntity, CustomerEntity> customer = loanAppRoot.join("customer", JoinType.INNER);
        List<Predicate> predicates = new ArrayList<>();

        if (filter.getStatus() != null) {
            predicates.add(cb.equal(loanAppRoot.get("status"), filter.getStatus()));
        }

        if (filter.getCustomerName() != null) {
            String name = "%" + filter.getCustomerName().toLowerCase() + "%";
            Predicate firstNameLike = cb.like(cb.lower(customer.get("firstName")), name);
            Predicate lastNameLike = cb.like(cb.lower(customer.get("lastName")), name);
            predicates.add(cb.or(firstNameLike, lastNameLike));
        }

        if (filter.getMinAmount() != null) {
            predicates.add(cb.greaterThanOrEqualTo(loanAppRoot.get("requestedAmount"), filter.getMinAmount()));
        }

        if (filter.getMaxAmount() != null) {
            predicates.add(cb.lessThanOrEqualTo(loanAppRoot.get("requestedAmount"), filter.getMaxAmount()));
        }

        if (filter.getSubmittedAfter() != null) {
            predicates.add(cb.greaterThanOrEqualTo(loanAppRoot.get("submittedAt"), filter.getSubmittedAfter()));
        }

        cq.where(predicates.toArray(new Predicate[0]));
        cq.orderBy(cb.desc(loanAppRoot.get("submittedAt")));

        return em.createQuery(cq).getResultList();

    }
}
