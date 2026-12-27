
package com.effortestimation.features;

import java.util.List;

import com.effortestimation.model.Task;
import com.effortestimation.model.ProcessedTask;
import com.effortestimation.model.DatasetSplit;
import com.effortestimation.model.FeatureDataset;

import com.effortestimation.preprocessing.CsvDatasetReader;
import com.effortestimation.preprocessing.DatasetPreprocessor;
import com.effortestimation.preprocessing.DatasetSplitter;

public class ScalingValidator {

    private static final double TOLERANCE = 0.000001;

    public static void validateDimensions(
            double[][] original,
            double[][] scaled) {

        if (original.length != scaled.length) {
            throw new IllegalStateException(
                "Row count mismatch"
            );
        }

        for (int i = 0; i < original.length; i++) {

            if (original[i].length != scaled[i].length) {
                throw new IllegalStateException(
                    "Column count mismatch"
                );
            }

            for (double value : scaled[i]) {

                if (!Double.isFinite(value)) {
                    throw new IllegalStateException(
                        "Invalid scaled value"
                    );
                }
            }
        }
    }

    public static void validateTrainingData(
            double[][] original,
            double[][] scaled) {

        validateDimensions(original, scaled);

        int rows = scaled.length;
        int columns = scaled[0].length;

        int validColumns = 0;
        int constantColumns = 0;
        int invalidColumns = 0;

        for (int j = 0; j < columns; j++) {

            double sum = 0;
            boolean constant = true;

            for (int i = 0; i < rows; i++) {

                sum += scaled[i][j];

                if (original[i][j] != original[0][j]) {
                    constant = false;
                }
            }

            double mean = sum / rows;

            double sumSquaredDifference = 0;

            for (int i = 0; i < rows; i++) {

                double difference = scaled[i][j] - mean;

                sumSquaredDifference +=
                    difference * difference;
            }

            double standardDeviation = Math.sqrt(
                sumSquaredDifference / rows
            );

            boolean validMean =
                Math.abs(mean) < TOLERANCE;

            if (constant) {

                if (validMean
                        && standardDeviation < TOLERANCE) {
                    constantColumns++;
                } else {
                    invalidColumns++;
                }

            } else if (validMean
                    && Math.abs(standardDeviation - 1.0)
                        < TOLERANCE) {

                validColumns++;

            } else {
                invalidColumns++;
            }
        }

        System.out.println(
            "Total feature columns: " + columns
        );

        System.out.println(
            "Standardized columns: " + validColumns
        );

        System.out.println(
            "Constant columns: " + constantColumns
        );

        System.out.println(
            "Invalid columns: " + invalidColumns
        );

        if (invalidColumns > 0) {
            throw new IllegalStateException(
                "Feature scaling validation failed"
            );
        }
    }

    public static void main(String[] args) throws Exception {

        List<Task> tasks = CsvDatasetReader.readDataset(
            "data/software_effort_dataset.csv"
        );

        List<ProcessedTask> processedTasks =
            DatasetPreprocessor.preprocessDataset(tasks);

        DatasetSplit split = DatasetSplitter.split(
            processedTasks, 0.8, 42
        );

        FeaturePipeline pipeline = new FeaturePipeline();

        pipeline.fit(split.getTrainingData());

        FeatureDataset trainingDataset =
            pipeline.transformDataset(
                split.getTrainingData()
            );

        FeatureDataset testingDataset =
            pipeline.transformDataset(
                split.getTestingData()
            );

        double[][] trainingFeatures =
            trainingDataset.getFeatures();

        double[][] testingFeatures =
            testingDataset.getFeatures();

        StandardScaler scaler = new StandardScaler();

        // Fit only on training data
        scaler.fit(trainingFeatures);

        double[][] scaledTrainingFeatures =
            scaler.transformDataset(trainingFeatures);

        double[][] scaledTestingFeatures =
            scaler.transformDataset(testingFeatures);

        System.out.println(
            "\nTRAINING DATA VALIDATION"
        );

        validateTrainingData(
            trainingFeatures,
            scaledTrainingFeatures
        );

        System.out.println(
            "\nTESTING DATA VALIDATION"
        );

        validateDimensions(
            testingFeatures,
            scaledTestingFeatures
        );

        System.out.println(
            "Testing dimensions and values are valid"
        );

        System.out.println(
            "\nTraining records: "
            + scaledTrainingFeatures.length
        );

        System.out.println(
            "Testing records: "
            + scaledTestingFeatures.length
        );

        System.out.println(
            "\nFEATURE SCALING VALIDATION COMPLETED"
        );
    }
}
