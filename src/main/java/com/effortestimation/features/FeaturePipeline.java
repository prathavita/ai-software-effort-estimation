package com.effortestimation.features;

import com.effortestimation.model.*;
import com.effortestimation.preprocessing.*;

import java.io.IOException;
import java.util.List;

public class FeaturePipeline {

    private final Vocabulary vocabulary =
            new Vocabulary();

    private final StructuredFeatureEncoder encoder =
            new StructuredFeatureEncoder();

    private TFIDFVectorizer vectorizer;

    private boolean fitted = false;

    public void fit(List<ProcessedTask> trainingData) {

        vocabulary.fit(trainingData);

        encoder.fit(trainingData);

        vectorizer = new TFIDFVectorizer(vocabulary);

        fitted = true;
    }

    public double[] transformTask(ProcessedTask task) {

        if (!fitted) {
            throw new IllegalStateException(
                "Feature pipeline must be fitted first");
        }

        double[] textFeatures =
                vectorizer.transform(task.getTokens());

        double[] structuredFeatures =
                encoder.transform(task.getTask());

        double[] combined = new double[
                textFeatures.length
                + structuredFeatures.length
        ];

        System.arraycopy(
            textFeatures,
            0,
            combined,
            0,
            textFeatures.length
        );

        System.arraycopy(
            structuredFeatures,
            0,
            combined,
            textFeatures.length,
            structuredFeatures.length
        );

        return combined;
    }

    public FeatureDataset transformDataset(
            List<ProcessedTask> tasks) {

        double[][] features = new double[tasks.size()][];

        double[] targets = new double[tasks.size()];

        for (int i = 0; i < tasks.size(); i++) {

            ProcessedTask task = tasks.get(i);

            features[i] = transformTask(task);

            targets[i] =
                    task.getTask().getEffortHours();
        }

        return new FeatureDataset(features, targets);
    }

    public int getTextFeatureCount() {
        return vocabulary.size();
    }

    public int getStructuredFeatureCount() {
        return encoder.size();
    }

    public int getTotalFeatureCount() {
        return vocabulary.size() + encoder.size();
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

        FeatureDataset trainingDataset =
            pipeline.transformDataset(
                split.getTrainingData());

        FeatureDataset testingDataset =
            pipeline.transformDataset(
                split.getTestingData());

        System.out.println("Text features: "
                + pipeline.getTextFeatureCount());

        System.out.println("Structured features: "
                + pipeline.getStructuredFeatureCount());

        System.out.println("Total features: "
                + pipeline.getTotalFeatureCount());

        System.out.println("\nTraining feature matrix: "
                + trainingDataset.getSampleCount()
                + " x "
                + trainingDataset.getFeatureCount());

        System.out.println("Training target count: "
                + trainingDataset.getTargets().length);

        System.out.println("\nTesting feature matrix: "
                + testingDataset.getSampleCount()
                + " x "
                + testingDataset.getFeatureCount());

        System.out.println("Testing target count: "
                + testingDataset.getTargets().length);

        System.out.println("\nFirst training target: "
                + trainingDataset.getTargets()[0]
                + " hours");

        System.out.println("Feature pipeline successful!");
    }
}