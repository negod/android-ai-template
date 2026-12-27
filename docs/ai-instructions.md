# Shared AI coding instructions

This is the canonical instruction file for every coding model used in this repository. `AGENTS.md`, `CLAUDE.md`, `GEMINI.md`, `MISTRAL.md`, and `.github/copilot-instructions.md` are short entry points. Update shared policy here first so models do not drift apart.

## Before any file change

No assistant may implement changes in the stable `main` checkout. Before editing, formatting, generating code, staging, or committing:

1. Run `git status --short`, `git branch --show-current`, and `git worktree list`.
2. Determine whether the current directory is the main checkout or another assistant's worktree.
3. If it is the main checkout, create a sibling worktree and an agent-prefixed branch from updated `origin/main`.
4. Change into that worktree and verify status and branch again.
5. Never alter, move, stage, or revert another assistant's uncommitted changes.

Read-only inspection is allowed in the main checkout. See [`work-items.md`](work-items.md) for branch names, issue ownership, reviews, and cleanup.

## Project baseline

The `android-ai-template` project uses Kotlin, Jetpack Compose, Gradle Kotlin DSL, Android Gradle Plugin 9.4 and Java 17 bytecode. The app supports API 26 and later and targets API 37. Keep the sample buildable before and after bootstrapping. In a derived app, use the identity in `settings.gradle.kts`, `app/build.gradle.kts` and `app/src/main/res/values/strings.xml`.

The baseline modules are:

- `:core:domain`: framework-free models, rules, use cases, and repository interfaces.
- `:core:data`: data-source implementations and mapping; depends only on domain.
- `:core:designsystem`: theme, fonts, logo, icons and shared Compose components; depends on no other module.
- `:feature:home`: presentation state and Compose UI; depends on domain, never concrete data.
- `:app`: Android application and composition root; wires implementations to features.

## Architecture rules

Dependencies point inward:

```text
app -> feature -> domain
app -> data -> domain
app -> designsystem
feature -> designsystem
```

- Keep Android, Compose, database, HTTP, and serialization types out of `:core:domain`.
- Put business decisions in domain use cases, not Activities, composables, ViewModels, DTOs, or database entities.
- Keep Activities thin. They set up the app shell, navigation, and dependency graph.
- Features expose immutable UI state and events. Composables render state and emit events; reusable composables do not call repositories or network clients.
- Data implementations map external models to domain models before returning them.
- The app module may depend on every module to wire them, but feature modules must not depend on `:app` or `:core:data`.
- Prefer constructor injection. Add a DI framework only when the graph justifies its build and debugging cost.
- Introduce a new module only when it creates a real ownership or dependency boundary.

## Android and Compose practices

- Read [`design.md`](design.md) before changing any UI. Build screens from `:core:designsystem` and do not hard-code colors, fonts or shared measurements in a feature.
- Use unidirectional data flow and state hoisting.
- Collect flows with lifecycle-aware APIs in UI code.
- Preserve `CancellationException`; do not turn coroutine cancellation into an error state.
- Avoid work or mutable singleton state in composables.
- Use string resources for user-visible production text.
- Provide meaningful content descriptions or intentionally mark decorative content.
- Verify touch targets, keyboard/focus behavior where relevant, dark theme, font scaling, and compact/expanded layouts for changed UI.
- Do not add exported Activities, Services, Receivers, or Providers without documenting why and validating every external input.

## Testing contract

Use the cheapest test that gives reliable confidence:

1. Pure JUnit tests for domain rules and use cases.
2. JVM tests with fakes for data and ViewModels.
3. Robolectric Compose tests for isolated UI behavior that does not require a real device.
4. Instrumented Compose/Espresso tests for Android integration, system behavior, and critical user flows.
5. Build-managed devices for reproducible CI device tests.

For new behavior, write the failing test first when practical. Cover success, validation, empty/error states, retry, and cancellation or denied-access paths that apply. A screenshot is evidence, not a substitute for behavioral assertions.

Run the narrowest relevant test while iterating, then the required verification before handoff:

```text
./gradlew testAll
./gradlew staticAnalysis
./gradlew koverHtmlReport koverVerify
./gradlew :app:assembleDebug :app:assembleRelease
```

Run `./gradlew :app:pixel2Api35DebugAndroidTest` when Android integration or UI behavior changed. In PowerShell use `.\gradlew.bat`. See the [device test instructions](testing.md) for emulator setup.

## Security and privacy

- Treat user data, device identifiers, location, media, tokens, and analytics identifiers as sensitive.
- Never commit signing keys, service-account files, `local.properties`, real secrets, or production configuration.
- Never log credentials, tokens, private content, or full server error bodies.
- Validate deep links, intents, files, URIs, and server data at their boundaries.
- Request only permissions required by a current feature, as late as practical, with a denial path.
- Store secrets with platform-appropriate protected storage; never hard-code them.
- Use encrypted transport and document certificate-pinning or custom trust behavior if introduced.

## Dependency and build discipline

- Keep versions in `gradle/libs.versions.toml`; do not scatter them through module builds.
- Prefer stable releases and official AndroidX libraries. Explain preview or alpha dependencies.
- Keep the Gradle wrapper committed. Do not require a globally installed Gradle.
- Do not silence lint or shrinker failures broadly. Fix the issue or add the narrowest documented rule.
- Never edit generated output under `build/`.
- Update setup, architecture, testing, CI, and release docs in the same change when their behavior changes.

## Working style

- Prefer `rg` and `rg --files` for discovery and `apply_patch` for manual edits.
- Keep changes inside the active work item's scope.
- Do not use destructive Git commands or blanket staging in a mixed worktree.
- Report assumptions, commands run, results, and remaining risks. Never claim a test passed if it was not run.

## Definition of done

A change is done when acceptance criteria are met, architecture boundaries still hold, relevant automated tests pass, static analysis passes, debug and release builds succeed when affected, UI accessibility/device behavior is checked when relevant, documentation is current, and no secret or unrelated change is included.
