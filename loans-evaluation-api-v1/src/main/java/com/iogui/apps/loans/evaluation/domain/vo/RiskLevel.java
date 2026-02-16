package com.iogui.apps.loans.evaluation.domain.vo;

import java.util.Objects;

public final class RiskLevel {
    public static final RiskLevel HIGH = new RiskLevel("HIGH");
    public static final RiskLevel MEDIUM = new RiskLevel("MEDIUM");

    public static final RiskLevel LOW = new RiskLevel("LOW");

    private final String value;

    private RiskLevel(String value) {
        this.value = value;
    }

    public static RiskLevel valueOf(String value) {
        return switch (value.toUpperCase()) {
            case "HIGH" -> HIGH;
            case "MEDIUM" -> MEDIUM;
            case "LOW" -> LOW;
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
        if (!(o instanceof RiskLevel that)) return false;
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
