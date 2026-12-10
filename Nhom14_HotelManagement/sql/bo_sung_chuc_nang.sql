-- Chay sau script.sql, tren database QuanLyKhachSan cua ung dung.
-- Khong xoa du lieu. Co the chay lai.
SET XACT_ABORT ON;
BEGIN TRANSACTION;

IF COL_LENGTH('dbo.HoaDon', 'ngayThanhToan') IS NULL
    ALTER TABLE dbo.HoaDon ADD ngayThanhToan datetime NULL;
IF COL_LENGTH('dbo.ChiTietHoaDonPhong', 'ngayTraThucTe') IS NULL
    ALTER TABLE dbo.ChiTietHoaDonPhong ADD ngayTraThucTe datetime NULL;
IF COL_LENGTH('dbo.PhieuDatPhong', 'tienCoc') IS NULL
    ALTER TABLE dbo.PhieuDatPhong ADD tienCoc decimal(18,2) NOT NULL CONSTRAINT DF_PhieuDat_TienCoc DEFAULT 0;
IF COL_LENGTH('dbo.PhieuDatPhong', 'daHoanCoc') IS NULL
    ALTER TABLE dbo.PhieuDatPhong ADD daHoanCoc bit NOT NULL CONSTRAINT DF_PhieuDat_HoanCoc DEFAULT 0;
IF COL_LENGTH('dbo.ChiTietPhieuDatPhong', 'donGia') IS NULL
    ALTER TABLE dbo.ChiTietPhieuDatPhong ADD donGia decimal(18,2) NULL;
IF COL_LENGTH('dbo.KhuyenMai', 'kieuGiam') IS NULL
    ALTER TABLE dbo.KhuyenMai ADD kieuGiam nvarchar(20) NOT NULL CONSTRAINT DF_KhuyenMai_KieuGiam DEFAULT N'PHAN_TRAM';

-- Code dat dich vu da su dung maPhong nhung script cu chua co cot nay.
IF COL_LENGTH('dbo.ChiTietPhieuDatDichVu', 'maPhong') IS NULL
BEGIN
    ALTER TABLE dbo.ChiTietPhieuDatDichVu ADD maPhong nvarchar(20) NULL;
END;
GO
-- Du lieu cu: cac gia tri tren 100 la so tien co dinh, khong phai ty le %.
UPDATE dbo.KhuyenMai SET kieuGiam=N'SO_TIEN' WHERE giaTri>100 AND kieuGiam=N'PHAN_TRAM';
-- Dich vu cu chi ghi theo phieu: gan vao phong dau tien cua phieu de giu du lieu.
UPDATE dv SET maPhong = (
    SELECT MIN(ct.maPhong) FROM dbo.ChiTietPhieuDatPhong ct
    WHERE ct.maDatPhong = dv.maDatPhong
)
FROM dbo.ChiTietPhieuDatDichVu dv WHERE dv.maPhong IS NULL;

IF EXISTS (SELECT 1 FROM dbo.ChiTietPhieuDatDichVu WHERE maPhong IS NULL)
    THROW 50001, N'Có dịch vụ chưa xác định được phòng. Kiểm tra dữ liệu cũ trước.', 1;

IF NOT EXISTS (SELECT 1 FROM sys.key_constraints
               WHERE parent_object_id = OBJECT_ID('dbo.ChiTietPhieuDatDichVu')
                 AND name = 'PK_ChiTietPhieuDatDichVu_Phong')
BEGIN
    DECLARE @tenKhoa sysname;
    SELECT @tenKhoa = name FROM sys.key_constraints
    WHERE parent_object_id = OBJECT_ID('dbo.ChiTietPhieuDatDichVu') AND type = 'PK';
    IF @tenKhoa IS NOT NULL
    BEGIN
        DECLARE @lenh nvarchar(500) = N'ALTER TABLE dbo.ChiTietPhieuDatDichVu DROP CONSTRAINT ' + QUOTENAME(@tenKhoa);
        EXEC (@lenh);
    END;
    ALTER TABLE dbo.ChiTietPhieuDatDichVu ALTER COLUMN maPhong nvarchar(20) NOT NULL;
    ALTER TABLE dbo.ChiTietPhieuDatDichVu ADD CONSTRAINT PK_ChiTietPhieuDatDichVu_Phong
        PRIMARY KEY (maDatPhong, maPhong, maDV);
END;
IF NOT EXISTS (SELECT 1 FROM sys.foreign_keys WHERE name = 'FK_DichVu_PhongDat')
    ALTER TABLE dbo.ChiTietPhieuDatDichVu ADD CONSTRAINT FK_DichVu_PhongDat
        FOREIGN KEY (maDatPhong, maPhong) REFERENCES dbo.ChiTietPhieuDatPhong(maDatPhong, maPhong);

IF NOT EXISTS (SELECT 1 FROM dbo.TrangThaiPhieuDatPhong WHERE maTrangThai = 'TTP004')
    INSERT dbo.TrangThaiPhieuDatPhong VALUES ('TTP004', N'Đã thanh toán');

COMMIT TRANSACTION;
GO
