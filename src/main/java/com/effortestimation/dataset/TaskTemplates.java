package com.effortestimation.dataset;

import java.util.HashMap;

public final class TaskTemplates {
    private TaskTemplates() {}
    public static HashMap<String, String[][]> getTemplates() {
        HashMap<String, String[][]> templates = new HashMap<>();
        add(templates,"UI Components","a reusable button","an interactive data table","a configurable component library");
        add(templates,"Responsive Design","a mobile layout","adaptive multi-column layouts","responsive layouts across complex dashboards");
        add(templates,"State Management","local component state","shared application state","synchronized state with optimistic updates");
        add(templates,"Accessibility","accessible form labels","keyboard navigation and focus management","accessible dynamic widgets with screen reader support");
        add(templates,"Form Validation","required field checks","cross-field validation","dynamic multi-step validation with server feedback");
        add(templates,"Client Side Routing","a static route","nested routes with guards","lazy-loaded routes with permission checks");
        add(templates,"REST API","a GET endpoint","a paginated CRUD API with validation","an idempotent transactional API with concurrency controls");
        add(templates,"Business Logic","a simple eligibility rule","a multi-condition approval workflow","a configurable rule engine with conflict resolution");
        add(templates,"Microservices","a standalone service endpoint","service discovery and health checks","distributed workflows with compensation");
        add(templates,"Background Jobs","a scheduled cleanup job","a retryable asynchronous job","distributed jobs with deduplication and recovery");
        add(templates,"Caching","an in-memory lookup cache","a TTL-based shared cache","distributed cache invalidation and consistency controls");
        add(templates,"File Processing","a CSV reader","validated batch file imports","streaming large-file processing with recovery");
        add(templates,"Schema Design","a single relational table","normalized related tables","a partitioned schema with migration compatibility");
        add(templates,"Indexing","a single-column index","composite indexes for query patterns","an index strategy for high-write workloads");
        add(templates,"Query Optimization","a simplified filter query","optimized joins using execution plans","optimized analytical queries under concurrent load");
        add(templates,"Data Migration","a single-table data transfer","validated multi-table migration","incremental migration with reconciliation and rollback");
        add(templates,"Transactions","a basic atomic update","a multi-table transaction","concurrent transactions with deadlock recovery");
        add(templates,"Database Replication","a replica health check","primary-replica synchronization","replication failover with consistency verification");
        add(templates,"Authentication","password-based login","multi-factor authentication","federated identity with token rotation");
        add(templates,"Authorization","a role check","resource-level access policies","fine-grained policy evaluation across services");
        add(templates,"Encryption","encrypted configuration storage","field-level encryption with managed keys","key rotation and encrypted data migration");
         add(templates,"Vulnerability Remediation","a dependency security patch","input validation and regression checks","coordinated security fixes across dependent services");
        add(templates,"Audit Logging","basic audit events","structured audit trails with actor identifiers","tamper-evident audit trails with retention controls");
        add(templates,"Session Management","session expiration","session renewal and revocation","distributed session lifecycle management");
        add(templates,"Application Architecture","a layered module structure","modular service boundaries","an architecture with independent deployment and failure isolation");
        add(templates,"Design Patterns","a factory abstraction","a strategy-based workflow","composable patterns for extensible workflows");
        add(templates,"Distributed Systems","a remote service call","retry and timeout policies","distributed coordination with failure recovery");
        add(templates,"Scalability","a bounded request queue","horizontal scaling configuration","adaptive scaling with backpressure");
        add(templates,"Event Driven Architecture","a domain event publisher","asynchronous event consumers","replayable event workflows with deduplication");
        add(templates,"Service Communication","a service client","resilient inter-service calls","versioned service contracts with failure isolation");
        add(templates,"Payment Gateway","a sandbox payment request","payment status reconciliation","idempotent payment workflows with refunds and reconciliation");
         add(templates,"Third Party API","an external API client","rate-limited integration with retries","resilient integration with contract changes and fallback");
        add(templates,"Webhooks","a webhook receiver","signed webhook validation","durable webhook delivery with replay protection");
        add(templates,"Message Queues","a message producer","retryable queue consumers","ordered message processing with dead-letter recovery");
        add(templates,"API Gateway","a route mapping","gateway authentication and rate limits","multi-service routing with resilience policies");
        add(templates,"External Data Synchronization","a scheduled data pull","incremental synchronization","bidirectional synchronization with conflict resolution");
        add(templates,"Unit Testing","tests for a utility method","mock-based service tests","parameterized tests for complex business invariants");
        add(templates,"Integration Testing","a database integration test","service integration tests with fixtures","multi-service integration tests with failure scenarios");
        add(templates,"Regression Testing","a smoke regression suite","automated regression coverage","risk-based regression across multiple releases");
        add(templates,"Performance Testing","a baseline load test","a concurrent workload benchmark","stress and endurance tests with bottleneck analysis");
        add(templates,"Test Automation","an automated test script","a reusable test framework","parallel test execution with isolated environments");
        add(templates,"End to End Testing","a basic user journey test","multi-step workflow tests","cross-service journeys with failure recovery scenarios");
        add(templates,"CI/CD","an automated build pipeline","a build and test pipeline with deployment gates","a multi-environment pipeline with rollback controls");
        add(templates,"Docker","a container build configuration","a multi-container development environment","hardened multi-stage images with resource controls");
        add(templates,"Kubernetes","a deployment manifest","service and health probe configuration","rolling deployments with autoscaling and disruption budgets");
        add(templates,"Deployment Automation","a deployment script","repeatable environment deployments","progressive deployments with automated rollback");
        add(templates,"Infrastructure Configuration","a configuration template","versioned environment configuration","policy-validated infrastructure configuration across environments");
        add(templates,"Build Automation","a build command wrapper","dependency-aware build tasks","parallel reproducible builds with artifact verification");
        add(templates,"Cloud Storage","a file upload integration","access-controlled object storage","storage lifecycle and cross-region recovery policies");
        add(templates,"Serverless Functions","an event-triggered function","a retryable serverless workflow","orchestrated serverless processing with failure compensation");
        add(templates,"Infrastructure Provisioning","a resource provisioning script","reusable infrastructure modules","multi-environment provisioning with policy checks");
        add(templates,"Cloud Networking","a network configuration","private subnet connectivity","segmented multi-region networking with failover");
        add(templates,"Cloud Migration","a test workload migration","a staged application migration","a coordinated migration with cutover and rollback");
        add(templates,"Auto Scaling","a CPU scaling rule","metric-based scaling policies","adaptive scaling with workload and cost constraints");
        add(templates,"Bug Fixing","a display defect fix","a reproducible workflow defect fix","a cross-service intermittent defect fix with regression coverage");
        add(templates,"Code Refactoring","a duplicated method cleanup","a service responsibility separation","a modular redesign preserving existing behavior");
        add(templates,"Dependency Upgrades","a patch version upgrade","a major library upgrade with compatibility tests","coordinated framework upgrades across services");
        add(templates,"Legacy Migration","a legacy utility replacement","a legacy module migration","a staged legacy system replacement with compatibility adapters");
        add(templates,"Technical Debt Reduction","a redundant code cleanup","a dependency and coupling reduction","a staged architectural debt reduction plan");
        add(templates,"Backward Compatibility","a compatible optional field","a versioned API adapter","a compatibility layer across multiple client versions");
        add(templates,"ETL Pipelines","a single-source extraction job","a validated transformation pipeline","an incremental multi-source pipeline with recovery");
        add(templates,"Data Cleaning","missing-value handling","deduplication and normalization","rule-based cleaning with lineage and exception tracking");
        add(templates,"Batch Processing","a scheduled batch job","chunked batch processing with retries","distributed batch processing with checkpoints");
        add(templates,"Data Validation","field type checks","cross-record consistency checks","schema evolution and quality monitoring rules");
        add(templates,"Stream Processing","a basic event filter","windowed event aggregation","stateful streaming with late-event handling");
        add(templates,"Data Warehousing","a dimension table","a dimensional reporting schema","incremental warehouse loading with historical dimensions");
        add(templates,"Data Preprocessing","missing-value treatment","a reproducible preprocessing pipeline","leakage-safe preprocessing for heterogeneous datasets");
        add(templates,"Feature Engineering","a derived numeric feature","categorical and text feature extraction","versioned feature pipelines with drift checks");
        add(templates,"Model Training","a baseline regression model","cross-validated model training","reproducible multi-model tuning with grouped validation");
        add(templates,"Model Evaluation","basic error metrics","held-out evaluation with residual analysis","robust evaluation across task groups and distribution shifts");
        add(templates,"Inference Integration","a local prediction method","a validated prediction API","versioned inference with fallback and monitoring");
        add(templates,"Model Monitoring","prediction logging","feature distribution monitoring","drift and performance monitoring with retraining triggers");
        add(templates,"Load Balancing","a round-robin routing rule","health-aware traffic routing","adaptive traffic distribution with failover");
        add(templates,"Memory Optimization","a redundant allocation removal","heap profiling and allocation reduction","memory pressure mitigation under concurrent workloads");
        add(templates,"Concurrency","a synchronized counter","thread-safe shared state","bounded concurrent processing with cancellation and recovery");
        add(templates,"Application Profiling","a method timing measurement","CPU and heap profiling","distributed performance profiling under representative workloads");
        add(templates,"Latency Optimization","a redundant call removal","request path optimization","tail-latency reduction across dependent services");
        add(templates,"Resource Optimization","a resource cleanup routine","connection pool tuning","adaptive resource allocation under variable load");
        add(templates,"Requirement Analysis","a feature requirement summary","a workflow requirements specification","a cross-team requirements analysis with conflict resolution");
        add(templates,"Feasibility Analysis","a technology feasibility check","a comparative prototype assessment","a multi-constraint feasibility study with risk analysis");
        add(templates,"UI/UX Design","a screen wireframe","an interactive multi-screen design","a validated design system for complex user journeys");
          add(templates,"Technical Specifications","a module specification","a detailed interface specification","a cross-service specification with compatibility constraints");
        add(templates,"Prototyping","a static prototype","an interactive workflow prototype","an integrated prototype validating architectural risks");
        add(templates,"Acceptance Criteria","basic feature acceptance criteria","scenario-based acceptance criteria","cross-system acceptance criteria covering failure conditions");
        add(templates,"API Documentation","an endpoint reference","a versioned API guide with examples","a comprehensive API contract and migration guide");
        add(templates,"Architecture Documentation","a component diagram","a documented architecture and data flow","a multi-system architecture guide with tradeoffs");
        add(templates,"Developer Guides","a setup guide","a development and troubleshooting guide","a cross-service onboarding and operational guide");
        add(templates,"Database Documentation","a table reference","a schema and relationship guide","a database lifecycle and migration reference");
        add(templates,"Deployment Documentation","a deployment checklist","an environment-specific deployment guide","a release and disaster recovery runbook");
        add(templates,"User Manuals","a basic feature guide","a role-specific workflow manual","a comprehensive multi-role manual with exception scenarios");
        add(templates,"Application Logging","structured log messages","correlated request logging","centralized logging with redaction and retention policies");
        add(templates,"Alerting","a threshold alert","deduplicated operational alerts","multi-signal alerting with escalation policies");
        add(templates,"Disaster Recovery","a backup verification procedure","a tested restore workflow","a coordinated recovery plan with failover drills");
        add(templates,"Fault Tolerance","a fallback response","retry and circuit breaker policies","fault isolation with graceful degradation");
        add(templates,"Health Checks","a liveness endpoint","dependency-aware readiness checks","distributed health evaluation with degradation detection");
        add(templates,"Incident Management","an incident checklist","an incident triage workflow","a coordinated incident response and postmortem process");
        return templates;
    }
    private static void add(HashMap<String, String[][]> map, String subtype,
                            String low, String medium, String high) {
        String[] scopes = {low, medium, high};
        String[][] rows = new String[3][2];
        for (int i = 0; i < scopes.length; i++) {
            rows[i][0] = "Deliver " + scopes[i] + " for %s";
            rows[i][1] = "For %s, prepare and verify " + scopes[i];
        }
        if (map.put(subtype, rows) != null) {
            throw new IllegalArgumentException("Duplicate subtype: " + subtype);
        }
    }
}
