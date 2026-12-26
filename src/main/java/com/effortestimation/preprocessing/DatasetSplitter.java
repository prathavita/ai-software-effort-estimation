package com.effortestimation.preprocessing;

import com.effortestimation.model.Task;
import com.effortestimation.model.ProcessedTask;
import com.effortestimation.model.DatasetSplit;

import java.io.IOException;
import java.util.*;

public class DatasetSplitter {

    private static String getGroupKey(ProcessedTask processed) {

        Task task = processed.getTask();

        return task.getTaskType() + "|"
                + task.getTaskSubtype() + "|"
                + task.getComplexity();
    }

    public static DatasetSplit split(
            List<ProcessedTask> tasks,
            double trainingRatio,
            long seed) {

        if (!(trainingRatio > 0 && trainingRatio < 1)) {
            throw new IllegalArgumentException(
                    "Training ratio must be between 0 and 1");
        }

        Map<String, List<ProcessedTask>> groups =
                new HashMap<>();

        // Step 1: Group related tasks
        for (ProcessedTask task : tasks) {

            String key = getGroupKey(task);

            groups.computeIfAbsent(
                key, k -> new ArrayList<>()
            ).add(task);
        }

        // Step 2: Collect and shuffle group identifiers
        List<String> groupKeys =
                new ArrayList<>(groups.keySet());

        Collections.sort(groupKeys);

        Collections.shuffle(groupKeys, new Random(seed));

        if (groupKeys.size() < 2) {
            throw new IllegalArgumentException(
                    "At least two groups are required");
        }

        // Step 3: Calculate training group count
        int trainingGroupCount =
                (int) (groupKeys.size() * trainingRatio);

        trainingGroupCount = Math.max(1,
                Math.min(trainingGroupCount,
                         groupKeys.size() - 1));

        List<ProcessedTask> trainingData =
                new ArrayList<>();

        List<ProcessedTask> testingData =
                new ArrayList<>();

        // Step 4: Allocate complete groups
        for (int i = 0; i < groupKeys.size(); i++) {

            List<ProcessedTask> group =
                    groups.get(groupKeys.get(i));

            if (i < trainingGroupCount) {
                trainingData.addAll(group);
            } else {
                testingData.addAll(group);
            }
        }

        return new DatasetSplit(trainingData, testingData);
    }

    public static void main(String[] args)
            throws IOException {

        List<Task> tasks = CsvDatasetReader.readDataset(
                "data/software_effort_dataset.csv");

        List<ProcessedTask> processedTasks =
                DatasetPreprocessor.preprocessDataset(tasks);

        DatasetSplit result =
                split(processedTasks, 0.8, 42);

        System.out.println("Total records: "
                + processedTasks.size());

        System.out.println("Training records: "
                + result.getTrainingData().size());

        System.out.println("Testing records: "
                + result.getTestingData().size());

        // Verify group separation
        Set<String> trainingGroups = new HashSet<>();
        Set<String> testingGroups = new HashSet<>();

        for (ProcessedTask task : result.getTrainingData()) {
            trainingGroups.add(getGroupKey(task));
        }

        for (ProcessedTask task : result.getTestingData()) {
            testingGroups.add(getGroupKey(task));
        }

        Set<String> overlap = new HashSet<>(trainingGroups);

        overlap.retainAll(testingGroups);

        System.out.println("Training groups: "
                + trainingGroups.size());

        System.out.println("Testing groups: "
                + testingGroups.size());

        System.out.println("Overlapping groups: "
                + overlap.size());

        if (!overlap.isEmpty()) {
            throw new IllegalStateException(
                    "Group leakage detected");
        }

        System.out.println("Dataset split successful!");
    }
}
