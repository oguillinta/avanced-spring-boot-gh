package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.specifications;

import com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities.CustomerEntity;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class CustomerSpecifications {
    public static Specification<CustomerEntity> nameContains(String name) {
        return (root, query, criteriaBuilder) -> {
            if (name == null || name.isBlank()) {
                return criteriaBuilder.conjunction();
            }
            String pattern = "%" + name.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(
                            criteriaBuilder.lower(root.get("firstName")),
                            pattern
                    ),
                    criteriaBuilder.like(
                            criteriaBuilder.lower(root.get("lastName")),
                            pattern
                    )
            );
        };
    }

    public static Specification<CustomerEntity> emailContains(String email) {
        return (root, query, criteriaBuilder) -> {
            if (email == null || email.isBlank()) {
                return criteriaBuilder.conjunction();
            }
            String pattern = "%" + email.toLowerCase() + "%";
            return criteriaBuilder.like(
                            criteriaBuilder.lower(root.get("email")),
                            pattern
            );
        };
    }

    public static Specification<CustomerEntity> hasCity(String city) {
        return (root, query, criteriaBuilder) -> {
            if (city == null || city.isBlank()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("city"), city);
        };
    }

    public static Specification<CustomerEntity> hasState(String state) {
        return (root, query, criteriaBuilder) -> {
            if (state == null || state.isBlank()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("state"), state);
        };
    }

    public static Specification<CustomerEntity> hasCountry(String country) {
        return (root, query, criteriaBuilder) -> {
            if (country == null || country.isBlank()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("country"), country);
        };
    }

    public static Specification<CustomerEntity> incomeGreaterThanOrEqual(BigDecimal minIncome) {
        return (root, query, criteriaBuilder) -> {
            if (minIncome == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.greaterThanOrEqualTo(
                    root.get("monthlyIncome"),
                    minIncome
            );
        };
    }

    public static Specification<CustomerEntity> incomeLessThanOrEqual(BigDecimal maxIncome) {
        return (root, query, criteriaBuilder) -> {
            if (maxIncome == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.lessThanOrEqualTo(
                    root.get("monthlyIncome"),
                    maxIncome
            );
        };
    }

    public static Specification<CustomerEntity> debtToIncomeRatioLessThan(BigDecimal maxRatio) {
        return (root, query, criteriaBuilder) -> {
            if (maxRatio == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.lessThan(
                    root.get("debtToIncomeRatio"),
                    maxRatio
            );
        };
    }

    public static Specification<CustomerEntity> yearsOfEmploymentGreaterThanOrEqual(Integer minYears) {
        return (root, query, criteriaBuilder) -> {
            if (minYears == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.greaterThanOrEqualTo(
                    root.get("yearsOfEmployment"),
                    minYears
            );
        };
    }


}
