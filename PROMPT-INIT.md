# Initial product prompt

Use this prompt when starting a product from `android-ai-template`. Share the product decisions with every assistant working on the app.

```text
Read your repository entry file (AGENTS.md, CLAUDE.md, GEMINI.md,
MISTRAL.md or .github/copilot-instructions.md), then read README.md,
docs/ai-instructions.md and docs/work-items.md.

Before changing files or GitHub state, inspect the repository and ask me for
only the following missing information:

1. The product goal and primary Android user, in one or two sentences.
2. If the sample package is still present, ask for the app display name,
   project slug and application ID before running the bootstrap script.
3. The local path of the stable main checkout and the GitHub owner/repository.
4. Whether the product needs a different minimum API than 26 and which
   device capabilities it requires (offline,
   camera, location, notifications, Bluetooth, background work, etc.). Do not
   infer permissions from the product category.
5. What user data is private or sensitive, whether accounts exist, and the
   ownership boundary for synced data.
6. Whether to plan the first Epic only or also create its child Tasks/Bugs and
   begin the first unblocked one.

Validate that the checkout and package identity match the answers. Run the
existing local verification before product changes. Then create or refine the
first Epic and proceed exactly as requested, using one Task/Bug branch and
sibling worktree at a time. Keep docs, tests, privacy decisions, permissions,
and CI current with the implementation. Never add a service, SDK, permission,
analytics provider, or DI framework without a concrete product need.
```
