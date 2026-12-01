# Changelog

All notable enterprise deliveries, scope-creep pivots, and Change Advisory Board (CAB) releases are documented in this file.

## [2026.1.0-ENTERPRISE-SNAPSHOT] - 2026-12-01

### Added
- **Core Hexagonal & GoF Platform**: Initialized 8-module Gradle 9.9.3 + Java 25 LTS + Quarkus 4.0.1 monorepo (`aoc-core-spi`, `aoc-patterns-catalog`, `aoc-core-domain`, `aoc-core-application`, `aoc-core-infrastructure`, `aoc-runner`, `aoc-compliance-tests`).
- **Modern Java 25 Enterprise Primitives**: Integrated JEP 506 `ScopedValue` telemetry context, JEP 513 Flexible Constructor Bodies, JEP 485 `Gatherer` stream pipelines, JEP 444 Virtual Threads, and Sealed ADT pattern matching.
- **Weaponized ArchUnit 1.5.1 Gates**: Enforced Anti-YAGNI suffix rules, banned `Util`/`Helper`/`Simple` classes, enforced Hexagonal dependency rings, and mandated >= 6 `@TextbookDesignPattern` classes per day.
- **Day 00 Reference Vertical Slice (`aoc-day-00`)**: Delivered Part 1 (`100`) and Part 2 (`3000`) exercising 15+ runtime patterns.
- **Day 01 Dusty Shed Vertical Slice (`aoc-day-01`, `AOC-2026-D01`, `ADR-0003`)**: Delivered Part 1 (Top-3 most frequent container IDs, sample `186276`) and Mid-Sprint Scope Creep Part 2 (Bottom-3 least frequent container IDs, sample `193050`) exercising **24 distinct runtime GoF & Java 25 patterns** (`TEMPLATE_METHOD`, `FLEXIBLE_CONSTRUCTOR_GUARD`, `FLYWEIGHT`, `SPECIFICATION`, `STREAM_GATHERER`, `BUILDER`, `MEMENTO`, `VISITOR`, `SEALED_ADT_OUTCOME`, `ABSTRACT_FACTORY`, `STRATEGY`, `CDI_INTERCEPTOR_ASPECT`, plus full Hexagonal/CQRS platform orchestration).
- **Local 8-Role Product Team (`.agents/skills/`)**: Configured PM, Scrum Master, Enterprise Architect, Staff Engineer, Senior Engineer, QA Engineer, SecOps & AI Governance, and CAB Release Manager workflows for zero-cost local execution via `gh` CLI.
