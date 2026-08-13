# Tool coverage

Primary tool names are taken from the **Java** column of `Testable_Strategy_Metrics_Mapping_v0.2.xlsx`. Versions come from `Testable_Language_Version_Matrix_Verbatim_Fixed.xlsx` sheet **Tool Matrix by Language** (Java Tool + Supported Version columns). Tool names are not invented.

| Primary tool (Excel) | Matrix Java versions | How this repo exercises it | Config / command |
|---|---|---|---|
| CK | 17, 21 | Cyclomatic / structural metrics on `TaskScoringService` | Testable CK run against `src/main/java` |
| PMD | 8, 11, 17, 21 | Cognitive complexity, unused locals, empty catch | `mvn pmd:check` / `config/pmd/ruleset.xml` |
| CPD | 8, 11, 17, 21 | Duplication scan of controllers/services (no cloned invoice builders) | `mvn pmd:cpd-check` |
| Checkstyle | 21, 25 | Unused imports, braces, whitespace | `mvn checkstyle:check` / `config/checkstyle/checkstyle.xml` |
| spotbugs / SpotBugs | 11, 17, 21 | SAST + statement/branch proxies | `mvn spotbugs:check` / `config/spotbugs/exclude.xml` |
| OWASP Dependency-Check 10.0.4–10.0.11 | 8, 11, 17, 21 | SCA on `pom.xml` | `dependency-check-maven` 10.0.4 in `pom.xml` |
| JaCoCo / Jacoco | 8, 11, 17, 21, 25 | Line, branch, path, coverage delta | `mvn test` → `target/site/jacoco` |
| PIT | 8, 11, 17, 21 | Mutation score on scoring service | `mvn org.pitest:pitest-maven:mutationCoverage` |
| Git (log, numstat) | process metric | Code churn | `python scripts/git_churn.py` |
| lizard | listed on some Java CC rows (Excel merge noise) | Algorithmic complexity gate (CC ≤ 15, nest < 3) | Testable Lizard on Java sources |

## Confidence Engine tools (not invented; used by Testable security/performance pipelines)

These names appear in Testable Confidence Engine analysis, not as White Box L5 replacements:

| Tool | Category | Evidence in this repo |
|---|---|---|
| Lizard | Performance → Algorithmic Complexity | Linear scoring, no 3-deep nested loops |
| Semgrep-style query rules | Performance → Database Query Analysis | `TaskItemRepository` JOIN FETCH / IN, no repository calls inside loops |
| Checkov / tfsec / kics | IaC Security | `infrastructure/terraform/main.tf` |
| Gitleaks / detect-secrets / TruffleHog | Secret scanning | Empty env defaults, `.env` gitignored |

## Black-box / functional

Spring MockMvc journeys in `src/test/java/com/testable/javatesting/functional/` cover happy path, validation, and auth.

## Pipeline

`.github/workflows/ci.yml` runs tests, JaCoCo, Checkstyle, and PMD on **Java 17, 21, and 25** so the Pipeline gate is not empty when Testable ingests GitHub Actions.
