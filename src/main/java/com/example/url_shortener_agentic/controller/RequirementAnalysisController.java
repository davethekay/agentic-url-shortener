package com.example.url_shortener_agentic.controller;

import com.example.url_shortener_agentic.agent.RequirementAnalysisAgent;
import com.example.url_shortener_agentic.dto.RequirementAnalysisRequest;
import com.example.url_shortener_agentic.dto.RequirementAnalysisResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/requirements")
public class RequirementAnalysisController {

    private final RequirementAnalysisAgent requirementAnalysisAgent;

    public RequirementAnalysisController(
            RequirementAnalysisAgent requirementAnalysisAgent) {
        this.requirementAnalysisAgent = requirementAnalysisAgent;
    }

    @PostMapping("/analyze")
    public RequirementAnalysisResult analyze(
            @RequestBody RequirementAnalysisRequest request) {

        return requirementAnalysisAgent.analyze(
                request.getUserRequest());
    }
}
