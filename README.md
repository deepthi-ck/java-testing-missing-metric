# java-testing-missing-metric

Task / project management service (Spring Boot 3.3, Java 17, Maven, JPA, H2, Spring Security) built to validate Testable’s **Java** language support, the white-box metrics (103 minus Multi-Point Failure Probability, Redundancy Localization, Structural Cleanliness Score, and Test Suite Streamlining) in `Testable_Strategy_Metrics_Mapping_v0.2.xlsx`, the Java rows in `Testable_Language_Version_Matrix_Verbatim_Fixed.xlsx`, and Confidence Engine categories after a genuine Testable run.

GitHub: [https://github.com/deepthi-ck/java-testing-missing-metric](https://github.com/deepthi-ck/java-testing-missing-metric)

This is a real application (users, projects, tasks, RBAC, reporting helpers, background notification queue). It is not a folder of metric-name stubs. Confidence Scores are **not** hard-coded. PASS/FAIL is decided only by Testable after you connect this repository.

## Architecture

```
java-testing-missing-metric/
├── pom.xml
├── src/main/java/com/testable/javatesting/
│   ├── JavaTestingApplication.java
│   ├── config/          Security + optional env-based demo seed
│   ├── controller/      REST adapters
│   ├── service/         Project, task, scoring, notifications
│   ├── repository/      JPA (JOIN FETCH / IN — no N+1)
│   ├── model/ dto/ validator/ exception/ security/
│   ├── concurrency/     Locked work queue + executor
│   ├── database/        Query aggregation without per-row queries
│   └── utility/         Bounded memory, search, safe logging
├── src/test/java/...    unit / integration / security / performance / functional
├── config/              Checkstyle, PMD, SpotBugs
├── infrastructure/      Terraform (CIS-oriented AWS)
├── scripts/             build, test, validate, git churn
└── docs/                metric, tool, version, security, execution coverage
```

Gate mapping: [docs/gate-coverage.md](docs/gate-coverage.md)  
99 metrics: [docs/metric-coverage.md](docs/metric-coverage.md)  
Java 8 / 11 / 17 / 21 / 25: [docs/version-compatibility.md](docs/version-compatibility.md)

## Supported Java versions

| Role | Versions |
|---|---|
| Compile / runtime | **17** (Spring Boot 3) |
| CI | 17, 21, 25 |
| Matrix tool support also lists | 8, 11 (PMD, CPD, JaCoCo, PIT, OWASP DC) — documented, not a Boot 3 runtime |

Syntax stays on Java 17 so CK (17/21), SpotBugs (11/17/21), and Checkstyle (21/25) can still parse the tree.

## Setup

Requires JDK 17+ and Maven 3.9 (wrapper included).

```bash
./mvnw -B test          # macOS / Linux
mvnw.cmd -B test        # Windows
```

## Run the application

```bash
./mvnw spring-boot:run
```

- Health: http://127.0.0.1:8080/health
- API: `/api/projects`, `/api/projects/{id}/tasks`, `/api/admin/notifications`

Demo users are created only if you set an environment variable (never committed):

```bash
set JAVA_TESTING_DEMO_PASSWORD=choose-a-local-password
```

Default datasource is in-memory H2 (`application.properties`). `.env` is gitignored.

## Tests

```bash
./mvnw -B test
./mvnw -B checkstyle:check pmd:check
```

Optional:

```bash
./mvnw -B org.pitest:pitest-maven:mutationCoverage
./mvnw -B org.owasp:dependency-check-maven:check
```

## Testable

1. Connect [https://github.com/deepthi-ck/java-testing-missing-metric](https://github.com/deepthi-ck/java-testing-missing-metric) in Testable.
2. Run the Java / Confidence Engine pipeline.
3. Inspect [https://staging-frontend.testable.cloud/confidence-engine](https://staging-frontend.testable.cloud/confidence-engine).

Until that run completes, treat this repo as **designed to target** the listed categories, not as a verified PASS.
