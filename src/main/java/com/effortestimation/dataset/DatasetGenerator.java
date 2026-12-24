package com.effortestimation.dataset;

import java.util.HashMap;

public class DatasetGenerator {

    public static void main(String[] args) {

        HashMap<String, String[]> categories =
            TaskTaxonomy.getCategories();

        int total = 0;

        for (String category : categories.keySet()) {
            total += categories.get(category).length;
        }

        System.out.println("Total categories: " + categories.size());
        System.out.println("Total subcategories: " + total);

        System.out.println("Generated descriptions:");

        for (int i = 0; i < 10; i++) {
            System.out.println(
                TaskDescriptionGenerator.generateDescription()
            );
        }
    }
}
