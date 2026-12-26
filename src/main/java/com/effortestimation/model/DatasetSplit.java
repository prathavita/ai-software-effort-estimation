package com.effortestimation.model;

import java.util.List;

public class DatasetSplit {

    private final List<ProcessedTask> trainingData;
    private final List<ProcessedTask> testingData;

    public DatasetSplit(
            List<ProcessedTask> trainingData,
            List<ProcessedTask> testingData) {

        this.trainingData = List.copyOf(trainingData);
        this.testingData = List.copyOf(testingData);
    }

    public List<ProcessedTask> getTrainingData() {
        return trainingData;
    }

    public List<ProcessedTask> getTestingData() {
        return testingData;
    }
}
