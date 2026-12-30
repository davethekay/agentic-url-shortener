package com.example.url_shortener_agentic.dto;

import java.util.List;

public class RequirementReadinessResult {

    private boolean readyForPlanning;
    private List<String> blockingQuestions;
    private String rationale;

    public RequirementReadinessResult() {
    }

    public RequirementReadinessResult(
            boolean readyForPlanning,
            List<String> blockingQuestions,
            String rationale) {

        this.readyForPlanning = readyForPlanning;
        this.blockingQuestions = blockingQuestions;
        this.rationale = rationale;
    }

    public boolean isReadyForPlanning() {
        return readyForPlanning;
    }

    public void setReadyForPlanning(boolean readyForPlanning) {
        this.readyForPlanning = readyForPlanning;
    }

    public List<String> getBlockingQuestions() {
        return blockingQuestions;
    }

    public void setBlockingQuestions(List<String> blockingQuestions) {
        this.blockingQuestions = blockingQuestions;
    }

    public String getRationale() {
        return rationale;
    }

    public void setRationale(String rationale) {
        this.rationale = rationale;
    }
}