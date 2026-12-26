package com.effortestimation.features;

import com.effortestimation.model.*;
import com.effortestimation.preprocessing.*;

import java.io.IOException;
import java.util.*;

public class TFIDFVectorizer {

    private final Vocabulary vocabulary;

    public TFIDFVectorizer(Vocabulary vocabulary) {

        if (vocabulary.getTotalDocuments() == 0) {
            throw new IllegalArgumentException(
                "Vocabulary must be fitted first");
        }

        this.vocabulary = vocabulary;
    }

    public double[] transform(List<String> tokens) {

        double[] vector = new double[vocabulary.size()];

        if (tokens.isEmpty()) {
            return vector;
        }

        Map<String, Integer> termFrequency =
                new HashMap<>();

        // Step 1: Count word occurrences
        for (String word : tokens) {

            termFrequency.put(
                word,
                termFrequency.getOrDefault(word, 0) + 1
            );
        }

        // Step 2: Calculate TF-IDF
        for (Map.Entry<String, Integer> entry :
                termFrequency.entrySet()) {

            String word = entry.getKey();

            int index = vocabulary.getIndex(word);

            // Ignore unknown words
            if (index == -1) {
                continue;
            }

            double tf =
                (double) entry.getValue() / tokens.size();

            int df =
                vocabulary.getDocumentFrequency(word);

            int totalDocuments =
                vocabulary.getTotalDocuments();

            double idf = Math.log(
                (totalDocuments + 1.0) / (df + 1.0)
            ) + 1.0;

            vector[index] = tf * idf;
        }

        return vector;
    }

    public double[][] transformDataset(
            List<ProcessedTask> tasks) {

        double[][] matrix = new double[tasks.size()][];

        for (int i = 0; i < tasks.size(); i++) {

            matrix[i] = transform(
                tasks.get(i).getTokens()
            );
        }

        return matrix;
    }

    public static void main(String[] args)
            throws IOException {

        List<Task> tasks = CsvDatasetReader.readDataset(
            "data/software_effort_dataset.csv");

        List<ProcessedTask> processed =
            DatasetPreprocessor.preprocessDataset(tasks);

        DatasetSplit split =
            DatasetSplitter.split(processed, 0.8, 42);

        Vocabulary vocabulary = new Vocabulary();

        vocabulary.fit(split.getTrainingData());

        TFIDFVectorizer vectorizer =
            new TFIDFVectorizer(vocabulary);

        double[][] trainingMatrix =
            vectorizer.transformDataset(
                split.getTrainingData());

        double[][] testingMatrix =
            vectorizer.transformDataset(
                split.getTestingData());

        System.out.println("Vocabulary size: "
                + vocabulary.size());

        System.out.println("Training matrix: "
                + trainingMatrix.length + " x "
                + vocabulary.size());

        System.out.println("Testing matrix: "
                + testingMatrix.length + " x "
                + vocabulary.size());

        ProcessedTask first =
            split.getTrainingData().get(0);

        System.out.println("\nOriginal description: "
                + first.getTask().getTaskDescription());

        System.out.println("Tokens: "
                + first.getTokens());

        System.out.println("\nNon-zero TF-IDF features:");

        for (Map.Entry<String, Integer> entry :
                vocabulary.getWordToIndex().entrySet()) {

            double value =
                trainingMatrix[0][entry.getValue()];

            if (value > 0) {

                System.out.printf(
                    "%s : %.6f%n",
                    entry.getKey(), value
                );
            }
        }
    }
}
