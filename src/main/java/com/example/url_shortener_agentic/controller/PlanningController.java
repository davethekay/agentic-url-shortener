
package com.example.url_shortener_agentic.controller;

import com.example.url_shortener_agentic.agent.PlanningAgent;
import com.example.url_shortener_agentic.dto.EngineeringPlan;
import com.example.url_shortener_agentic.dto.RequirementAnalysisResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/planning")
public class PlanningController {

    private final PlanningAgent planningAgent;

    public PlanningController(PlanningAgent planningAgent) {
        this.planningAgent = planningAgent;
    }

    @PostMapping("/create")
    public EngineeringPlan createPlan(
            @RequestBody RequirementAnalysisResult analysisResult) {

        return planningAgent.createPlan(analysisResult);
    }
}
