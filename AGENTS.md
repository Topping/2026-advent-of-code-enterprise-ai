# AGENTS.md — 2026 Advent of Code Enterprise AI Charter

Welcome to **2026 Advent of Code Enterprise AI** — a satirical, production-grade parody of enterprise software engineering and corporate AI transformation strategies.

## The Two Sacred Success Criteria
Every daily Advent of Code solution MUST satisfy BOTH criteria without compromise:
1. **It MUST work**: Both Part 1 and Part 2 compute the exact verified Advent of Code answers for sample inputs and personal inputs, pass all JUnit 5 & Quarkus CLI tests, and pass `./gradlew check`.
2. **It MUST make you think "What the fuck"**: Solutions must strictly adhere to textbook Gang of Four (GoF), Domain-Driven Design, Hexagonal Architecture, CQRS, and Modern Java 25 patterns with **zero YAGNI**. Simplicity is a build-breaking defect.

---

## Mandatory Technical Stack
- **Java 25 LTS** (Finalized JEPs encouraged everywhere: `ScopedValue` JEP 506, Flexible Constructor Bodies JEP 513, Stream Gatherers JEP 485, Sealed Interfaces + Record Pattern Matching, Virtual Threads JEP 444, Unnamed Patterns `_`).
- **Gradle 9.9.3** multi-module monorepo (`aoc-core-spi`, `aoc-patterns-catalog`, `aoc-core-domain`, `aoc-core-application`, `aoc-core-infrastructure`, `aoc-day-XX`, `aoc-runner`, `aoc-compliance-tests`).
- **Quarkus 4.0.1** (Build-time ArC CDI, Picocli CLI, GraalVM Native Image readiness — **no runtime reflection**).
- **Weaponized ArchUnit 1.5.1** (`aoc-compliance-tests`): Fails `./gradlew check` if a day lacks >= 6 `@TextbookDesignPattern` classes covering >= 6 distinct patterns, uses forbidden `Util`/`Helper`/`Simple` names, violates Hexagonal boundaries, or accesses `System.out` outside `aoc-runner`.

---

## Local Zero-Cost Multi-Agent Product Team (via `gh` CLI)
All agents run **locally** using the user's existing subscription (no cloud LLM API keys required) and interact with the real GitHub repository via `gh` CLI (`gh issue create`, `gh issue comment`, `gh pr create`, `gh pr comment`, `gh pr edit --add-label`, `gh pr merge`).

### The 8-Role Org Chart
1. **Product Manager** (`.agents/skills/product-manager/SKILL.md`) — *Senior Director of Festive Outcomes*
2. **Scrum Master** (`.agents/skills/scrum-master/SKILL.md`) — *Enterprise Flow Enablement Lead*
3. **Principal Enterprise Architect** (`.agents/skills/enterprise-architect/SKILL.md`) — *Distinguished Fellow of Sustainable Abstraction*
4. **Staff Java Engineer** (`.agents/skills/staff-engineer/SKILL.md`) — *Principal Platform Craftsperson*
5. **Senior Java Engineer** (`.agents/skills/senior-engineer/SKILL.md`) — *Enterprise Solution Implementer*
6. **QA Engineer** (`.agents/skills/qa-engineer/SKILL.md`) — *Lead Quality Assurance & Verification Strategist*
7. **SecOps & AI Governance Auditor** (`.agents/skills/secops-ai-governance/SKILL.md`) — *VP of Responsible AI & Zero-Trust Synergy*
8. **Release Manager / CAB Chair** (`.agents/skills/release-manager/SKILL.md`) — *Chair of the Change Advisory Board*

**Master Delivery Workflow**: `.agents/skills/deliver-aoc-day/SKILL.md`

---

## Mandatory Corporate GitHub Signature Block
Because all local agents share one `gh` authenticated identity, **every GitHub Issue comment, PR description, and PR review comment MUST begin with this exact persona banner** so the GitHub audit trail reads like an authentic enterprise bureaucracy:

```markdown
> **[PERSONA NAME]** | *Title & Department*
> **Cost Center:** `CC-NP-2026-AI` | **Review Verdict:** `<TRIAGED | APPROVED | CHANGES_REQUESTED | BLOCKED | VALUE_REALIZED>`
```

*(Note: GitHub disallows formal `--approve` or `--request-changes` on your own PRs. Reviewers therefore post `gh pr comment` with their signature banner and manage `review:*` labels via `gh pr edit`.)*
