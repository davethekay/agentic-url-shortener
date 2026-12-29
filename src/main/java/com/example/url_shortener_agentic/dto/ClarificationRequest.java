package com.example.url_shortener_agentic.dto;

import java.util.List;

public class ClarificationRequest {
    private String userRequest;
    private List<ClarificationAnswer> clarificationAnswers;

    public ClarificationRequest() {
    }

    public ClarificationRequest(
            String userRequest,
            List<ClarificationAnswer> clarificationAnswers) {

        this.userRequest = userRequest;
        this.clarificationAnswers = clarificationAnswers;
    }

    public String getUserRequest() {
        return userRequest;
    }

    public void setUserRequest(String userRequest) {
        this.userRequest = userRequest;
    }

    public List<ClarificationAnswer> getClarificationAnswers() {
        return clarificationAnswers;
    }

    public void setClarificationAnswers(
            List<ClarificationAnswer> clarificationAnswers) {

        this.clarificationAnswers = clarificationAnswers;
    }
}
