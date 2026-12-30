
package com.example.url_shortener_agentic.dto;

import java.util.List;

public class EngineeringTask {

    private String taskId;
    private String title;
    private String description;
    private String priority;
    private List<String> dependencies;
    private List<String> expectedFiles;
    private List<String> acceptanceCriteria;
    private List<String> testingRequirements;

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public List<String> getDependencies() {
        return dependencies;
    }

    public void setDependencies(List<String> dependencies) {
        this.dependencies = dependencies;
    }

    public List<String> getExpectedFiles() {
        return expectedFiles;
    }

    public void setExpectedFiles(List<String> expectedFiles) {
        this.expectedFiles = expectedFiles;
    }

    public List<String> getAcceptanceCriteria() {
        return acceptanceCriteria;
    }

    public void setAcceptanceCriteria(List<String> acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
    }

    public List<String> getTestingRequirements() {
        return testingRequirements;
    }

    public void setTestingRequirements(List<String> testingRequirements) {
        this.testingRequirements = testingRequirements;
    }
}
