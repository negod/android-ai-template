[CmdletBinding()]
param(
    [Parameter(Mandatory)]
    [string] $AppName,

    [Parameter(Mandatory)]
    [string] $ProjectSlug,

    [Parameter(Mandatory)]
    [string] $ApplicationId
)

$ErrorActionPreference = 'Stop'

if ($ProjectSlug -cnotmatch '^[a-z0-9][a-z0-9-]*$') {
    throw 'ProjectSlug must contain lowercase letters, digits, and hyphens.'
}

if ($ApplicationId -cnotmatch '^[a-z][a-z0-9_]*(\.[a-z][a-z0-9_]*)+$') {
    throw 'ApplicationId must be a lowercase reverse-domain identifier.'
}

if (-not (Test-Path -LiteralPath 'settings.gradle.kts')) {
    throw 'Run this script from the repository root.'
}

$sourceRoots = @(
    'app/src/main/kotlin',
    'app/src/androidTest/kotlin',
    'core/domain/src/main/kotlin',
    'core/domain/src/test/kotlin',
    'core/data/src/main/kotlin',
    'core/data/src/test/kotlin',
    'core/designsystem/src/main/kotlin',
    'core/designsystem/src/debug/kotlin',
    'core/designsystem/src/test/kotlin',
    'feature/home/src/main/kotlin',
    'feature/home/src/test/kotlin'
)

$templateRelativePath = 'com/example/template'
if (-not (Test-Path -LiteralPath (Join-Path 'app/src/main/kotlin' $templateRelativePath))) {
    throw 'The template package was not found. The repository may already be bootstrapped.'
}

$packageRelativePath = $ApplicationId.Replace('.', '/')
foreach ($sourceRoot in $sourceRoots) {
    $sourceDirectory = Join-Path $sourceRoot $templateRelativePath
    if (-not (Test-Path -LiteralPath $sourceDirectory)) {
        continue
    }

    $destination = Join-Path $sourceRoot $packageRelativePath
    $destinationParent = Split-Path -Parent $destination
    New-Item -ItemType Directory -Force -Path $destinationParent | Out-Null
    Move-Item -LiteralPath $sourceDirectory -Destination $destination
}

$textExtensions = @('.kt', '.kts', '.xml', '.toml', '.md', '.yml', '.yaml', '.properties', '.pro')
$files = Get-ChildItem -File -Recurse | Where-Object {
    $textExtensions -contains $_.Extension -and
    $_.FullName -notmatch '[\\/]\.git[\\/]' -and
    $_.FullName -notmatch '[\\/]build[\\/]' -and
    $_.FullName -notmatch '[\\/]\.gradle[\\/]'
}

foreach ($file in $files) {
    $content = [System.IO.File]::ReadAllText($file.FullName)
    $updated = $content.Replace('Android App Template', $AppName)
    $updated = $updated.Replace('android-app-template', $ProjectSlug)
    $updated = $updated.Replace('com.example.template', $ApplicationId)
    if ($updated -cne $content) {
        [System.IO.File]::WriteAllText($file.FullName, $updated)
    }
}

Write-Host "Template bootstrapped for $AppName ($ApplicationId)."
Write-Host 'Next: ./gradlew ktlintFormat --no-build-cache; ./gradlew verify; ./gradlew :app:assembleRelease'
