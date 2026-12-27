# Copilot instructions

Read `docs/ai-instructions.md` before proposing code. Review pull requests for concrete correctness, lifecycle, concurrency, privacy, security, accessibility, performance, and regression risks.

Enforce these Android boundaries:

- `:core:domain` is framework-free and owns business rules and repository contracts.
- `:core:data` implements domain contracts and owns external data mapping.
- `:core:designsystem` owns the theme and shared components, and contains nothing product-specific. Check UI changes against `docs/design.md`.
- `:feature:*` owns Compose UI and presentation state; it must not depend on concrete data implementations.
- `:app` is the composition root and must not accumulate feature business logic.

Check that coroutine cancellation is preserved, UI state is lifecycle-aware, sensitive data is not logged, exported components are intentional, and release builds do not rely on debug-only behavior. Behavioral changes need the cheapest reliable test at the appropriate layer. UI changes also need accessibility semantics and relevant device or Robolectric coverage.

Only leave actionable comments that identify a risk and a way to verify or correct it. Avoid style-only feedback already covered by ktlint, detekt, or Android Lint.
