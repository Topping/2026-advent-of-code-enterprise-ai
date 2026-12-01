# 2026 Advent of Code Enterprise AI

> *"Why write 12 lines of Java to sum four numbers when an 8-role AI Product Organization can deliver a Quarkus 4, GraalVM-native, Hexagonal, CQRS, Event-Driven, Pattern-Audited Enterprise Vertical Slice through 27 GitHub review comments?"*

---

## The Two Sacred Success Criteria
1. **It MUST work** — Every puzzle delivers the exact verified Advent of Code answer for both Part 1 and Part 2, backed by JUnit 5 tests, Quarkus CLI tests, and `./gradlew enterpriseGovernanceAudit`.
2. **It MUST make you think "What the fuck"** — YAGNI is a build-breaking offense. Weaponized ArchUnit tests and a runtime `PatternExecutionAuditSession` fail the build if a solution is too simple.

---

## Architecture & Modern Java 25 Stack

| Layer / Module | Responsibility | Key Patterns & Java 25 JEPs |
| :--- | :--- | :--- |
| `aoc-core-spi` | Contracts, qualifiers, audit session, sealed outcomes | `HEXAGONAL_PORT`, `SCOPED_VALUE_CONTEXT` (JEP 506), `SEALED_ADT_OUTCOME` |
| `aoc-patterns-catalog` | Textbook GoF & Enterprise base abstractions | `ABSTRACT_FACTORY`, `BUILDER`, `STRATEGY`, `SPECIFICATION`, `CHAIN_OF_RESPONSIBILITY`, `VISITOR`, `MEMENTO`, `FLYWEIGHT`, `TEMPLATE_METHOD`, `FLEXIBLE_CONSTRUCTOR_GUARD` (JEP 513) |
| `aoc-core-domain` | Strict immutable Value Objects & domain events | `FLEXIBLE_CONSTRUCTOR_GUARD` (JEP 513), `OBSERVER`, `SequencedCollection` |
| `aoc-core-application` | CQRS command bus, Virtual Thread mediator, Facade | `CQRS_COMMAND`, `COMMAND`, `MEDIATOR`, `FACADE`, `VIRTUAL_THREAD_EXECUTOR` (JEP 444) |
| `aoc-core-infrastructure` | Adapters, Zero-Trust chain, CDI Interceptor, AI Decorator | `REPOSITORY`, `HEXAGONAL_ADAPTER`, `FACTORY_METHOD`, `DECORATOR`, `PROXY`, `CDI_INTERCEPTOR_ASPECT`, `STREAM_GATHERER` (JEP 485) |
| `aoc-day-00` | Reference vertical slice (`10, 20, 30, 40` -> `100` / `3000`) | All 15+ patterns wired onto the live hot path |
| `aoc-runner` | **Quarkus 4.0.1 + Picocli** CLI & Native Executable entry point | Build-time ArC CDI (`@All`), zero runtime reflection |
| `aoc-compliance-tests` | **Weaponized ArchUnit 1.5.1** Anti-YAGNI fitness suite | Bans `Util`/`Helper`/`Simple`, enforces suffix & pattern quotas |

---

## Local 8-Role AI Product Team (Zero API Cost)

All roles live in `.agents/skills/` and run locally using your existing coding-agent subscription, driving real GitHub Issues, PRs, labels, and multi-round review debates via `gh` CLI:

1. **Product Manager** (`product-manager`) — Files `AOC-2026-DXX` business intakes with Q4 OKRs & Part 2 mid-sprint scope creep.
2. **Scrum Master** (`scrum-master`) — Inflates story points and enforces Definition of Ready.
3. **Principal Enterprise Architect** (`enterprise-architect`) — Writes ADRs, prescribes Pattern Bills of Materials, and rejects Round 1 PRs for Premature Simplicity.
4. **Staff Java Engineer** (`staff-engineer`) — Scaffolds `aoc-day-XX` modules, SPI/AST contracts, and 20-point PR checklists.
5. **Senior Java Engineer** (`senior-engineer`) — Implements concrete textbook GoF + Java 25 classes.
6. **QA Engineer** (`qa-engineer`) — Writes JUnit 5 & `@QuarkusMainTest` verification suites and posts QA Matrices.
7. **SecOps & AI Governance** (`secops-ai-governance`) — Audits Zero-Trust sanitization, personal input gitignore compliance, Native readiness, and AI Synergy telemetry.
8. **Release Manager / CAB** (`release-manager`) — Runs final governance checks, updates `CHANGELOG.md`, merges PRs, and closes issues with a Value Realization Report.

---

## Quick Start (Windows)

### 1. Bootstrap JDK 25, Gradle 9.9.3 Wrapper & Verify Day 00
Run the included PowerShell bootstrapper:
```powershell
.\scripts\bootstrap-dev-env.ps1
```
This installs **Eclipse Temurin JDK 25** (if missing), generates `gradlew.bat`, runs `./gradlew enterpriseGovernanceAudit`, and executes Day 00 Part 1 (`100`) and Part 2 (`3000`).

### 2. Build a Supersonic Subatomic Native Executable (Optional)
With Docker/Podman running (Quarkus container-build via Mandrel):
```powershell
.\gradlew.bat :aoc-runner:build "-Dquarkus.native.enabled=true" "-Dquarkus.native.container-build=true"
```

### 3. Synchronize GitHub Corporate Labels
Once your repo has a GitHub remote configured and `gh auth login` completed:
```powershell
.\scripts\setup-github-labels.ps1
```

### 4. Deliver Day 01 with the Full Product Team
Paste Day 01's puzzle prompt into your local AI session (e.g., via `/teamwork` or directly) and instruct it:
> *"Use `.agents/skills/deliver-aoc-day/SKILL.md` to deliver Advent of Code 2026 Day 01 through the full 8-role product team and GitHub PR workflow."*
