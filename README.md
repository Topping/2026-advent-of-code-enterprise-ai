# 2026 Advent of Code Enterprise AI

**North Pole Q4 2026 Digital Transformation & Autonomous AI Delivery Platform**

![Java 25 LTS](https://img.shields.io/badge/Java-25%20LTS-007396?style=flat-square)
![Quarkus 4.0.1](https://img.shields.io/badge/Quarkus-4.0.1-4695EB?style=flat-square)
![Gradle 9.9.3](https://img.shields.io/badge/Gradle-9.9.3-02303A?style=flat-square)
![GraalVM Native Ready](https://img.shields.io/badge/GraalVM-Native%20Ready-F29111?style=flat-square)
![ArchUnit Governed](https://img.shields.io/badge/ArchUnit-1.5.1%20Enforced-1B5E20?style=flat-square)
![ITIL v4 CAB](https://img.shields.io/badge/ITIL%20v4-CAB%20Compliant-37474F?style=flat-square)

---

## Executive Summary

**2026 Advent of Code Enterprise AI** is an end-to-end, AI-native software delivery platform engineered to transform seasonal operational logistics challenges into resilient, auditable, cloud-native Java microservices.

Rather than treating daily computational workloads as disposable ad-hoc scripts, this platform enforces institutional engineering rigor from initial product intake through Change Advisory Board (CAB) release. Every daily vertical slice is specified, architected, implemented, tested, audited, and merged by an autonomous 8-role AI Product Delivery Pod operating against live GitHub Issues, Architecture Decision Records (ADRs), and Pull Request governance gates.

---

## Engineering Charter & Architectural Rigor

All deliverables in this repository adhere to four non-negotiable platform standards:

1. **Deterministic Functional Accuracy**: Every daily vertical slice must produce 100% verified answers across public benchmark datasets and private operational payloads, validated by automated JUnit 5 suites and `@QuarkusMainTest` CLI integration tests.
2. **Proactive Architectural Longevity & Extensibility**: Short-term shortcuts ("You Aren't Gonna Need It") introduce unacceptable technical debt in multi-tenant seasonal operations. Solutions must implement canonical **Gang of Four (1994)** design patterns, **Domain-Driven Design** tactical boundaries, **Hexagonal Architecture**, and **CQRS** orchestration.
3. **Modern Java 25 LTS & Supersonic Subatomic Native Readiness**: Services leverage finalized JDK 25 capabilities—**Scoped Values (JEP 506)**, **Flexible Constructor Bodies (JEP 513)**, **Stream Gatherers (JEP 485)**, **Virtual Threads (JEP 444)**, and **Sealed Algebraic Data Types**—on **Quarkus 4.0.1** build-time ArC CDI with zero runtime reflection for GraalVM/Mandrel Native Image compilation.
4. **Continuous Compile-Time & Runtime Governance**: Both static bytecode topology (`ArchUnit 1.5.1`) and hot-path pattern telemetry (`PatternExecutionAuditSession`) are verified automatically as build-blocking fitness functions.

---

## Platform Topology

The workspace is structured as an 8-module Gradle monorepo enforcing a strict acyclic Hexagonal dependency DAG:

```mermaid
flowchart TD
    Runner["aoc-runner (Quarkus 4.0.1 + Picocli CLI / Native)"] --> DayXX["aoc-day-XX (Vertical Slice)"]
    Runner --> Infra["aoc-core-infrastructure (Adapters, Interceptors, Gatherers)"]
    DayXX --> Infra
    DayXX --> App["aoc-core-application (CQRS Bus, Virtual Threads, Facade)"]
    Infra --> App
    App --> Domain["aoc-core-domain (Value Objects, Aggregates, Events)"]
    Domain --> Patterns["aoc-patterns-catalog (GoF & Java 25 Abstractions)"]
    Patterns --> SPI["aoc-core-spi (Ports, Qualifiers, ScopedValue Telemetry)"]
    Compliance["aoc-compliance-tests (ArchUnit 1.5.1 Fitness Suite)"] -.-> Runner
    Compliance -.-> DayXX
    Compliance -.-> SPI
```

| Module | Architectural Layer | Primary Responsibilities |
| :--- | :--- | :--- |
| `aoc-core-spi` | Innermost Contract Ring | `@TextbookDesignPattern`, `@EnterpriseDay`, `@AuditPatternExecution`, `PuzzleSolutionPort`, `PuzzleExecutionOutcome` (Sealed ADT), `EnterpriseTelemetryContext` (JEP 506 `ScopedValue`). |
| `aoc-patterns-catalog` | Canonical Pattern Library | Textbook abstractions for `AbstractFactory`, `Builder`, `Strategy`, `Specification`, `ChainOfResponsibility` (JEP 513), `Command`, `Decorator`, `Visitor`, `Memento`, `Flyweight`, and `TemplateMethod`. |
| `aoc-core-domain` | Domain Core | Strict Value Objects extending `AbstractEnterpriseValueObject<T>` (JEP 513 prologue validation), `SequencedCollection`-backed `PuzzleInputAggregate`, and sealed `EnterpriseDomainEvent` types. |
| `aoc-core-application` | Application Orchestration | `ExecutePuzzleCqrsCommand`, `EnterprisePuzzleCommandBusMediator` (Virtual Thread + `ScopedValue` execution), `EnterprisePuzzleDeliveryFacade` (`@All` CDI bean registry), and secondary ports. |
| `aoc-core-infrastructure` | Infrastructure Adapters | `ClasspathPuzzleInputRepositoryAdapter`, `ZeroTrustInputSanitizationChainFactory`, `EnterpriseStreamGathererFactory` (JEP 485), `EnterprisePatternTelemetryInterceptor` (ArC AOP), `EnterpriseAiSynergyTelemetryDecorator`, and `ConsoleExecutiveSummaryReportAdapter`. |
| `aoc-day-00` | Reference Vertical Slice | Baseline calibration service (`Part 1` additive, `Part 2` quadratic) demonstrating full multi-pattern compliance and CDI discovery. |
| `aoc-runner` | Presentation / Native Entry | Quarkus 4.0.1 + Picocli `@TopCommand` executable supporting JVM and GraalVM Native Image execution. |
| `aoc-compliance-tests` | Automated Governance | ArchUnit 1.5.1 verification suite enforcing naming taxonomy, Hexagonal layer isolation, and per-day pattern density quotas. |

---

## Autonomous AI Delivery Pod (Operating Model)

Every daily requirement progresses through a disciplined, multi-stakeholder corporate SDLC executed locally by specialized agent personas (`.agents/skills/`) interacting with GitHub via `gh` CLI:

```mermaid
flowchart LR
    Intake["1. PMO Intake"] --> Triage["2. Agile Triage"]
    Triage --> ADR["3. Architecture ADR"]
    ADR --> Impl["4. Vertical Slice & PR"]
    Impl --> QA["5. QA & SecOps Audit"]
    QA --> ArchRev["6. CTO Review"]
    ArchRev --> CAB["7. CAB Merge & Closure"]
```

| Role | Title & Department | Skill Definition | Core Governance Accountability |
| :--- | :--- | :--- | :--- |
| **Product Manager** | Senior Director of Festive Outcomes, PMO | [product-manager](.agents/skills/product-manager/SKILL.md) | Translates requirements into `AOC-2026-DXX` GitHub Issues with Q4 OKR alignment, User Stories, Acceptance Criteria, and Part 2 Change Requests. |
| **Scrum Master** | Enterprise Flow Enablement Lead, Agile CoE | [scrum-master](.agents/skills/scrum-master/SKILL.md) | Validates Definition of Ready, calibrates Fibonacci story points, applies sprint labels, and monitors scope-creep impact. |
| **Principal Enterprise Architect** | Distinguished Fellow, Office of the CTO | [enterprise-architect](.agents/skills/enterprise-architect/SKILL.md) | Authors formal ADRs (`docs/adr/`), mandates the Pattern Bill of Materials, and blocks PRs exhibiting premature simplicity. |
| **Staff Java Engineer** | Principal Platform Craftsperson | [staff-engineer](.agents/skills/staff-engineer/SKILL.md) | Scaffolds `aoc-day-XX` subprojects, designs sealed AST/Strategy contracts, and files compliant 20-point Pull Requests. |
| **Senior Java Engineer** | Enterprise Solution Implementer | [senior-engineer](.agents/skills/senior-engineer/SKILL.md) | Implements concrete GoF and Java 25 components and ensures every mandated pattern executes on the live hot path. |
| **QA Engineer** | Lead QA & Verification Strategist | [qa-engineer](.agents/skills/qa-engineer/SKILL.md) | Authors JUnit 5 boundary suites and `@QuarkusMainTest` CLI checks; publishes formal QA Verification Matrices on PRs. |
| **SecOps & AI Governance** | VP of Responsible AI & Zero-Trust Synergy | [secops-ai-governance](.agents/skills/secops-ai-governance/SKILL.md) | Audits Zero-Trust input sanitization, input data sovereignty, reflection-free Native readiness, and AI telemetry emission. |
| **Release Manager** | Chair, Change Advisory Board (CAB) | [release-manager](.agents/skills/release-manager/SKILL.md) | Verifies `./gradlew enterpriseGovernanceAudit`, updates `CHANGELOG.md`, grants `cab:approved`, merges PRs, and issues Value Realization Reports. |

---

## Automated Governance & Fitness Functions

Running `./gradlew enterpriseGovernanceAudit` enforces all architectural and operational controls:

- **Naming & Taxonomy Compliance**: All top-level types under `com.enterprise.aoc.dayXX` must carry an approved architectural suffix (`Solver`, `Factory`, `Provider`, `Builder`, `Strategy`, `Specification`, `Visitor`, `Node`, `Decorator`, `Proxy`, `Adapter`, `Repository`, `Mediator`, `Facade`, `Command`, `Handler`, `Context`, `Cache`, `ValueObject`, `Event`, `Port`, `Aggregator`, `Orchestrator`, `Gatherer`). Classes named `*Util*`, `*Helper*`, `*Simple*`, `*Quick*`, or `*Hack*` are rejected.
- **Static & Runtime Pattern Quotas**: Each daily slice must statically declare `>= 6` `@TextbookDesignPattern` types spanning `>= 6` distinct patterns in `AntiYagniArchitectureComplianceTest`, and dynamically record `>= 8` distinct pattern invocations in `PatternExecutionAuditSession` when `--strict-compliance=true` is active.
- **Hexagonal Layer Isolation**: Inner SPI, Patterns, and Domain rings are verified free of outward dependencies; standard output streams (`System.out` / `System.err`) are prohibited outside `aoc-runner`.
- **Data Sovereignty**: Operational private inputs under `**/inputs/personal/` are excluded via `.gitignore`. Only sanitized public example datasets belong under `src/main/resources/inputs/examples/`.

---

## Developer Onboarding & Operations

### 1. Workstation Bootstrap (Windows)

Provisions **Eclipse Temurin JDK 25 LTS** (via `winget`), generates the **Gradle 9.9.3** wrapper if absent, runs the full `enterpriseGovernanceAudit`, and executes the Day 00 calibration suite:

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\bootstrap-dev-env.ps1
```

### 2. Full Governance & Compliance Verification

```powershell
.\gradlew.bat enterpriseGovernanceAudit
```

### 3. Execute the CLI Runner (JVM Mode)

Build the Quarkus Fast-JAR and execute any registered day/part:

```powershell
.\gradlew.bat :aoc-runner:quarkusBuild
java -jar .\aoc-runner\build\quarkus-app\quarkus-run.jar --day=0 --part=1
java -jar .\aoc-runner\build\quarkus-app\quarkus-run.jar --day=0 --part=2
```

Supported CLI flags:
- `-d`, `--day`: Target day (`0`–`25`, default `0`)
- `-p`, `--part`: Target part (`1` or `2`, default `1`)
- `-i`, `--input`: Classpath resource or filesystem path (defaults to `inputs/examples/day-XX.txt`)
- `--min-patterns`: Minimum distinct runtime design patterns required (default `8`)
- `--strict-compliance` / `--no-strict-compliance`: Enforce runtime pattern quota gate (default `true`)

### 4. Build GraalVM / Mandrel Native Executable

With a container runtime (Docker/Podman) active:

```powershell
.\gradlew.bat :aoc-runner:build "-Dquarkus.native.enabled=true" "-Dquarkus.native.container-build=true"
```

### 5. Synchronize GitHub Governance Labels

Ensure all workflow, review, scope-creep, and CAB labels exist on the remote repository:

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\setup-github-labels.ps1
```

### 6. Initiate Autonomous Daily Delivery

Open the repository in your local coding agent environment and invoke the [deliver-aoc-day](.agents/skills/deliver-aoc-day/SKILL.md) orchestrator with the target day's requirements:

> *"Execute `.agents/skills/deliver-aoc-day/SKILL.md` to deliver Advent of Code 2026 Day 01 through the full 8-role product delivery lifecycle."*
