package com.effortestimation.features;

import com.effortestimation.model.ProcessedTask;
import com.effortestimation.model.DatasetSplit;
import com.effortestimation.model.Task;
import com.effortestimation.preprocessing.*;

import java.io.IOException;
import java.util.*;

public class Vocabulary {

    private final Map<String, Integer> wordToIndex =
            new LinkedHashMap<>();

    private final Map<String, Integer> documentFrequency =
            new HashMap<>();

    private int totalDocuments;

    public void fit(List<ProcessedTask> trainingData) {

        if (trainingData.isEmpty()) {
            throw new IllegalArgumentException(
                    "Training dataset cannot be empty");
        }

        wordToIndex.clear();
        documentFrequency.clear();

        totalDocuments = trainingData.size();

        // Step 1: Calculate document frequency
        for (ProcessedTask task : trainingData) {

            Set<String> uniqueWords =
                    new HashSet<>(task.getTokens());

            for (String word : uniqueWords) {

                documentFrequency.put(
                    word,
                    documentFrequency.getOrDefault(word, 0) + 1
                );
            }
        }

        // Step 2: Collect unique words
        List<String> words =
                new ArrayList<>(documentFrequency.keySet());

        // Step 3: Sort vocabulary
        Collections.sort(words);

        // Step 4: Assign a unique index
        for (int i = 0; i < words.size(); i++) {

            wordToIndex.put(words.get(i), i);
        }
    }

    public int getIndex(String word) {

        return wordToIndex.getOrDefault(word, -1);
    }

    public int getDocumentFrequency(String word) {

        return documentFrequency.getOrDefault(word, 0);
    }

    public int getTotalDocuments() {

        return totalDocuments;
    }

    public int size() {

        return wordToIndex.size();
    }

    public Map<String, Integer> getWordToIndex() {

        return Collections.unmodifiableMap(wordToIndex);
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

        System.out.println("Training documents: "
                + vocabulary.getTotalDocuments());

        System.out.println("Vocabulary size: "
                + vocabulary.size());

        System.out.println("\nFirst 20 vocabulary words:");

        int count = 0;

        for (Map.Entry<String, Integer> entry :
                vocabulary.getWordToIndex().entrySet()) {

            if (count == 20) {
                break;
            }

            System.out.println(
                entry.getKey()
                + " | Index: " + entry.getValue()
                + " | DF: "
                + vocabulary.getDocumentFrequency(entry.getKey())
            );

            count++;
        }
    }
}