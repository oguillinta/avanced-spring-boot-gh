package com.iogui.apps.loans.evaluation.application.dto.commands;

import java.util.UUID;

public record AcceptLoanOfferCommand(
        UUID customerId
) {
}
