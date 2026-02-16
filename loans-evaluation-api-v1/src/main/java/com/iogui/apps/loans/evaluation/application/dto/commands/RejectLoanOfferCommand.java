package com.iogui.apps.loans.evaluation.application.dto.commands;

import java.util.UUID;

public record RejectLoanOfferCommand(
        UUID customerId,
        String reason
) {
}
