#!/usr/bin/env bash
set -euo pipefail

usage() {
  cat <<'USAGE'
Usage:
  scripts/bootstrap-template.sh \
    --app-name "My Android App" \
    --project-slug my-android-app \
    --application-id com.example.myapp
USAGE
}

app_name=""
project_slug=""
application_id=""

while [[ $# -gt 0 ]]; do
  case "$1" in
    --app-name) app_name="${2:-}"; shift 2 ;;
    --project-slug) project_slug="${2:-}"; shift 2 ;;
    --application-id) application_id="${2:-}"; shift 2 ;;
    -h|--help) usage; exit 0 ;;
    *) echo "Unknown argument: $1" >&2; usage; exit 1 ;;
  esac
done

if [[ -z "$app_name" || -z "$project_slug" || -z "$application_id" ]]; then
  usage
  exit 1
fi

if [[ ! "$project_slug" =~ ^[a-z0-9][a-z0-9-]*$ ]]; then
  echo "Project slug must contain lowercase letters, digits, and hyphens." >&2
  exit 1
fi

if [[ ! "$application_id" =~ ^[a-z][a-z0-9_]*(\.[a-z][a-z0-9_]*)+$ ]]; then
  echo "Application ID must be a lowercase reverse-domain identifier." >&2
  exit 1
fi

if [[ ! -f settings.gradle.kts ]]; then
  echo "Run this script from the repository root." >&2
  exit 1
fi

package_path="${application_id//.//}"
source_roots=(
  app/src/main/kotlin
  app/src/androidTest/kotlin
  core/domain/src/main/kotlin
  core/domain/src/test/kotlin
  core/data/src/main/kotlin
  core/data/src/test/kotlin
  core/designsystem/src/main/kotlin
  core/designsystem/src/debug/kotlin
  core/designsystem/src/test/kotlin
  feature/home/src/main/kotlin
  feature/home/src/test/kotlin
)

if [[ ! -d app/src/main/kotlin/com/example/template ]]; then
  echo "The template package was not found. The repository may already be bootstrapped." >&2
  exit 1
fi

for source_root in "${source_roots[@]}"; do
  source_dir="$source_root/com/example/template"
  [[ -d "$source_dir" ]] || continue
  destination="$source_root/$package_path"
  mkdir -p "$(dirname "$destination")"
  mv "$source_dir" "$destination"
  find "$source_root" -type d -empty -delete
done

export BOOTSTRAP_APP_NAME="$app_name"
export BOOTSTRAP_PROJECT_SLUG="$project_slug"
export BOOTSTRAP_APPLICATION_ID="$application_id"

while IFS= read -r -d '' file; do
  perl -pi -e '
    s/Android App Template/$ENV{BOOTSTRAP_APP_NAME}/g;
    s/android-app-template/$ENV{BOOTSTRAP_PROJECT_SLUG}/g;
    s/com\.example\.template/$ENV{BOOTSTRAP_APPLICATION_ID}/g;
  ' "$file"
done < <(find . -type f \
  \( -name '*.kt' -o -name '*.kts' -o -name '*.xml' -o -name '*.toml' -o \
     -name '*.md' -o -name '*.yml' -o -name '*.yaml' -o -name '*.properties' -o \
     -name '*.pro' \) \
  -not -path './.git/*' \
  -not -path '*/build/*' \
  -not -path './.gradle/*' -print0)

echo "Template bootstrapped for $app_name ($application_id)."
echo "Next: ./gradlew ktlintFormat --no-build-cache && ./gradlew verify && ./gradlew :app:assembleRelease"
