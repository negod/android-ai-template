# Work model for multiple coding assistants

This process lets Codex, Claude, Mistral, Gemini, Copilot, and human developers work in the same repository without sharing a checkout or silently overwriting one another.

## Work item types

| Type | Use for | Result |
|---|---|---|
| Epic | A product outcome spanning several deliveries | Scope, success measure, and linked features |
| Feature | A coherent user-visible capability | Accepted behavior, tests, and docs |
| Task | A bounded technical or documentation change | The stated change and verification |
| Bug | Reproducible incorrect behavior | Regression test, root-cause fix, and verification |

The forms under `.github/ISSUE_TEMPLATE` are the shared contracts. A direct chat request can be treated as a standalone task without creating an issue, but it still follows the same scope and definition of done.

## One owner, branch, and worktree per Task or Bug

Before starting:

1. Read the issue, parent, dependencies, acceptance criteria, and existing claim comments.
2. Check that nobody else owns it.
3. Comment with the model/agent name, branch, and worktree when an issue exists.
4. Create a sibling worktree from current `origin/main`. For follow-up changes to an active task, return to its existing worktree.

Example:

```bash
git fetch origin main
git worktree add -b codex/issue-123-offline-cache \
  ../my-app-worktrees/issue-123-offline-cache origin/main
```

Use the appropriate prefix (`codex/`, `claude/`, `mistral/`, `gemini/`, or a human username). A branch contains exactly one Task or Bug. Do not use another agent's worktree.

Before editing inside the new worktree, run:

```bash
git status --short
git branch --show-current
git worktree list
```

Commit subjects for issue work include the issue number, for example `Refs #123: add offline repository`. Stage explicit paths, not `git add -A`, when unrelated files could exist.

Remove a worktree only after merge, from a different checkout, and only after verifying it is clean. Never delete a worktree directory directly as routine cleanup.

## Parallel work

Work can proceed in parallel only when file ownership and contracts do not overlap. Two agents must not simultaneously own the same Gradle files, version catalog, manifest, navigation graph, public API, persistence schema, or feature package. If a task starts depending on unmerged work, document the dependency and pause instead of duplicating it.

Build-managed devices and physical devices are shared machine resources. Do not run conflicting emulator jobs in parallel without agreeing on distinct AVDs and ports.

## Statuses

The GitHub Project `Status` field is canonical:

```text
Triage -> Backlog -> Ready -> In progress -> In review -> Done
```

- `In progress` means an owner is actively implementing in a worktree.
- `In review` means the implementation and self-verification are complete and a reviewable PR exists.
- `Done` means the PR is merged, the issue is closed, and acceptance criteria are met.
- Use `status: blocked` or `status: waiting` plus a comment for blockers; these labels do not replace the status field.

Update and read back the project status when work starts, enters review, blocks, resumes, or finishes. Re-evaluate parent Feature and Epic status when a child completes.

## Pull requests and review gate

A PR must:

- link its Task/Bug and parent Feature when applicable;
- carry the matching `agent: codex`, `agent: claude`, `agent: mistral`, or `agent: gemini` label;
- state behavior, architecture decisions, verification, and remaining risks;
- pass `Static analysis`, `Unit tests`, `Build`, and any required `Device tests` checks;
- resolve every review thread.

Before taking a new task, check the current agent's open PRs for failed checks and new or unresolved Copilot findings. Address valid findings in the existing PR worktree first. A relevant late finding after merge becomes a new Bug or Task rather than an untracked change.

Copilot review is procedural because Copilot comments but does not approve. Confirm the review ran after the latest push when the repository plan supports it. If it cannot run, report that limitation instead of claiming the gate passed.

## Feature and epic delivery

When asked to implement an existing Feature or Epic:

1. Read the full issue and existing child relationships.
2. Create only missing, independently deliverable Task/Bug issues.
3. Link children both in the parent's checklist and through GitHub sub-issue relationships.
4. Document dependency order.
5. Execute one Task/Bug at a time through its own branch, worktree, tests, commit, and PR.
6. Close the parent only after all children and the parent's own end-to-end criteria are verified.

Do not fix unrelated discoveries in passing unless they are tiny and block the active item. Register them separately.

## Shared definition of done

- Observable acceptance criteria are met.
- Domain, data, ViewModel, UI, and device tests are added at the appropriate layers.
- `./gradlew verify` passes for Android changes. For documentation-only changes, check links, commands and configuration references against the checkout.
- Relevant debug and release builds pass.
- Instrumented tests run when Android integration or critical UI changed.
- Accessibility, dark theme, font scale, and relevant form factors are checked for UI work.
- Privacy, exported components, permissions, logging, and local storage are reviewed.
- Setup, architecture, test, CI, and release docs match reality.
- The diff contains no secret, generated build output, or unrelated work.
