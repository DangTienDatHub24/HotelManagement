param([switch]$Run)
$ErrorActionPreference = 'Stop'
Push-Location $PSScriptRoot
try {
    New-Item -ItemType Directory -Path bin -Force | Out-Null
    $sourceList = Join-Path ([System.IO.Path]::GetTempPath()) ([System.IO.Path]::GetRandomFileName())
    try {
        $sources = Get-ChildItem src -Recurse -Filter '*.java' | ForEach-Object {
            '"' + $_.FullName.Replace('\', '/') + '"'
        }
        [System.IO.File]::WriteAllLines($sourceList, $sources, (New-Object System.Text.UTF8Encoding($false)))
        & javac -encoding UTF-8 --release 17 -cp 'lib/*' -d bin "@$sourceList"
        if ($LASTEXITCODE -ne 0) { throw 'Bien dich Java that bai.' }
    } finally {
        Remove-Item -LiteralPath $sourceList -ErrorAction SilentlyContinue
    }
    foreach ($folder in @('icon', 'image')) {
        if (Test-Path "src/$folder") {
            Copy-Item "src/$folder" -Destination bin -Recurse -Force
        }
    }
    Write-Host 'Bien dich thanh cong.'
    if ($Run) { & java -cp 'bin;lib/*' gui.login }
} finally {
    Pop-Location
}
