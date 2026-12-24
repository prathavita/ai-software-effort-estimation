package com.effortestimation.dataset;

import java.util.HashMap;
import java.util.Random;

public class EffortCalculator {

    private static final HashMap<String, Double> baseEfforts =
        new HashMap<>();

    static {

        baseEfforts.put("Frontend Development", 3.0);
        baseEfforts.put("Backend Development", 4.0);
        baseEfforts.put("Database Engineering", 4.0);
        baseEfforts.put("Security", 5.0);
        baseEfforts.put("System Design", 6.0);
        baseEfforts.put("API and Integration", 4.5);
        baseEfforts.put("Testing and QA", 3.0);
        baseEfforts.put("DevOps", 4.5);
        baseEfforts.put("Cloud Engineering", 5.0);
        baseEfforts.put("Maintenance", 3.0);
        baseEfforts.put("Data Engineering", 5.0);
        baseEfforts.put("AI and ML", 6.0);
        baseEfforts.put("Performance Engineering", 5.0);
        baseEfforts.put("Requirements and Design", 3.0);
        baseEfforts.put("Documentation", 2.0);
        baseEfforts.put("Monitoring and Reliability", 4.0);
    }

    public static double calculateEffort(
        String taskType,
        String taskSubtype,
        String complexity,
        int estimatedLoc,
        double developerExperience,
        int dependencyCount,
        int technologyFamiliarity,
        int requirementClarity,
        Random random
    ) {

        // Input validation

        if (!baseEfforts.containsKey(taskType)) {
            throw new IllegalArgumentException("Invalid task type");
        }

        if (estimatedLoc < 0 ||
            !Double.isFinite(developerExperience) ||
            developerExperience < 0 ||
            dependencyCount < 0) {

            throw new IllegalArgumentException(
                "Negative or invalid input values"
            );
        }

        if (technologyFamiliarity < 1 ||
            technologyFamiliarity > 5 ||
            requirementClarity < 1 ||
            requirementClarity > 5) {

            throw new IllegalArgumentException(
                "Ratings must be between 1 and 5"
            );
        }

        // 1. Base effort

        double baseEffort = baseEfforts.get(taskType);

        // 2. Subcategory adjustment

        baseEffort *= getSubtypeMultiplier(taskSubtype);

        // 3. LOC effort

        double locEffort = estimatedLoc / 50.0;

        // 4. Complexity multiplier

        double complexityMultiplier =
            getComplexityMultiplier(complexity);

        // 5. Developer experience

        double experienceMultiplier =
            Math.max(0.7, 1.4 - developerExperience * 0.1);

        // 6. Dependencies

        double dependencyMultiplier =
            1.0 + dependencyCount * 0.08;

        // 7. Technology familiarity

        double familiarityMultiplier =
            1.0 + (5 - technologyFamiliarity) * 0.12;

        // 8. Requirement clarity

        double clarityMultiplier =
            1.0 + (5 - requirementClarity) * 0.15;

        // 9. Random variation: -15% to +15%

        double noise =
            0.85 + random.nextDouble() * 0.30;

        // 10. Final effort calculation

        double effort =
            (baseEffort + locEffort)
            * complexityMultiplier
            * experienceMultiplier
            * dependencyMultiplier
            * familiarityMultiplier
            * clarityMultiplier
            * noise;

        // Round to two decimal places

        return Math.round(effort * 100.0) / 100.0;
    }

    private static double getComplexityMultiplier(
        String complexity
    ) {

        switch (complexity) {

            case "Low":
                return 1.0;

            case "Medium":
                return 1.6;

            case "High":
                return 2.5;

            default:
                throw new IllegalArgumentException(
                    "Invalid complexity: " + complexity
                );
        }
    }

    private static double getSubtypeMultiplier(
        String subtype
    ) {

        switch (subtype) {

            case "Distributed Systems":
            case "Database Replication":
            case "Disaster Recovery":
            case "Model Training":
            case "Kubernetes":
            case "Cloud Migration":
                return 1.4;

            case "Microservices":
            case "Encryption":
            case "Payment Gateway":
            case "Concurrency":
            case "Stream Processing":
            case "Fault Tolerance":
                return 1.2;

            default:
                return 1.0;
        }
    }
}