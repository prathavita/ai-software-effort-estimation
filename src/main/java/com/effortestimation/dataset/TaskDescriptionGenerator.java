package com.effortestimation.dataset;

import java.util.Random;

public class TaskDescriptionGenerator {

    private static final Random random = new Random();

    public static String generateDescription() {

        String[] modules = {
            "User Management",
            "Order Management",
            "Inventory Management",
            "Payment Management",
            "Employee Management",
            "Booking Management",
            "Product Management",
            "Notification Management"
        };

        String module = modules[random.nextInt(modules.length)];

        return "Develop a REST API for " + module;
    }
}