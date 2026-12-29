package com.example.url_shortener_agentic.controller;

import com.example.url_shortener_agentic.agent.RequirementAnalysisAgent;
import com.example.url_shortener_agentic.dto.ClarificationRequest;
import com.example.url_shortener_agentic.dto.RequirementAnalysisRequest;
import com.example.url_shortener_agentic.dto.RequirementAnalysisResult;
import com.example.url_shortener_agentic.dto.WorkflowResult;
import com.example.url_shortener_agentic.orchestrator.EngineeringOrchestrator;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/requirements")
public class RequirementAnalysisController {

    private final EngineeringOrchestrator engineeringOrchestrator;

    public RequirementAnalysisController(
            EngineeringOrchestrator engineeringOrchestrator) {
        this.engineeringOrchestrator = engineeringOrchestrator;
    }

    @PostMapping("/analyze")
    public WorkflowResult analyze(
            @RequestBody RequirementAnalysisRequest request) {

        return engineeringOrchestrator.execute(
                request.getUserRequest());
    }

    @PostMapping("/clarify")
    public WorkflowResult clarify(
            @RequestBody ClarificationRequest request) {

        return engineeringOrchestrator.reassessRequirements(request);
    }
}
