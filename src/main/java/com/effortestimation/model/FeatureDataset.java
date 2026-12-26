package com.effortestimation.model;

public class FeatureDataset {

    private final double[][] features;
    private final double[] targets;

    public FeatureDataset(
            double[][] features,
            double[] targets) {

        if (features.length != targets.length) {
            throw new IllegalArgumentException(
                "Feature and target counts must match");
        }

        this.features = features;
        this.targets = targets;
    }

    public double[][] getFeatures() {
        return features;
    }

    public double[] getTargets() {
        return targets;
    }

    public int getSampleCount() {
        return features.length;
    }

    public int getFeatureCount() {
        return features.length == 0
                ? 0 : features[0].length;
    }
}