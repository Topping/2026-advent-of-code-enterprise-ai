<#
.SYNOPSIS
    Bootstraps Java 25 LTS (Eclipse Temurin via winget), Gradle 9.9.3 Wrapper, and runs the Enterprise Governance Audit.
.DESCRIPTION
    Designed for Windows workstations without a pre-installed JDK or Gradle binary.
#>
$ErrorActionPreference = "Stop"
$RepoRoot = Split-Path -Parent $PSScriptRoot
Set-Location $RepoRoot

Write-Host "=== 2026 Advent of Code Enterprise AI — Workstation Bootstrap ===" -ForegroundColor Cyan

function Refresh-SessionPath {
    $machinePath = [Environment]::GetEnvironmentVariable("Path", "Machine")
    $userPath = [Environment]::GetEnvironmentVariable("Path", "User")
    $env:Path = "$machinePath;$userPath"
}

function Get-JavaMajorFromExe {
    param([string]$JavaExe)
    if (-not $JavaExe -or -not (Test-Path $JavaExe)) { return 0 }
    $verOut = & $JavaExe -version 2>&1 | Out-String
    if ($verOut -match 'version "(\d+)') {
        return [int]$Matches[1]
    }
    return 0
}

function Find-ExistingJava25Home {
    $cmd = Get-Command java -ErrorAction SilentlyContinue
    if ($cmd -and (Get-JavaMajorFromExe $cmd.Source) -ge 25) {
        return Split-Path -Parent (Split-Path -Parent $cmd.Source)
    }
    $adoptiumRoot = "C:\Program Files\Eclipse Adoptium"
    if (Test-Path $adoptiumRoot) {
        $dirs = Get-ChildItem -Path $adoptiumRoot -Directory -Filter "jdk-25*" | Sort-Object Name -Descending
        foreach ($d in $dirs) {
            if ((Get-JavaMajorFromExe (Join-Path $d.FullName "bin\java.exe")) -ge 25) {
                return $d.FullName
            }
        }
    }
    return $null
}

$javaHome25 = Find-ExistingJava25Home
if (-not $javaHome25) {
    Write-Host "Java 25+ not detected. Installing Eclipse Temurin 25 JDK via winget..." -ForegroundColor Yellow
    winget install -e --id EclipseAdoptium.Temurin.25.JDK --accept-source-agreements --accept-package-agreements
    if ($LASTEXITCODE -ne 0) { throw "winget install EclipseAdoptium.Temurin.25.JDK failed with exit code $LASTEXITCODE" }
    Refresh-SessionPath
    $javaHome25 = Find-ExistingJava25Home
    if (-not $javaHome25) {
        throw "Temurin 25 was installed, but java.exe >= 25 was not found on PATH or under C:\Program Files\Eclipse Adoptium."
    }
}

$javaBin = Join-Path $javaHome25 "bin"
$env:JAVA_HOME = $javaHome25
if ($env:Path -notlike "*$javaBin*") {
    $env:Path = "$javaBin;$env:Path"
}

Write-Host "Active JAVA_HOME: $env:JAVA_HOME" -ForegroundColor Green
& java -version

if (-not (Test-Path "$RepoRoot\gradlew.bat")) {
    Write-Host "Gradle wrapper not found. Bootstrapping Gradle 9.9.3 wrapper..." -ForegroundColor Yellow
    $gradleCmd = Get-Command gradle -ErrorAction SilentlyContinue
    if (-not $gradleCmd) {
        Write-Host "Installing Gradle via winget..." -ForegroundColor Yellow
        winget install -e --id Gradle.Gradle --accept-source-agreements --accept-package-agreements
        if ($LASTEXITCODE -ne 0) { throw "winget install Gradle.Gradle failed with exit code $LASTEXITCODE" }
        Refresh-SessionPath
        $gradleCmd = Get-Command gradle -ErrorAction SilentlyContinue
    }
    if (-not $gradleCmd) {
        throw "Gradle binary not found on PATH after installation."
    }
    & $gradleCmd.Source wrapper --gradle-version 9.9.3
    if ($LASTEXITCODE -ne 0) { throw "gradle wrapper --gradle-version 9.9.3 failed with exit code $LASTEXITCODE" }
}

Write-Host "`nRunning full Enterprise Governance Audit (Unit Tests + Quarkus CLI Tests + ArchUnit)..." -ForegroundColor Cyan
& "$RepoRoot\gradlew.bat" enterpriseGovernanceAudit :aoc-runner:quarkusBuild --no-daemon
if ($LASTEXITCODE -ne 0) { throw "enterpriseGovernanceAudit / quarkusBuild failed with exit code $LASTEXITCODE" }

Write-Host "`nExecuting Day 00 Part 1 via Quarkus Runner JAR..." -ForegroundColor Cyan
& java -jar "$RepoRoot\aoc-runner\build\quarkus-app\quarkus-run.jar" --day=0 --part=1
if ($LASTEXITCODE -ne 0) { throw "Day 00 Part 1 CLI execution failed with exit code $LASTEXITCODE" }

Write-Host "`nExecuting Day 00 Part 2 via Quarkus Runner JAR..." -ForegroundColor Cyan
& java -jar "$RepoRoot\aoc-runner\build\quarkus-app\quarkus-run.jar" --day=0 --part=2
if ($LASTEXITCODE -ne 0) { throw "Day 00 Part 2 CLI execution failed with exit code $LASTEXITCODE" }
