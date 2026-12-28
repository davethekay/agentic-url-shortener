package com.example.url_shortener_agentic.dto;

import com.example.url_shortener_agentic.orchestrator.WorkflowStatus;

public class WorkflowResult {
    private WorkflowStatus status;
    private RequirementAnalysisResult requirementAnalysis;

    public WorkflowResult() {
    }

    public WorkflowResult(
            WorkflowStatus status,
            RequirementAnalysisResult requirementAnalysis) {

        this.status = status;
        this.requirementAnalysis = requirementAnalysis;
    }

    public WorkflowStatus getStatus() {
        return status;
    }

    public void setStatus(WorkflowStatus status) {
        this.status = status;
    }

    public RequirementAnalysisResult getRequirementAnalysis() {
        return requirementAnalysis;
    }

    public void setRequirementAnalysis(
            RequirementAnalysisResult requirementAnalysis) {

        this.requirementAnalysis = requirementAnalysis;
    }
}
