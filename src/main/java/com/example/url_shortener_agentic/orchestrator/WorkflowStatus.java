package com.example.url_shortener_agentic.orchestrator;

    public enum WorkflowStatus {

        // Initial workflow stages
        RECEIVED,
        ANALYZING_REQUIREMENTS,
        REQUIREMENTS_ANALYSIS_COMPLETED,

        // Requirement clarification and planning
        AWAITING_CLARIFICATION,
        READY_FOR_PLANNING,
        PLANNING,
        PLAN_READY,

        // Engineering execution
        IMPLEMENTING,
        TESTING,
        AWAITING_REVIEW,

        // Terminal states
        COMPLETED,
        FAILED
    }
