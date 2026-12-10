param(
    [string]$Server = 'localhost',
    [string]$Database = 'QuanLyKhachSan'
)
$ErrorActionPreference = 'Stop'
if ($Database -notmatch '^[A-Za-z][A-Za-z0-9_]{0,100}$') { throw 'Ten database khong hop le.' }

# Dung Windows Authentication, khong luu mat khau vao file.
& sqlcmd -S $Server -E -C -b -Q "IF DB_ID(N'$Database') IS NULL CREATE DATABASE [$Database];"
if ($LASTEXITCODE -ne 0) { throw 'Khong tao duoc database.' }
$exists = & sqlcmd -S $Server -d $Database -E -C -b -h -1 -W -Q "SET NOCOUNT ON; SELECT COUNT(*) FROM sys.tables WHERE name = 'PhieuDatPhong';"
if ($LASTEXITCODE -ne 0) { throw 'Khong kiem tra duoc database.' }

if (($exists -join '').Trim() -eq '0') {
    # Bo phan CREATE DATABASE co duong dan tuyet doi cua may cu.
    $sql = [System.IO.File]::ReadAllText((Join-Path $PSScriptRoot 'script.sql'))
    $start = $sql.IndexOf('CREATE TABLE [dbo].[ChiTietHoaDonDichVu]')
    $end = $sql.LastIndexOf('USE [master]')
    if ($start -lt 0 -or $end -le $start) { throw 'Khong doc duoc script.sql goc.' }
    $sql = "SET NOCOUNT ON;`nSET ANSI_NULLS ON;`nSET QUOTED_IDENTIFIER ON;`n" + $sql.Substring($start, $end - $start)
    $temp = Join-Path ([System.IO.Path]::GetTempPath()) ([System.IO.Path]::GetRandomFileName())
    try {
        [System.IO.File]::WriteAllText($temp, $sql, (New-Object System.Text.UTF8Encoding($false)))
        & sqlcmd -S $Server -d $Database -E -C -b -f 65001 -i $temp
        if ($LASTEXITCODE -ne 0) { throw 'Tao bang/du lieu mau that bai. Kiem tra thong bao SQL.' }
    } finally {
        Remove-Item -LiteralPath $temp -ErrorAction SilentlyContinue
    }
} else {
    Write-Host 'Database da co bang: giu nguyen du lieu, chi chay script bo sung.'
}
& sqlcmd -S $Server -d $Database -E -C -b -f 65001 -i (Join-Path $PSScriptRoot 'bo_sung_chuc_nang.sql')
if ($LASTEXITCODE -ne 0) { throw 'Chay script bo sung that bai.' }
Write-Host "Da chuan bi database $Database."
