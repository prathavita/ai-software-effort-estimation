package com.effortestimation.dataset;

import java.util.Random;

public class TaskAttributeGenerator {

    public static String generateComplexity(Random random) {

        int value = random.nextInt(100);

        if (value < 30) {
            return "Low";
        }

        if (value < 80) {
            return "Medium";
        }

        return "High";
    }

    public static int generateLoc(
        String category,
        String subtype,
        String complexity,
        Random random
    ) {

        if (category.equals("Documentation")
            || subtype.equals("Requirement Analysis")
            || subtype.equals("Feasibility Analysis")
            || subtype.equals("Technical Specifications")
            || subtype.equals("Acceptance Criteria")
            || subtype.equals("UI/UX Design")
            || subtype.equals("Application Architecture")) {

            return 0;
        }

        switch (complexity) {

            case "Low":
                return randomBetween(10, 150, random);

            case "Medium":
                return randomBetween(100, 500, random);

            case "High":
                return randomBetween(300, 1500, random);

            default:
                throw new IllegalArgumentException(
                    "Invalid complexity"
                );
        }
    }

    public static double generateExperience(Random random) {

        double experience = random.nextDouble() * 15;

        return Math.round(experience * 10.0) / 10.0;
    }

    public static int generateDependencies(
        String complexity,
        Random random
    ) {

        switch (complexity) {

            case "Low":
                return randomBetween(0, 2, random);

            case "Medium":
                return randomBetween(1, 5, random);

            case "High":
                return randomBetween(3, 12, random);

            default:
                throw new IllegalArgumentException(
                    "Invalid complexity"
                );
        }
    }

    public static int generateFamiliarity(Random random) {

        return randomBetween(1, 5, random);
    }

    public static int generateRequirementClarity(Random random) {

        return randomBetween(1, 5, random);
    }

    private static int randomBetween(
        int min,
        int max,
        Random random
    ) {

        return min + random.nextInt(max - min + 1);
    }
}