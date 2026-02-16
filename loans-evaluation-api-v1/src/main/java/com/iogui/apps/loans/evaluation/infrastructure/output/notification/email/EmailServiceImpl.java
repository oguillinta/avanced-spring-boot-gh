package com.iogui.apps.loans.evaluation.infrastructure.output.notification.email;

import com.iogui.apps.loans.evaluation.application.ports.output.EmailServiceOutputPort;
import com.iogui.apps.loans.evaluation.infrastructure.output.notification.email.configuration.EmailProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import java.util.UUID;

public class EmailServiceImpl implements EmailServiceOutputPort {
    private static final Logger logger = LoggerFactory.getLogger(EmailServiceImpl.class);
    private final JavaMailSender mailSender;
    private final EmailProperties emailProperties;

    public EmailServiceImpl(JavaMailSender mailSender,
                            EmailProperties emailProperties) {
        this.mailSender = mailSender;
        this.emailProperties = emailProperties;
    }

    @Override
    public void send(
            String toEmail,
            String customerName,
            UUID loanApplicationId,
            String status) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(emailProperties.getFrom());
            message.setTo(toEmail);
            message.setSubject(buildSubject(status, loanApplicationId));
            message.setText(buildBody(customerName, loanApplicationId, status));

            mailSender.send(message);

            logger.info("Email sent successfully to: {}", toEmail);

        } catch (Exception e) {
            logger.error("Failed to send email: {}", e.getMessage());
            throw new RuntimeException("Failed to send email", e);
        }
    }

    private String buildSubject(String status, UUID loanApplicationId) {
        return String.format("%s - Loan Application Update - %s", status, loanApplicationId);
    }

    private String buildBody(String customerName, UUID loanApplicationId, String status) {
        String applicationUrl = String.format("%s/applications/%s", emailProperties.getAppUrl(), loanApplicationId);

        return String.format("""
                        Dear %s,
                        
                        Your loan application status has been updated:
                        
                        Application ID: %s
                        New Status: %s
                     
                        You can view full details by logging into your account: %s
                        
                        If you have any questions, please contact us at support@loansevaluation.com
                        
                        Best regards,
                        Loans Evaluation Team
                        """,
                customerName,
                loanApplicationId,
                status,
                applicationUrl
        );
    }
}
