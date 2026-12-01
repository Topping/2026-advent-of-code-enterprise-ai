<#
.SYNOPSIS
    Bootstraps Java 25 LTS (Eclipse Temurin), Gradle 9.9.3 Wrapper, and runs the Enterprise Governance Audit.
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

function Get-JavaMajorVersion {
    $javaCmd = Get-Command java -ErrorAction SilentlyContinue
    if (-not $javaCmd) { return 0 }
    $verOut = & java -version 2>&1 | Out-String
    if ($verOut -match 'version "(\d+)') {
        return [int]$Matches[1]
    }
    return 0
}

$javaMajor = Get-JavaMajorVersion
if ($javaMajor -lt 25) {
    Write-Host "Java 25+ not detected on PATH (found: $javaMajor). Installing Eclipse Temurin 25 JDK via winget..." -ForegroundColor Yellow
    winget install -e --id EclipseAdoptium.Temurin.25.JDK --accept-source-agreements --accept-package-agreements
    Refresh-SessionPath
    $javaMajor = Get-JavaMajorVersion
    if ($javaMajor -lt 25) {
        Write-Warning "Temurin 25 was installed, but PATH may require opening a new terminal if java is still not found."
        exit 1
    }
}
Write-Host "Detected Java $javaMajor LTS." -ForegroundColor Green

if (-not (Test-Path "$RepoRoot\gradlew.bat")) {
    Write-Host "Gradle wrapper not found. Bootstrapping Gradle 9.9.3 wrapper..." -ForegroundColor Yellow
    $gradleCmd = Get-Command gradle -ErrorAction SilentlyContinue
    if ($gradleCmd) {
        & gradle wrapper --gradle-version 9.9.3
    } else {
        $bootstrapDir = Join-Path $env:TEMP "gradle-9.9.3-bootstrap"
        $zipPath = Join-Path $env:TEMP "gradle-9.9.3-bin.zip"
        if (-not (Test-Path "$bootstrapDir\gradle-9.9.3\bin\gradle.bat")) {
            Write-Host "Downloading Gradle 9.9.3..." -ForegroundColor Yellow
            Invoke-WebRequest -Uri "https://services.gradle.org/distributions/gradle-9.9.3-bin.zip" -OutFile $zipPath
            Expand-Archive -Path $zipPath -DestinationPath $bootstrapDir -Force
            Remove-Item $zipPath -Force
        }
        & "$bootstrapDir\gradle-9.9.3\bin\gradle.bat" wrapper --gradle-version 9.9.3
    }
}

Write-Host "Running full Enterprise Governance Audit (Unit Tests + Quarkus CLI Tests + ArchUnit)..." -ForegroundColor Cyan
& "$RepoRoot\gradlew.bat" enterpriseGovernanceAudit :aoc-runner:quarkusBuild

Write-Host "`nExecuting Day 00 Part 1 via Quarkus Runner JAR..." -ForegroundColor Cyan
& java -jar "$RepoRoot\aoc-runner\build\quarkus-app\quarkus-run.jar" --day=0 --part=1

Write-Host "`nExecuting Day 00 Part 2 via Quarkus Runner JAR..." -ForegroundColor Cyan
& java -jar "$RepoRoot\aoc-runner\build\quarkus-app\quarkus-run.jar" --day=0 --part=2
