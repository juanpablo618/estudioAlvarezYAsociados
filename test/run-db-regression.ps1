param(
    [string]$JdkHome = $env:JAVA_HOME,
    [string]$ServerModules = "C:/Users/juanp/GlassFish_Server/glassfish/modules"
)
$ErrorActionPreference = "Stop"
$project = Split-Path -Parent $PSScriptRoot
if (-not $JdkHome) {
    $JdkHome = (Get-ChildItem "$env:ProgramFiles/Java" -Directory |
        Where-Object { Test-Path (Join-Path $_.FullName "bin/javac.exe") } |
        Sort-Object Name -Descending | Select-Object -First 1).FullName
}
if (-not (Test-Path (Join-Path $JdkHome "bin/javac.exe"))) { throw "Specify -JdkHome (JDK 11 or later)." }
if (-not (Test-Path $ServerModules)) { throw "Specify -ServerModules with Java EE 7/8 API jars." }
$output = Join-Path $project ".validation/db"
New-Item -ItemType Directory -Path $output -Force | Out-Null
$classes = Join-Path $output "classes"
New-Item -ItemType Directory -Path $classes -Force | Out-Null
$apiJars = Get-ChildItem $ServerModules -Filter "*.jar" |
    Where-Object { $_.Name -match "^javax\.|^cdi-api|^bean-validator|^hk2-api" }
$dependencies = @($apiJars.FullName) + @(
    (Join-Path $project "build/web/WEB-INF/lib/*")
)
$classpath = $dependencies -join [IO.Path]::PathSeparator
$sources = @(Get-ChildItem (Join-Path $project "src/java") -Recurse -Filter "*.java")
$sources += Get-ChildItem (Join-Path $project "test/com") -Recurse -Filter "*.java"
$argumentsFile = Join-Path $output "sources.txt"
$sources.FullName | ForEach-Object { '"' + $_.Replace("\", "/") + '"' } |
    Set-Content -LiteralPath $argumentsFile -Encoding UTF8
& (Join-Path $JdkHome "bin/javac.exe") --release 8 -encoding UTF-8 -proc:none -cp $classpath -d $classes ("@" + $argumentsFile)
if ($LASTEXITCODE -ne 0) { throw "Compilation failed ($LASTEXITCODE)." }
& (Join-Path $JdkHome "bin/java.exe") -cp ($classes + [IO.Path]::PathSeparator + $classpath) com.estudioAlvarezVersion2.DatabaseResourcesTest
if ($LASTEXITCODE -ne 0) { throw "Regression tests failed ($LASTEXITCODE)." }
