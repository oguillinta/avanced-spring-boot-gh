package com.iogui.apps.loans.evaluation.domain.aggregate;

import com.iogui.apps.loans.evaluation.domain.entities.Decision;
import com.iogui.apps.loans.evaluation.domain.entities.LoanApplicationOffer;
import com.iogui.apps.loans.evaluation.domain.entities.RiskAssessment;
import com.iogui.apps.loans.evaluation.domain.exceptions.OfferNotFoundException;
import com.iogui.apps.loans.evaluation.domain.vo.*;

import com.iogui.apps.loans.evaluation.domain.exceptions.InvalidDecisionException;
import com.iogui.apps.loans.evaluation.domain.exceptions.InvalidLoanApplicationStateException;
import com.iogui.apps.loans.evaluation.domain.vo.LoanType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class LoanApplication {
    private UUID loanApplicationId;
    private final UUID customerId;
    private final Money requestedAmount;
    private final String purpose;
    private final LoanType type;
    private ApplicationStatus status;
    List<Decision> loanDecisions = new ArrayList<>();
    List<RiskAssessment> riskAssessments = new ArrayList<>();
    List<LoanApplicationOffer> loanOffers = new ArrayList<>();
    private final LocalDateTime submittedAt;
    private LocalDateTime decidedAt;

    public LoanApplication(
            UUID customerId,
            Money requestedAmount,
            String purpose,
            LoanType type
    ) {
        this.customerId = customerId;
        this.requestedAmount = requestedAmount;
        this.purpose = purpose;
        this.type = type;
        this.status = ApplicationStatus.SUBMITTED;
        this.submittedAt = LocalDateTime.now();
    }

    public LoanApplication(UUID loanApplicationId,
                           UUID customerId,
                           Money requestedAmount,
                           String purpose,
                           LoanType type,
                           ApplicationStatus status,
                           LocalDateTime submittedAt
    ) {
        this.loanApplicationId = loanApplicationId;
        this.customerId = customerId;
        this.requestedAmount = requestedAmount;
        this.purpose = purpose;
        this.type = type;
        this.status = status;
        this.submittedAt = submittedAt;

    }

    public static LoanApplication create(
            UUID customerId,
            Money requestedAmount,
            String purpose,
            LoanType type) {
        return new LoanApplication(
                customerId,
                requestedAmount,
                purpose,
                type
        );
    }


    public LoanApplicationOffer addLoanOffer(LoanApplicationOffer loanOffer) {
        if (this.status != ApplicationStatus.APPROVED) {
            throw new InvalidLoanApplicationStateException(
                    "Cannot create offer for application with status: " + this.status +
                            ". Only APPROVED applications can receive offers."
            );
        }
        this.loanOffers.add(loanOffer);
        return loanOffer;
    }

    public void cancel(String reason) {
        if (this.status == ApplicationStatus.APPROVED ||
                this.status == ApplicationStatus.REJECTED ||
                this.status == ApplicationStatus.AUTO_REJECTED) {
            throw new InvalidLoanApplicationStateException(
                    "Cannot cancel application with status: " + this.status
            );
        }

        this.status = ApplicationStatus.CANCELLED;
    }

    public void withdrawOffer(String reason) {
        if (this.status != ApplicationStatus.APPROVED || this.loanOffers.isEmpty()) {
            throw new InvalidLoanApplicationStateException(
                    "Cannot withdraw offer. Current status: " + this.status
            );
        }
    }

    public RiskAssessment applyRiskAssessment(RiskAssessment riskAssessment) {
        if (this.status != ApplicationStatus.SUBMITTED && this.status != ApplicationStatus.PENDING_REVIEW) {
            throw new InvalidLoanApplicationStateException(
                    "Cannot perform risk analysis on application with status: " + this.status);
        }

        this.riskAssessments.add(riskAssessment);

        this.status = this.riskAssessments.getFirst().isEligible() ?
                ApplicationStatus.PENDING_REVIEW :
                ApplicationStatus.AUTO_REJECTED;

        return riskAssessment;
    }

    public void approve(Decision approvalDecision) {
        if (this.status != ApplicationStatus.PENDING_REVIEW
                && this.status != ApplicationStatus.REJECTED
                && this.status != ApplicationStatus.AUTO_REJECTED) {
            throw new InvalidLoanApplicationStateException(
                    "Cannot approve application with status: " + this.status);
        }

        if (approvalDecision.getType() != DecisionType.APPROVED) {
            throw new InvalidDecisionException("Decision must be of type APPROVED");
        }

        this.loanDecisions.add(approvalDecision);
        this.status = ApplicationStatus.APPROVED;
    }

    public void reject(Decision rejectionDecision) {
        if (this.status != ApplicationStatus.PENDING_REVIEW &&
                this.status != ApplicationStatus.APPROVED) {
            throw new InvalidLoanApplicationStateException(
                    "Cannot reject application with status: " + this.status);
        }

        if (rejectionDecision.getType() != DecisionType.REJECTED) {
            throw new InvalidDecisionException("Decision must be of type REJECTED");
        }

        this.loanDecisions.add(rejectionDecision);
        this.status = ApplicationStatus.REJECTED;
    }

    public void acceptOffer(Integer offerId, UUID customerId) {
        LoanApplicationOffer offer = findOfferById(offerId);
        offer.accept(customerId);
        loanOffers.stream()
                .filter(o -> !o.getId().equals(offerId))
                .filter(o -> o.getStatus() == OfferStatus.PENDING)
                .forEach(o -> o.autoWithDraw("CUSTOMER accepted another offer: {}" +
                        o.getId().toString()));
        this.status = ApplicationStatus.OFFER_ACCEPTED;
    }

    public void rejectOffer(Integer offerId, UUID customerId, String reason) {
        LoanApplicationOffer offer = findOfferById(offerId);

        offer.reject(customerId, reason);
    }

    private LoanApplicationOffer findOfferById(Integer offerId) {
        return loanOffers.stream()
                .filter(offer -> offer.getId().equals(offerId))
                .findFirst()
                .orElseThrow(() -> new OfferNotFoundException("Offer not found with id: {}" + offerId.toString()));
    }

    public boolean isPendingReview() {
        return this.status == ApplicationStatus.PENDING_REVIEW;
    }

    public boolean isDecided() {
        return this.status == ApplicationStatus.APPROVED || this.status == ApplicationStatus.REJECTED;
    }

    public boolean requiresManualReview() {
        return this.status == ApplicationStatus.PENDING_REVIEW;
    }

    public UUID getLoanApplicationId() {
        return loanApplicationId;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public Money getRequestedAmount() {
        return requestedAmount;
    }

    public String getPurpose() {
        return purpose;
    }

    public LoanType getType() {
        return type;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public LocalDateTime getDecidedAt() {
        return decidedAt;
    }

    public List<Decision> getLoanDecisions() {
        return loanDecisions;
    }

    public List<RiskAssessment> getRiskAssessments() {
        return riskAssessments;
    }

    public List<LoanApplicationOffer> getLoanOffers() {
        return loanOffers;
    }


}
