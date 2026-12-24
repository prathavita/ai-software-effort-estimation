package com.effortestimation.dataset;

import com.effortestimation.model.Task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
import java.util.Random;

public class DatasetGenerator {

    private static final int DATASET_SIZE = 10000;

    public static ArrayList<Task> generateDataset(int size) {

        Random random = new Random(42);

        HashMap<String, String[]> categories =
            TaskTaxonomy.getCategories();

        ArrayList<String> categoryList =
            new ArrayList<>(categories.keySet());

        Collections.sort(categoryList);

        ArrayList<Task> dataset = new ArrayList<>();

        for (int i = 1; i <= size; i++) {

            // 1. Select category

            String category = categoryList.get(
                random.nextInt(categoryList.size())
            );

            // 2. Select subtype

            String[] subtypes = categories.get(category);

            String subtype =
                subtypes[random.nextInt(subtypes.length)];

            // 3. Generate complexity

            String complexity =
                TaskAttributeGenerator.generateComplexity(random);

            // 4. Generate description

            String description =
                TaskDescriptionGenerator.generateDescription(
                    category,
                    subtype,
                    complexity,
                    random
                );

            // 5. Generate estimated LOC

            int loc = TaskAttributeGenerator.generateLoc(
                category,
                subtype,
                complexity,
                random
            );

            // 6. Generate developer experience

            double experience =
                TaskAttributeGenerator.generateExperience(random);

            // 7. Generate dependencies

            int dependencies =
                TaskAttributeGenerator.generateDependencies(
                    complexity,
                    random
                );

            // 8. Generate technology familiarity

            int familiarity =
                TaskAttributeGenerator.generateFamiliarity(random);

            // 9. Generate requirement clarity

            int clarity =
                TaskAttributeGenerator.generateRequirementClarity(random);

            // 10. Calculate synthetic effort

            double effort = EffortCalculator.calculateEffort(
                category,
                subtype,
                complexity,
                loc,
                experience,
                dependencies,
                familiarity,
                clarity,
                random
            );

            // 11. Create Task object

            Task task = new Task(
                i,
                description,
                category,
                subtype,
                complexity,
                loc,
                experience,
                dependencies,
                familiarity,
                clarity,
                effort
            );

            // 12. Store object

            dataset.add(task);
        }

        return dataset;
    }

    public static void main(String[] args) {

        ArrayList<Task> dataset =
            generateDataset(DATASET_SIZE);

        System.out.println(
            "Total tasks generated: " + dataset.size()
        );

        System.out.println("\nFirst 5 generated tasks:");

        for (int i = 0; i < 5; i++) {

            Task task = dataset.get(i);

            System.out.println("\n-------------------------");

            System.out.println("ID: " + task.getTaskId());

            System.out.println(
                "Description: " + task.getTaskDescription()
            );

            System.out.println(
                "Category: " + task.getTaskType()
            );

            System.out.println(
                "Subtype: " + task.getTaskSubtype()
            );

            System.out.println(
                "Complexity: " + task.getComplexity()
            );

            System.out.println(
                "LOC: " + task.getEstimatedLoc()
            );

            System.out.println(
                "Experience: " + task.getDeveloperExperience()
            );

            System.out.println(
                "Dependencies: " + task.getDependencyCount()
            );

            System.out.println(
                "Familiarity: " + task.getTechnologyFamiliarity()
            );

            System.out.println(
                "Clarity: " + task.getRequirementClarity()
            );

            System.out.println(
                "Effort: " + task.getEffortHours() + " hours"
            );
        }
    }
}