# ADR-0003: Day 01 — Dusty Shed Container Manifest Frequency Intelligence Architecture

- **Status:** ACCEPTED
- **Author:** Dr. Reginald Abstraction, PhD (Distinguished Fellow of Sustainable Abstraction, Office of the CTO)
- **Date:** 2026-12-01
- **Tracking Issue:** `#1` (`AOC-2026-D01`)

---

## Context

In response to Business Continuity Plan Alpha (*"Dusty Shed"*, `#1`), the platform must ingest a newline-delimited manifest of positive integer container IDs, determine the **three most frequently occurring container IDs**, and compute their exact multiplicative product (`long`).

A naive, undisciplined developer might be tempted to solve this in four lines of Java using `Collectors.groupingBy` and `Map.Entry.comparingByValue()`. Per the **2026 Advent of Code Enterprise AI Charter**, such **Premature Simplicity** constitutes a Severity-0 architectural defect. Guided by Gamma et al. (1994), Evans (2003), and Cockburn (2005), `:aoc-day-01` MUST elevate frequency-based Top-3 container multiplication into a fully decoupled, reflection-free, Hexagonal, GoF-compliant vertical slice on Java 25 LTS and Quarkus 4.0.1.

---

## Architectural Decision

We prescribe a dedicated Gradle subproject `:aoc-day-01` under package `com.enterprise.aoc.day01`, adhering strictly to:
- **Zero naked primitives across domain boundaries** (wrapped in `AbstractEnterpriseValueObject<T>` subclasses using Java 25 Flexible Constructor Bodies, JEP 513).
- **Zero runtime reflection** (Quarkus ArC build-time discovery via `@ApplicationScoped` + `@EnterpriseDay(day = 1, part = Y)` + `META-INF/beans.xml` with `bean-discovery-mode="annotated"`).
- **CDI Proxy Safety**: Zero `final` business methods on `@ApplicationScoped` beans, and explicit `protected` no-arg constructors across every CDI inheritance hierarchy.
- **ArchUnit Suffix Compliance**: Every top-level class in `com.enterprise.aoc.day01` MUST terminate with an approved enterprise suffix (`Solver`, `Factory`, `Provider`, `Builder`, `Strategy`, `Specification`, `Visitor`, `Node`, `Decorator`, `Proxy`, `Adapter`, `Repository`, `Mediator`, `Facade`, `Command`, `Handler`, `Context`, `Cache`, `ValueObject`, `Event`, `Port`, `Aggregator`, `Orchestrator`, `Gatherer`).
- **Runtime Telemetry Hot-Path Compliance**: Every declared `@TextbookDesignPattern` MUST record execution into `EnterpriseTelemetryContext` so `strictComplianceMode = true` (`--min-patterns=8`) passes deterministically.

---

## Mandatory Pattern Bill of Materials (`aoc-day-01`)

1. **`TEMPLATE_METHOD`** — `AbstractDay01ContainerManifestSolver` (extends `AbstractEnterpriseTemplateSolver`, `protected` no-arg constructor) + `@ApplicationScoped @EnterpriseDay(day = 1, part = 1) Day01Part1EnterpriseSolver` (and future `Day01Part2EnterpriseSolver`).
2. **`FLEXIBLE_CONSTRUCTOR_GUARD`** — `Day01ContainerIdValueObject` and `Day01FrequencyProductValueObject` extending `AbstractEnterpriseValueObject<Long>`, enforcing positive-ID and overflow-safe invariants prior to `super(...)` via JEP 513.
3. **`FLYWEIGHT`** — `Day01ContainerIdFlyweightCache` interning recurring `Day01ContainerIdValueObject` instances across the manifest to eliminate redundant value object allocations.
4. **`SPECIFICATION`** — `Day01ValidContainerIdSpecification` implementing `EnterpriseSpecification<Day01ContainerIdValueObject>` to govern manifest eligibility without raw `if/else` conditionals in orchestration code.
5. **`STREAM_GATHERER`** — `Day01ManifestFrequencyGatherer` (Java 25 JEP 485 `Gatherer`) folding sanitized, flyweight-interned container IDs into an immutable frequency ledger.
6. **`BUILDER` & `MEMENTO`** — `Day01ManifestAnalysisContext` + `Day01ManifestAnalysisContextBuilder` encapsulating manifest state, frequency histogram, and immutable `Memento` audit snapshots captured before and after Top-K selection.
7. **`VISITOR` & `SEALED_ADT_OUTCOME`** — `Day01ContainerManifestNode` (sealed interface hierarchy: `ContainerManifestRootNode`, `ContainerFrequencyEntryNode`, `ContainerRankedSelectionNode`) traversed by `Day01ManifestAstVisitor` using Java 25 Record Pattern Matching.
8. **`ABSTRACT_FACTORY`** — `Day01RankingStrategyAbstractFactory` vending part-specific frequency ranking & aggregation strategies without `new` operators in solver orchestration.
9. **`STRATEGY`** — `Day01FrequencyRankingStrategy` interface with concrete `Day01TopThreeMultiplicativeStrategy` for Part 1 (sorts by frequency descending, deterministic ID tie-break descending, selects Top 3, multiplies via `Math.multiplyExact`). Structured for seamless Part 2 strategy extension upon Executive Steering scope creep.
10. **`CDI_INTERCEPTOR_ASPECT`** — `@AuditPatternExecution` triggering `EnterprisePatternTelemetryInterceptor` across solver and strategy boundaries.
11. **Core Platform Orchestration Patterns** — `HEXAGONAL_PORT`, `REPOSITORY`, `HEXAGONAL_ADAPTER`, `FACTORY_METHOD`, `CHAIN_OF_RESPONSIBILITY`, `DECORATOR`, `PROXY`, `FACADE`, `MEDIATOR`, `CQRS_COMMAND`, `COMMAND`, `OBSERVER`, `SCOPED_VALUE_CONTEXT`, `VIRTUAL_THREAD_EXECUTOR`.

---

## Consequences & Governance Gates

- **Positive:** Achieves >= 10 distinct `@TextbookDesignPattern` classes inside `:aoc-day-01` (exceeding the ArchUnit floor of 6 and strict runtime quota of 8), guarantees deterministic `long` overflow safety, and isolates Part 2 scope pivots behind `Day01RankingStrategyAbstractFactory`.
- **Negative / Intentional Friction:** Engineering will require `21` Story Points (per Scrum Master triage) and MUST survive a mandatory Round-1 Architectural PR Rejection before CAB merge.
- **Data Sovereignty:** Synthetic example manifest committed to `aoc-day-01/src/main/resources/inputs/examples/day-01.txt`; personal input strictly confined to gitignored `inputs/personal/day-01.txt`.

---

## Verification Targets

- **Part 1 Synthetic Example (`day-01.txt`, 21 records):**
  - Top 3 most frequent container IDs: `57` (6x), `43` (5x), `76` (4x)
  - Expected verified answer: **`186276`** (`57 * 43 * 76`)
- **Part 2 Synthetic Example (`day-01.txt`, 21 records):**
  - Bottom 3 least frequent container IDs: `55` (1x), `45` (2x), `78` (3x)
  - Expected verified answer: **`193050`** (`45 * 78 * 55`)
  - Implemented via `Day01BottomThreeMultiplicativeStrategy` + `Day01Part2EnterpriseSolver` (`@EnterpriseDay(day = 1, part = 2)`) vended by `Day01RankingStrategyAbstractFactory`, reusing `Day01MinimumCardinalitySpecification` and post-ranking `EnterpriseMemento` checkpoints.
