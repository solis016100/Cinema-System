[CmdletBinding()]
param(
    [string]$LibrariesPath = $PSScriptRoot,
    [string]$JdkHome = $env:JAVA_HOME,
    [string]$OutputPath = (Join-Path $PSScriptRoot 'dist/cinema-system-app.zip')
)

$ErrorActionPreference = 'Stop'
$javac = if ($JdkHome) { Join-Path $JdkHome 'bin/javac' } else { 'javac' }
$jar = if ($JdkHome) { Join-Path $JdkHome 'bin/jar' } else { 'jar' }
$libraries = @(
    'itextpdf-5.5.13.jar'
    'jakarta.activation-2.0.1.jar'
    'jakarta.mail-2.0.1.jar'
    'jcalendar-1.4.jar'
    'jfreechart-1.5.6.jar'
)
$dependencies = foreach ($library in $libraries) {
    (Get-Item -LiteralPath (Join-Path $LibrariesPath $library)).FullName
}

$output = $ExecutionContext.SessionState.Path.GetUnresolvedProviderPathFromPSPath($OutputPath)
$outputDirectory = [IO.Path]::GetDirectoryName($output)
New-Item -ItemType Directory -Path $outputDirectory -Force | Out-Null
$staging = Join-Path $outputDirectory ("cinema-package-" + [guid]::NewGuid().ToString('N'))
$app = Join-Path $staging 'cinema-system'
$classes = Join-Path $staging 'classes'
$lib = Join-Path $app 'lib'
New-Item -ItemType Directory -Path $classes, $lib | Out-Null

try {
    $sources = (Get-ChildItem -LiteralPath (Join-Path $PSScriptRoot 'src') -Recurse -Filter '*.java').FullName
    $classpath = $dependencies -join [IO.Path]::PathSeparator
    & $javac --release 25 -encoding UTF-8 -classpath $classpath -d $classes @sources
    if ($LASTEXITCODE -ne 0) { throw 'Compilation failed.' }

    $manifest = Join-Path $PSScriptRoot 'package-manifest.mf'
    & $jar --create --file (Join-Path $app 'cinema-system.jar') --manifest $manifest -C $classes .
    if ($LASTEXITCODE -ne 0) { throw 'JAR creation failed.' }

    Copy-Item -LiteralPath $dependencies -Destination $lib
    foreach ($file in 'movie.txt', 'showtime.txt', 'README.md') {
        Copy-Item -LiteralPath (Join-Path $PSScriptRoot $file) -Destination $app
    }
    foreach ($file in 'user.txt', 'booking.txt', 'information.txt', 'seating.txt') {
        New-Item -ItemType File -Path (Join-Path $app $file) | Out-Null
    }
    Compress-Archive -LiteralPath $app -DestinationPath $output -Force
    Get-Item -LiteralPath $output
} finally {
    $resolvedStaging = (Resolve-Path -LiteralPath $staging).Path
    if ([IO.Path]::GetDirectoryName($resolvedStaging) -eq $outputDirectory -and
            [IO.Path]::GetFileName($resolvedStaging) -match '^cinema-package-[a-f0-9]{32}$') {
        Remove-Item -LiteralPath $resolvedStaging -Recurse -Force
    }
}
