package com.effortestimation.dataset;

import java.util.HashMap;

public class DatasetGenerator {

    public static void main(String[] args) {

        HashMap<String, String[]> categories =
            TaskTaxonomy.getCategories();

        String[] complexities = {"Low", "Medium", "High"};

        int total = 0;
        int descriptionCount = 0;

        for (String category : categories.keySet()) {

            String[] subtypes = categories.get(category);

            for (String subtype : subtypes) {

                total++;

                for (String complexity : complexities) {

                    String description =
                        TaskDescriptionGenerator.generateDescription(
                            category,
                            subtype,
                            complexity
                        );

                    System.out.println(category + " | "
                        + subtype + " | "
                        + complexity + " | "
                        + description);

                    descriptionCount++;
                }
            }
        }

        System.out.println("Total categories: " + categories.size());
        System.out.println("Total subcategories: " + total);
        System.out.println("Generated descriptions: " + descriptionCount);
    }
}