param([switch]$SkipGui)
$ErrorActionPreference = 'Stop'
if ($env:HOTEL_DB_URL -notmatch '(?i)(databaseName|database)=[^;]*test[^;]*') {
    throw 'Set HOTEL_DB_URL to a separate database with Test in its name before running tests.'
}
Push-Location $PSScriptRoot
try {
    & (Join-Path $PSScriptRoot 'build.ps1')
    $sources = Get-ChildItem test -Filter '*.java' | ForEach-Object { $_.FullName }
    & javac -encoding UTF-8 --release 17 -cp 'bin;lib/*' -d bin $sources
    if ($LASTEXITCODE -ne 0) { throw 'Test compilation failed.' }
    $tests = @('TestDatPhong', 'TestDatDichVu', 'TestThanhToan', 'TestKhuyenMai',
               'TestTaiKhoan', 'TestTimKiem', 'TestThongKeKhachHang', 'TestTaoDatPhong', 'TestGiaoDien')
    foreach ($test in $tests) {
        if ($SkipGui -and $test -eq 'TestGiaoDien') { continue }
        $headless = if ($test -eq 'TestGiaoDien') { 'false' } else { 'true' }
        & java '-Dstdout.encoding=UTF-8' '-Dstderr.encoding=UTF-8' "-Djava.awt.headless=$headless" -cp 'bin;lib/*' "test.$test"
        if ($LASTEXITCODE -ne 0) { throw "Failed: $test" }
    }
    Write-Host 'All selected tests passed.'
} finally {
    Pop-Location
}
