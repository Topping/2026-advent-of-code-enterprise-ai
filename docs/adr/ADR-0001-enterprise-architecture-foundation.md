# ADR-0001: Enterprise Architecture Foundation & Anti-YAGNI Mandate

- **Status:** ACCEPTED (Ratified Unanimously by the Office of the CTO)
- **Author:** Dr. Reginald Abstraction, PhD (*Distinguished Fellow of Sustainable Abstraction*)
- **Date:** 2026-12-01

## Context
Advent of Code puzzles traditionally tempt engineers into writing 15-line procedural scripts that prioritize readability, speed of authoring, and YAGNI (*You Aren't Gonna Need It*). Such reckless minimalism poses an existential threat to Q4 North Pole Digital Transformation OKRs and leaves no defensible career moat for Enterprise Architects.

## Decision
We standardize on an **8-module Hexagonal + Clean + CQRS Monorepo** powered by **Java 25 LTS**, **Gradle 9.9.3**, **Quarkus 4.0.1**, and **ArchUnit 1.5.1**:
1. **Strict Acyclic Ring Isolation**: `aoc-core-spi` -> `aoc-patterns-catalog` -> `aoc-core-domain` -> `aoc-core-application` -> `aoc-core-infrastructure` -> `aoc-day-XX` -> `aoc-runner`.
2. **Modern Java 25 Everywhere**:
   - **JEP 506 Scoped Values** (`EnterpriseTelemetryContext`) propagate `PatternExecutionAuditSession` across **JEP 444 Virtual Threads**.
   - **JEP 513 Flexible Constructor Bodies** validate invariants prior to `super()` in `AbstractEnterpriseValueObject` and `AbstractEnterpriseChainHandler`.
   - **JEP 485 Stream Gatherers** (`EnterpriseStreamGathererFactory`) govern stream ingestion pipelines.
   - **Sealed ADTs & Record Pattern Matching** enforce exhaustive domain event & outcome handling.
3. **Zero-Reflection Quarkus 4 Native Readiness**: Solvers register via `@EnterpriseDay` + `@ApplicationScoped` and are injected via `@All List<PuzzleSolutionPort>` for instantaneous GraalVM Native Image compilation.
4. **Weaponized ArchUnit + Runtime Telemetry**: Every daily slice MUST both statically declare >= 6 `@TextbookDesignPattern` classes (>= 6 distinct patterns) AND dynamically execute its runtime pattern quota (`--min-patterns=8` default) on the hot path.

## Consequences
- Adding two lists of numbers now traverses ~12 design patterns, 3 CDI domain events, a Virtual Thread, a ScopedValue binding, and an executive ASCII report.
- Both Success Criteria ("It works" and "What the fuck") are structurally guaranteed.
