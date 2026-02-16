package com.iogui.apps.loans.evaluation.domain.entities;

import com.iogui.apps.loans.evaluation.domain.exceptions.InvalidOfferException;
import com.iogui.apps.loans.evaluation.domain.exceptions.InvalidOfferStateException;
import com.iogui.apps.loans.evaluation.domain.exceptions.OfferExpiredException;
import com.iogui.apps.loans.evaluation.domain.vo.OfferStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class LoanApplicationOffer {
    public Integer id;
    public BigDecimal offeredAmount;
    public BigDecimal interestRate;
    public int termMonths;
    public BigDecimal originationFee;
    public LocalDateTime validUntil;
    public LocalDateTime acceptedAt;
    public String acceptedBy;
    public LocalDateTime rejectedAt;
    public String rejectedBy;
    public String rejectionReason;
    public OfferStatus status;
    public LocalDateTime createdAt;


    public LoanApplicationOffer(
            BigDecimal offeredAmount,
            BigDecimal interestRate,
            int termMonths,
            BigDecimal originationFee,
            LocalDateTime validUntil) {
        this.offeredAmount = offeredAmount;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
        this.originationFee = originationFee;
        this.validUntil = validUntil;
        this.status = OfferStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public LoanApplicationOffer(
            Integer id,
            BigDecimal offeredAmount,
            BigDecimal interestRate,
            int termMonths,
            BigDecimal originationFee,
            LocalDateTime validUntil,
            LocalDateTime acceptedAt,
            String acceptedBy,
            LocalDateTime rejectedAt,
            String rejectedBy,
            String rejectionReason) {
        this.id = id;
        this.offeredAmount = offeredAmount;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
        this.originationFee = originationFee;
        this.validUntil = validUntil;
        this.acceptedAt = acceptedAt;
        this.acceptedBy = acceptedBy;
        this.createdAt = LocalDateTime.now();
        this.status = OfferStatus.PENDING;
        this.rejectedAt = rejectedAt;
        this.rejectedBy = rejectedBy;
        this.rejectionReason = rejectionReason;
    }

    public LoanApplicationOffer(
            BigDecimal offeredAmount,
            BigDecimal interestRate,
            int termMonths,
            BigDecimal originationFee,
            LocalDateTime validUntil,
            LocalDateTime acceptedAt,
            String acceptedBy,
            LocalDateTime rejectedAt,
            String rejectedBy,
            String rejectionReason) {
        this.offeredAmount = offeredAmount;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
        this.originationFee = originationFee;
        this.validUntil = validUntil;
        this.acceptedAt = acceptedAt;
        this.acceptedBy = acceptedBy;
        this.createdAt = LocalDateTime.now();
        this.status = OfferStatus.PENDING;
        this.rejectedAt = rejectedAt;
        this.rejectedBy = rejectedBy;
        this.rejectionReason = rejectionReason;
    }

    public LoanApplicationOffer(
            Integer id,
            BigDecimal offeredAmount,
            BigDecimal interestRate,
            int termMonths,
            BigDecimal originationFee,
            LocalDateTime validUntil,
            LocalDateTime acceptedAt,
            String acceptedBy,
            LocalDateTime rejectedAt,
            String rejectedBy,
            String rejectionReason,
            OfferStatus status,
            LocalDateTime createdAt) {
        this.id = id;
        this.offeredAmount = offeredAmount;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
        this.originationFee = originationFee;
        this.validUntil = validUntil;
        this.acceptedAt = acceptedAt;
        this.acceptedBy = acceptedBy;
        this.rejectedAt = rejectedAt;
        this.rejectedBy = rejectedBy;
        this.rejectionReason = rejectionReason;
        this.status = status;
        this.createdAt = createdAt;
    }

    public static LoanApplicationOffer create(
            BigDecimal offeredAmount,
            BigDecimal interestRate,
            int termMonths,
            BigDecimal originationFee,
            LocalDateTime validUntil
    ) {
        if (interestRate.compareTo(BigDecimal.ZERO) <= 0 ||
                interestRate.compareTo(new BigDecimal("100")) > 0) {
            throw new InvalidOfferException("Interest rate must be between 0 and 100");
        }

        if (termMonths < 1 || termMonths > 360) {
            throw new InvalidOfferException("Term must be between 1 and 360 months");
        }

        if (validUntil.isBefore(LocalDateTime.now())) {
            throw new InvalidOfferException("Valid until date must be in the future");
        }

        return new LoanApplicationOffer(
                offeredAmount,
                interestRate,
                termMonths,
                originationFee,
                validUntil
        );
    }

    public void accept(UUID customerId) {
        if (this.status != OfferStatus.PENDING) {
            throw new InvalidOfferStateException("Offer already" + this.status);
        }
        if(LocalDateTime.now().isAfter(validUntil)) {
            throw new OfferExpiredException("Offer has expired");
        }
        this.status = OfferStatus.ACCEPTED;
        this.acceptedAt = LocalDateTime.now();
        this.acceptedBy = customerId.toString();
    }

    public void reject(UUID customerId, String reason) {
        if (this.status != OfferStatus.PENDING) {
            throw new InvalidOfferStateException("Offer already " + this.status);
        }
        this.status = OfferStatus.REJECTED;
        this.rejectedAt = LocalDateTime.now();
        this.rejectedBy = customerId.toString();
        this.rejectionReason = reason;
    }

    public void withdraw() {
        if (this.status == OfferStatus.ACCEPTED) {
            throw new InvalidOfferStateException("Cannot withdraw accepted offer");
        }
        this.status = OfferStatus.WITHDRAWN;
    }

    public void autoWithDraw(String systemReason) {
        if(this.status == OfferStatus.PENDING) {
            this.status = OfferStatus.WITHDRAWN;
        }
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

    public OfferStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public Integer getId() {
        return id;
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
