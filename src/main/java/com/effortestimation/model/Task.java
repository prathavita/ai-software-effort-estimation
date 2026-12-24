package com.effortestimation.model;

public class Task {

    private int taskId;
    private String taskDescription;
    private String taskType;
    private String taskSubtype;
    private String complexity;
    private int estimatedLoc;
    private double developerExperience;
    private int dependencyCount;
    private int technologyFamiliarity;
    private int requirementClarity;
    private double effortHours;

    // Parameterized constructor
    public Task(int taskId,
                String taskDescription,
                String taskType,
                String taskSubtype,
                String complexity,
                int estimatedLoc,
                double developerExperience,
                int dependencyCount,
                int technologyFamiliarity,
                int requirementClarity,
                double effortHours) {

        this.taskId = taskId;
        this.taskDescription = taskDescription;
        this.taskType = taskType;
        this.taskSubtype = taskSubtype;
        this.complexity = complexity;
        this.estimatedLoc = estimatedLoc;
        this.developerExperience = developerExperience;
        this.dependencyCount = dependencyCount;
        this.technologyFamiliarity = technologyFamiliarity;
        this.requirementClarity = requirementClarity;
        this.effortHours = effortHours;
    }

    // Getter methods
    public int getTaskId() {
        return taskId;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public String getTaskType() {
        return taskType;
    }

    public String getTaskSubtype() {
        return taskSubtype;
    }

    public String getComplexity() {
        return complexity;
    }

    public int getEstimatedLoc() {
        return estimatedLoc;
    }

    public double getDeveloperExperience() {
        return developerExperience;
    }

    public int getDependencyCount() {
        return dependencyCount;
    }

    public int getTechnologyFamiliarity() {
        return technologyFamiliarity;
    }

    public int getRequirementClarity() {
        return requirementClarity;
    }

    public double getEffortHours() {
        return effortHours;
    }
}