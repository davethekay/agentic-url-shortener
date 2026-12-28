package com.example.url_shortener_agentic.orchestrator;

import com.example.url_shortener_agentic.agent.RequirementAnalysisAgent;
import com.example.url_shortener_agentic.dto.RequirementAnalysisResult;
import com.example.url_shortener_agentic.dto.WorkflowResult;
import org.springframework.stereotype.Service;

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

        // Step 2: Begin requirements analysis
        status = WorkflowStatus.ANALYZING_REQUIREMENTS;

        // Step 3: Invoke the Requirement Analysis Agent
        RequirementAnalysisResult analysisResult =
                requirementAnalysisAgent.analyze(userRequest);

        // Step 4 Requirement analysis has completed
        status = WorkflowStatus.REQUIREMENTS_ANALYSIS_COMPLETED;

        // Step 5: Return workflow status and analysis results
        return new WorkflowResult(status, analysisResult);
    }
}