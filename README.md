# android-ai-template

Build a native Android app with Kotlin and Jetpack Compose. Codex, Claude, Gemini, Mistral and Copilot share the same development rules, tests and review process. The sample app displays a greeting from an in-memory repository and provides a retry action on failure. It uses the Backede Consulting visual profile, which every new app inherits from `:core:designsystem`.

## Included stack

- Android Gradle Plugin 9.4 with built-in Kotlin for Android modules
- Gradle 9.6 wrapper and Kotlin DSL
- Java 17 toolchain and Android API 37
- Jetpack Compose with Material 3 and lifecycle-aware state collection
- Shared theme, fonts, logo, icons and components in `:core:designsystem`, with a design catalog in debug builds
- Version catalog in `gradle/libs.versions.toml`
- JUnit, coroutine test, Turbine, Robolectric, Compose UI test, Espresso, and Gradle build-managed devices
- Android Lint, detekt, ktlint, and Kover coverage
- GitHub Actions for analysis, tests, debug/release builds, dependency review, and emulator tests
- Shared model-neutral instructions plus entry points for Codex, Claude, Gemini, Mistral, and Copilot

## Run the sample in Android Studio

Open the folder containing `settings.gradle.kts`, let Gradle sync, select the `app` configuration and run it on a device or emulator with API 26 or higher. The sample uses the display name `Android App Template`, Gradle project name `android-app-template` and application ID `com.example.template`. Debug builds append `.debug` to the application ID. They also add a second launcher icon, **Design catalog**, that shows every color, text style and component.

## Prerequisites

- Android Studio with support for AGP 9.4
- JDK 17 or newer to run Gradle (the project compiles to Java 17)
- Android SDK Platform 37 (`platforms;android-37.0`), Build Tools 36.0.0 and Platform Tools
- Git and either PowerShell or Bash with Perl

No global Gradle installation is needed. The wrapper downloads the pinned version.

## Create an app from the template

1. Copy the template into a new repository and clone it.
2. Run one bootstrap command from the new repository root. The display name goes into Android resources. The project slug sets the Gradle root name. The application ID sets the namespace and Kotlin packages, including the test sources.

macOS/Linux/Git Bash:

```bash
bash scripts/bootstrap-template.sh \
  --app-name "My Android App" \
  --project-slug my-android-app \
  --application-id com.example.myapp
```

Windows PowerShell:

```powershell
.\scripts\bootstrap-template.ps1 `
  -AppName "My Android App" `
  -ProjectSlug my-android-app `
  -ApplicationId com.example.myapp
```

3. Check that the old sample identifiers are gone from the build and source files. This command should return no matches.

```bash
rg 'com[.]example[.]template|Android[ ]App[ ]Template|android[-]app[-]template' app core feature settings.gradle.kts -g '!**/build/**'
```

4. Open the root directory in Android Studio, allow Gradle sync to finish, and run the `app` configuration.
5. Sort the imports, whose order depends on the new application ID, and run the local verification suite. Without `--no-build-cache`, Gradle can reuse an earlier result and leave the files unchanged.

```bash
./gradlew ktlintFormat --no-build-cache
./gradlew verify
./gradlew :app:assembleRelease
```

In Windows PowerShell, run `.\gradlew.bat ktlintFormat --no-build-cache` and then `.\gradlew.bat verify :app:assembleRelease`.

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
./gradlew :app:pixel2Api35DebugAndroidTest

# Formatting (write mode)
./gradlew ktlintFormat
```

See [`docs/testing.md`](docs/testing.md) for what each layer proves and when a real device is required.

## Repository layout

```text
.
|-- app/                           # Manifest, Activity, composition root
|-- core/
|   |-- domain/                    # Pure Kotlin rules, use cases, repository ports
|   |-- data/                      # Repository implementations and data mapping
|   `-- designsystem/              # Theme, fonts, logo, icons, shared components
|-- feature/home/                  # Compose UI, UI state, ViewModel
|-- config/                        # Static-analysis configuration
|-- gradle/                        # Wrapper and version catalog
|-- scripts/                       # Bash and PowerShell bootstrap helpers
|-- docs/
|   |-- ai-instructions.md         # Canonical rules for every coding model
|   |-- work-items.md              # Issues, worktrees, parallel agents, review
|   |-- design.md                  # Visual profile and how to design a screen
|   |-- architecture.md
|   |-- testing.md
|   |-- deployment.md
|   `-- github-actions.md
|-- AGENTS.md                      # Codex/OpenAI entry point
|-- CLAUDE.md                      # Claude entry point
|-- GEMINI.md                      # Gemini entry point
|-- MISTRAL.md                     # Mistral entry point
|-- .github/copilot-instructions.md # Copilot entry point
`-- PROMPT-INIT.md                 # Prompt for starting a new product
```

Dependency direction is enforced by Gradle:

```text
app -> feature -> domain
app -> data -> domain
app -> designsystem
feature -> designsystem
```

Read [`docs/architecture.md`](docs/architecture.md) before adding modules or external data sources, and [`docs/design.md`](docs/design.md) before changing the UI. An app that should not carry the Backede Consulting logo needs [its own profile](docs/design.md#use-another-profile).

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

Each assistant starts with its entry file and follows the shared [development rules](docs/ai-instructions.md). The [work item guide](docs/work-items.md) explains how to assign a task and give each active assistant its own branch and sibling worktree.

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
