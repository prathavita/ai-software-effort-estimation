package com.effortestimation.features;

import com.effortestimation.model.*;
import com.effortestimation.preprocessing.*;

import java.io.IOException;
import java.util.List;

public class FeatureValidator {

    public static void validate(
            FeatureDataset dataset,
            int expectedFeatures,
            String datasetName) {

        double[][] features = dataset.getFeatures();
        double[] targets = dataset.getTargets();

        if (features.length == 0) {
            throw new IllegalStateException(
                "Dataset is empty");
        }

        if (features.length != targets.length) {
            throw new IllegalStateException(
                "Feature and target counts do not match");
        }

        int invalidRows = 0;
        int invalidValues = 0;
        int invalidTargets = 0;
        int zeroRows = 0;

        for (double[] row : features) {

            if (row == null ||
                    row.length != expectedFeatures) {

                invalidRows++;
                continue;
            }

            boolean allZero = true;

            for (double value : row) {

                if (!Double.isFinite(value)) {
                    invalidValues++;
                }

                if (value != 0.0) {
                    allZero = false;
                }
            }

            if (allZero) {
                zeroRows++;
            }
        }

        double minEffort = Double.POSITIVE_INFINITY;
        double maxEffort = Double.NEGATIVE_INFINITY;
        double totalEffort = 0.0;

        for (double target : targets) {

            if (!Double.isFinite(target) || target <= 0) {
                invalidTargets++;
                continue;
            }

            minEffort = Math.min(minEffort, target);
            maxEffort = Math.max(maxEffort, target);
            totalEffort += target;
        }

        System.out.println("\n--- " + datasetName + " ---");

        System.out.println("Total samples: "
                + features.length);

        System.out.println("Expected features: "
                + expectedFeatures);

        System.out.println("Invalid rows: " + invalidRows);

        System.out.println("Invalid feature values: "
                + invalidValues);

        System.out.println("Invalid targets: "
                + invalidTargets);

        System.out.println("All-zero rows: " + zeroRows);

        if (invalidRows > 0 ||
                invalidValues > 0 ||
                invalidTargets > 0 ||
                zeroRows > 0) {

            throw new IllegalStateException(
                datasetName + " validation failed");
        }

        System.out.printf("Minimum effort: %.2f hours%n",
                minEffort);

        System.out.printf("Maximum effort: %.2f hours%n",
                maxEffort);

        System.out.printf("Average effort: %.2f hours%n",
                totalEffort / targets.length);

        System.out.println("Validation successful!");
    }

    public static void main(String[] args)
            throws IOException {

        List<Task> tasks = CsvDatasetReader.readDataset(
                "data/software_effort_dataset.csv");

        List<ProcessedTask> processed =
                DatasetPreprocessor.preprocessDataset(tasks);

        DatasetSplit split =
                DatasetSplitter.split(processed, 0.8, 42);

        FeaturePipeline pipeline = new FeaturePipeline();

        pipeline.fit(split.getTrainingData());

        FeatureDataset training =
                pipeline.transformDataset(
                    split.getTrainingData());

        FeatureDataset testing =
                pipeline.transformDataset(
                    split.getTestingData());

        int expectedFeatures =
                pipeline.getTotalFeatureCount();

        validate(training, expectedFeatures,
                "TRAINING DATASET");

        validate(testing, expectedFeatures,
                "TESTING DATASET");

        int totalSamples = training.getSampleCount()
                + testing.getSampleCount();

        if (totalSamples != tasks.size()) {
            throw new IllegalStateException(
                "Dataset records are missing");
        }

        System.out.println("\nTotal validated records: "
                + totalSamples);

        System.out.println(
            "FEATURE PIPELINE VALIDATION COMPLETED");
    }
}