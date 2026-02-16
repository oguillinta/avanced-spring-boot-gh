package com.iogui.apps.loans.evaluation.domain.vo;

import java.util.Objects;

public final class OfferStatus {

    public static final OfferStatus PENDING =
            new OfferStatus("PENDING");

    public static final OfferStatus ACCEPTED =
            new OfferStatus("ACCEPTED");

    public static final OfferStatus REJECTED =
            new OfferStatus("REJECTED");

    public static final OfferStatus WITHDRAWN =
            new OfferStatus("WITHDRAWN");


    private final String value;

    private OfferStatus(String value) {
        this.value = value;
    }

    public static OfferStatus valueOf(String value) {
        return switch (value.toUpperCase()) {
            case "PENDING" -> PENDING;
            case "ACCEPTED" -> ACCEPTED;
            case "REJECTED" -> REJECTED;
            case "WITHDRAWN" -> WITHDRAWN;
            default -> throw new IllegalArgumentException(
                    "Invalid offer status: " + value
            );
        };
    }

    public String value() {
        return value;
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
