package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities;

import com.iogui.apps.loans.evaluation.domain.vo.ApplicationStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name="loan_applications")
public class LoanApplicationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private UUID id;

    @Column(name = "customer_id", nullable = false)
    private UUID customerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", insertable = false, updatable = false)
    private CustomerEntity customer;

    @OneToMany(
            mappedBy = "loanApplication",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private Set<RiskAssessmentEntity> riskAssessments = new HashSet<>();

    @OneToMany(
            mappedBy = "loanApplication",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private Set<DecisionEntity> decisions = new HashSet<>();

    @OneToMany(
            mappedBy = "loanApplication",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private Set<ApplicationOfferEntity> offers = new HashSet<>();

    @Column(name = "requested_amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal requestedAmount;

    @Column(name = "currency", nullable = false, length = 3)
    private String currency;

    @Column(name = "purpose", nullable = false, length = 500)
    private String purpose;

    @Column(name = "loan_type", nullable = false)
    private String loanType;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "submitted_at", nullable = false)
    private LocalDateTime submittedAt;

    @Column(name = "approved_amount", precision = 19, scale = 2)
    private BigDecimal approvedAmount;

    @Column(name = "is_eligible")
    private Boolean isEligible;


    public LoanApplicationEntity(UUID id, UUID customerId, BigDecimal requestedAmount,
                                   String currency, String purpose, String loanType) {
        this.id = id;
        this.customerId = customerId;
        this.requestedAmount = requestedAmount;
        this.currency = currency;
        this.purpose = purpose;
        this.loanType = loanType;
        this.status = ApplicationStatus.SUBMITTED.toString();
        this.submittedAt = LocalDateTime.now();
    }

    public LoanApplicationEntity() {};

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Boolean getIsEligible() {
        return isEligible;
    }

    public void setIsEligible(Boolean isEligible) {
        this.isEligible = isEligible;
    }

    public BigDecimal getApprovedAmount() {
        return approvedAmount;
    }

    public void setApprovedAmount(BigDecimal approvedAmount) {
        this.approvedAmount = approvedAmount;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public BigDecimal getRequestedAmount() {
        return requestedAmount;
    }

    public void setRequestedAmount(BigDecimal requestedAmount) {
        this.requestedAmount = requestedAmount;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }



    public Set<RiskAssessmentEntity> getRiskAssessments() {
        return riskAssessments;
    }

    public Set<DecisionEntity> getDecisions() {
        return decisions;
    }

    public Set<ApplicationOfferEntity> getOffers() {
        return offers;
    }
}
