$ErrorActionPreference = 'Stop'
$k6 = (Get-Command k6 -ErrorAction SilentlyContinue).Source
if (-not $k6) {
    $k6 = Join-Path $env:LOCALAPPDATA 'Programs\k6-m450\k6.exe'
}
if (-not (Test-Path -LiteralPath $k6)) {
    throw 'k6 fehlt. Installiere es und stelle sicher, dass k6 im PATH ist.'
}
$script = Join-Path $PSScriptRoot 'load-test.js'

& $k6 version
Write-Output 'GET http://127.0.0.1:8083/students | 6 Sekunden pro Stufe'
foreach ($users in 1, 10, 50) {
    & $k6 run --quiet --no-color -e "LOAD_VUS=$users" $script
    if ($LASTEXITCODE -ne 0) {
        throw "k6 meldet einen Fehler bei $users VU (Exitcode $LASTEXITCODE)."
    }
}
