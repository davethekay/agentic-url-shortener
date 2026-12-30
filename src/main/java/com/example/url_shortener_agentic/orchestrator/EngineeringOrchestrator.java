package com.example.url_shortener_agentic.orchestrator;

import com.example.url_shortener_agentic.agent.RequirementAnalysisAgent;
import com.example.url_shortener_agentic.agent.RequirementReadinessValidator;
import com.example.url_shortener_agentic.dto.RequirementAnalysisResult;
import com.example.url_shortener_agentic.dto.RequirementReadinessResult;
import com.example.url_shortener_agentic.dto.WorkflowResult;
import org.springframework.stereotype.Service;
import com.example.url_shortener_agentic.dto.ClarificationRequest;

@Service
public class EngineeringOrchestrator {

    private final RequirementAnalysisAgent requirementAnalysisAgent;
    private final RequirementReadinessValidator requirementReadinessValidator;
    private final RequirementReadinessGuard requirementReadinessGuard;

    public EngineeringOrchestrator(
            RequirementAnalysisAgent requirementAnalysisAgent,
            RequirementReadinessValidator requirementReadinessValidator,
            RequirementReadinessGuard requirementReadinessGuard) {

        this.requirementAnalysisAgent = requirementAnalysisAgent;
        this.requirementReadinessValidator  = requirementReadinessValidator;
        this.requirementReadinessGuard = requirementReadinessGuard;
    }

    public WorkflowResult execute(String userRequest) {

        // Step 1 A new workflow has been received
        WorkflowStatus status = WorkflowStatus.RECEIVED;

        // Step 2: Begin requirement analysis
        status = WorkflowStatus.ANALYZING_REQUIREMENTS;

        // Step 3: Reanalyze the combined requirement
        RequirementAnalysisResult analysisResult =
                requirementAnalysisAgent.analyze(userRequest);

        RequirementReadinessResult readinessResult =
                requirementReadinessValidator.validate(
                        userRequest, analysisResult);

        readinessResult = requirementReadinessGuard.enforce(readinessResult, analysisResult);

        // Step 4 Determine next workflow status
        if (readinessResult.isReadyForPlanning()) {
            status = WorkflowStatus.READY_FOR_PLANNING;
        } else {
            status = WorkflowStatus.AWAITING_CLARIFICATION;
        }

        analysisResult.setBlockingQuestions(
                readinessResult.getBlockingQuestions());

        // Step 5: Return workflow status and analysis results
        return new WorkflowResult(status, analysisResult);
    }

    public WorkflowResult reassessRequirements(
            ClarificationRequest clarificationRequest) {

        StringBuilder combinedRequest = new StringBuilder();

        combinedRequest.append("Original requirement:\n");
        combinedRequest.append(clarificationRequest.getUserRequest());
        combinedRequest.append("\n\nClarification responses:\n");

        clarificationRequest.getClarificationAnswers()
                .forEach(answer -> {
                    combinedRequest.append("\nQuestion: ")
                            .append(answer.getQuestion());
                    combinedRequest.append("\nAnswer: ")
                            .append(answer.getAnswer())
                            .append("\n");
                });

        String updatedUserRequest = combinedRequest.toString();

        RequirementAnalysisResult analysisResult =
                requirementAnalysisAgent.analyze(updatedUserRequest);

        RequirementReadinessResult readinessResult =
                requirementReadinessValidator.validate(
                        updatedUserRequest, analysisResult);

        readinessResult = requirementReadinessGuard.enforce(readinessResult, analysisResult);

        WorkflowStatus status;

        if (readinessResult.isReadyForPlanning()) {
            status = WorkflowStatus.READY_FOR_PLANNING;
        } else {
            status = WorkflowStatus.AWAITING_CLARIFICATION;
        }

        analysisResult.setBlockingQuestions(
                readinessResult.getBlockingQuestions());

        return new WorkflowResult(status, analysisResult);
    }

    private boolean hasBlockingQuestions(
            RequirementAnalysisResult analysisResult) {

        return analysisResult.getBlockingQuestions() != null
                && !analysisResult.getBlockingQuestions().isEmpty();
    }

}