package com.example.url_shortener_agentic.dto;

import java.util.List;

public class RequirementAnalysisResult {

    private String projectType;
    private String summary;
    private List<String> functionalRequirements;
    private List<String> nonFunctionalRequirements;
    private List<String> assumptions;
    private List<String> openQuestions;
    private List<String> blockingQuestions;
    private List<String> risks;
    private List<String> scopeOut;

    public String getProjectType() {
        return projectType;
    }

    public void setProjectType(String projectType) {
        this.projectType = projectType;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public List<String> getFunctionalRequirements() {
        return functionalRequirements;
    }

    public void setFunctionalRequirements(List<String> functionalRequirements) {
        this.functionalRequirements = functionalRequirements;
    }

    public List<String> getNonFunctionalRequirements() {
        return nonFunctionalRequirements;
    }

    public void setNonFunctionalRequirements(List<String> nonFunctionalRequirements) {
        this.nonFunctionalRequirements = nonFunctionalRequirements;
    }

    public List<String> getAssumptions() {
        return assumptions;
    }

    public void setAssumptions(List<String> assumptions) {
        this.assumptions = assumptions;
    }

    public List<String> getOpenQuestions() {
        return openQuestions;
    }

    public void setOpenQuestions(List<String> openQuestions) {
        this.openQuestions = openQuestions;
    }

    public List<String> getBlockingQuestions() {
        return blockingQuestions;
    }

    public void setBlockingQuestions(List<String> blockingQuestions) {
        this.blockingQuestions = blockingQuestions;
    }

    public List<String> getRisks() {
        return risks;
    }

    public void setRisks(List<String> risks) {
        this.risks = risks;
    }

    public List<String> getScopeOut() {
        return scopeOut;
    }

    public void setScopeOut(List<String> scopeOut) {
        this.scopeOut = scopeOut;
    }
}
