package com.effortestimation.model;

import java.util.List;

public class ProcessedTask {

    private final Task task;
    private final List<String> tokens;

    public ProcessedTask(Task task, List<String> tokens) {
        this.task = task;
        this.tokens = List.copyOf(tokens);
    }

    public Task getTask() {
        return task;
    }

    public List<String> getTokens() {
        return tokens;
    }
}