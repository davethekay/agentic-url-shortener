package com.example.url_shortener_agentic.orchestrator;

import com.example.url_shortener_agentic.agent.RequirementAnalysisAgent;
import com.example.url_shortener_agentic.dto.RequirementAnalysisResult;
import org.springframework.stereotype.Service;

@Service
public class EngineeringOrchestrator {

    private final RequirementAnalysisAgent requirementAnalysisAgent;

    public EngineeringOrchestrator(
            RequirementAnalysisAgent requirementAnalysisAgent) {

        this.requirementAnalysisAgent = requirementAnalysisAgent;
    }

    public RequirementAnalysisResult execute(String userRequest) {

        // Step 1: Analyze the user's software requirement
        RequirementAnalysisResult analysisResult =
                requirementAnalysisAgent.analyze(userRequest);

        // Return the analysis result to the caller
        return analysisResult;
    }
}