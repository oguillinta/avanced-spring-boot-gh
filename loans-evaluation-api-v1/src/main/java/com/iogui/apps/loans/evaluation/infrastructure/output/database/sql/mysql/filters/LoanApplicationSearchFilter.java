package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.filters;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class LoanApplicationSearchFilter {
    private String status;
    private UUID customerId;
    private String customerName;
    private BigDecimal minAmount;
    private BigDecimal maxAmount;
    private LocalDateTime submittedAfter;
    private LocalDateTime submittedBefore;

    public LoanApplicationSearchFilter() {}

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public UUID getCustomerId() { return customerId; }
    public void setCustomerId(UUID customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public BigDecimal getMinAmount() { return minAmount; }
    public void setMinAmount(BigDecimal minAmount) { this.minAmount = minAmount; }

    public BigDecimal getMaxAmount() { return maxAmount; }
    public void setMaxAmount(BigDecimal maxAmount) { this.maxAmount = maxAmount; }

    public LocalDateTime getSubmittedAfter() { return submittedAfter; }
    public void setSubmittedAfter(LocalDateTime submittedAfter) { this.submittedAfter = submittedAfter; }

    public LocalDateTime getSubmittedBefore() { return submittedBefore; }
    public void setSubmittedBefore(LocalDateTime submittedBefore) { this.submittedBefore = submittedBefore; }
}
