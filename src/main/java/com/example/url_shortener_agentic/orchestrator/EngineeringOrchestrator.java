package com.example.url_shortener_agentic.orchestrator;

import com.example.url_shortener_agentic.agent.RequirementAnalysisAgent;
import com.example.url_shortener_agentic.dto.RequirementAnalysisResult;
import com.example.url_shortener_agentic.dto.WorkflowResult;
import org.springframework.stereotype.Service;
import com.example.url_shortener_agentic.dto.ClarificationRequest;

@Service
public class EngineeringOrchestrator {

    private final RequirementAnalysisAgent requirementAnalysisAgent;

    public EngineeringOrchestrator(
            RequirementAnalysisAgent requirementAnalysisAgent) {

        this.requirementAnalysisAgent = requirementAnalysisAgent;
    }

    public WorkflowResult execute(String userRequest) {

        // Step 1 A new workflow has been received
        WorkflowStatus status = WorkflowStatus.RECEIVED;

        // Step 2: Begin requirement analysis
        status = WorkflowStatus.ANALYZING_REQUIREMENTS;

        // Step 3: Reanalyze the combined requirement
        RequirementAnalysisResult analysisResult =
                requirementAnalysisAgent.analyze(userRequest);

        // Step 4 Determine next workflow status
        if (hasBlockingQuestions(analysisResult)) {
            status = WorkflowStatus.AWAITING_CLARIFICATION;
        } else {
            status = WorkflowStatus.READY_FOR_PLANNING;
        }

        // Step 5: Return workflow status and analysis results
        return new WorkflowResult(status, analysisResult);
    }

    public WorkflowResult reassessRequirements(
            ClarificationRequest clarificationRequest) {

        // Step1: Start with the original requirement
        StringBuilder combinedRequest = new StringBuilder();

        combinedRequest.append("Original requirement:\n");
        combinedRequest.append(
                clarificationRequest.getUserRequest());

        // Step 2: Add the clarification questions and answers
        combinedRequest.append("\n\nClarification responses:\n");

        clarificationRequest.getClarificationAnswers()
                .forEach(answer -> {
                    combinedRequest.append("\nQuestion: ")
                            .append(answer.getQuestion());

                    combinedRequest.append("\nAnswer: ")
                            .append(answer.getAnswer())
                            .append("\n");
                });

        // Step 3: Reanalyze the combined requirement
        RequirementAnalysisResult analysisResult =
                requirementAnalysisAgent.analyze(
                        combinedRequest.toString());

        // Step 4: Determine the next workflow status
        WorkflowStatus status;

        if (hasBlockingQuestions(analysisResult)) {
            status = WorkflowStatus.AWAITING_CLARIFICATION;
        } else {
            status = WorkflowStatus.READY_FOR_PLANNING;
        }

        // Step 5: Return the updated workflow result
        return new WorkflowResult(status, analysisResult);
    }

    private boolean hasBlockingQuestions(
            RequirementAnalysisResult analysisResult) {

        return analysisResult.getBlockingQuestions() != null
                && !analysisResult.getBlockingQuestions().isEmpty();
    }

}