param(
    [string]$LibrariesDir = $env:MC_CLIENT_LIBRARIES_DIR,
    [string]$ModsDir = $env:MC_MODS_DIR,
    [string]$OutJar = (Join-Path $PSScriptRoot "build\jemi-compat-fix-1.20.1-1.0.0.jar")
)

$ErrorActionPreference = "Stop"
$proj = $PSScriptRoot
$classes = Join-Path $proj "build\classes"

if ([string]::IsNullOrWhiteSpace($LibrariesDir) -or -not (Test-Path $LibrariesDir)) {
    throw "Please pass -LibrariesDir <path-to-forge-1.20.1-libraries> or set `$env:MC_CLIENT_LIBRARIES_DIR."
}
if ([string]::IsNullOrWhiteSpace($ModsDir) -or -not (Test-Path $ModsDir)) {
    throw "Please pass -ModsDir <path-to-mods-dir> or set `$env:MC_MODS_DIR."
}

function Find-SingleJar([string]$Root, [string]$Filter) {
    $hit = Get-ChildItem $Root -Recurse -Filter $Filter | Select-Object -First 1
    if (-not $hit) { throw "Required JAR matching '$Filter' not found under $Root" }
    return $hit.FullName
}

if (Test-Path $classes) { Remove-Item $classes -Recurse -Force }
New-Item -ItemType Directory -Path $classes -Force | Out-Null
New-Item -ItemType Directory -Path (Split-Path $OutJar -Parent) -Force | Out-Null

$priority = @(
    (Find-SingleJar $LibrariesDir "forge-1.20.1-*-client.jar"),
    (Find-SingleJar $LibrariesDir "forge-1.20.1-*-universal.jar"),
    (Find-SingleJar $LibrariesDir "client-1.20.1-*-srg.jar"),
    (Find-SingleJar $ModsDir "emi-*.jar"),
    (Find-SingleJar $ModsDir "jei-1.20.1-*.jar")
)

$rest = Get-ChildItem $LibrariesDir -Recurse -Filter "*.jar" |
    Where-Object { $priority -notcontains $_.FullName -and $_.Name -notlike "client-1.20.1-*.jar" -and $_.Name -notlike "server-1.20.1-*.jar" } |
    Select-Object -ExpandProperty FullName

$cp = ($priority + $rest) -join ";"
$sources = Get-ChildItem (Join-Path $proj "src\main\java") -Recurse -Filter "*.java" | Select-Object -ExpandProperty FullName
Write-Host "Compiling $($sources.Count) Java files..."

& javac -encoding UTF-8 --release 17 -proc:none -cp $cp -d $classes $sources
if ($LASTEXITCODE -ne 0) { throw "javac failed with $LASTEXITCODE" }

Copy-Item (Join-Path $proj "src\main\resources\*") $classes -Recurse -Force
Copy-Item (Join-Path $proj "LICENSE"), (Join-Path $proj "LINKING-EXCEPTION.md") $classes -Force
$manifest = Join-Path $proj "src\main\resources\META-INF\MANIFEST.MF"
if (Test-Path $OutJar) { Remove-Item $OutJar -Force }
& jar cfm $OutJar $manifest -C $classes .
if ($LASTEXITCODE -ne 0) { throw "jar failed with $LASTEXITCODE" }

Write-Host "Built: $OutJar ($((Get-Item $OutJar).Length) bytes)"
& jar tf $OutJar
