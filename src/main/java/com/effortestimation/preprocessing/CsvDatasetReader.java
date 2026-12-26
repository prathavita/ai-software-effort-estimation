package com.effortestimation.preprocessing;

import com.effortestimation.model.Task;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.Reader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvDatasetReader {

    public static List<Task> readDataset(String filePath)
            throws IOException {

        List<Task> tasks = new ArrayList<>();

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .build();

        try (
            Reader reader = Files.newBufferedReader(
                    Path.of(filePath),
                    StandardCharsets.UTF_8);

            CSVParser parser = format.parse(reader)
        ) {

            for (CSVRecord record : parser) {

                Task task = new Task(
                    Integer.parseInt(record.get("task_id")),
                    record.get("task_description"),
                    record.get("task_type"),
                    record.get("task_subtype"),
                    record.get("complexity"),
                    Integer.parseInt(record.get("estimated_loc")),
                    Double.parseDouble(record.get("developer_experience")),
                    Integer.parseInt(record.get("dependency_count")),
                    Integer.parseInt(record.get("technology_familiarity")),
                    Integer.parseInt(record.get("requirement_clarity")),
                    Double.parseDouble(record.get("effort_hours"))
                );

                tasks.add(task);
            }
        }

        return tasks;
    }

    public static void main(String[] args) throws IOException {

        List<Task> tasks = readDataset(
                "data/software_effort_dataset.csv");

        System.out.println("Total records loaded: " + tasks.size());

        if (!tasks.isEmpty()) {
            Task first = tasks.get(0);

            System.out.println("Task ID: " + first.getTaskId());
            System.out.println("Description: " + first.getTaskDescription());
            System.out.println("Complexity: " + first.getComplexity());
            System.out.println("Effort: " + first.getEffortHours());
        }
    }
}