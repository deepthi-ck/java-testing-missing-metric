# Security coverage

Applicable Testable security tools for this Java repository: **SpotBugs** and **PMD** (White Box SAST), **OWASP Dependency-Check 10.0.4–10.0.11** (SCA), plus Confidence Engine IaC/secret scanners (**Checkov / tfsec / kics**, **Gitleaks / detect-secrets / TruffleHog**). Names are taken from the Excel Java column or from the Confidence Engine categories requested in the task. No extra tool names are invented as White Box metrics.

No real API keys, passwords, tokens, cloud credentials, or private keys are committed.

## IaC Security

### CIS Benchmark

- Tool: Checkov / tfsec / kics on Terraform
- Metric / control: CIS-style AWS baseline (KMS rotation, VPC flow logs, encrypted CloudWatch, RDS backups, IAM DB auth, deletion protection)
- Configuration: `infrastructure/terraform/main.tf`
- Expected evidence: scanners find encryption, logging, and backup controls present
- Testable expectation: IaC Security → CIS Benchmark can run against this tree

### Open Firewall Rules

- Tool: Checkov / tfsec / kics
- Metric: overly permissive `0.0.0.0/0` (allowed only on 80/443)
- Configuration: `aws_security_group_rule.alb_ingress_https` (TCP 443 only). App and DB groups are SG-to-SG.
- Expected evidence: no SSH/RDP/all-ports open to the world
- Testable expectation: Open Firewall Rules PASS when the rule set is scanned

### Public Storage Access

- Tool: Checkov / tfsec / kics
- Metric: public-read / missing public-access block
- Configuration: `aws_s3_bucket_public_access_block` for logs and assets; `BucketOwnerEnforced`
- Expected evidence: all four `block_public_*` flags true; no public ACL
- Testable expectation: Public Storage Access can evaluate private buckets

### Unencrypted Storage

- Tool: Checkov / tfsec / kics
- Metric: storage encryption
- Configuration: S3 SSE-KMS, RDS `storage_encrypted = true`, EBS `encrypted = true`
- Expected evidence: no unencrypted bucket/volume/database
- Testable expectation: Unencrypted Storage gate sees encryption on

## SOC 2 Compliance

### Access Control

- Tool: SpotBugs/PMD (SAST Access Control Verification) plus application tests
- Metric: Authentication & Authorization Weakness Detection / Access Control Verification
- Source: `SecurityConfig`, `DatabaseUserDetailsService`, `AccessGuard`, `AdminController` (`@PreAuthorize`)
- Expected evidence: unauthenticated `/api/**` is 401; `/api/admin/**` requires `ROLE_ADMIN`; passwords stored as BCrypt hashes; demo password only from environment
- Tests: `src/test/java/com/testable/javatesting/security/AccessControlTest.java`
- Testable expectation: SOC 2 Access Control has analyzable RBAC

### Change Management Testing

- Tool: GitHub metadata (CODEOWNERS, PR template, Actions, Dependabot)
- Metric: change-management / quality gates
- Configuration: `.github/CODEOWNERS`, `.github/pull_request_template.md`, `.github/workflows/ci.yml`, `.github/dependabot.yml`
- Expected evidence: required owner, test checklist, automated Maven test/lint on 17/21/25
- Testable expectation: Change Management Testing can read GitHub controls

## Secret & Credential Scanning

- Tool: Gitleaks / detect-secrets / TruffleHog
- Metric: Secret & Credential Scanning
- Configuration: `.gitleaks.toml`, `.env.example` (empty password), `.gitignore` ignores `.env`
- Source: `DemoDataConfig` seeds users only when `JAVA_TESTING_DEMO_PASSWORD` is set
- Expected evidence: scanner runs; no live credentials
- Testable expectation: secret scanning executes without finding production secrets

## Application SAST / SCA (White Box)

| Item | Tool | Source |
|---|---|---|
| Input sanitization | SpotBugs / PMD | `InputSanitizer.sanitizeText` |
| Access control | SpotBugs / PMD | `AccessGuard`, `SecurityConfig` |
| Supply chain | OWASP Dependency-Check 10.0.4 | `pom.xml` |
