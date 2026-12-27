# Architecture

The five modules in `android-ai-template` separate the Android entry point, UI, data implementation and domain rules.

```text
                     +----------------+
                     |      :app      |
                     | composition +  |
                     | Android entry  |
                     +-------+--------+
                             |
                  +----------+----------+
                  v                     v
          +---------------+      +-------------+
          | :feature:home |      | :core:data  |
          | UI + state    |      | adapters    |
          +-------+-------+      +-------------+
                  |                     |
                  +----------+----------+
                             v
                     +---------------+
                     | :core:domain  |
                     | rules + ports |
                     +---------------+
```

`:app` and every feature also use `:core:designsystem`, which depends on no other module.

## Module responsibilities

### `:core:domain`

Pure Kotlin models, invariants, use cases, and repository interfaces. It has no Android or external-data dependency, so most business behavior runs as fast JVM tests.

### `:core:data`

Repository implementations, local/remote data sources, DTOs/entities, and mapping to domain models. The starter uses an in-memory implementation. Add Room, DataStore, Retrofit, or another client here when a feature needs it.

### `:core:designsystem`

The theme, fonts, logo, icons and Compose components that every feature shares. It knows nothing about the product: components take text, icons and callbacks as parameters. [The design guide](design.md) describes the profile and how to use it.

### `:feature:*`

Feature-owned ViewModels, immutable UI state, events, and Compose screens. A feature depends on domain contracts and receives implementations from the app composition root. Keep a new visual component inside the owning feature until a second feature needs it, then move it to `:core:designsystem`.

### `:app`

The Android manifest, Activity, launcher icon, navigation host, and dependency wiring. It is allowed to see concrete implementations, but business logic does not live here.

## State and data flow

```text
user event -> composable -> ViewModel -> use case -> repository contract
     ^                                                |
     +-------- rendered immutable UI state <----------+
```

At startup, `MainActivity` passes the app name to `InMemoryGreetingRepository` and injects `GetGreeting` into `HomeViewModel`. The ViewModel loads the greeting and publishes `Loading`, `Content` or `Error` through a `StateFlow`. `HomeRoute` collects the state with lifecycle awareness. The retry button invokes `load()` again.

## Scaling the template

- Add one `:feature:<name>` module for a feature with independent ownership or navigation.
- Split `:core:data` only when storage/network ownership or build time warrants it.
- Add a DI framework when manual construction becomes error-prone, not preemptively.
- Put navigation contracts at the narrowest stable boundary; do not make features depend on the app module.
- Keep database migrations forward-only and test them on every supported upgrade path when Room is introduced.

## Security boundaries

The template requests no runtime permissions and exports only the launcher Activity. Debug builds also export `DesignCatalogActivity` so the launcher can open it. It takes no input, shows no user data and is absent from release builds. Every new exported component, deep link, permission, account boundary, or private-data store must be documented and tested as a system boundary.
