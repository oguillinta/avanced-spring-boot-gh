package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table(name="application_offers")
@Entity
public class ApplicationOfferEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    @Column(name = "offered_amount")
    public BigDecimal offeredAmount;

    @Column(name = "interest_rate")
    public BigDecimal interestRate;

    @Column(name="term_months")
    public int termMonths;

    @Column(name="origination_fee")
    public BigDecimal originationFee;

    @Column(name="valid_until")
    public LocalDateTime validUntil;

    @Column(name="accepted_at")
    public LocalDateTime acceptedAt;

    @Column(name="accepted_by")
    public String acceptedBy;

    @Column(name="status")
    public String status;

    @Column(name="rejected_at")
    public LocalDateTime rejectedAt;

    @Column(name="rejected_by")
    public String rejectedBy;

    @Column(name="rejection_reason")
    public String rejectionReason;

    @Column(name="created_at")
    public LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="loan_application_id", nullable = false, columnDefinition = "BINARY(16)")
    private LoanApplicationEntity loanApplication;

    public ApplicationOfferEntity() {}

    public ApplicationOfferEntity(
            BigDecimal offeredAmount,
            BigDecimal interestRate,
            int termMonths,
            BigDecimal originationFee,
            LocalDateTime validUntil,
            String status) {
        this.offeredAmount = offeredAmount;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
        this.originationFee = originationFee;
        this.validUntil = validUntil;
        this.status = status;
        this.createdAt = LocalDateTime.now();
    }

    public ApplicationOfferEntity(
            Integer id,
            BigDecimal offeredAmount,
            BigDecimal interestRate,
            int termMonths,
            BigDecimal originationFee,
            LocalDateTime validUntil,
            LocalDateTime acceptedAt,
            String acceptedBy,
            String status,
            LocalDateTime rejectedAt,
            String rejectedBy,
            String rejectionReason,
            LocalDateTime createdAt) {
        this.id = id;
        this.offeredAmount = offeredAmount;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
        this.originationFee = originationFee;
        this.validUntil = validUntil;
        this.acceptedAt = acceptedAt;
        this.acceptedBy = acceptedBy;
        this.status = status;
        this.rejectedAt = rejectedAt;
        this.rejectedBy = rejectedBy;
        this.rejectionReason = rejectionReason;
        this.createdAt = createdAt;
    }

    public Integer getId() {
        return id;
    }

    public BigDecimal getOfferedAmount() {
        return offeredAmount;
    }

    public int getTermMonths() {
        return termMonths;
    }

    public BigDecimal getOriginationFee() {
        return originationFee;
    }

    public LocalDateTime getValidUntil() {
        return validUntil;
    }

    public LocalDateTime getAcceptedAt() {
        return acceptedAt;
    }

    public String getAcceptedBy() {
        return acceptedBy;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LoanApplicationEntity getLoanApplication() {
        return loanApplication;
    }

    public void setLoanApplication(LoanApplicationEntity loanApplication) {
        this.loanApplication = loanApplication;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public LocalDateTime getRejectedAt() {
        return rejectedAt;
    }

    public String getRejectedBy() {
        return rejectedBy;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }
}
