package com.effortestimation.dataset;

import java.util.HashMap;

public class TaskTaxonomy {
    public static HashMap<String, String[]> getCategories() {


     HashMap<String, String[]> categories = new HashMap<>();

        categories.put("Frontend Development", new String[]{
            "UI Components",
            "Responsive Design",
            "State Management",
            "Accessibility",
            "Form Validation",
            "Client Side Routing"
        });

        categories.put("Backend Development", new String[]{
            "REST API",
            "Business Logic",
            "Microservices",
            "Background Jobs",
            "Caching",
            "File Processing"
        });

        categories.put("Database Engineering", new String[]{
            "Schema Design",
            "Indexing",
            "Query Optimization",
            "Data Migration",
            "Transactions",
            "Database Replication"
        });

        categories.put("Security", new String[]{
            "Authentication",
            "Authorization",
            "Encryption",
            "Vulnerability Remediation",
            "Audit Logging",
            "Session Management"
        });

        categories.put("System Design", new String[]{
            "Application Architecture",
            "Design Patterns",
            "Distributed Systems",
            "Scalability",
            "Event Driven Architecture",
            "Service Communication"
        });

        categories.put("API and Integration", new String[]{
            "Payment Gateway",
            "Third Party API",
            "Webhooks",
            "Message Queues",
            "API Gateway",
            "External Data Synchronization"
        });

        categories.put("Testing and QA", new String[]{
            "Unit Testing",
            "Integration Testing",
            "Regression Testing",
            "Performance Testing",
            "Test Automation",
            "End to End Testing"
        });

        categories.put("DevOps", new String[]{
            "CI/CD",
            "Docker",
            "Kubernetes",
            "Deployment Automation",
            "Infrastructure Configuration",
            "Build Automation"
        });

        categories.put("Cloud Engineering", new String[]{
            "Cloud Storage",
            "Serverless Functions",
            "Infrastructure Provisioning",
            "Cloud Networking",
            "Cloud Migration",
            "Auto Scaling"
        });

        categories.put("Maintenance", new String[]{
            "Bug Fixing",
            "Code Refactoring",
            "Dependency Upgrades",
            "Legacy Migration",
            "Technical Debt Reduction",
            "Backward Compatibility"
        });

        categories.put("Data Engineering", new String[]{
            "ETL Pipelines",
            "Data Cleaning",
            "Batch Processing",
            "Data Validation",
            "Stream Processing",
            "Data Warehousing"
        });

        categories.put("AI and ML", new String[]{
            "Data Preprocessing",
            "Feature Engineering",
            "Model Training",
            "Model Evaluation",
            "Inference Integration",
            "Model Monitoring"
        });

        categories.put("Performance Engineering", new String[]{
            "Load Balancing",
            "Memory Optimization",
            "Concurrency",
            "Application Profiling",
            "Latency Optimization",
            "Resource Optimization"
        });

        categories.put("Requirements and Design", new String[]{
            "Requirement Analysis",
            "Feasibility Analysis",
            "UI/UX Design",
            "Technical Specifications",
            "Prototyping",
            "Acceptance Criteria"
        });

        categories.put("Documentation", new String[]{
            "API Documentation",
            "Architecture Documentation",
            "Developer Guides",
            "Database Documentation",
            "Deployment Documentation",
            "User Manuals"
        });

        categories.put("Monitoring and Reliability", new String[]{
            "Application Logging",
            "Alerting",
            "Disaster Recovery",
            "Fault Tolerance",
            "Health Checks",
            "Incident Management"
        });

        return categories;
    }
}
    
    

