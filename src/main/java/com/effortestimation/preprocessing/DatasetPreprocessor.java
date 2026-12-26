package com.effortestimation.preprocessing;

import com.effortestimation.model.Task;
import com.effortestimation.model.ProcessedTask;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DatasetPreprocessor {

    public static List<ProcessedTask> preprocessDataset(
            List<Task> tasks) {

        List<ProcessedTask> processedTasks = new ArrayList<>();

        for (Task task : tasks) {

            List<String> tokens =
                TextPreprocessor.tokenize(
                    task.getTaskDescription()
                );

            ProcessedTask processedTask =
                new ProcessedTask(task, tokens);

            processedTasks.add(processedTask);
        }

        return processedTasks;
    }

    public static void main(String[] args) throws IOException {

        List<Task> tasks = CsvDatasetReader.readDataset(
                "data/software_effort_dataset.csv");

        List<ProcessedTask> processedTasks =
                preprocessDataset(tasks);

        System.out.println("Original records: " + tasks.size());

        System.out.println("Processed records: "
                + processedTasks.size());

        int emptyDescriptions = 0;
        long totalTokens = 0;

        for (ProcessedTask task : processedTasks) {

            totalTokens += task.getTokens().size();

            if (task.getTokens().isEmpty()) {
                emptyDescriptions++;
            }
        }

        System.out.println("Empty token lists: "
                + emptyDescriptions);

        System.out.println("Total tokens: " + totalTokens);

        for (int i = 0;
                i < Math.min(5, processedTasks.size()); i++) {

            ProcessedTask processed = processedTasks.get(i);

            System.out.println("\nTask ID: "
                    + processed.getTask().getTaskId());

            System.out.println("Original: "
                    + processed.getTask().getTaskDescription());

            System.out.println("Tokens: "
                    + processed.getTokens());
        }
    }
}