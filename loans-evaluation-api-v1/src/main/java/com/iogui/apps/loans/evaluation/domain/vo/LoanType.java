package com.iogui.apps.loans.evaluation.domain.vo;

import java.util.Objects;

public final class LoanType {
    public static final LoanType PERSONAL = new LoanType("PERSONAL");
    public static final LoanType MORTGAGE = new LoanType("MORTGAGE");
    public static final LoanType AUTO = new LoanType("AUTO");
    public static final LoanType BUSINESS = new LoanType("BUSINESS");

    private final String value;

    private LoanType(String value) {
        this.value = value;
    }

    public static LoanType valueOf(String value) {
        return switch (value.toUpperCase()) {
            case "PERSONAL" -> PERSONAL;
            case "MORTGAGE" -> MORTGAGE;
            case "AUTO" -> AUTO;
            case "BUSINESS" -> BUSINESS;
            default -> throw new IllegalArgumentException(
                    "Invalid loan type: " + value
            );
        };
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LoanType that)) return false;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
