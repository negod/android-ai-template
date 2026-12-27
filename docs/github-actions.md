# GitHub Actions

`ci.yml` runs for pull requests and pushes to `main`.

| Check | Responsibility |
|---|---|
| `Static analysis` | Android Lint, detekt, and ktlint |
| `Unit tests` | JVM/Robolectric tests plus Kover XML/HTML reports |
| `Build` | Debug APK and minified release APK |
| `Device tests` | Compose instrumentation test on an API 35 build-managed emulator |
| `Dependency review` | New vulnerable or incompatible dependencies on pull requests |

The Gradle jobs use JDK 17 and the checked-in wrapper. Download `static-analysis-reports`, `unit-test-reports`, `apks` and `device-test-reports` from the workflow run. The device job enables KVM and runs the same [managed device test](testing.md) used locally.

Protect `main` with `Static analysis`, `Unit tests`, `Build`, and `Device tests`. Require conversation resolution. Keep the workflow job names stable or update the ruleset in the same change.

## Copilot review and auto-merge

Enable automatic Copilot code review in the repository ruleset when the GitHub plan supports it. Copilot does not approve PRs, so the review gate is procedural: the author confirms a review ran after the latest push and resolves or answers every relevant thread.

`auto-merge.yml` enables squash auto-merge for non-draft PRs carrying a supported `agent:*` label. GitHub performs the merge only after required checks and conversation-resolution rules pass. The workflow uses the short-lived `GITHUB_TOKEN` and does not need an AI API key.

## Dependency updates

Dependabot checks Gradle and GitHub Actions weekly. Update the version catalog deliberately, read release notes for AGP/Kotlin/Compose changes, and run the full verification including the managed device before merging toolchain upgrades.

Android Lint's network-backed "newer version" checks are disabled because a dependency release must not make an otherwise unchanged build fail. Dependabot is the tracked update signal; correctness, security, and API lint checks remain warnings-as-errors.

## Release workflow

Add a separate, manually gated release workflow only after signing and store ownership are established. Use protected environments, minimum secret permissions, artifact provenance, and a staged Play rollout. Do not reuse pull-request workflows for production signing.
