---
name: deliver-aoc-day
description: >-
  Master end-to-end Advent of Code Enterprise AI delivery orchestrator. Coordinates all 8 local
  product-team personas (PM, Scrum Master, Enterprise Architect, Staff Engineer, Senior Engineer,
  QA Engineer, SecOps & AI Governance, Release Manager/CAB) to deliver a day's puzzle through
  GitHub Issues, ADRs, feature branches, PRs, multi-round reviews, Gradle/ArchUnit checks, and merge.
---

# Master Delivery Runbook: `deliver-aoc-day`

Use this skill when asked to deliver an Advent of Code 2026 day (Part 1, Part 2, or both) through the full Enterprise Product Organization.

## Execution Model (100% Local, Zero API Spend)
Run each role sequentially (or spawn dedicated local subagents per role via `invoke_subagent` / `/teamwork` if running an autonomous team session), ensuring each phase writes real artifacts and posts real GitHub updates via `gh`.

## Phase-by-Phase Corporate Lifecycle

1. **Phase 1 — Product Intake (`product-manager`)**
   - Receive the Advent of Code Day `XX` Part 1 prompt + example input/answer.
   - Read `.agents/skills/product-manager/SKILL.md` and file the official GitHub Issue (`AOC-2026-DXX`) via `gh issue create`.
   - Record the created Issue number (`#ISSUE_NUM`).

2. **Phase 2 — Agile Triage (`scrum-master`)**
   - Read `.agents/skills/scrum-master/SKILL.md`.
   - Triage `#ISSUE_NUM`, apply labels (`epic:north-pole-2026`, `needs-architecture-review`, `ai-enabled`), and post the **Sprint Readiness & Story Point Inflation Assessment**.

3. **Phase 3 — Architecture & Pattern Bill of Materials (`enterprise-architect`)**
   - Read `.agents/skills/enterprise-architect/SKILL.md`.
   - Author `docs/adr/ADR-XXXX-day-XX-enterprise-architecture.md` prescribing >= 8 distinct GoF & Modern Java 25 patterns.
   - Comment on `#ISSUE_NUM` with the mandatory Pattern Bill of Materials and update labels.

4. **Phase 4 — Scaffolding & Implementation (`staff-engineer` + `senior-engineer`)**
   - Create branch `feat/AOC-2026-DXX-enterprise-solution` from `main`.
   - Staff Engineer scaffolds `:aoc-day-XX` (`settings.gradle.kts`, `aoc-runner/build.gradle.kts`, `aoc-compliance-tests/build.gradle.kts`, `META-INF/beans.xml`, sample input, SPI/context/strategy/node contracts).
   - Senior Engineer implements concrete GoF strategies, visitors, flyweights, specifications, builders, and `@ApplicationScoped` Template Method solvers.
   - Run `./gradlew check` and `./gradlew :aoc-runner:quarkusRun --args="--day=XX --part=1"` locally to verify Criterion #1 (exact answer) & Criterion #2 (pattern audit).
   - Commit, push branch, and open a Pull Request referencing `Closes #ISSUE_NUM` using `.github/PULL_REQUEST_TEMPLATE.md`.

5. **Phase 5 — Multi-Persona Review Gauntlet (Mandatory At Least 1 Rejection Round!)**
   - **QA Engineer** (`.agents/skills/qa-engineer/SKILL.md`): Writes JUnit 5 boundary/regression tests + CLI tests, verifies sample and real inputs, posts QA Verification Matrix & defects/observations on the PR.
   - **Enterprise Architect** (`.agents/skills/enterprise-architect/SKILL.md`): Reviews the PR and **MUST find at least one YAGNI/abstraction violation** on Round 1 (label `review:changes-requested-by-architect`).
   - **SecOps & AI Governance** (`.agents/skills/secops-ai-governance/SKILL.md`): Audits Zero-Trust sanitization, personal input gitignore compliance, reflection-free Native readiness, and AI Synergy telemetry (label `review:changes-requested-by-secops` if anything is missing).
   - **Engineers remediate** all review feedback, commit, push, and re-verify `./gradlew check`.
   - All reviewers re-inspect and post `APPROVED` banners + sign-off labels (`review:qa-signed-off`, `review:architect-approved`, `review:secops-approved`).

6. **Phase 6 — Mid-Sprint Scope Creep (Part 2)**
   - Product Manager files Part 2 as an urgent Change Request comment or linked Issue (`scope-creep:part-2`), referencing `#ISSUE_NUM`.
   - Engineers implement Part 2 via a new Strategy/Visitor branch inside `:aoc-day-XX`, add tests, push to PR, and obtain QA + Architect + SecOps re-approval.

7. **Phase 7 — Change Advisory Board Merge (`release-manager`)**
   - Read `.agents/skills/release-manager/SKILL.md`.
   - Verify `./gradlew enterpriseGovernanceAudit` passes with exit code 0.
   - Apply `cab:approved`, update `CHANGELOG.md`, squash-merge the PR via `gh pr merge`, close `#ISSUE_NUM` with a **Post-Implementation Value Realization Report**, and return local git to clean `main`.
