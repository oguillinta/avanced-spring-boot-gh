package com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.resources.v1.loan;

import com.iogui.apps.loans.evaluation.api.v1.LoanApplicationsCommandApi;
import com.iogui.apps.loans.evaluation.application.dto.commands.*;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanApplicationResult;
import com.iogui.apps.loans.evaluation.application.dto.results.LoanOfferResult;
import com.iogui.apps.loans.evaluation.application.dto.results.RiskAssessmentResult;
import com.iogui.apps.loans.evaluation.application.ports.input.loan.*;
import com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.mappers.v1.loan.LoanApiMapper;
import com.iogui.apps.loans.evaluation.model.v1.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

import static com.iogui.apps.loans.evaluation.infrastructure.input.api.rest.constants.ApiConstants.BASE_API_URL_V1;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping(BASE_API_URL_V1)
public class LoanApplicationCommandResource implements LoanApplicationsCommandApi {

    private final DecideOnLoanApplicationUseCase decideOnLoanApplicationUseCase;
    private final PerformRiskAssessmentUseCase performRiskAssessmentUseCase;
    private final SubmitLoanApplicationUseCase submitLoanApplicationUseCase;
    private final SubmitLoanApplicationOfferUseCase submitLoanApplicationOfferUseCase;
    private final AcceptLoanOfferUseCase acceptLoanOfferUseCase;
    private final RejectLoanOfferUseCase rejectLoanOfferUseCase;
    private final LoanApiMapper loanApiMapper;

    public LoanApplicationCommandResource(
            DecideOnLoanApplicationUseCase decideOnLoanApplicationUseCase,
            PerformRiskAssessmentUseCase performRiskAssessmentUseCase,
            SubmitLoanApplicationUseCase submitLoanApplicationUseCase,
            SubmitLoanApplicationOfferUseCase submitLoanApplicationOfferUseCase,
            AcceptLoanOfferUseCase acceptLoanOfferUseCase,
            RejectLoanOfferUseCase rejectLoanOfferUseCase, LoanApiMapper loanApiMapper) {
        this.decideOnLoanApplicationUseCase = decideOnLoanApplicationUseCase;
        this.performRiskAssessmentUseCase = performRiskAssessmentUseCase;
        this.submitLoanApplicationUseCase = submitLoanApplicationUseCase;
        this.submitLoanApplicationOfferUseCase = submitLoanApplicationOfferUseCase;
        this.acceptLoanOfferUseCase = acceptLoanOfferUseCase;
        this.rejectLoanOfferUseCase = rejectLoanOfferUseCase;
        this.loanApiMapper = loanApiMapper;
    }

    /**
     * POST /loan-applications/{loanApplicationId}/loan-application-offer : Submit a loan application offer
     * Submit loan application offer
     *
     * @param loanApplicationId           Loan application id to add the offer to (required)
     * @param loanApplicationOfferRequest (required)
     * @return Loan application offer submitted successfully (status code 204)
     * or Insufficient permissions to submit loan application offer (status code 403)
     * or Loan application not found (status code 404)
     * or Error when loan application offer was submitted (status code 500)
     */
    @Override
    public ResponseEntity<LoanOfferResourceModel> submitLoanApplicationOffer(
            UUID loanApplicationId,
            LoanApplicationOfferRequest loanApplicationOfferRequest) {

        LoanApplicationOfferCommand command = loanApiMapper.mapToLoanApplicationOfferCommand(loanApplicationOfferRequest);
        LoanOfferResult loanOffer = submitLoanApplicationOfferUseCase.submitLoanApplicationOffer(loanApplicationId, command);
        LoanOfferResponse response = loanApiMapper.mapToLoanOfferResponse(loanOffer);

        EntityModel<LoanOfferResponse> entityModel = EntityModel.of(response,
                linkTo(methodOn(LoanApplicationCommandResource.class)
                        .submitLoanApplicationOffer(loanApplicationId, loanApplicationOfferRequest))
                        .withSelfRel(),

                linkTo(methodOn(LoanApplicationQueryResource.class)
                        .getLoanApplicationById(loanApplicationId))
                        .withRel("applications-by-id"),

                linkTo(methodOn(LoanApplicationCommandResource.class)
                        .acceptLoanApplicationOffer(loanApplicationId, "Empty"))
                        .withRel("accept-loan-offer"),

                linkTo(methodOn(LoanApplicationCommandResource.class)
                        .rejectLoanApplicationOffer(loanApplicationId, "Empty", null))
                        .withRel("reject-loan-offer")
        );

        return ResponseEntity.ok(
                loanApiMapper.mapToLoanOfferResourceModel(entityModel)
        );
    }

    /**
     * POST /loan-applications/{loanApplicationId}/offers/{offerId}/reject : Reject a loan application offer
     * Reject a loan application offer
     *
     * @param loanApplicationId      Loan application id to add the offer to (required)
     * @param offerId                (required)
     * @param rejectLoanOfferRequest (required)
     * @return Loan application offer rejected successfully (status code 204)
     * or Insufficient permissions to reject loan application offer (status code 403)
     * or Loan application not found (status code 404)
     * or Error when loan application offer was rejected (status code 500)
     */
    @Override
    public ResponseEntity<Void> rejectLoanApplicationOffer(
            UUID loanApplicationId, String offerId,
            RejectLoanOfferRequest rejectLoanOfferRequest) {

        RejectLoanOfferCommand command = loanApiMapper.mapToRejectLoanOfferCommand(rejectLoanOfferRequest);
        rejectLoanOfferUseCase.rejectLoanOffer(loanApplicationId, Integer.valueOf(offerId), command);
        return ResponseEntity.ok().build();
    }

    /**
     * POST /loan-applications : Submit loan application
     * Submit a new loan application
     *
     * @param loanApplicationRequest (required)
     * @return Loan application created successfully (status code 201)
     * or Insufficient permissions to create the loan application (status code 403)
     * or Error when creating loan application (status code 500)
     */
    @Override
    public ResponseEntity<LoanApplicationResourceModel> submitLoanApplication(LoanApplicationRequest loanApplicationRequest) {

        LoanApplicationCommand command = loanApiMapper.mapToLoanApplicationCommand(loanApplicationRequest);
        LoanApplicationResult savedLoanApplication = submitLoanApplicationUseCase.submitLoanApplication(command);
        LoanApplicationResponse response = loanApiMapper.mapToLoanApplicationResponse(savedLoanApplication);

        EntityModel<LoanApplicationResponse> entityModel = EntityModel.of(response,
                linkTo(methodOn(LoanApplicationCommandResource.class)
                        .submitLoanApplication(loanApplicationRequest))
                        .withSelfRel(),

                linkTo(methodOn(LoanApplicationQueryResource.class)
                        .getLoanApplicationById(response.getId()))
                        .withRel("applications-by-id"),

                linkTo(methodOn(LoanApplicationQueryResource.class)
                        .getLoanApplicationsByStatus(response.getStatus()))
                        .withRel("applications-by-status"),

                linkTo(methodOn(LoanApplicationCommandResource.class)
                        .performRiskAssessment(response.getId()))
                        .withRel("perform-risk-assessment")
        );

        return ResponseEntity.ok(loanApiMapper.mapToLoanApplicationResourceModel(entityModel));
    }

    /**
     * POST /loan-applications/{loanApplicationId}/offers/{offerId}/accept : Accept a loan application offer
     * Accept a loan application offer
     *
     * @param loanApplicationId      Loan application id to add the offer to (required)
     * @param offerId                (required)
     * @return Loan application offer accepted successfully (status code 204)
     * or Insufficient permissions to accept loan application offer (status code 403)
     * or Loan application not found (status code 404)
     * or Error when loan application offer was accepted (status code 500)
     */
    @Override
    public ResponseEntity<Void> acceptLoanApplicationOffer(
            UUID loanApplicationId,
            String offerId) {
        acceptLoanOfferUseCase.acceptLoanOffer(loanApplicationId, Integer.valueOf(offerId));
        return ResponseEntity.ok().build();
    }

    /**
     * POST /loan-applications/{loanApplicationId}/decision : Perform loan application decision
     * Decide on loan application
     *
     * @param loanApplicationId              Loan application id to perform decision on (required)
     * @param decideOnLoanApplicationRequest (required)
     * @return Decision added successfully (status code 201)
     * or Insufficient permissions to decide on loan application (status code 403)
     * or Loan application not found (status code 404)
     * or Error when decision was added (status code 500)
     */
    @Override
    public ResponseEntity<LoanApplicationResourceModel> decideOnLoanApplication(
            UUID loanApplicationId,
            DecideOnLoanApplicationRequest decideOnLoanApplicationRequest) {

        DecideOnLoanApplicationCommand command = loanApiMapper.mapToDecideOnLoanApplicationCommand(
                decideOnLoanApplicationRequest);

        LoanApplicationResult result = decideOnLoanApplicationUseCase.decideOnLoanApplication(
                loanApplicationId,
                command);

        LoanApplicationResponse response = loanApiMapper.mapToLoanApplicationResponse(result);


        EntityModel<LoanApplicationResponse> entityModel = EntityModel.of(response,
                linkTo(methodOn(LoanApplicationCommandResource.class)
                        .decideOnLoanApplication(loanApplicationId, decideOnLoanApplicationRequest))
                        .withSelfRel(),

                linkTo(methodOn(LoanApplicationQueryResource.class)
                        .getLoanApplicationById(response.getId()))
                        .withRel("applications-by-id"),

                linkTo(methodOn(LoanApplicationQueryResource.class)
                        .getLoanApplicationsByStatus(response.getStatus()))
                        .withRel("applications-by-status"),

                linkTo(methodOn(LoanApplicationCommandResource.class)
                        .submitLoanApplicationOffer(response.getId(), null))
                        .withRel("submit-loan-offer")
        );

        return ResponseEntity.ok(loanApiMapper.mapToLoanApplicationResourceModel(entityModel));
    }

    /**
     * POST /loan-applications/{loanApplicationId}/risk-assessment : Perform risk assessment
     * Perform a risk assessment on a loan application
     *
     * @param loanApplicationId Loan application id to perform risk assessment on (required)
     * @return Risk assessment completed successfully (status code 200)
     * or Insufficient permissions to perform the risk assessment (status code 403)
     * or Loan application not found (status code 404)
     * or Error when retrieving loan application (status code 500)
     */
    @Override
    public ResponseEntity<RiskAssessmentResourceModel> performRiskAssessment(UUID loanApplicationId) {
        RiskAssessmentResult riskAssessment = performRiskAssessmentUseCase.performRiskAssessment(loanApplicationId);
        RiskAssessmentResponse response = loanApiMapper.mapToRiskAssessmentResponse(riskAssessment);

        EntityModel<RiskAssessmentResponse> entityModel = EntityModel.of(response,
                linkTo(methodOn(LoanApplicationCommandResource.class)
                        .performRiskAssessment(loanApplicationId))
                        .withSelfRel(),

                linkTo(methodOn(LoanApplicationQueryResource.class)
                        .getLoanApplicationById(loanApplicationId))
                        .withRel("applications-by-id"),

                linkTo(methodOn(LoanApplicationCommandResource.class)
                        .decideOnLoanApplication(loanApplicationId, null))
                        .withRel("decide-on-loan-application")
        );

        return ResponseEntity.ok(loanApiMapper.mapToRiskAssessmentResourceModel(entityModel));
    }
}
