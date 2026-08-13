# Version compatibility

Source: `Testable_Language_Version_Matrix_Verbatim_Fixed.xlsx` → **Tool Matrix by Language** → Java **Tool** and **Supported Version** columns.

Verbatim Java versions that appear for at least one Java tool:

| Version | Appears for (examples from the matrix) | How this repository covers it |
|---|---|---|
| Java 8 | PMD, CPD, OWASP Dependency-Check 10.0.4–10.0.11, JaCoCo, PIT | Documented + analyzable sources; Spring Boot 3 cannot *run* on 8, so 8 is a tool-support row, not a runtime row |
| Java 11 | PMD, CPD, SpotBugs, OWASP DC, JaCoCo, PIT | Same: tools listed for 11 can scan this tree; runtime requires 17+ |
| Java 17 | CK, PMD, CPD, SpotBugs, OWASP DC, JaCoCo, PIT, JaCoCo delta plugins | **Primary compile target** (`<java.version>17</java.version>`). CI job. |
| Java 21 | CK, PMD, CPD, Checkstyle, SpotBugs, OWASP DC, JaCoCo, PIT | CI job (`temurin-21`). Syntax stays on 17 so 17 parsers still work. |
| Java 25 | Checkstyle, JaCoCo (selected rows) | CI job (`temurin-25`). No Java 25-only language features. |

## Runtime this repository targets

| Constraint | Value |
|---|---|
| Maven `java.version` | 17 |
| Spring Boot | 3.3.5 (requires 17+) |
| CI matrix | 17, 21, 25 |
| Syntax | Java 17 (`List.toList()`, `jakarta.*`, text-safe APIs). No records, sealed types, or unnamed classes required. |

Java 17 is the overlap of CK (17/21), SpotBugs (11/17/21), PMD (8–21), JaCoCo (8–25), and PIT (8–21) that can also run Spring Boot 3.

## Feature usage vs version

| Feature | Used? | Minimum Java |
|---|---|---|
| `jakarta.persistence` / Spring Boot 3 | yes | 17 |
| `List.toList()` / `Map.of` | yes | 16 / 9 |
| Records / sealed classes / pattern switch | no | 16 / 17 / 21 |
| Virtual threads | no | 21 |
| Module-info.java | no | 9 |

## Version-specific source files

All application sources under `src/main/java/com/testable/javatesting/` are Java 17. There is no parallel Java 8 tree because Spring Boot 3 and Jakarta EE 10 cannot compile on 8/11. Testable tools that list 8 or 11 still receive this repository as Java source/bytecode according to each tool’s own parser.

Relevant files:

- `pom.xml` — compiler release 17, plugin versions
- `.github/workflows/ci.yml` — Temurin 17 / 21 / 25
- `src/main/java/com/testable/javatesting/service/TaskScoringService.java` — CK / PMD / Lizard
- `config/checkstyle/checkstyle.xml` — Checkstyle 21/25
