# Native Android AI Project Template

A buildable starter for a native Android app developed by humans and multiple AI coding assistants. It starts with Kotlin, Jetpack Compose, enforced module boundaries, a complete test ladder, CI, and one small vertical slice that proves the wiring.

## Included stack

- Android Gradle Plugin 9.4 with built-in Kotlin for Android modules
- Gradle 9.6 wrapper and Kotlin DSL
- Java 17 toolchain and Android API 37
- Jetpack Compose with Material 3 and lifecycle-aware state collection
- Version catalog in `gradle/libs.versions.toml`
- JUnit, coroutine test, Turbine, Robolectric, Compose UI test, Espresso, and Gradle build-managed devices
- Android Lint, detekt, ktlint, and Kover coverage
- GitHub Actions for analysis, tests, debug/release builds, dependency review, and emulator tests
- Shared model-neutral instructions plus entry points for Codex, Claude, Gemini, Mistral, and Copilot

The repository builds as-is with `com.example.template`. Bootstrap it once to apply your real app name, slug, package, and application ID.

## Prerequisites

- Android Studio with support for AGP 9.4
- JDK 17 or newer to run Gradle (the project compiles to Java 17)
- Android SDK Platform 37 and Build Tools 36.0.0
- Git; Git Bash or WSL if using the Bash bootstrap script on Windows

No global Gradle installation is needed. The wrapper downloads the pinned version.

## Create an app from the template

1. Create a repository from this GitHub template and clone it.
2. Run one bootstrap command from the new repository root.

macOS/Linux/Git Bash:

```bash
scripts/bootstrap-template.sh \
  --app-name "My Android App" \
  --project-slug my-android-app \
  --application-id com.example.myapp
```

Windows PowerShell:

```powershell
./scripts/bootstrap-template.ps1 `
  -AppName "My Android App" `
  -ProjectSlug my-android-app `
  -ApplicationId com.example.myapp
```

3. Confirm the old template identity is gone.

```bash
rg 'com[.]example[.]template|Android[ ]App[ ]Template|android[-]app[-]template' \
  --glob '!scripts/bootstrap-template.*'
```

4. Open the root directory in Android Studio, allow Gradle sync to finish, and run the `app` configuration.
5. Run the local verification suite.

```bash
./gradlew verify
./gradlew :app:assembleRelease
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

## Everyday commands

```bash
# Fast local checks
./gradlew testAll
./gradlew staticAnalysis
./gradlew verify

# Coverage
./gradlew koverHtmlReport koverXmlReport koverVerify

# App builds
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
./gradlew :app:installDebug

# Device tests
./gradlew :app:connectedDebugAndroidTest
./gradlew pixel2Api35DebugAndroidTest

# Formatting (write mode)
./gradlew ktlintFormat
```

See [`docs/testing.md`](docs/testing.md) for what each layer proves and when a real device is required.

## Repository layout

```text
.
|-- app/                           # Manifest, Activity, theme, composition root
|-- core/
|   |-- domain/                    # Pure Kotlin rules, use cases, repository ports
|   `-- data/                      # Repository implementations and data mapping
|-- feature/home/                  # Compose UI, UI state, ViewModel
|-- config/                        # Static-analysis configuration
|-- gradle/                        # Wrapper and version catalog
|-- scripts/                       # Bash and PowerShell bootstrap helpers
|-- docs/
|   |-- ai-instructions.md         # Canonical rules for every coding model
|   |-- work-items.md              # Issues, worktrees, parallel agents, review
|   |-- architecture.md
|   |-- testing.md
|   |-- deployment.md
|   `-- github-actions.md
|-- AGENTS.md                      # Codex/OpenAI entry point
|-- CLAUDE.md                      # Claude entry point
|-- GEMINI.md                      # Gemini entry point
|-- MISTRAL.md                     # Mistral entry point
`-- PROMPT-INIT.md                 # Prompt for starting a new product
```

Dependency direction is enforced by Gradle:

```text
app -> feature -> domain
app -> data -> domain
```

Read [`docs/architecture.md`](docs/architecture.md) before adding modules or external data sources.

## Test strategy at a glance

| What | Tooling | Runs without emulator |
|---|---|---|
| Domain invariants/use cases | JUnit | Yes |
| Repository and coroutine behavior | JUnit + coroutine test | Yes |
| ViewModel state flows | JUnit + Turbine | Yes |
| Isolated Compose behavior | Robolectric + Compose test | Yes |
| Activity/system integration | AndroidX Test + Compose/Espresso | No |
| Reproducible CI device flow | Gradle build-managed device | No |

Static checks add Android Lint, detekt, and ktlint. Kover produces HTML/XML coverage reports. CI also assembles a minified release so R8 problems are found before publishing.

## Multi-model development

Every model reads the same canonical [`docs/ai-instructions.md`](docs/ai-instructions.md). Model-named files are deliberately short pointers so rules remain consistent. [`docs/work-items.md`](docs/work-items.md) requires one Task/Bug, branch, and sibling worktree per active assistant.

Recommended GitHub labels:

```text
type: epic, type: feature, type: task, type: bug
agent: codex, agent: claude, agent: gemini, agent: mistral
status: blocked, status: waiting
```

Create a GitHub Project `Status` field with `Triage`, `Backlog`, `Ready`, `In progress`, `In review`, and `Done`. Protect `main` with the checks documented in [`docs/github-actions.md`](docs/github-actions.md), require resolved conversations, and enable automatic Copilot review when the repository plan supports it.

Replace `__OWNER__/__REPO__` in `.github/ISSUE_TEMPLATE/config.yml` after creating the new repository.

## First product prompt

After bootstrapping and configuring GitHub, use [`PROMPT-INIT.md`](PROMPT-INIT.md) with the first coding assistant. Give the same product answers to later assistants; the issue board and worktree rules coordinate the implementation.

## Release readiness

The template intentionally contains no signing material, production API, analytics, permissions, or store configuration. Before the first release, follow [`docs/deployment.md`](docs/deployment.md) and add only the services and permissions the product actually needs.
