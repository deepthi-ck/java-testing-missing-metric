# Confidence Engine gate mapping

These files exist so Testable can **run** the same static gates shown in the Confidence Engine UI. This document does not assert that staging already shows PASS.

## Performance → Static Analysis

| Gate | What Testable measures | How this repo is designed |
|---|---|---|
| Algorithmic Complexity | Lizard CC > 15; nested loops ≥ 3 | `TaskScoringService` is O(n), one loop deep, CC kept ≤ 15 |
| Database Query Analysis | ORM query inside loop (N+1) | `findByProjectIdInWithProject` / `findByProjectIdWithProject` then in-memory loops |
| Memory Management | Large allocations inside loops | `BoundedProcessor.streamRows` / `boundedMap`; LRU `ReportCache` |
| Concurrency Analysis | Shared mutable state without lock | `WorkQueue` uses `ReentrantLock` on every mutation |

## Performance → Dependency Analysis

| Gate | What Testable measures | How this repo is designed |
|---|---|---|
| Bundle Size Analysis | Unused imports / unused deps | Checkstyle UnusedImports; only required Spring starters |
| Build Performance | CI / Maven duration | `.github/workflows/ci.yml` + Maven Wrapper |
| Dependency Graph Analysis | Circular packages | `controller` → `service` → `repository` → `model` |

## Security → IaC Security

| Gate | Pass-oriented configuration |
|---|---|
| CIS Benchmark | KMS rotation, VPC flow logs, encrypted logs, RDS backups, IAM DB auth |
| Open Firewall Rules | `0.0.0.0/0` only on TCP 443 |
| Public Storage Access | S3 `block_public_* = true`, BucketOwnerEnforced |
| Unencrypted Storage | S3 SSE-KMS, RDS `storage_encrypted`, EBS `encrypted` |

## Security → SOC 2 Compliance

| Gate | Evidence |
|---|---|
| Access Control | HTTP Basic, BCrypt, roles ADMIN/MANAGER/MEMBER, `@PreAuthorize` |
| Change Management Testing | CODEOWNERS, PR template, Dependabot, GitHub Actions |

## Security → Secret & Credential Scanning

| Control | Evidence |
|---|---|
| No hardcoded secrets | Demo password only from `JAVA_TESTING_DEMO_PASSWORD` |
| `.env` ignored | `.gitignore` + empty `.env.example` |
| Scanner config | `.gitleaks.toml` |
