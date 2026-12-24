package com.effortestimation.dataset;

import com.effortestimation.model.Task;

import java.util.List;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Arrays;
import java.util.Set;

public class DatasetValidator {

    public static void validate(List<Task> dataset) {

        Set<Integer> ids = new HashSet<>();
        Set<String> descriptions = new HashSet<>();
        Set<String> categories = new HashSet<>();
        Set<String> subtypes = new HashSet<>();

        HashMap<String, Integer> complexityCounts =
            new HashMap<>();

        HashMap<String, Integer> categoryCounts =
            new HashMap<>();

        HashMap<String, String[]> taxonomy =
            TaskTaxonomy.getCategories();

        int invalidRecords = 0;
        int duplicateIds = 0;
        int duplicateDescriptions = 0;
        int missingRecords = 0;

        double minEffort = Double.POSITIVE_INFINITY;
        double maxEffort = Double.NEGATIVE_INFINITY;
        double totalEffort = 0;

        int validRecords = 0;

        for (Task task : dataset) {

            if (task == null) {
                missingRecords++;
                invalidRecords++;
                continue;
            }

            // Check duplicate IDs

            boolean uniqueId = ids.add(task.getTaskId());

            if (!uniqueId) {
                duplicateIds++;
            }

            // Check missing text values

            if (isMissing(task.getTaskDescription())
                || isMissing(task.getTaskType())
                || isMissing(task.getTaskSubtype())
                || isMissing(task.getComplexity())) {

                missingRecords++;
                invalidRecords++;
                continue;
            }

            String category = task.getTaskType();
            String subtype = task.getTaskSubtype();
            String complexity = task.getComplexity();

            double effort = task.getEffortHours();

            // Check category and subtype relationship

            boolean validCategory =
                taxonomy.containsKey(category);

            boolean validSubtype =
                validCategory &&
                Arrays.asList(taxonomy.get(category))
                      .contains(subtype);

            // Check complexity

            boolean validComplexity =
                complexity.equals("Low")
                || complexity.equals("Medium")
                || complexity.equals("High");

            // Validate record

            if (!uniqueId
                || task.getTaskId() <= 0
                || !validCategory
                || !validSubtype
                || !validComplexity
                || task.getEstimatedLoc() < 0
                || !Double.isFinite(
                    task.getDeveloperExperience())
                || task.getDeveloperExperience() < 0
                || task.getDeveloperExperience() > 15
                || task.getDependencyCount() < 0
                || task.getTechnologyFamiliarity() < 1
                || task.getTechnologyFamiliarity() > 5
                || task.getRequirementClarity() < 1
                || task.getRequirementClarity() > 5
                || !Double.isFinite(effort)
                || effort <= 0) {

                invalidRecords++;
                continue;
            }

            validRecords++;

            // Check duplicate descriptions

            if (!descriptions.add(
                    task.getTaskDescription())) {

                duplicateDescriptions++;
            }

            // Track category coverage

            categories.add(category);
            subtypes.add(subtype);

            // Count complexity distribution

            complexityCounts.put(
                complexity,
                complexityCounts.getOrDefault(
                    complexity, 0) + 1
            );

            // Count category distribution

            categoryCounts.put(
                category,
                categoryCounts.getOrDefault(
                    category, 0) + 1
            );

            // Calculate effort statistics

            minEffort = Math.min(minEffort, effort);
            maxEffort = Math.max(maxEffort, effort);

            totalEffort += effort;
        }

        System.out.println(
            "\n========== DATASET VALIDATION =========="
        );

        System.out.println(
            "Total records: " + dataset.size());

        System.out.println(
            "Valid records: " + validRecords);

        System.out.println(
            "Invalid records: " + invalidRecords);

        System.out.println(
            "Missing-value records: " + missingRecords);

        System.out.println(
            "Unique IDs: " + ids.size());

        System.out.println(
            "Duplicate IDs: " + duplicateIds);

        System.out.println(
            "Unique descriptions: " + descriptions.size());

        System.out.println(
            "Duplicate descriptions: "
            + duplicateDescriptions);

        System.out.println(
            "Categories covered: " + categories.size());

        System.out.println(
            "Subcategories covered: " + subtypes.size());

        System.out.println("\nComplexity distribution:");

        complexityCounts.forEach((key, value) ->
            System.out.println(key + ": " + value)
        );

        System.out.println("\nCategory distribution:");

        categoryCounts.forEach((key, value) ->
            System.out.println(key + ": " + value)
        );

        System.out.println("\nEffort statistics:");

        if (validRecords > 0) {

            System.out.printf(
                "Minimum effort: %.2f hours%n",
                minEffort);

            System.out.printf(
                "Maximum effort: %.2f hours%n",
                maxEffort);

            System.out.printf(
                "Average effort: %.2f hours%n",
                totalEffort / validRecords);
        }

        if (invalidRecords == 0
            && dataset.size() == 10000
            && categories.size() == 16
            && subtypes.size() == 96
            && complexityCounts.size() == 3) {

            System.out.println(
                "\nVALIDATION PASSED");

        } else {

            throw new IllegalStateException(
                "Dataset validation failed");
        }
    }

    private static boolean isMissing(String value) {

        return value == null || value.isBlank();
    }
}
