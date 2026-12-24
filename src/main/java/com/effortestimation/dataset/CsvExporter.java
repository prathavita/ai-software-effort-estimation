package com.effortestimation.dataset;

import com.effortestimation.model.Task;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class CsvExporter {

    public static void export(
        List<Task> dataset,
        String filePath
    ) throws IOException {

        Path path = Path.of(filePath);

        // Create parent directory if required

        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        // Open CSV file

        try (BufferedWriter writer =
            Files.newBufferedWriter(
                path,
                StandardCharsets.UTF_8
            )) {

            // Write column names

            writer.write(
                "task_id,"
                + "task_description,"
                + "task_type,"
                + "task_subtype,"
                + "complexity,"
                + "estimated_loc,"
                + "developer_experience,"
                + "dependency_count,"
                + "technology_familiarity,"
                + "requirement_clarity,"
                + "effort_hours"
            );

            writer.newLine();

            // Write each Task object

            for (Task task : dataset) {

                String row = String.join(",",

                    String.valueOf(task.getTaskId()),

                    escape(task.getTaskDescription()),

                    escape(task.getTaskType()),

                    escape(task.getTaskSubtype()),

                    escape(task.getComplexity()),

                    String.valueOf(task.getEstimatedLoc()),

                    String.valueOf(
                        task.getDeveloperExperience()
                    ),

                    String.valueOf(
                        task.getDependencyCount()
                    ),

                    String.valueOf(
                        task.getTechnologyFamiliarity()
                    ),

                    String.valueOf(
                        task.getRequirementClarity()
                    ),

                    String.valueOf(task.getEffortHours())
                );

                writer.write(row);
                writer.newLine();
            }
        }

        System.out.println(
            "CSV exported successfully: "
            + path.toAbsolutePath()
        );
    }

    private static String escape(String value) {

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}