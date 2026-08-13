# Metric coverage mapping

Source: `Testable_Strategy_Metrics_Mapping_v0.2.xlsx` White Box sheet.
Java tools: White Box **Java** column (verbatim). Versions: `Testable_Language_Version_Matrix_Verbatim_Fixed.xlsx`.

Total mapped metrics: **99** (4 named metrics omitted: Multi-Point Failure Probability, Redundancy Localization, Structural Cleanliness Score, Test Suite Streamlining).

This file is the traceability chain: Excel metric → tool → Java source → class/method → test → Testable run.
Scores are **not** hard-coded. PASS/FAIL comes only from Testable after a genuine execution.

## Metric 001: Execution Path Integrity

- Metric ID: `001`
- Metric Name: Execution Path Integrity
- Category: Structural Analysis / Cyclomatic Complexity / Static Analysis Metric
- Tool / Strategy: CK (secondary: Pmd)
- Java Version: 17 (CI also 21; matrix also lists 8/11/25 for related tools)
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Independent execution paths for open/blocked/priority and SLA bands. CC kept under 15.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `CK` analyses the cited source and stores a genuine result in the Testable database.

## Metric 002: Decision Outcome Verification

- Metric ID: `002`
- Metric Name: Decision Outcome Verification
- Category: Structural Analysis / Cyclomatic Complexity / Decision Coverage
- Tool / Strategy: CK (secondary: Pmd)
- Java Version: 17 (CI also 21; matrix also lists 8/11/25 for related tools)
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Independent execution paths for open/blocked/priority and SLA bands. CC kept under 15.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `CK` analyses the cited source and stores a genuine result in the Testable database.

## Metric 003: Logical Sub-expression Validation

- Metric ID: `003`
- Metric Name: Logical Sub-expression Validation
- Category: Structural Analysis / Cyclomatic Complexity / Condition Coverage
- Tool / Strategy: CK (secondary: Pmd)
- Java Version: 17 (CI also 21; matrix also lists 8/11/25 for related tools)
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Independent execution paths for open/blocked/priority and SLA bands. CC kept under 15.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `CK` analyses the cited source and stores a genuine result in the Testable database.

## Metric 004: Total Logical Combinatorial Coverage

- Metric ID: `004`
- Metric Name: Total Logical Combinatorial Coverage
- Category: Structural Analysis / Cyclomatic Complexity / Logic Coverage Metric
- Tool / Strategy: CK (secondary: Pmd)
- Java Version: 17 (CI also 21; matrix also lists 8/11/25 for related tools)
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Independent execution paths for open/blocked/priority and SLA bands. CC kept under 15.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `CK` analyses the cited source and stores a genuine result in the Testable database.

## Metric 005: Technical Debt Impact

- Metric ID: `005`
- Metric Name: Technical Debt Impact
- Category: Structural Analysis / Cyclomatic Complexity / Maintainability Analysis
- Tool / Strategy: CK (secondary: Pmd)
- Java Version: 17 (CI also 21; matrix also lists 8/11/25 for related tools)
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Independent execution paths for open/blocked/priority and SLA bands. CC kept under 15.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `CK` analyses the cited source and stores a genuine result in the Testable database.

## Metric 006: QA Resource Allocation

- Metric ID: `006`
- Metric Name: QA Resource Allocation
- Category: Structural Analysis / Cyclomatic Complexity / Test Prioritization
- Tool / Strategy: CK (secondary: Pmd)
- Java Version: 17 (CI also 21; matrix also lists 8/11/25 for related tools)
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Independent execution paths for open/blocked/priority and SLA bands. CC kept under 15.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `CK` analyses the cited source and stores a genuine result in the Testable database.

## Metric 007: Technical Debt Impact

- Metric ID: `007`
- Metric Name: Technical Debt Impact
- Category: Readability / Maintainability / Cognitive Complexity / Maintainability Evaluation
- Tool / Strategy: PMD (secondary: cognitive calc)
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/security/AccessGuard.java`
- Class: `AccessGuard`
- Method: `canManageProject / assertCanManageProject`
- Expected Behaviour: Role and ownership decisions that PMD/cognitive analysis can score without 3-level nested loops.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/AccessGuardTest.java`
- Expected Testable Evidence: tool `PMD` analyses the cited source and stores a genuine result in the Testable database.

## Metric 008: Unit Test Complexity

- Metric ID: `008`
- Metric Name: Unit Test Complexity
- Category: Readability / Maintainability / Cognitive Complexity / Testability Analysis
- Tool / Strategy: PMD (secondary: cognitive calc)
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/security/AccessGuard.java`
- Class: `AccessGuard`
- Method: `canManageProject / assertCanManageProject`
- Expected Behaviour: Role and ownership decisions that PMD/cognitive analysis can score without 3-level nested loops.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/AccessGuardTest.java`
- Expected Testable Evidence: tool `PMD` analyses the cited source and stores a genuine result in the Testable database.

## Metric 009: Defect Probability

- Metric ID: `009`
- Metric Name: Defect Probability
- Category: Readability / Maintainability / Cognitive Complexity / Risk Detection
- Tool / Strategy: PMD (secondary: cognitive calc)
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/security/AccessGuard.java`
- Class: `AccessGuard`
- Method: `canManageProject / assertCanManageProject`
- Expected Behaviour: Role and ownership decisions that PMD/cognitive analysis can score without 3-level nested loops.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/AccessGuardTest.java`
- Expected Testable Evidence: tool `PMD` analyses the cited source and stores a genuine result in the Testable database.

## Metric 010: Modularization Opportunity

- Metric ID: `010`
- Metric Name: Modularization Opportunity
- Category: Readability / Maintainability / Cognitive Complexity / Refactoring Guidance
- Tool / Strategy: PMD (secondary: cognitive calc)
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/security/AccessGuard.java`
- Class: `AccessGuard`
- Method: `canManageProject / assertCanManageProject`
- Expected Behaviour: Role and ownership decisions that PMD/cognitive analysis can score without 3-level nested loops.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/AccessGuardTest.java`
- Expected Testable Evidence: tool `PMD` analyses the cited source and stores a genuine result in the Testable database.

## Metric 011: Reviewer Fatigue Factor

- Metric ID: `011`
- Metric Name: Reviewer Fatigue Factor
- Category: Readability / Maintainability / Cognitive Complexity / Code Review Support
- Tool / Strategy: PMD (secondary: cognitive calc)
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/security/AccessGuard.java`
- Class: `AccessGuard`
- Method: `canManageProject / assertCanManageProject`
- Expected Behaviour: Role and ownership decisions that PMD/cognitive analysis can score without 3-level nested loops.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/AccessGuardTest.java`
- Expected Testable Evidence: tool `PMD` analyses the cited source and stores a genuine result in the Testable database.

## Metric 012: QA Resource Allocation

- Metric ID: `012`
- Metric Name: QA Resource Allocation
- Category: Readability / Maintainability / Cognitive Complexity / Testing Effort Prioritization
- Tool / Strategy: PMD (secondary: cognitive calc)
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/security/AccessGuard.java`
- Class: `AccessGuard`
- Method: `canManageProject / assertCanManageProject`
- Expected Behaviour: Role and ownership decisions that PMD/cognitive analysis can score without 3-level nested loops.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/AccessGuardTest.java`
- Expected Testable Evidence: tool `PMD` analyses the cited source and stores a genuine result in the Testable database.

## Metric 013: Human Cognitive Load

- Metric ID: `013`
- Metric Name: Human Cognitive Load
- Category: Readability / Maintainability / Cognitive Complexity / Code Understandability Analysis
- Tool / Strategy: PMD (secondary: cognitive calc)
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/security/AccessGuard.java`
- Class: `AccessGuard`
- Method: `canManageProject / assertCanManageProject`
- Expected Behaviour: Role and ownership decisions that PMD/cognitive analysis can score without 3-level nested loops.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/AccessGuardTest.java`
- Expected Testable Evidence: tool `PMD` analyses the cited source and stores a genuine result in the Testable database.

## Metric 018: Abstraction Potential

- Metric ID: `018`
- Metric Name: Abstraction Potential
- Category: Code Quality Auditing / Code Duplication / Refactoring Opportunity Detection
- Tool / Strategy: CPD (secondary: checkstyle duplicate)
- Java Version: 8, 11, 17, 21 (CPD matrix)
- Source File: `src/main/java/com/testable/javatesting/controller/TaskController.java`
- Class: `TaskController / ProjectController`
- Method: `toView`
- Expected Behaviour: Shared mapping instead of copy-paste so CPD reports structural cleanliness.
- Test Coverage: `src/test/java/com/testable/javatesting/functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `CPD` analyses the cited source and stores a genuine result in the Testable database.

## Metric 019: Regression Focus Mapping

- Metric ID: `019`
- Metric Name: Regression Focus Mapping
- Category: Code Quality Auditing / Code Duplication / Risk-Based Testing Prioritization
- Tool / Strategy: CPD (secondary: checkstyle duplicate)
- Java Version: 8, 11, 17, 21 (CPD matrix)
- Source File: `src/main/java/com/testable/javatesting/controller/TaskController.java`
- Class: `TaskController / ProjectController`
- Method: `toView`
- Expected Behaviour: Shared mapping instead of copy-paste so CPD reports structural cleanliness.
- Test Coverage: `src/test/java/com/testable/javatesting/functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `CPD` analyses the cited source and stores a genuine result in the Testable database.

## Metric 020: Synchronization Verification

- Metric ID: `020`
- Metric Name: Synchronization Verification
- Category: Code Quality Auditing / Code Duplication / Maintainability Testing
- Tool / Strategy: CPD (secondary: checkstyle duplicate)
- Java Version: 8, 11, 17, 21 (CPD matrix)
- Source File: `src/main/java/com/testable/javatesting/controller/TaskController.java`
- Class: `TaskController / ProjectController`
- Method: `toView`
- Expected Behaviour: Shared mapping instead of copy-paste so CPD reports structural cleanliness.
- Test Coverage: `src/test/java/com/testable/javatesting/functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `CPD` analyses the cited source and stores a genuine result in the Testable database.

## Metric 021: Violation Density per KLOC

- Metric ID: `021`
- Metric Name: Violation Density per KLOC
- Category: Static Code Analysis / Lint / Rule Violations / Rule Detection Test
- Tool / Strategy: Checkstyle (secondary: pmd)
- Java Version: Checkstyle 21/25; PMD 8/11/17/21
- Source File: `config/checkstyle/checkstyle.xml + config/pmd/ruleset.xml + src/main/java`
- Class: `project-wide`
- Method: `Checkstyle UnusedImports / PMD unused locals`
- Expected Behaviour: Named conventions, unused imports, braces, and CI gatekeeping.
- Test Coverage: `.github/workflows/ci.yml (checkstyle:check, pmd:check)`
- Expected Testable Evidence: tool `Checkstyle` analyses the cited source and stores a genuine result in the Testable database.

## Metric 022: Resource Waste Identification

- Metric ID: `022`
- Metric Name: Resource Waste Identification
- Category: Static Code Analysis / Lint / Rule Violations / Unused Variable Detection
- Tool / Strategy: Checkstyle (secondary: pmd)
- Java Version: Checkstyle 21/25; PMD 8/11/17/21
- Source File: `config/checkstyle/checkstyle.xml + config/pmd/ruleset.xml + src/main/java`
- Class: `project-wide`
- Method: `Checkstyle UnusedImports / PMD unused locals`
- Expected Behaviour: Named conventions, unused imports, braces, and CI gatekeeping.
- Test Coverage: `.github/workflows/ci.yml (checkstyle:check, pmd:check)`
- Expected Testable Evidence: tool `Checkstyle` analyses the cited source and stores a genuine result in the Testable database.

## Metric 023: Semantic Consistency Score

- Metric ID: `023`
- Metric Name: Semantic Consistency Score
- Category: Static Code Analysis / Lint / Rule Violations / Naming Convention Validation
- Tool / Strategy: Checkstyle (secondary: pmd)
- Java Version: Checkstyle 21/25; PMD 8/11/17/21
- Source File: `config/checkstyle/checkstyle.xml + config/pmd/ruleset.xml + src/main/java`
- Class: `project-wide`
- Method: `Checkstyle UnusedImports / PMD unused locals`
- Expected Behaviour: Named conventions, unused imports, braces, and CI gatekeeping.
- Test Coverage: `.github/workflows/ci.yml (checkstyle:check, pmd:check)`
- Expected Testable Evidence: tool `Checkstyle` analyses the cited source and stores a genuine result in the Testable database.

## Metric 024: Syntactic Uniformity Score

- Metric ID: `024`
- Metric Name: Syntactic Uniformity Score
- Category: Static Code Analysis / Lint / Rule Violations / Code Style Rule Validation
- Tool / Strategy: Checkstyle (secondary: pmd)
- Java Version: Checkstyle 21/25; PMD 8/11/17/21
- Source File: `config/checkstyle/checkstyle.xml + config/pmd/ruleset.xml + src/main/java`
- Class: `project-wide`
- Method: `Checkstyle UnusedImports / PMD unused locals`
- Expected Behaviour: Named conventions, unused imports, braces, and CI gatekeeping.
- Test Coverage: `.github/workflows/ci.yml (checkstyle:check, pmd:check)`
- Expected Testable Evidence: tool `Checkstyle` analyses the cited source and stores a genuine result in the Testable database.

## Metric 025: Structural Threshold Monitoring

- Metric ID: `025`
- Metric Name: Structural Threshold Monitoring
- Category: Static Code Analysis / Lint / Rule Violations / Complexity Rule Detection
- Tool / Strategy: Checkstyle (secondary: pmd)
- Java Version: Checkstyle 21/25; PMD 8/11/17/21
- Source File: `config/checkstyle/checkstyle.xml + config/pmd/ruleset.xml + src/main/java`
- Class: `project-wide`
- Method: `Checkstyle UnusedImports / PMD unused locals`
- Expected Behaviour: Named conventions, unused imports, braces, and CI gatekeeping.
- Test Coverage: `.github/workflows/ci.yml (checkstyle:check, pmd:check)`
- Expected Testable Evidence: tool `Checkstyle` analyses the cited source and stores a genuine result in the Testable database.

## Metric 026: Impact Prioritization

- Metric ID: `026`
- Metric Name: Impact Prioritization
- Category: Static Code Analysis / Lint / Rule Violations / Rule Severity Classification
- Tool / Strategy: Checkstyle (secondary: pmd)
- Java Version: Checkstyle 21/25; PMD 8/11/17/21
- Source File: `config/checkstyle/checkstyle.xml + config/pmd/ruleset.xml + src/main/java`
- Class: `project-wide`
- Method: `Checkstyle UnusedImports / PMD unused locals`
- Expected Behaviour: Named conventions, unused imports, braces, and CI gatekeeping.
- Test Coverage: `.github/workflows/ci.yml (checkstyle:check, pmd:check)`
- Expected Testable Evidence: tool `Checkstyle` analyses the cited source and stores a genuine result in the Testable database.

## Metric 027: Aggregated Risk Assessment

- Metric ID: `027`
- Metric Name: Aggregated Risk Assessment
- Category: Static Code Analysis / Lint / Rule Violations / Multiple Violations Detection
- Tool / Strategy: Checkstyle (secondary: pmd)
- Java Version: Checkstyle 21/25; PMD 8/11/17/21
- Source File: `config/checkstyle/checkstyle.xml + config/pmd/ruleset.xml + src/main/java`
- Class: `project-wide`
- Method: `Checkstyle UnusedImports / PMD unused locals`
- Expected Behaviour: Named conventions, unused imports, braces, and CI gatekeeping.
- Test Coverage: `.github/workflows/ci.yml (checkstyle:check, pmd:check)`
- Expected Testable Evidence: tool `Checkstyle` analyses the cited source and stores a genuine result in the Testable database.

## Metric 028: Accuracy Tuning

- Metric ID: `028`
- Metric Name: Accuracy Tuning
- Category: Static Code Analysis / Lint / Rule Violations / False Positive Prevention
- Tool / Strategy: Checkstyle (secondary: pmd)
- Java Version: Checkstyle 21/25; PMD 8/11/17/21
- Source File: `config/checkstyle/checkstyle.xml + config/pmd/ruleset.xml + src/main/java`
- Class: `project-wide`
- Method: `Checkstyle UnusedImports / PMD unused locals`
- Expected Behaviour: Named conventions, unused imports, braces, and CI gatekeeping.
- Test Coverage: `.github/workflows/ci.yml (checkstyle:check, pmd:check)`
- Expected Testable Evidence: tool `Checkstyle` analyses the cited source and stores a genuine result in the Testable database.

## Metric 029: Project-Specific Enforcement

- Metric ID: `029`
- Metric Name: Project-Specific Enforcement
- Category: Static Code Analysis / Lint / Rule Violations / Custom Rule Validation
- Tool / Strategy: Checkstyle (secondary: pmd)
- Java Version: Checkstyle 21/25; PMD 8/11/17/21
- Source File: `config/checkstyle/checkstyle.xml + config/pmd/ruleset.xml + src/main/java`
- Class: `project-wide`
- Method: `Checkstyle UnusedImports / PMD unused locals`
- Expected Behaviour: Named conventions, unused imports, braces, and CI gatekeeping.
- Test Coverage: `.github/workflows/ci.yml (checkstyle:check, pmd:check)`
- Expected Testable Evidence: tool `Checkstyle` analyses the cited source and stores a genuine result in the Testable database.

## Metric 030: Environment Standardization

- Metric ID: `030`
- Metric Name: Environment Standardization
- Category: Static Code Analysis / Lint / Rule Violations / Configuration File Handling
- Tool / Strategy: Checkstyle (secondary: pmd)
- Java Version: Checkstyle 21/25; PMD 8/11/17/21
- Source File: `config/checkstyle/checkstyle.xml + config/pmd/ruleset.xml + src/main/java`
- Class: `project-wide`
- Method: `Checkstyle UnusedImports / PMD unused locals`
- Expected Behaviour: Named conventions, unused imports, braces, and CI gatekeeping.
- Test Coverage: `.github/workflows/ci.yml (checkstyle:check, pmd:check)`
- Expected Testable Evidence: tool `Checkstyle` analyses the cited source and stores a genuine result in the Testable database.

## Metric 031: Automated Gatekeeping

- Metric ID: `031`
- Metric Name: Automated Gatekeeping
- Category: Static Code Analysis / Lint / Rule Violations / CI/CD Integration Validation
- Tool / Strategy: Checkstyle (secondary: pmd)
- Java Version: Checkstyle 21/25; PMD 8/11/17/21
- Source File: `config/checkstyle/checkstyle.xml + config/pmd/ruleset.xml + src/main/java`
- Class: `project-wide`
- Method: `Checkstyle UnusedImports / PMD unused locals`
- Expected Behaviour: Named conventions, unused imports, braces, and CI gatekeeping.
- Test Coverage: `.github/workflows/ci.yml (checkstyle:check, pmd:check)`
- Expected Testable Evidence: tool `Checkstyle` analyses the cited source and stores a genuine result in the Testable database.

## Metric 032: Quality Audit Trail

- Metric ID: `032`
- Metric Name: Quality Audit Trail
- Category: Static Code Analysis / Lint / Rule Violations / Violation Reporting Validation
- Tool / Strategy: Checkstyle (secondary: pmd)
- Java Version: Checkstyle 21/25; PMD 8/11/17/21
- Source File: `config/checkstyle/checkstyle.xml + config/pmd/ruleset.xml + src/main/java`
- Class: `project-wide`
- Method: `Checkstyle UnusedImports / PMD unused locals`
- Expected Behaviour: Named conventions, unused imports, braces, and CI gatekeeping.
- Test Coverage: `.github/workflows/ci.yml (checkstyle:check, pmd:check)`
- Expected Testable Evidence: tool `Checkstyle` analyses the cited source and stores a genuine result in the Testable database.

## Metric 033: Best Practice Compliance

- Metric ID: `033`
- Metric Name: Best Practice Compliance
- Category: Security White-box Testing / Static Vulnerabilities (SAST) / Secure Coding Validation
- Tool / Strategy: spotbugs (secondary: pmd sast)
- Java Version: SpotBugs 11/17/21
- Source File: `src/main/java/com/testable/javatesting/validator/InputSanitizer.java`
- Class: `InputSanitizer / SecurityConfig / AccessGuard`
- Method: `sanitizeText / filterChain / canManageProject`
- Expected Behaviour: Input sanitization, hashed passwords, RBAC, no string-built SQL.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/ValidationTest.java + security/AccessControlTest.java`
- Expected Testable Evidence: tool `spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 034: Entry Point Sanitization

- Metric ID: `034`
- Metric Name: Entry Point Sanitization
- Category: Security White-box Testing / Static Vulnerabilities (SAST) / Input Validation Testing
- Tool / Strategy: spotbugs (secondary: pmd sast)
- Java Version: SpotBugs 11/17/21
- Source File: `src/main/java/com/testable/javatesting/validator/InputSanitizer.java`
- Class: `InputSanitizer / SecurityConfig / AccessGuard`
- Method: `sanitizeText / filterChain / canManageProject`
- Expected Behaviour: Input sanitization, hashed passwords, RBAC, no string-built SQL.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/ValidationTest.java + security/AccessControlTest.java`
- Expected Testable Evidence: tool `spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 035: Sensitive Information Tracking

- Metric ID: `035`
- Metric Name: Sensitive Information Tracking
- Category: Security White-box Testing / Static Vulnerabilities (SAST) / Data Flow Security Analysis
- Tool / Strategy: spotbugs (secondary: pmd sast)
- Java Version: SpotBugs 11/17/21
- Source File: `src/main/java/com/testable/javatesting/validator/InputSanitizer.java`
- Class: `InputSanitizer / SecurityConfig / AccessGuard`
- Method: `sanitizeText / filterChain / canManageProject`
- Expected Behaviour: Input sanitization, hashed passwords, RBAC, no string-built SQL.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/ValidationTest.java + security/AccessControlTest.java`
- Expected Testable Evidence: tool `spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 036: Access Control Verification

- Metric ID: `036`
- Metric Name: Access Control Verification
- Category: Security White-box Testing / Static Vulnerabilities (SAST) / Authentication & Authorization Weakness Detection
- Tool / Strategy: spotbugs (secondary: pmd sast)
- Java Version: SpotBugs 11/17/21
- Source File: `src/main/java/com/testable/javatesting/validator/InputSanitizer.java`
- Class: `InputSanitizer / SecurityConfig / AccessGuard`
- Method: `sanitizeText / filterChain / canManageProject`
- Expected Behaviour: Input sanitization, hashed passwords, RBAC, no string-built SQL.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/ValidationTest.java + security/AccessControlTest.java`
- Expected Testable Evidence: tool `spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 037: Supply Chain Security

- Metric ID: `037`
- Metric Name: Supply Chain Security
- Category: Security White-box Testing / Static Vulnerabilities (SAST) / Dependency & Library Vulnerability Detection
- Tool / Strategy: spotbugs (secondary: pmd sast)
- Java Version: SpotBugs 11/17/21
- Source File: `src/main/java/com/testable/javatesting/validator/InputSanitizer.java`
- Class: `InputSanitizer / SecurityConfig / AccessGuard`
- Method: `sanitizeText / filterChain / canManageProject`
- Expected Behaviour: Input sanitization, hashed passwords, RBAC, no string-built SQL.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/ValidationTest.java + security/AccessControlTest.java`
- Expected Testable Evidence: tool `spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 038: Regulatory Alignment

- Metric ID: `038`
- Metric Name: Regulatory Alignment
- Category: Security White-box Testing / Static Vulnerabilities (SAST) / Compliance & Security Standard Validation
- Tool / Strategy: spotbugs (secondary: pmd sast)
- Java Version: SpotBugs 11/17/21
- Source File: `src/main/java/com/testable/javatesting/validator/InputSanitizer.java`
- Class: `InputSanitizer / SecurityConfig / AccessGuard`
- Method: `sanitizeText / filterChain / canManageProject`
- Expected Behaviour: Input sanitization, hashed passwords, RBAC, no string-built SQL.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/ValidationTest.java + security/AccessControlTest.java`
- Expected Testable Evidence: tool `spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 039: Exploit Surface Identification

- Metric ID: `039`
- Metric Name: Exploit Surface Identification
- Category: Security White-box Testing / Static Vulnerabilities (SAST) / Security Vulnerability Detection
- Tool / Strategy: spotbugs (secondary: pmd sast)
- Java Version: SpotBugs 11/17/21
- Source File: `src/main/java/com/testable/javatesting/validator/InputSanitizer.java`
- Class: `InputSanitizer / SecurityConfig / AccessGuard`
- Method: `sanitizeText / filterChain / canManageProject`
- Expected Behaviour: Input sanitization, hashed passwords, RBAC, no string-built SQL.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/ValidationTest.java + security/AccessControlTest.java`
- Expected Testable Evidence: tool `spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 040: Hidden Relationship Mapping

- Metric ID: `040`
- Metric Name: Hidden Relationship Mapping
- Category: Security White-box Testing / Dependency Risk (SCA) / Transitive Dependency Analysis
- Tool / Strategy: OWASP / Dependency- / Check / 10.0.4 (secondary: N/A)
- Java Version: 8, 11, 17, 21
- Source File: `pom.xml`
- Class: `Maven dependencies`
- Method: `dependency-check-maven 10.0.4`
- Expected Behaviour: Pinned Spring Boot BOM plus OWASP Dependency-Check 10.0.4–10.0.11 family.
- Test Coverage: `.github/workflows/ci.yml (optional SCA job documentation)`
- Expected Testable Evidence: tool `OWASP / Dependency- / Check / 10.0.4` analyses the cited source and stores a genuine result in the Testable database.

## Metric 041: Legal Risk Validation

- Metric ID: `041`
- Metric Name: Legal Risk Validation
- Category: Security White-box Testing / Dependency Risk (SCA) / License Compliance Testing
- Tool / Strategy: OWASP / Dependency- / Check / 10.0.5 (secondary: N/A)
- Java Version: 8, 11, 17, 21
- Source File: `pom.xml`
- Class: `Maven dependencies`
- Method: `dependency-check-maven 10.0.4`
- Expected Behaviour: Pinned Spring Boot BOM plus OWASP Dependency-Check 10.0.4–10.0.11 family.
- Test Coverage: `.github/workflows/ci.yml (optional SCA job documentation)`
- Expected Testable Evidence: tool `OWASP / Dependency- / Check / 10.0.5` analyses the cited source and stores a genuine result in the Testable database.

## Metric 042: Trust Integrity Verification

- Metric ID: `042`
- Metric Name: Trust Integrity Verification
- Category: Security White-box Testing / Dependency Risk (SCA) / Supply Chain Security Analysis
- Tool / Strategy: OWASP / Dependency- / Check / 10.0.6 (secondary: N/A)
- Java Version: 8, 11, 17, 21
- Source File: `pom.xml`
- Class: `Maven dependencies`
- Method: `dependency-check-maven 10.0.4`
- Expected Behaviour: Pinned Spring Boot BOM plus OWASP Dependency-Check 10.0.4–10.0.11 family.
- Test Coverage: `.github/workflows/ci.yml (optional SCA job documentation)`
- Expected Testable Evidence: tool `OWASP / Dependency- / Check / 10.0.6` analyses the cited source and stores a genuine result in the Testable database.

## Metric 043: Community Vitality Tracking

- Metric ID: `043`
- Metric Name: Community Vitality Tracking
- Category: Security White-box Testing / Dependency Risk (SCA) / Dependency Health Monitoring
- Tool / Strategy: OWASP / Dependency- / Check / 10.0.7 (secondary: N/A)
- Java Version: 8, 11, 17, 21
- Source File: `pom.xml`
- Class: `Maven dependencies`
- Method: `dependency-check-maven 10.0.4`
- Expected Behaviour: Pinned Spring Boot BOM plus OWASP Dependency-Check 10.0.4–10.0.11 family.
- Test Coverage: `.github/workflows/ci.yml (optional SCA job documentation)`
- Expected Testable Evidence: tool `OWASP / Dependency- / Check / 10.0.7` analyses the cited source and stores a genuine result in the Testable database.

## Metric 044: Mitigation Effort Ranking

- Metric ID: `044`
- Metric Name: Mitigation Effort Ranking
- Category: Security White-box Testing / Dependency Risk (SCA) / Risk Prioritization
- Tool / Strategy: OWASP / Dependency- / Check / 10.0.8 (secondary: N/A)
- Java Version: 8, 11, 17, 21
- Source File: `pom.xml`
- Class: `Maven dependencies`
- Method: `dependency-check-maven 10.0.4`
- Expected Behaviour: Pinned Spring Boot BOM plus OWASP Dependency-Check 10.0.4–10.0.11 family.
- Test Coverage: `.github/workflows/ci.yml (optional SCA job documentation)`
- Expected Testable Evidence: tool `OWASP / Dependency- / Check / 10.0.8` analyses the cited source and stores a genuine result in the Testable database.

## Metric 045: Real-Time Alerting

- Metric ID: `045`
- Metric Name: Real-Time Alerting
- Category: Security White-box Testing / Dependency Risk (SCA) / Continuous Dependency Monitoring
- Tool / Strategy: OWASP / Dependency- / Check / 10.0.9 (secondary: N/A)
- Java Version: 8, 11, 17, 21
- Source File: `pom.xml`
- Class: `Maven dependencies`
- Method: `dependency-check-maven 10.0.4`
- Expected Behaviour: Pinned Spring Boot BOM plus OWASP Dependency-Check 10.0.4–10.0.11 family.
- Test Coverage: `.github/workflows/ci.yml (optional SCA job documentation)`
- Expected Testable Evidence: tool `OWASP / Dependency- / Check / 10.0.9` analyses the cited source and stores a genuine result in the Testable database.

## Metric 046: Known CVE Count

- Metric ID: `046`
- Metric Name: Known CVE Count
- Category: Security White-box Testing / Dependency Risk (SCA) / Vulnerability Dependency Detection
- Tool / Strategy: OWASP / Dependency- / Check / 10.0.10 (secondary: N/A)
- Java Version: 8, 11, 17, 21
- Source File: `pom.xml`
- Class: `Maven dependencies`
- Method: `dependency-check-maven 10.0.4`
- Expected Behaviour: Pinned Spring Boot BOM plus OWASP Dependency-Check 10.0.4–10.0.11 family.
- Test Coverage: `.github/workflows/ci.yml (optional SCA job documentation)`
- Expected Testable Evidence: tool `OWASP / Dependency- / Check / 10.0.10` analyses the cited source and stores a genuine result in the Testable database.

## Metric 047: Version Lag Assessment

- Metric ID: `047`
- Metric Name: Version Lag Assessment
- Category: Security White-box Testing / Dependency Risk (SCA) / Outdated Dependency Detection
- Tool / Strategy: OWASP / Dependency- / Check / 10.0.11 (secondary: N/A)
- Java Version: 8, 11, 17, 21
- Source File: `pom.xml`
- Class: `Maven dependencies`
- Method: `dependency-check-maven 10.0.4`
- Expected Behaviour: Pinned Spring Boot BOM plus OWASP Dependency-Check 10.0.4–10.0.11 family.
- Test Coverage: `.github/workflows/ci.yml (optional SCA job documentation)`
- Expected Testable Evidence: tool `OWASP / Dependency- / Check / 10.0.11` analyses the cited source and stores a genuine result in the Testable database.

## Metric 048: Test Case Granularity

- Metric ID: `048`
- Metric Name: Test Case Granularity
- Category: Control Flow Testing / Statement Coverage / Unit Testing Support
- Tool / Strategy: Spotbugs (secondary: cobetura)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting`
- Class: `JaCoCo + SpotBugs`
- Method: `mvn test (jacoco:report)`
- Expected Behaviour: Unit, integration, security, performance, and functional tests execute statements.
- Test Coverage: `src/test/java/com/testable/javatesting/**`
- Expected Testable Evidence: tool `Spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 049: Unreachable Logic Identification

- Metric ID: `049`
- Metric Name: Unreachable Logic Identification
- Category: Control Flow Testing / Statement Coverage / Dead Code Detection
- Tool / Strategy: Spotbugs (secondary: cobetura)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting`
- Class: `JaCoCo + SpotBugs`
- Method: `mvn test (jacoco:report)`
- Expected Behaviour: Unit, integration, security, performance, and functional tests execute statements.
- Test Coverage: `src/test/java/com/testable/javatesting/**`
- Expected Testable Evidence: tool `Spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 050: Coverage Gap Analysis

- Metric ID: `050`
- Metric Name: Coverage Gap Analysis
- Category: Control Flow Testing / Statement Coverage / Test Completeness Evaluation
- Tool / Strategy: Spotbugs (secondary: cobetura)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting`
- Class: `JaCoCo + SpotBugs`
- Method: `mvn test (jacoco:report)`
- Expected Behaviour: Unit, integration, security, performance, and functional tests execute statements.
- Test Coverage: `src/test/java/com/testable/javatesting/**`
- Expected Testable Evidence: tool `Spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 051: Surface-Level Correctness

- Metric ID: `051`
- Metric Name: Surface-Level Correctness
- Category: Control Flow Testing / Statement Coverage / Basic Logic Validation
- Tool / Strategy: Spotbugs (secondary: cobetura)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting`
- Class: `JaCoCo + SpotBugs`
- Method: `mvn test (jacoco:report)`
- Expected Behaviour: Unit, integration, security, performance, and functional tests execute statements.
- Test Coverage: `src/test/java/com/testable/javatesting/**`
- Expected Testable Evidence: tool `Spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 052: Statement Coverage %

- Metric ID: `052`
- Metric Name: Statement Coverage %
- Category: Control Flow Testing / Statement Coverage / Code Execution Verification
- Tool / Strategy: Spotbugs (secondary: cobetura)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting`
- Class: `JaCoCo + SpotBugs`
- Method: `mvn test (jacoco:report)`
- Expected Behaviour: Unit, integration, security, performance, and functional tests execute statements.
- Test Coverage: `src/test/java/com/testable/javatesting/**`
- Expected Testable Evidence: tool `Spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 053: Boolean Accuracy Check

- Metric ID: `053`
- Metric Name: Boolean Accuracy Check
- Category: Control Flow Testing / Branch Coverage / Conditional Logic Testing
- Tool / Strategy: Spotbugs
- Java Version: 17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `slaBand`
- Expected Behaviour: True/false forks for P1–P4, empty backlog, and risk cap.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `Spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 054: Sequence Integrity Mapping

- Metric ID: `054`
- Metric Name: Sequence Integrity Mapping
- Category: Control Flow Testing / Branch Coverage / Control Flow Validation
- Tool / Strategy: Spotbugs (secondary: N/A)
- Java Version: 17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `slaBand`
- Expected Behaviour: True/false forks for P1–P4, empty backlog, and risk cap.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `Spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 055: Iteration Boundary Verification

- Metric ID: `055`
- Metric Name: Iteration Boundary Verification
- Category: Control Flow Testing / Branch Coverage / Loop Condition Testing
- Tool / Strategy: Spotbugs (secondary: N/A)
- Java Version: 17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `slaBand`
- Expected Behaviour: True/false forks for P1–P4, empty backlog, and risk cap.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `Spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 056: Boundary Failure Identification

- Metric ID: `056`
- Metric Name: Boundary Failure Identification
- Category: Control Flow Testing / Branch Coverage / Edge Case Detection
- Tool / Strategy: Spotbugs (secondary: N/A)
- Java Version: 17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `slaBand`
- Expected Behaviour: True/false forks for P1–P4, empty backlog, and risk cap.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `Spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 057: Branch Misdirection Discovery

- Metric ID: `057`
- Metric Name: Branch Misdirection Discovery
- Category: Control Flow Testing / Branch Coverage / Logic Error Detection
- Tool / Strategy: Spotbugs (secondary: N/A)
- Java Version: 17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `slaBand`
- Expected Behaviour: True/false forks for P1–P4, empty backlog, and risk cap.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `Spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 058: Decision Coverage Gap Analysis

- Metric ID: `058`
- Metric Name: Decision Coverage Gap Analysis
- Category: Control Flow Testing / Branch Coverage / Test Case Completeness
- Tool / Strategy: Spotbugs (secondary: N/A)
- Java Version: 17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `slaBand`
- Expected Behaviour: True/false forks for P1–P4, empty backlog, and risk cap.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `Spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 059: Branch Coverage %

- Metric ID: `059`
- Metric Name: Branch Coverage %
- Category: Control Flow Testing / Branch Coverage / Decision Outcome Verification
- Tool / Strategy: Spotbugs (secondary: N/A)
- Java Version: 17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `slaBand`
- Expected Behaviour: True/false forks for P1–P4, empty backlog, and risk cap.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `Spotbugs` analyses the cited source and stores a genuine result in the Testable database.

## Metric 060: Full Logic Validation

- Metric ID: `060`
- Metric Name: Full Logic Validation
- Category: Control Flow Testing / Path Coverage / Complete Coverage Path Verification
- Tool / Strategy: Jacoco (secondary: N/A)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService / TaskService`
- Method: `slaBand / create`
- Expected Behaviour: Nested predicates, loops over tasks, and exception paths (404/400/403).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java + functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `Jacoco` analyses the cited source and stores a genuine result in the Testable database.

## Metric 061: Path Execution Tracking

- Metric ID: `061`
- Metric Name: Path Execution Tracking
- Category: Control Flow Testing / Path Coverage / Path Execution Tracking
- Tool / Strategy: Jacoco
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService / TaskService`
- Method: `slaBand / create`
- Expected Behaviour: Nested predicates, loops over tasks, and exception paths (404/400/403).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java + functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `Jacoco` analyses the cited source and stores a genuine result in the Testable database.

## Metric 062: Gap Identification

- Metric ID: `062`
- Metric Name: Gap Identification
- Category: Control Flow Testing / Path Coverage / Partial Path Coverage Detection
- Tool / Strategy: Jacoco (secondary: N/A)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService / TaskService`
- Method: `slaBand / create`
- Expected Behaviour: Nested predicates, loops over tasks, and exception paths (404/400/403).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java + functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `Jacoco` analyses the cited source and stores a genuine result in the Testable database.

## Metric 063: Deep Logic Probing

- Metric ID: `063`
- Metric Name: Deep Logic Probing
- Category: Control Flow Testing / Path Coverage / Nested Condition Path Testing
- Tool / Strategy: Jacoco (secondary: N/A)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService / TaskService`
- Method: `slaBand / create`
- Expected Behaviour: Nested predicates, loops over tasks, and exception paths (404/400/403).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java + functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `Jacoco` analyses the cited source and stores a genuine result in the Testable database.

## Metric 064: Iterative Route Analysis

- Metric ID: `064`
- Metric Name: Iterative Route Analysis
- Category: Control Flow Testing / Path Coverage / Loop Path Detection
- Tool / Strategy: Jacoco (secondary: N/A)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService / TaskService`
- Method: `slaBand / create`
- Expected Behaviour: Nested predicates, loops over tasks, and exception paths (404/400/403).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java + functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `Jacoco` analyses the cited source and stores a genuine result in the Testable database.

## Metric 065: Ghost Code Discovery

- Metric ID: `065`
- Metric Name: Ghost Code Discovery
- Category: Control Flow Testing / Path Coverage / Unreachable Path Detection
- Tool / Strategy: Jacoco (secondary: N/A)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService / TaskService`
- Method: `slaBand / create`
- Expected Behaviour: Nested predicates, loops over tasks, and exception paths (404/400/403).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java + functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `Jacoco` analyses the cited source and stores a genuine result in the Testable database.

## Metric 066: Error Flow Verification

- Metric ID: `066`
- Metric Name: Error Flow Verification
- Category: Control Flow Testing / Path Coverage / Exception Path Handling
- Tool / Strategy: Jacoco (secondary: N/A)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService / TaskService`
- Method: `slaBand / create`
- Expected Behaviour: Nested predicates, loops over tasks, and exception paths (404/400/403).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java + functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `Jacoco` analyses the cited source and stores a genuine result in the Testable database.

## Metric 067: Cross-Component Mapping

- Metric ID: `067`
- Metric Name: Cross-Component Mapping
- Category: Control Flow Testing / Path Coverage / Multi-Function Path Tracking
- Tool / Strategy: Jacoco (secondary: N/A)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService / TaskService`
- Method: `slaBand / create`
- Expected Behaviour: Nested predicates, loops over tasks, and exception paths (404/400/403).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java + functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `Jacoco` analyses the cited source and stores a genuine result in the Testable database.

## Metric 068: Automated Quality Enforcement

- Metric ID: `068`
- Metric Name: Automated Quality Enforcement
- Category: Control Flow Testing / Path Coverage / CI/CD Integration Test
- Tool / Strategy: Jacoco (secondary: N/A)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService / TaskService`
- Method: `slaBand / create`
- Expected Behaviour: Nested predicates, loops over tasks, and exception paths (404/400/403).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java + functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `Jacoco` analyses the cited source and stores a genuine result in the Testable database.

## Metric 069: Path Coverage %

- Metric ID: `069`
- Metric Name: Path Coverage %
- Category: Control Flow Testing / Path Coverage / Path Detection Testing
- Tool / Strategy: Jacoco (secondary: N/A)
- Java Version: JaCoCo 8/11/17/21/25
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService / TaskService`
- Method: `slaBand / create`
- Expected Behaviour: Nested predicates, loops over tasks, and exception paths (404/400/403).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java + functional/ApiJourneyTest.java`
- Expected Testable Evidence: tool `Jacoco` analyses the cited source and stores a genuine result in the Testable database.

## Metric 070: Logic Error Sensitivity

- Metric ID: `070`
- Metric Name: Logic Error Sensitivity
- Category: Mutation Testing / Mutation Score / Fault Detection Capability
- Tool / Strategy: PIT (secondary: N/A)
- Java Version: PIT 8/11/17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Strong assertions so PIT mutants in scoring arithmetic are killed.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `PIT` analyses the cited source and stores a genuine result in the Testable database.

## Metric 071: Test Rigor Assessment

- Metric ID: `071`
- Metric Name: Test Rigor Assessment
- Category: Mutation Testing / Mutation Score / Test Coverage Quality Validation
- Tool / Strategy: PIT (secondary: N/A)
- Java Version: PIT 8/11/17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Strong assertions so PIT mutants in scoring arithmetic are killed.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `PIT` analyses the cited source and stores a genuine result in the Testable database.

## Metric 072: Weak Spot Localization

- Metric ID: `072`
- Metric Name: Weak Spot Localization
- Category: Mutation Testing / Mutation Score / Test Case Improvement Identification
- Tool / Strategy: PIT (secondary: N/A)
- Java Version: PIT 8/11/17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Strong assertions so PIT mutants in scoring arithmetic are killed.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `PIT` analyses the cited source and stores a genuine result in the Testable database.

## Metric 073: Boundary Mutant Analysis

- Metric ID: `073`
- Metric Name: Boundary Mutant Analysis
- Category: Mutation Testing / Mutation Score / Edge Case Detection
- Tool / Strategy: PIT (secondary: N/A)
- Java Version: PIT 8/11/17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Strong assertions so PIT mutants in scoring arithmetic are killed.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `PIT` analyses the cited source and stores a genuine result in the Testable database.

## Metric 074: Logic Error Sensitivity

- Metric ID: `074`
- Metric Name: Logic Error Sensitivity
- Category: Mutation Testing / Mutation Score / Fault Detection Capability
- Tool / Strategy: PIT (secondary: N/A)
- Java Version: PIT 8/11/17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Strong assertions so PIT mutants in scoring arithmetic are killed.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `PIT` analyses the cited source and stores a genuine result in the Testable database.

## Metric 075: Test Rigor Assessment

- Metric ID: `075`
- Metric Name: Test Rigor Assessment
- Category: Mutation Testing / Mutation Score / Test Coverage Quality Validation
- Tool / Strategy: PIT (secondary: N/A)
- Java Version: PIT 8/11/17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Strong assertions so PIT mutants in scoring arithmetic are killed.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `PIT` analyses the cited source and stores a genuine result in the Testable database.

## Metric 076: Logic Error Sensitivity

- Metric ID: `076`
- Metric Name: Logic Error Sensitivity
- Category: Mutation Testing / Mutation Score / Fault Detection Capability
- Tool / Strategy: PIT (secondary: N/A)
- Java Version: PIT 8/11/17/21
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: Strong assertions so PIT mutants in scoring arithmetic are killed.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `PIT` analyses the cited source and stores a genuine result in the Testable database.

## Metric 077: Coverage Delta %

- Metric ID: `077`
- Metric Name: Coverage Delta %
- Category: Test Regression/Coverage Analysis / Coverage Delta / Regression Testing Monitoring
- Tool / Strategy: JaCoCo XML + optional baseline XML; OR diff-coverage-maven-plugin / gw-kit delta-coverage (Gradle)
- Java Version: 8/11/17/21/25 as listed per JaCoCo row
- Source File: `pom.xml (jacoco-maven-plugin) + .github/workflows/ci.yml`
- Class: `JaCoCo XML`
- Method: `jacoco:report on each CI JDK`
- Expected Behaviour: Coverage XML plus Git history for delta / new-code gates.
- Test Coverage: `.github/workflows/ci.yml`
- Expected Testable Evidence: tool `JaCoCo XML + optional baseline XML; OR diff-coverage-maven-plugin / gw-kit delta-coverage (Gradle)` analyses the cited source and stores a genuine result in the Testable database.

## Metric 078: Discovery Power Assessment

- Metric ID: `078`
- Metric Name: Discovery Power Assessment
- Category: Test Regression/Coverage Analysis / Coverage Delta / Test Suite Effectiveness Tracking
- Tool / Strategy: JaCoCo + Git + diff-coverage plugin (recommended); JaCoCo alone for whole-project LINE%
- Java Version: 8/11/17/21/25 as listed per JaCoCo row
- Source File: `pom.xml (jacoco-maven-plugin) + .github/workflows/ci.yml`
- Class: `JaCoCo XML`
- Method: `jacoco:report on each CI JDK`
- Expected Behaviour: Coverage XML plus Git history for delta / new-code gates.
- Test Coverage: `.github/workflows/ci.yml`
- Expected Testable Evidence: tool `JaCoCo + Git + diff-coverage plugin (recommended); JaCoCo alone for whole-project LINE%` analyses the cited source and stores a genuine result in the Testable database.

## Metric 079: Deployment Readiness Guard

- Metric ID: `079`
- Metric Name: Deployment Readiness Guard
- Category: Test Regression/Coverage Analysis / Coverage Delta / CI/CD Quality Gate Enforcement
- Tool / Strategy: JaCoCo (jacoco:check thresholds) + CI comparing XML or Sonar new-code metrics
- Java Version: 8/11/17/21/25 as listed per JaCoCo row
- Source File: `pom.xml (jacoco-maven-plugin) + .github/workflows/ci.yml`
- Class: `JaCoCo XML`
- Method: `jacoco:report on each CI JDK`
- Expected Behaviour: Coverage XML plus Git history for delta / new-code gates.
- Test Coverage: `.github/workflows/ci.yml`
- Expected Testable Evidence: tool `JaCoCo (jacoco:check thresholds) + CI comparing XML or Sonar new-code metrics` analyses the cited source and stores a genuine result in the Testable database.

## Metric 080: Ripple Effect Mapping

- Metric ID: `080`
- Metric Name: Ripple Effect Mapping
- Category: Test Regression/Coverage Analysis / Coverage Delta / Change Impact Analysis
- Tool / Strategy: JaCoCo package counters in jacoco.xml
- Java Version: 8/11/17/21/25 as listed per JaCoCo row
- Source File: `pom.xml (jacoco-maven-plugin) + .github/workflows/ci.yml`
- Class: `JaCoCo XML`
- Method: `jacoco:report on each CI JDK`
- Expected Behaviour: Coverage XML plus Git history for delta / new-code gates.
- Test Coverage: `.github/workflows/ci.yml`
- Expected Testable Evidence: tool `JaCoCo package counters in jacoco.xml` analyses the cited source and stores a genuine result in the Testable database.

## Metric 081: Fresh Logic Proofing

- Metric ID: `081`
- Metric Name: Fresh Logic Proofing
- Category: Test Regression/Coverage Analysis / Coverage Delta / New Code Testing Validation
- Tool / Strategy: Git + JaCoCo line table + diff-coverage / Sonar
- Java Version: 8/11/17/21/25 as listed per JaCoCo row
- Source File: `pom.xml (jacoco-maven-plugin) + .github/workflows/ci.yml`
- Class: `JaCoCo XML`
- Method: `jacoco:report on each CI JDK`
- Expected Behaviour: Coverage XML plus Git history for delta / new-code gates.
- Test Coverage: `.github/workflows/ci.yml`
- Expected Testable Evidence: tool `Git + JaCoCo line table + diff-coverage / Sonar` analyses the cited source and stores a genuine result in the Testable database.

## Metric 082: Structural Health Benchmarking

- Metric ID: `082`
- Metric Name: Structural Health Benchmarking
- Category: Test Regression/Coverage Analysis / Coverage Delta / Quality Improvement Measurement
- Tool / Strategy: JaCoCo jacoco.xml (root + package counters)
- Java Version: 8/11/17/21/25 as listed per JaCoCo row
- Source File: `pom.xml (jacoco-maven-plugin) + .github/workflows/ci.yml`
- Class: `JaCoCo XML`
- Method: `jacoco:report on each CI JDK`
- Expected Behaviour: Coverage XML plus Git history for delta / new-code gates.
- Test Coverage: `.github/workflows/ci.yml`
- Expected Testable Evidence: tool `JaCoCo jacoco.xml (root + package counters)` analyses the cited source and stores a genuine result in the Testable database.

## Metric 083: All-Defs Coverage %

- Metric ID: `083`
- Metric Name: All-Defs Coverage %
- Category: Data Flow Testing / All Definition Coverage / Variable Definition Detection
- Tool / Strategy: Static DU (ASM-DefUse / Spoon / ba-dua) + JaCoCo execution witness — NOT JaCoCo alonePIT
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk`
- Expected Behaviour: Definitions of openPoints/blocked/highPriority are used in the risk formula (DU pairs).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `Static DU (ASM-DefUse / Spoon / ba-dua) + JaCoCo execution witness — NOT JaCoCo alonePIT` analyses the cited source and stores a genuine result in the Testable database.

## Metric 084: Data Path Correlation

- Metric ID: `084`
- Metric Name: Data Path Correlation
- Category: Data Flow Testing / All Definition Coverage / Definition-Use Mapping
- Tool / Strategy: Static DU graph + JaCoCo line/branch (mb,cb) + optional ba-dua
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk`
- Expected Behaviour: Definitions of openPoints/blocked/highPriority are used in the risk formula (DU pairs).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `Static DU graph + JaCoCo line/branch (mb,cb) + optional ba-dua` analyses the cited source and stores a genuine result in the Testable database.

## Metric 085: DU-Path Validation

- Metric ID: `085`
- Metric Name: DU-Path Validation
- Category: Data Flow Testing / All Definition Coverage / Coverage Measurement
- Tool / Strategy: Static DU-path enumeration + JaCoCo
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk`
- Expected Behaviour: Definitions of openPoints/blocked/highPriority are used in the risk formula (DU pairs).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `Static DU-path enumeration + JaCoCo` analyses the cited source and stores a genuine result in the Testable database.

## Metric 086: Dead Data Identification

- Metric ID: `086`
- Metric Name: Dead Data Identification
- Category: Data Flow Testing / All Definition Coverage / Uncovered Definition Detection
- Tool / Strategy: Static DU + JaCoCo ghost lines (mi>0, ci=0)
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk`
- Expected Behaviour: Definitions of openPoints/blocked/highPriority are used in the risk formula (DU pairs).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `Static DU + JaCoCo ghost lines (mi>0, ci=0)` analyses the cited source and stores a genuine result in the Testable database.

## Metric 087: Null and Boundary Flow Analysis

- Metric ID: `087`
- Metric Name: Null and Boundary Flow Analysis
- Category: Data Flow Testing / All Definition Coverage / Edge Case Handling
- Tool / Strategy: JaCoCo branch probes + SpotBugs null patterns (NP_*) + optional Checker/NullAway
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk`
- Expected Behaviour: Definitions of openPoints/blocked/highPriority are used in the risk formula (DU pairs).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `JaCoCo branch probes + SpotBugs null patterns (NP_*) + optional Checker/NullAway` analyses the cited source and stores a genuine result in the Testable database.

## Metric 088: Audit Trail Verification

- Metric ID: `088`
- Metric Name: Audit Trail Verification
- Category: Data Flow Testing / All Definition Coverage / Reporting Validation
- Tool / Strategy: JaCoCo report metadata + CI git SHA + tool versions
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk`
- Expected Behaviour: Definitions of openPoints/blocked/highPriority are used in the risk formula (DU pairs).
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `JaCoCo report metadata + CI git SHA + tool versions` analyses the cited source and stores a genuine result in the Testable database.

## Metric 089: Data Processing Validation

- Metric ID: `089`
- Metric Name: Data Processing Validation
- Category: Data Flow Testing / All Uses Coverage / Computational Use Detection (C-Use)
- Tool / Strategy: JaCoCo jacoco.xml (execution) + static DU / ba-dua for true use sets
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: C-uses in arithmetic and P-uses in SLA predicates; JaCoCo line+branch probes.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `JaCoCo jacoco.xml (execution) + static DU / ba-dua for true use sets` analyses the cited source and stores a genuine result in the Testable database.

## Metric 090: Logic Influence Assessment

- Metric ID: `090`
- Metric Name: Logic Influence Assessment
- Category: Data Flow Testing / All Uses Coverage / Predicate Use Detection (P-Use)
- Tool / Strategy: JaCoCo BRANCH + line mb/cb
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: C-uses in arithmetic and P-uses in SLA predicates; JaCoCo line+branch probes.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `JaCoCo BRANCH + line mb/cb` analyses the cited source and stores a genuine result in the Testable database.

## Metric 091: Path Correlation Mapping

- Metric ID: `091`
- Metric Name: Path Correlation Mapping
- Category: Data Flow Testing / All Uses Coverage / Definition-Use Pair Identification
- Tool / Strategy: JaCoCo line + branch probes (CFG path proxy)
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: C-uses in arithmetic and P-uses in SLA predicates; JaCoCo line+branch probes.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `JaCoCo line + branch probes (CFG path proxy)` analyses the cited source and stores a genuine result in the Testable database.

## Metric 092: Comprehensive Data Proofing

- Metric ID: `092`
- Metric Name: Comprehensive Data Proofing
- Category: Data Flow Testing / All Uses Coverage / All-Uses Coverage Verification
- Tool / Strategy: JaCoCo LINE + BRANCH + INSTRUCTION rollups
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: C-uses in arithmetic and P-uses in SLA predicates; JaCoCo line+branch probes.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `JaCoCo LINE + BRANCH + INSTRUCTION rollups` analyses the cited source and stores a genuine result in the Testable database.

## Metric 093: Data Flow Gap Analysis

- Metric ID: `093`
- Metric Name: Data Flow Gap Analysis
- Category: Data Flow Testing / All Uses Coverage / Partial Uses Coverage Detection
- Tool / Strategy: JaCoCo ghost lines + high-mi partial lines
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: C-uses in arithmetic and P-uses in SLA predicates; JaCoCo line+branch probes.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `JaCoCo ghost lines + high-mi partial lines` analyses the cited source and stores a genuine result in the Testable database.

## Metric 094: Ambiguity Resolution

- Metric ID: `094`
- Metric Name: Ambiguity Resolution
- Category: Data Flow Testing / All Uses Coverage / Multiple Definitions Handling
- Tool / Strategy: JaCoCo branch probes mb/cb
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: C-uses in arithmetic and P-uses in SLA predicates; JaCoCo line+branch probes.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `JaCoCo branch probes mb/cb` analyses the cited source and stores a genuine result in the Testable database.

## Metric 095: Inter-procedural Tracking

- Metric ID: `095`
- Metric Name: Inter-procedural Tracking
- Category: Data Flow Testing / All Uses Coverage / Cross-Function Use Detection
- Tool / Strategy: JaCoCo method/class LINE counters + call-stack tests (manual/IT)
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: C-uses in arithmetic and P-uses in SLA predicates; JaCoCo line+branch probes.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `JaCoCo method/class LINE counters + call-stack tests (manual/IT)` analyses the cited source and stores a genuine result in the Testable database.

## Metric 096: Ghost Use Identification

- Metric ID: `096`
- Metric Name: Ghost Use Identification
- Category: Data Flow Testing / All Uses Coverage / Unreachable Use Detection
- Tool / Strategy: JaCoCo ghost lines (mi>0, ci=0) + static use map
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: C-uses in arithmetic and P-uses in SLA predicates; JaCoCo line+branch probes.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `JaCoCo ghost lines (mi>0, ci=0) + static use map` analyses the cited source and stores a genuine result in the Testable database.

## Metric 097: Data Integrity Audit

- Metric ID: `097`
- Metric Name: Data Integrity Audit
- Category: Data Flow Testing / All Uses Coverage / Coverage Reporting Validation
- Tool / Strategy: JaCoCo sessioninfo + report metadata + CI SHA (external)
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: C-uses in arithmetic and P-uses in SLA predicates; JaCoCo line+branch probes.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `JaCoCo sessioninfo + report metadata + CI SHA (external)` analyses the cited source and stores a genuine result in the Testable database.

## Metric 098: All-Uses Coverage %

- Metric ID: `098`
- Metric Name: All-Uses Coverage %
- Category: Data Flow Testing / All Uses Coverage / Variable Use Detection
- Tool / Strategy: Static DU / ba-dua (|U|) + JaCoCo execution witness
- Java Version: 17
- Source File: `src/main/java/com/testable/javatesting/service/TaskScoringService.java`
- Class: `TaskScoringService`
- Method: `backlogRisk / slaBand`
- Expected Behaviour: C-uses in arithmetic and P-uses in SLA predicates; JaCoCo line+branch probes.
- Test Coverage: `src/test/java/com/testable/javatesting/unit/TaskScoringServiceTest.java`
- Expected Testable Evidence: tool `Static DU / ba-dua (|U|) + JaCoCo execution witness` analyses the cited source and stores a genuine result in the Testable database.

## Metric 099: Code Churn Score

- Metric ID: `099`
- Metric Name: Code Churn Score
- Category: Development Process Analysis / Code Churn / Risk-Based Testing Prioritization
- Tool / Strategy: Git (log, numstat) + documented composite proxy
- Java Version: language-agnostic Git
- Source File: `scripts/git_churn.py + Git history`
- Class: `n/a (process metric)`
- Method: `git log --numstat`
- Expected Behaviour: Git numstat hotspots for risk-based testing prioritization.
- Test Coverage: `scripts/git_churn.py`
- Expected Testable Evidence: tool `Git (log, numstat) + documented composite proxy` analyses the cited source and stores a genuine result in the Testable database.

## Metric 100: Impact-Driven Verification

- Metric ID: `100`
- Metric Name: Impact-Driven Verification
- Category: Development Process Analysis / Code Churn / Regression Testing Focus
- Tool / Strategy: Git + JaCoCo jacoco.xml (optional) + diff-coverage (recommended)
- Java Version: language-agnostic Git
- Source File: `scripts/git_churn.py + Git history`
- Class: `n/a (process metric)`
- Method: `git log --numstat`
- Expected Behaviour: Git numstat hotspots for risk-based testing prioritization.
- Test Coverage: `scripts/git_churn.py`
- Expected Testable Evidence: tool `Git + JaCoCo jacoco.xml (optional) + diff-coverage (recommended)` analyses the cited source and stores a genuine result in the Testable database.

## Metric 101: Fault Probability Modeling

- Metric ID: `101`
- Metric Name: Fault Probability Modeling
- Category: Development Process Analysis / Code Churn / Defect Prediction
- Tool / Strategy: Git history density + optional defect linkage (external)
- Java Version: language-agnostic Git
- Source File: `scripts/git_churn.py + Git history`
- Class: `n/a (process metric)`
- Method: `git log --numstat`
- Expected Behaviour: Git numstat hotspots for risk-based testing prioritization.
- Test Coverage: `scripts/git_churn.py`
- Expected Testable Evidence: tool `Git history density + optional defect linkage (external)` analyses the cited source and stores a genuine result in the Testable database.

## Metric 102: Validation Suite Updates

- Metric ID: `102`
- Metric Name: Validation Suite Updates
- Category: Development Process Analysis / Code Churn / Test Case Maintenance Identification
- Tool / Strategy: Git path analysis (test vs main)
- Java Version: language-agnostic Git
- Source File: `scripts/git_churn.py + Git history`
- Class: `n/a (process metric)`
- Method: `git log --numstat`
- Expected Behaviour: Git numstat hotspots for risk-based testing prioritization.
- Test Coverage: `scripts/git_churn.py`
- Expected Testable Evidence: tool `Git path analysis (test vs main)` analyses the cited source and stores a genuine result in the Testable database.

## Metric 103: Side Effect Mapping

- Metric ID: `103`
- Metric Name: Side Effect Mapping
- Category: Development Process Analysis / Code Churn / Change Impact Analysis
- Tool / Strategy: Git hotspots + architecture/import tools (manual)
- Java Version: language-agnostic Git
- Source File: `scripts/git_churn.py + Git history`
- Class: `n/a (process metric)`
- Method: `git log --numstat`
- Expected Behaviour: Git numstat hotspots for risk-based testing prioritization.
- Test Coverage: `scripts/git_churn.py`
- Expected Testable Evidence: tool `Git hotspots + architecture/import tools (manual)` analyses the cited source and stores a genuine result in the Testable database.
