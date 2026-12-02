# ADR-0004: Day 02 — Fulminating Farmland Chromatic Waypoint Traversal Architecture

- **Status:** ACCEPTED
- **Author:** Dr. Reginald Abstraction, PhD (Distinguished Fellow of Sustainable Abstraction, Office of the CTO)
- **Date:** 2026-12-02
- **Tracking Issue:** `#3` (`AOC-2026-D02`)

---

## Context

In response to Initiative Bravo (*"Fulminating Farmland"*, `#3`), the platform must ingest an autonomous agritech robot instruction program consisting of chromatic waypoint symbols (`r`, `o`, `y`, `g`, `b`, `v`), initialize the robot at a canonical `red (r)` waypoint on an infinitely repeating 6-spectrum rail (`roygbvroygbv...`), and compute the exact cumulative forward traversal distance (`long`) where each instruction advances strictly to the **very next** waypoint of the requested color (`1..6` units).

A naive, undisciplined developer might be tempted to solve this with a 6-line `for` loop and `"roygbv".indexOf(c)`. Per the **2026 Advent of Code Enterprise AI Charter**, such **Premature Simplicity** constitutes a Severity-0 architectural defect. Guided by Gamma et al. (1994), Evans (2003), and Cockburn (2005), `:aoc-day-02` MUST elevate cyclic modular subtraction into a fully decoupled, reflection-free, Hexagonal, GoF-compliant vertical slice on Java 25 LTS and Quarkus 4.0.1.

---

## Architectural Decision

We prescribe a dedicated Gradle subproject `:aoc-day-02` under package `com.enterprise.aoc.day02`, adhering strictly to:
- **Zero naked primitives across domain boundaries** (wrapped in `AbstractEnterpriseValueObject<T>` subclasses using Java 25 Flexible Constructor Bodies, JEP 513).
- **Zero runtime reflection** (Quarkus ArC build-time discovery via `@ApplicationScoped` + `@EnterpriseDay(day = 2, part = Y)` + `META-INF/beans.xml` with `bean-discovery-mode="annotated"`).
- **CDI Proxy Safety**: Zero `final` business methods on `@ApplicationScoped` beans, and explicit `protected` no-arg constructors across every CDI inheritance hierarchy.
- **ArchUnit Suffix Compliance**: Every top-level class in `com.enterprise.aoc.day02` MUST terminate with an approved enterprise suffix (`Solver`, `Factory`, `Provider`, `Builder`, `Strategy`, `Specification`, `Visitor`, `Node`, `Decorator`, `Proxy`, `Adapter`, `Repository`, `Mediator`, `Facade`, `Command`, `Handler`, `Context`, `Cache`, `ValueObject`, `Event`, `Port`, `Aggregator`, `Orchestrator`, `Gatherer`).
- **Runtime Telemetry Hot-Path Compliance**: Every declared `@TextbookDesignPattern` MUST record execution into `EnterpriseTelemetryContext` so `strictComplianceMode = true` (`--min-patterns=8`) passes deterministically.

---

## Mandatory Pattern Bill of Materials (`aoc-day-02`)

1. **`TEMPLATE_METHOD`** — `AbstractDay02WaypointTraversalSolver` (extends `AbstractEnterpriseTemplateSolver`, `protected` no-arg constructor) + `@ApplicationScoped @EnterpriseDay(day = 2, part = 1) Day02Part1EnterpriseSolver` (and future `Day02Part2EnterpriseSolver`).
2. **`FLEXIBLE_CONSTRUCTOR_GUARD`** — `Day02ChromaticWaypointValueObject` (extends `AbstractEnterpriseValueObject<Character>`) and `Day02TraversalDistanceValueObject` (extends `AbstractEnterpriseValueObject<Long>`), enforcing spectral rail membership (`r,o,y,g,b,v`) and non-negative distance invariants prior to `super(...)` via JEP 513.
3. **`FLYWEIGHT`** — `Day02ChromaticWaypointFlyweightCache` interning the 6 canonical `Day02ChromaticWaypointValueObject` tokens across thousands of program characters to eliminate redundant value object allocations.
4. **`SPECIFICATION`** — `Day02ValidChromaticInstructionSpecification` implementing `EnterpriseSpecification<Day02ChromaticWaypointValueObject>` and `Day02NonEmptyProgramSpecification` implementing `EnterpriseSpecification<Day02WaypointProgramContext>` to govern spectral rail eligibility and program non-emptiness without raw conditionals in orchestration code.
5. **`STREAM_GATHERER`** — `Day02ChromaticInstructionGatherer` (Java 25 JEP 485 `Gatherer`) tokenizing sanitized program lines into flyweight-interned `WaypointInstructionNode` AST elements while emitting `STREAM_GATHERER` telemetry.
6. **`BUILDER` & `MEMENTO`** — `Day02WaypointProgramContext` + `Day02WaypointProgramContextBuilder` encapsulating the initial `r` waypoint, instruction sequence, and immutable `EnterpriseMemento` audit snapshots.
7. **`VISITOR` & `SEALED_ADT_OUTCOME`** — `Day02WaypointProgramNode` (sealed interface hierarchy: `WaypointProgramRootNode`, `WaypointInstructionNode`, `WaypointTransitionSegmentNode`) traversed by `Day02WaypointAstVisitor` using Java 25 Record Pattern Matching.
8. **`ABSTRACT_FACTORY`** — `Day02TraversalStrategyAbstractFactory` vending part-specific chromatic traversal strategies without `new` operators in solver orchestration.
9. **`STRATEGY`** — `Day02WaypointTraversalStrategy` interface with concrete `@ApplicationScoped` `Day02ForwardCyclicDistanceStrategy` for Part 1 (computes strictly-forward cyclic transition distance in `1..6` via `Math.addExact`). Structured for seamless Part 2 strategy extension upon Executive Steering scope creep.
10. **`CDI_INTERCEPTOR_ASPECT`** — `@AuditPatternExecution` triggering `EnterprisePatternTelemetryInterceptor` across solver execution boundaries.
11. **Core Platform Orchestration Patterns** — `HEXAGONAL_PORT`, `REPOSITORY`, `HEXAGONAL_ADAPTER`, `FACTORY_METHOD`, `CHAIN_OF_RESPONSIBILITY`, `DECORATOR`, `PROXY`, `FACADE`, `MEDIATOR`, `CQRS_COMMAND`, `COMMAND`, `OBSERVER`, `SCOPED_VALUE_CONTEXT`, `VIRTUAL_THREAD_EXECUTOR`.

---

## Consequences & Governance Gates

- **Positive:** Achieves >= 10 distinct `@TextbookDesignPattern` classes inside `:aoc-day-02` (exceeding the ArchUnit floor of 6 and strict runtime quota of 8), guarantees deterministic `long` overflow safety via `Math.addExact`, and isolates Part 2 scope pivots behind `Day02TraversalStrategyAbstractFactory`.
- **Negative / Intentional Friction:** Engineering requires `21` Story Points (per Scrum Master triage) and MUST survive a mandatory Round-1 Architectural PR Rejection before CAB approval.
- **Data Sovereignty:** Synthetic public example (`obbvb`) committed to `aoc-day-02/src/main/resources/inputs/examples/day-02.txt`; personal input strictly confined to gitignored `inputs/personal/day-02.txt`.

---

## Verification Targets

- **Part 1 Primary Synthetic Example (`day-02.txt`: `obbvb`):**
  - Transitions: `r->o (+1)`, `o->b (+3)`, `b->b (+6)`, `b->v (+1)`, `v->b (+5)`
  - Expected verified answer: **`16`**
- **Part 1 Secondary Regression Benchmarks:**
  - `roygbv` -> **`11`**
  - `vbgyor` -> **`30`**
  - `vvvvvv` -> **`35`**
