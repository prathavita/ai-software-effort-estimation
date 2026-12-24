package com.effortestimation.dataset;

import java.util.HashMap;
import java.util.Arrays;

public class DatasetGenerator {

    public static void main(String[] args) {

        HashMap<String, String[]> categories =
            TaskTaxonomy.getCategories();

        int total = 0;

        for (String category : categories.keySet()) {

            String[] subtypes = categories.get(category);

            System.out.println(category);
            System.out.println(Arrays.toString(subtypes));

            total += subtypes.length;
        }

        System.out.println("Total categories: " + categories.size());
        System.out.println("Total subcategories: " + total);
    }
}