---
trigger: always_on
---

# Enterprise Java 25 & Quarkus 4 Anti-YAGNI Mandates

When authoring or reviewing any Java module under `aoc-day-XX` or `aoc-core-*`:

1. **No Naked Primitives Across Domain Boundaries**: Wrap parsed inputs and answers in subclasses of `AbstractEnterpriseValueObject<T>` using Java 25 Flexible Constructor Bodies (JEP 513).
2. **CDI Discovery**: Every Gradle library module MUST include `src/main/resources/META-INF/beans.xml` (`bean-discovery-mode="annotated"`). Use `jakarta.*` annotations exclusively (never `javax.*`).
3. **No `final` Business Methods on `@ApplicationScoped` Beans (and No-Arg Constructors on Inheritance Hierarchies)**: Quarkus ArC client proxies subclass `@ApplicationScoped` beans and interceptors; `final` methods on proxied beans break CDI deployment, and any `@ApplicationScoped` bean inheriting from a superclass with parameterized constructors MUST provide a `protected` no-arg constructor in both the superclass and subclass.
4. **Reflection-Free Native Readiness**: Register daily solvers as `@ApplicationScoped` beans implementing `PuzzleSolutionPort` with `@EnterpriseDay(day = X, part = Y)`. `EnterprisePuzzleDeliveryFacade` discovers them via `@All List<PuzzleSolutionPort>` with zero reflection.
5. **Mandatory Pattern Quota**: Every `aoc-day-XX` module MUST contain >= 6 classes annotated with `@TextbookDesignPattern` spanning >= 6 distinct `DesignPatternType` entries, AND every declared pattern MUST record into `EnterpriseTelemetryContext` on the runtime hot path so `strictComplianceMode = true` (`--min-patterns=8`) passes.
6. **Approved Class Suffixes**: Every top-level class in `com.enterprise.aoc.dayXX` MUST end with one of: `Solver`, `Factory`, `Provider`, `Builder`, `Strategy`, `Specification`, `Visitor`, `Node`, `Decorator`, `Proxy`, `Adapter`, `Repository`, `Mediator`, `Facade`, `Command`, `Handler`, `Context`, `Cache`, `ValueObject`, `Event`, `Port`, `Aggregator`, `Orchestrator`, `Gatherer`.
7. **Never Commit Personal Inputs**: Place personal puzzle inputs only in `**/inputs/personal/` (gitignored). Commit only sanitized synthetic examples under `src/main/resources/inputs/examples/day-XX.txt`.
