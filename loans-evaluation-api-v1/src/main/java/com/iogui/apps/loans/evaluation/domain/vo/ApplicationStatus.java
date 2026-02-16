package com.iogui.apps.loans.evaluation.domain.vo;

import java.util.Objects;

public final class ApplicationStatus {

    public static final ApplicationStatus SUBMITTED =
            new ApplicationStatus("SUBMITTED");

    public static final ApplicationStatus PENDING_REVIEW =
            new ApplicationStatus("PENDING_REVIEW");

    public static final ApplicationStatus APPROVED =
            new ApplicationStatus("APPROVED");

    public static final ApplicationStatus REJECTED =
            new ApplicationStatus("REJECTED");

    public static final ApplicationStatus OFFER_ACCEPTED =
            new ApplicationStatus("OFFER_ACCEPTED");

    public static final ApplicationStatus AUTO_REJECTED =
            new ApplicationStatus("AUTO_REJECTED");

    public static final ApplicationStatus CANCELLED =
            new ApplicationStatus("CANCELLED");

    private final String value;

    private ApplicationStatus(String value) {
        this.value = value;
    }

    public static ApplicationStatus valueOf(String value) {
        return switch (value.toUpperCase()) {
            case "SUBMITTED" -> SUBMITTED;
            case "PENDING_REVIEW" -> PENDING_REVIEW;
            case "APPROVED" -> APPROVED;
            case "REJECTED" -> REJECTED;
            case "OFFER_ACCEPTED" -> OFFER_ACCEPTED;
            case "AUTO_REJECTED" -> AUTO_REJECTED;
            case "CANCELLED" -> CANCELLED;
            default -> throw new IllegalArgumentException(
                    "Invalid application status: " + value
            );
        };
    }

    public String value() {
        return value;
    }

    public boolean isFinal() {
        return this == APPROVED || this == REJECTED || this == AUTO_REJECTED;
    }

    public boolean canBeReviewed() {
        return this == SUBMITTED || this == PENDING_REVIEW;
    }

    public boolean canAcceptOffers() {
        return this == APPROVED;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ApplicationStatus that)) return false;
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
