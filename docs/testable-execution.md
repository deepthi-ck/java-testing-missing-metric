# Testable execution

Intended workflow (no database rows are inserted by this repository):

```text
GitHub Repository
       ↓
https://github.com/deepthi-ck/Java-testing
       ↓
Connect Repository in Testable
       ↓
Select Java Repository
       ↓
Execute Run / Pipeline
       ↓
Java Source Discovery (pom.xml + src/main/java)
       ↓
Tool Execution (CK, PMD, CPD, Checkstyle, SpotBugs, JaCoCo, PIT, OWASP DC, Git, Lizard, Checkov, Gitleaks)
       ↓
103 Metric Analysis (White Box mapping)
       ↓
Performance Analysis (complexity, queries, memory, concurrency, dependencies)
       ↓
Security Analysis (IaC, SOC 2, secrets)
       ↓
Compliance Analysis
       ↓
Evidence Generation
       ↓
Database Processing (Testable pipeline — not this repo)
       ↓
Confidence Object
       ↓
Confidence Engine
       ↓
https://staging-frontend.testable.cloud/confidence-engine
       ↓
Confidence Scores (authority: Testable UI, not this README)
```

## Files expected to trigger tools

| File / glob | Tools |
|---|---|
| `pom.xml` | Maven discovery, OWASP Dependency-Check, bundle/build analysis |
| `src/main/java/**/*.java` | CK, PMD, CPD, Checkstyle, SpotBugs, Lizard, JaCoCo (via tests) |
| `src/test/java/**/*.java` | JaCoCo, PIT, functional/black-box style journeys |
| `config/checkstyle/checkstyle.xml` | Checkstyle |
| `config/pmd/ruleset.xml` | PMD |
| `config/spotbugs/exclude.xml` | SpotBugs |
| `infrastructure/terraform/main.tf` | Checkov, tfsec, kics (CIS, firewall, storage, encryption) |
| `.github/workflows/ci.yml` | Pipeline / build performance / change management |
| `.github/CODEOWNERS` | SOC 2 change management |
| `.gitleaks.toml`, `.env.example` | Secret scanning |
| Git history | Code churn (pydriller/git numstat) |

## What this repository will not do

- Hard-code Confidence Scores
- Write to the Testable database
- Claim PASS until staging Confidence Engine is inspected after a real run
