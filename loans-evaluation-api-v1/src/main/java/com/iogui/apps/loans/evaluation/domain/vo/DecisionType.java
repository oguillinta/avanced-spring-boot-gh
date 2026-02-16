package com.iogui.apps.loans.evaluation.domain.vo;

import java.util.Objects;

public final class DecisionType {

    public static final DecisionType APPROVED = new DecisionType("APPROVED");
    public static final DecisionType REJECTED = new DecisionType("REJECTED");

    private final String value;

    private DecisionType(String value) {
        this.value = value;
    }

    public static DecisionType valueOf(String value) {
        return switch (value.toUpperCase()) {
            case "APPROVED" -> APPROVED;
            case "REJECTED" -> REJECTED;
            default -> throw new IllegalArgumentException(
                    "Invalid decision type: " + value
            );
        };
    }

    public String value() {
        return value;
    }

    public boolean isApproved() {
        return this.equals(APPROVED);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DecisionType that)) return false;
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