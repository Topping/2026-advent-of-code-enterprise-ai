<#
.SYNOPSIS
    Creates all corporate workflow, review, and CAB labels on the GitHub repository via gh CLI.
#>
$ErrorActionPreference = "Stop"

$labels = @(
    @{ name = "epic:north-pole-2026"; color = "0E8A16"; desc = "2026 Advent of Code Enterprise AI Initiative" },
    @{ name = "type:feature-intake"; color = "1D76DB"; desc = "Product Manager Part 1 Business Intake" },
    @{ name = "scope-creep:part-2"; color = "D93F0B"; desc = "Urgent Mid-Sprint Scope Creep Change Request" },
    @{ name = "ai-enabled"; color = "5319E7"; desc = "Synergized by Local AI Product Team" },
    @{ name = "needs-architecture-review"; color = "FBCA04"; desc = "Pending Principal Enterprise Architect ADR" },
    @{ name = "architecture:approved"; color = "0E8A16"; desc = "Pattern Bill of Materials ratified" },
    @{ name = "review:changes-requested-by-architect"; color = "B60205"; desc = "Blocked for Premature Simplicity or Missing Patterns" },
    @{ name = "review:architect-approved"; color = "0E8A16"; desc = "Enterprise Architect signed off" },
    @{ name = "review:changes-requested-by-qa"; color = "B60205"; desc = "Blocked by QA Verification defects" },
    @{ name = "review:qa-signed-off"; color = "0E8A16"; desc = "QA Verification Matrix green" },
    @{ name = "review:changes-requested-by-secops"; color = "B60205"; desc = "Blocked by SecOps / AI Governance Audit" },
    @{ name = "review:secops-approved"; color = "0E8A16"; desc = "Zero-Trust & AI Synergy certified" },
    @{ name = "cab:approved"; color = "006B75"; desc = "Change Advisory Board cleared for merge" },
    @{ name = "sprint:dec-2026"; color = "C5DEF5"; desc = "Allocated to December 2026 Delivery Sprint" }
)

foreach ($label in $labels) {
    Write-Host "Ensuring label: $($label.name)"
    gh label create $label.name --color $label.color --description $label.desc --force
}

Write-Host "All Enterprise Governance GitHub labels synchronized." -ForegroundColor Green
