package com.iogui.apps.loans.evaluation.infrastructure.output.notification.email;

import com.iogui.apps.loans.evaluation.application.ports.output.EmailServiceOutputPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class NoOpEmailServiceImpl implements EmailServiceOutputPort {
    private static final Logger logger = LoggerFactory.getLogger(NoOpEmailServiceImpl.class);

    @Override
    public void send(String toEmail, String customerName, UUID loanApplicationId, String status) {
        logger.info("[DISABLED] Would send email to: {} (Status: {})", toEmail, status);
    }
}
