package com.effortestimation.dataset;

import java.util.Random;

public class EffortCalculatorTest {

    public static void main(String[] args) {

        double effort = EffortCalculator.calculateEffort(
            "Backend Development",
            "REST API",
            "Medium",
            250,
            2.0,
            3,
            4,
            5,
            new Random(42)
        );

        System.out.println("Estimated effort: " + effort + " hours");
    }
}