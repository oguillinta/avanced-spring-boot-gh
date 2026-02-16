package com.iogui.apps.loans.evaluation.application.ports.output;

import java.util.UUID;

public interface EmailServiceOutputPort {
    void send(
            String toEmail,
            String customerName,
            UUID loanApplicationId,
            String status);
}
