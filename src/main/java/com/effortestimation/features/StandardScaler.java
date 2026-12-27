
package com.effortestimation.features;

public class StandardScaler {

    private double[] means;
    private double[] standardDeviations;
    private boolean fitted = false;

    public void fit(double[][] features) {

        if (features == null || features.length == 0
                || features[0] == null
                || features[0].length == 0) {
            throw new IllegalArgumentException(
                "Training features cannot be empty"
            );
        }

        int rows = features.length;
        int columns = features[0].length;

        fitted = false;

        means = new double[columns];
        standardDeviations = new double[columns];

        // Validate feature dimensions and values
        for (double[] row : features) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException(
                    "Inconsistent feature dimensions"
                );
            }

            for (double value : row) {
                if (!Double.isFinite(value)) {
                    throw new IllegalArgumentException(
                        "Invalid numerical feature"
                    );
                }
            }
        }

        // Calculate mean for every column
        for (int j = 0; j < columns; j++) {

            double sum = 0;

            for (int i = 0; i < rows; i++) {
                sum += features[i][j];
            }

            means[j] = sum / rows;
        }

        // Calculate standard deviation
        for (int j = 0; j < columns; j++) {

            double sumSquaredDifference = 0;

            for (int i = 0; i < rows; i++) {

                double difference =
                    features[i][j] - means[j];

                sumSquaredDifference +=
                    difference * difference;
            }

            standardDeviations[j] = Math.sqrt(
                sumSquaredDifference / rows
            );

            // Prevent division by zero
            if (standardDeviations[j] == 0.0) {
                standardDeviations[j] = 1.0;
            }
        }

        fitted = true;
    }

    public double[] transform(double[] features) {

        if (!fitted) {
            throw new IllegalStateException(
                "Scaler must be fitted first"
            );
        }

        if (features == null
                || features.length != means.length) {
            throw new IllegalArgumentException(
                "Feature dimension mismatch"
            );
        }

        double[] scaled = new double[features.length];

        for (int j = 0; j < features.length; j++) {

            if (!Double.isFinite(features[j])) {
                throw new IllegalArgumentException(
                    "Invalid numerical feature"
                );
            }

            scaled[j] =
                (features[j] - means[j])
                / standardDeviations[j];
        }

        return scaled;
    }

    public double[][] transformDataset(double[][] features) {

        if (!fitted) {
            throw new IllegalStateException(
                "Scaler must be fitted first"
            );
        }

        double[][] scaled = new double[features.length][];

        for (int i = 0; i < features.length; i++) {
            scaled[i] = transform(features[i]);
        }

        return scaled;
    }
}
