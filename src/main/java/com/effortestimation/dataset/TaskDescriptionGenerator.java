 package com.effortestimation.dataset;
import java.util.HashMap;
import java.util.Random;

public final class TaskDescriptionGenerator {
    private static final Random random = new Random(42);
    private static final HashMap<String, String[][]> templates = TaskTemplates.getTemplates();
    private static final HashMap<String, String[]> categories = TaskTaxonomy.getCategories();
    private static final String[] modules = {"User Management", "Order Management", "Inventory Management", "Payment Management", "Employee Management", "Booking Management", "Product Management", "Notification Management"};
    private TaskDescriptionGenerator() {}
    public static String generateDescription(String category, String subtype, String complexity) {
        return generateDescription(category, subtype, complexity, random);
    }
    public static String generateDescription(String category, String subtype, String complexity, Random rng) {
        String[] subtypes = categories.get(category);
        if (subtypes == null || !java.util.Arrays.asList(subtypes).contains(subtype)) {
            throw new IllegalArgumentException("Invalid category/subtype: " + category + "/" + subtype);
        }
        int level = switch (complexity) {
            case "Low" -> 0;
            case "Medium" -> 1;
            case "High" -> 2;
            default -> throw new IllegalArgumentException("Invalid complexity: " + complexity);
        };
        String[][] rows = templates.get(subtype);
        if (rows == null) throw new IllegalArgumentException("Missing templates: " + subtype);
        String template = rows[level][rng.nextInt(rows[level].length)];
        String module = modules[rng.nextInt(modules.length)];
        return String.format(template, module);
    }
}
