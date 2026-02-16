package com.iogui.apps.loans.evaluation.infrastructure.output.database.sql.mysql.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "application_decisions")
public class DecisionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "loan_application_id", nullable = false, columnDefinition = "BINARY(16)")
    private LoanApplicationEntity loanApplication;

    @Column(name = "decision_type")
    public String decisionType;

    @Column(name = "decision_notes")
    public String decisionNotes;

    @Column(name = "decided_by")
    public String decidedBy;

    @Column(name = "decided_at")
    public LocalDateTime decidedAt;

    @Column(name="approved_amount")
    public BigDecimal approvedAmount;

    public DecisionEntity(
            int id,
            String decisionType,
            String decisionNotes,
            LocalDateTime decidedAt,
            String decidedBy) {
        this.id = id;
        this.decisionType = decisionType;
        this.decisionNotes = decisionNotes;
        this.decidedAt = decidedAt;
        this.decidedBy = decidedBy;
    }

    public DecisionEntity() {}

    public DecisionEntity(
            String decisionType,
            String decisionNotes,
            LocalDateTime decidedAt,
            String decidedBy) {
        this.decisionType = decisionType;
        this.decisionNotes = decisionNotes;
        this.decidedAt = decidedAt;
        this.decidedBy = decidedBy;
    }

    public int getId() {
        return id;
    }

    public String getDecisionNotes() {
        return decisionNotes;
    }

    public String getDecidedBy() {
        return decidedBy;
    }

    public LocalDateTime getDecidedAt() {
        return decidedAt;
    }

    public void setLoanApplication(LoanApplicationEntity loanApplication) {
        this.loanApplication = loanApplication;
    }

    public String getDecisionType() {
        return decisionType;
    }

    public BigDecimal getApprovedAmount() {
        return approvedAmount;
    }
}
