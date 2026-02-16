package com.iogui.apps.loans.evaluation.configuration;

import com.iogui.apps.loans.evaluation.application.ports.output.EmailServiceOutputPort;
import com.iogui.apps.loans.evaluation.infrastructure.output.notification.email.EmailServiceImpl;
import com.iogui.apps.loans.evaluation.infrastructure.output.notification.email.NoOpEmailServiceImpl;
import com.iogui.apps.loans.evaluation.infrastructure.output.notification.email.configuration.EmailProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;

@Configuration
public class EmailConfig {
    @Bean
    @ConditionalOnProperty(
            name = "feature.email-notifications.enabled",
            havingValue = "true"
    )
    EmailServiceOutputPort emailServiceOutputPort(
            JavaMailSender javaMailSender,
            EmailProperties emailProperties) {
        return new EmailServiceImpl(
                javaMailSender,
                emailProperties
        );
    }

    @Bean
    @ConditionalOnProperty(
            name = "feature.email-notifications.enabled",
            havingValue = "false"
    )
    EmailServiceOutputPort noOpEmailService() {
        return new NoOpEmailServiceImpl();
    }
}
