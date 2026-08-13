# Confidence Engine coverage

The screenshot of the Confidence Engine is used only to understand **page structure and category names**. Numeric scores on any screenshot are not targets and are not copied.

This repository is **designed** so Testable can display the categories below after a genuine run. PASS/FAIL is decided only by [staging Confidence Engine](https://staging-frontend.testable.cloud/confidence-engine) after the GitHub repo is connected. This document does not claim those scores have passed.

## Performance → Static Analysis

| Category | Subcategory | Tool | Metric / gate | Java file / config | Class / method | Test | Expected evidence |
|---|---|---|---|---|---|---|---|
| Performance | Algorithmic Complexity | Lizard / CK / PMD | CC ≤ 15; nested loops &lt; 3 | `service/TaskScoringService.java` | `backlogRisk`, `slaBand` | `unit/TaskScoringServiceTest.java` | Linear backlog scoring, one loop |
| Performance | Database Query Analysis | Semgrep-style ORM rules | No N+1 (query inside loop) | `repository/TaskItemRepository.java`, `database/TaskQueryService.java` | `findByProjectIdInWithProject`, `pointsByStatus` | `performance/QueryAndMemoryTest.java` | JOIN FETCH / IN then in-memory loop |
| Performance | Memory Management | static alloc rules | No huge allocs in loops | `utility/BoundedProcessor.java`, `utility/ReportCache.java` | `streamRows`, `boundedMap`, LRU cache | `unit/MemoryAndSearchTest.java` | Bounded lists, try-with-resources |
| Performance | Concurrency Analysis | lock/shared-state rules | Shared mutable state under lock | `concurrency/WorkQueue.java` | `submit`, `drain` | `unit/WorkQueueTest.java` | `ReentrantLock` around queue + counter |

## Dependency Analysis

| Category | Subcategory | Tool | Metric / gate | Java file / config | Class / method | Test | Expected evidence |
|---|---|---|---|---|---|---|---|
| Dependency Analysis | Bundle Size Analysis | Checkstyle UnusedImports / Maven | No unused imports; real deps only | `pom.xml`, `config/checkstyle/checkstyle.xml` | starters actually used | CI `checkstyle:check` | Web, JPA, Security, Validation, H2 |
| Dependency Analysis | Build Performance | GitHub Actions | Reproducible Maven | `pom.xml`, `.github/workflows/ci.yml` | `mvn -B test` | CI duration | Wrapper + BOM |
| Dependency Analysis | Dependency Graph Analysis | package layering | No circular packages | `controller` → `service` → `repository` → `model` | application packages | architecture by inspection + tests | Acyclic graph |

## Security

| Category | Subcategory | Tool | Metric / gate | Java file / config | Class / method | Test | Expected evidence |
|---|---|---|---|---|---|---|---|
| IaC Security | CIS Benchmark | Checkov / tfsec / kics | CIS-style AWS controls | `infrastructure/terraform/main.tf` | KMS rotation, flow logs, backups | IaC scan in Testable | Encrypted logs, IAM DB auth |
| IaC Security | Open Firewall Rules | Checkov / tfsec | `0.0.0.0/0` only on 80/443 | `infrastructure/terraform/main.tf` | `alb_ingress_https` port 443 | IaC scan | No SSH/RDP open |
| IaC Security | Public Storage Access | Checkov / tfsec | No public-read | `infrastructure/terraform/main.tf` | `aws_s3_bucket_public_access_block` | IaC scan | All block_public_* true |
| IaC Security | Unencrypted Storage | Checkov / tfsec | Encryption on | `infrastructure/terraform/main.tf` | S3 SSE-KMS, RDS/EBS encrypted | IaC scan | KMS everywhere |
| SOC 2 | Access Control | app + GitHub collaborators | AuthN/Z | `config/SecurityConfig.java`, `security/AccessGuard.java` | `filterChain`, `canManageProject` | `security/AccessControlTest.java` | HTTP Basic + roles |
| SOC 2 | Change Management Testing | GitHub API | Reviews / CI | `.github/CODEOWNERS`, PR template, CI, Dependabot | n/a | CI + PR process | Required reviewers + automated tests |
| Secret & Credential Scanning | Secret & Credential Scanning | Gitleaks / detect-secrets / TruffleHog | No live secrets | `.env.example`, `.gitleaks.toml`, DemoDataConfig | env `JAVA_TESTING_DEMO_PASSWORD` | scanner run | Empty defaults, `.env` ignored |
