# Build and release

The template produces debug and unsigned release APKs. It deliberately ships without signing keys, store credentials, backend endpoints, analytics, or production secrets.

## Build artifacts

```bash
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
```

In PowerShell, run `.\gradlew.bat :app:assembleDebug :app:assembleRelease`.

- `app/build/outputs/apk/debug/app-debug.apk` uses the debug key and the `.debug` application ID suffix.
- `app/build/outputs/apk/release/app-release-unsigned.apk` uses the base application ID, R8 minification and resource shrinking.

For Play distribution, configure release signing and run `./gradlew :app:bundleRelease`.

## Signing

Never commit a keystore, passwords, or `keystore.properties`. In CI, load signing material from the platform's encrypted secret store into temporary files, pass values through environment-backed Gradle properties, and remove temporary material after the job.

Use separate upload and app-signing keys when Google Play App Signing is enabled. Document ownership, rotation, backup, and recovery outside the repository.

## Versioning

- Increase `versionCode` for every uploaded artifact.
- Use a user-facing semantic `versionName` appropriate to the product.
- Produce release notes from accepted work items, not raw commit messages.
- Tag the exact commit used for a store submission.

## Release gate

Before publishing:

1. Run local tests, static analysis, coverage verification, and device tests.
2. Build the minified release and inspect R8 warnings.
3. Test the release artifact on the minimum supported API and a current API.
4. Verify upgrade behavior from the latest production version, including Room migrations if present.
5. Review permissions, exported components, network security, backups, logs, analytics, and privacy disclosures.
6. Verify obfuscation mapping and native symbols are archived when applicable.
7. Perform a staged rollout with crash/ANR monitoring and a documented halt/rollback decision.

## Environment configuration

Keep public environment values in generated `BuildConfig` fields or resources per build variant. Secrets are not protected by being compiled into an APK; anything shipped to a device must be treated as extractable. Put privileged credentials on a trusted backend.

When adding Firebase or another provider, keep real service configuration out of the template and document the secure local/CI provisioning flow.
