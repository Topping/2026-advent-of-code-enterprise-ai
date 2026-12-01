# ADR-0002: Day 00 Reference Calibration Vertical Slice

- **Status:** ACCEPTED
- **Author:** Dr. Reginald Abstraction, PhD
- **Date:** 2026-12-01

## Context
Before the 8-role AI Product Team delivers Day 01+, the platform requires a canonical Reference Vertical Slice (`aoc-day-00`) demonstrating that summing four integers (`10, 20, 30, 40`) can sustain maximum textbook GoF and Java 25 enterprise density while passing Quarkus ArC build-time interception and ArchUnit fitness checks.

## Mandatory Pattern Bill of Materials (`aoc-day-00`)
1. `TEMPLATE_METHOD` (`AbstractDay00CalibrationSolver` / `AbstractEnterpriseTemplateSolver`)
2. `CDI_INTERCEPTOR_ASPECT` (`@AuditPatternExecution` -> `EnterprisePatternTelemetryInterceptor`)
3. `HEXAGONAL_PORT` / `REPOSITORY` / `HEXAGONAL_ADAPTER` (`ClasspathPuzzleInputRepositoryAdapter`)
4. `FACTORY_METHOD` & `CHAIN_OF_RESPONSIBILITY` (`ZeroTrustInputSanitizationChainFactory`)
5. `STREAM_GATHERER` (`EnterpriseStreamGathererFactory` JEP 485)
6. `FLYWEIGHT` (`Day00NumericTokenFlyweightCache`)
7. `SPECIFICATION` (`PositiveCalibrationSpecification`)
8. `BUILDER` & `MEMENTO` (`Day00CalibrationContext` + `Day00CalibrationContextBuilder`)
9. `ABSTRACT_FACTORY` (`Day00CalculationStrategyAbstractFactory`)
10. `STRATEGY` (`Day00AdditiveCalibrationStrategy` for Part 1 = `100`, `Day00QuadraticCalibrationStrategy` for Part 2 = `3000`)
11. `VISITOR` & `SEALED_ADT_OUTCOME` (`Day00CalibrationNode` + `Day00CalibrationAstVisitor`)
12. `DECORATOR`, `PROXY`, `FACADE`, `MEDIATOR`, `CQRS_COMMAND`, `COMMAND`, `OBSERVER`, `SCOPED_VALUE_CONTEXT`, `VIRTUAL_THREAD_EXECUTOR`, `FLEXIBLE_CONSTRUCTOR_GUARD` via core platform orchestration.

## Verification
- Part 1 expected sample answer: `100`
- Part 2 expected sample answer: `3000`
