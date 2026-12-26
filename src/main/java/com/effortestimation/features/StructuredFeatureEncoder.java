package com.effortestimation.features;

import com.effortestimation.model.*;
import com.effortestimation.preprocessing.*;

import java.io.IOException;
import java.util.*;

public class StructuredFeatureEncoder {

    private final Map<String, Integer> typeIndex =
            new LinkedHashMap<>();

    private final Map<String, Integer> subtypeIndex =
            new LinkedHashMap<>();

    private boolean fitted = false;

    public void fit(List<ProcessedTask> trainingData) {

        if (trainingData.isEmpty()) {
            throw new IllegalArgumentException(
                "Training dataset cannot be empty");
        }

        typeIndex.clear();
        subtypeIndex.clear();

        Set<String> types = new TreeSet<>();
        Set<String> subtypes = new TreeSet<>();

        for (ProcessedTask processed : trainingData) {

            Task task = processed.getTask();

            types.add(task.getTaskType());
            subtypes.add(getSubtypeKey(task));
        }

        int index = 0;

        for (String type : types) {
            typeIndex.put(type, index++);
        }

        index = 0;

        for (String subtype : subtypes) {
            subtypeIndex.put(subtype, index++);
        }

        fitted = true;
    }

    private String getSubtypeKey(Task task) {

        return task.getTaskType() + "|"
                + task.getTaskSubtype();
    }

    private int encodeComplexity(String complexity) {

        return switch (complexity) {

            case "Low" -> 1;
            case "Medium" -> 2;
            case "High" -> 3;

            default -> throw new IllegalArgumentException(
                "Unknown complexity: " + complexity);
        };
    }

    public int size() {

        return typeIndex.size()
                + subtypeIndex.size()
                + 6;
    }

    public double[] transform(Task task) {

        if (!fitted) {
            throw new IllegalStateException(
                "Encoder must be fitted first");
        }

        double[] vector = new double[size()];

        // Task type one-hot encoding
        Integer type = typeIndex.get(task.getTaskType());

        if (type != null) {
            vector[type] = 1.0;
        }

        // Task subtype one-hot encoding
        Integer subtype =
                subtypeIndex.get(getSubtypeKey(task));

        if (subtype != null) {

            vector[typeIndex.size() + subtype] = 1.0;
        }

        // Numerical feature starting position
        int offset = typeIndex.size()
                + subtypeIndex.size();

        vector[offset] =
                encodeComplexity(task.getComplexity());

        vector[offset + 1] = task.getEstimatedLoc();

        vector[offset + 2] =
                task.getDeveloperExperience();

        vector[offset + 3] =
                task.getDependencyCount();

        vector[offset + 4] =
                task.getTechnologyFamiliarity();

        vector[offset + 5] =
                task.getRequirementClarity();

        return vector;
    }

    public double[][] transformDataset(
            List<ProcessedTask> tasks) {

        double[][] matrix = new double[tasks.size()][];

        for (int i = 0; i < tasks.size(); i++) {

            matrix[i] = transform(
                tasks.get(i).getTask()
            );
        }

        return matrix;
    }

    public int getTypeCount() {
        return typeIndex.size();
    }

    public int getSubtypeCount() {
        return subtypeIndex.size();
    }

    public static void main(String[] args)
            throws IOException {

        List<Task> tasks = CsvDatasetReader.readDataset(
            "data/software_effort_dataset.csv");

        List<ProcessedTask> processed =
            DatasetPreprocessor.preprocessDataset(tasks);

        DatasetSplit split =
            DatasetSplitter.split(processed, 0.8, 42);

        StructuredFeatureEncoder encoder =
            new StructuredFeatureEncoder();

        encoder.fit(split.getTrainingData());

        double[][] trainingMatrix =
            encoder.transformDataset(
                split.getTrainingData());

        double[][] testingMatrix =
            encoder.transformDataset(
                split.getTestingData());

        System.out.println("Task types: "
                + encoder.getTypeCount());

        System.out.println("Task subtypes: "
                + encoder.getSubtypeCount());

        System.out.println("Numerical features: 6");

        System.out.println("Total structured features: "
                + encoder.size());

        System.out.println("Training matrix: "
                + trainingMatrix.length
                + " x " + encoder.size());

        System.out.println("Testing matrix: "
                + testingMatrix.length
                + " x " + encoder.size());

        System.out.println("First feature vector: "
                + Arrays.toString(trainingMatrix[0]));
    }
}