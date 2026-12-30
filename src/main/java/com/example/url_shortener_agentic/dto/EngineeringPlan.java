
package com.example.url_shortener_agentic.dto;

import java.util.List;

public class EngineeringPlan {

    private String projectOverview;
    private String architectureSummary;
    private List<String> components;
    private List<EngineeringTask> tasks;
    private List<String> testingStrategy;
    private List<String> deliverables;

    public String getProjectOverview() {
        return projectOverview;
    }

    public void setProjectOverview(String projectOverview) {
        this.projectOverview = projectOverview;
    }

    public String getArchitectureSummary() {
        return architectureSummary;
    }

    public void setArchitectureSummary(String architectureSummary) {
        this.architectureSummary = architectureSummary;
    }

    public List<String> getComponents() {
        return components;
    }

    public void setComponents(List<String> components) {
        this.components = components;
    }

    public List<EngineeringTask> getTasks() {
        return tasks;
    }

    public void setTasks(List<EngineeringTask> tasks) {
        this.tasks = tasks;
    }

    public List<String> getTestingStrategy() {
        return testingStrategy;
    }

    public void setTestingStrategy(List<String> testingStrategy) {
        this.testingStrategy = testingStrategy;
    }

    public List<String> getDeliverables() {
        return deliverables;
    }

    public void setDeliverables(List<String> deliverables) {
        this.deliverables = deliverables;
    }
}
