create database QuanLyKhachSan
go

use QuanLyKhachSan


-- Bảng KHÁCH HÀNG
CREATE TABLE KhachHang (
    maKH NVARCHAR(20) PRIMARY KEY,
    hoTen NVARCHAR(100) NOT NULL,
    ngaySinh DATE,
    gioiTinh NVARCHAR(10) NOT NULL,
    soCCCD NVARCHAR(20) NOT NULL UNIQUE,
    soDienThoai NVARCHAR(15) NOT NULL,
    quocTich NVARCHAR(50) NOT NULL,
    email NVARCHAR(100),
    diaChi NVARCHAR(200),
    queQuan NVARCHAR(100) NOT NULL
);

-- Bảng Chức Vụ
CREATE TABLE ChucVu (
    maChucVu NVARCHAR(20) PRIMARY KEY,
    tenChucVu NVARCHAR(100) NOT NULL,
);

-- Bảng NHÂN VIÊN
CREATE TABLE NhanVien (
    maNV NVARCHAR(20) PRIMARY KEY,
    hoTen NVARCHAR(100) NOT NULL,
    ngaySinh DATE,
    gioiTinh NVARCHAR(10) NOT NULL,
    soDienThoai NVARCHAR(15) NOT NULL,
    soCCCD NVARCHAR(15) NOT NULL UNIQUE,
    maChucVu NVARCHAR(20) NOT NULL,    
    tenDangNhap NVARCHAR(50) NOT NULL,
    matKhau NVARCHAR(50) NOT NULL,
    diaChi NVARCHAR(100) NOT NULL,
    queQuan NVARCHAR(200) NOT NULL,
    luong DECIMAL(18,2) NOT NULL,
    trangThai bit NOT NULL
	FOREIGN KEY (maChucVu) REFERENCES ChucVu(maChucVu)
);




-- Bảng ĐƠN VỊ TÍNH
CREATE TABLE DonViTinh (
    maDVT NVARCHAR(20) PRIMARY KEY,
    tenDVT NVARCHAR(50) NOT NULL
);


-- Bảng LOẠI PHÒNG
CREATE TABLE LoaiPhong (
    maLoaiPhong NVARCHAR(20) PRIMARY KEY,
    tenLoaiPhong NVARCHAR(100) NOT NULL,
    moTa NVARCHAR(200),
    giaPhong DECIMAL(10,2) NOT NULL
);

-- Bảng TRẠNG PHÁI TRÒNG
CREATE TABLE TrangThaiPhong (
    maTrangThai NVARCHAR(20) PRIMARY KEY,
    tenTrangThai NVARCHAR(50) NOT NULL,
    moTa NVARCHAR(200)
);


-- Bảng PHÒNG 
CREATE TABLE Phong (
    maPhong NVARCHAR(20) PRIMARY KEY,
    soPhong NVARCHAR(10) NOT NULL,
    maLoaiPhong NVARCHAR(20) NOT NULL,
    maTrangThai NVARCHAR(20) NOT NULL, 
    tang INT NOT NULL,
    hoatDong BIT NOT NULL DEFAULT 1,
    FOREIGN KEY (maLoaiPhong) REFERENCES LOAIPHONG(maLoaiPhong),
    FOREIGN KEY (maTrangThai) REFERENCES TRANGTHAIPHONG(maTrangThai)
);

-- Bảng TRẠNG THÁI PHIẾU ĐẶT PHÒNG
CREATE TABLE TrangThaiPhieuDatPhong (
    maTrangThai NVARCHAR(20) PRIMARY KEY,
    tenTrangThai NVARCHAR(50) NOT NULL
);


-- Bảng PHIẾU ĐẶT PHÒNG
CREATE TABLE PhieuDatPhong (
    maDatPhong NVARCHAR(20) PRIMARY KEY,
    maKH NVARCHAR(20) NOT NULL,
    maNV NVARCHAR(20) NOT NULL,
    ngayXuatPhieu DATETIME NOT NULL,
	tienDatCoc decimal(18,2) NOT NULL DEFAULT 0,
    maTrangThai NVARCHAR(20) NOT NULL, 
    ghiChu NVARCHAR(200),
    FOREIGN KEY (maKH) REFERENCES KhachHang(maKH),
    FOREIGN KEY (maNV) REFERENCES NhanVien(maNV),
    FOREIGN KEY (maTrangThai) REFERENCES TrangThaiPhieuDatPhong(maTrangThai)
);


-- Bảng HÓA ĐƠN
CREATE TABLE HoaDon (
    maHoaDon NVARCHAR(20) PRIMARY KEY,
    maNV NVARCHAR(20) NOT NULL,
    maKH NVARCHAR(20) NOT NULL,
    maDatPhong NVARCHAR(20) NOT NULL,
    ngayLap DATETIME NOT NULL,
    thue DECIMAL(18,2) NOT NULL,
    trangThai NVARCHAR(20) NOT NULL, -- Chưa thanh toán, Đã thanh toán, Hủy
    FOREIGN KEY (maNV) REFERENCES NhanVien(maNV),
    FOREIGN KEY (maKH) REFERENCES KhachHang(maKH),
    FOREIGN KEY (maDatPhong) REFERENCES PhieuDatPhong(maDatPhong)
);


-- Bảng CHI TIẾT PHIẾU ĐẶT PHÒNG
CREATE TABLE ChiTietPhieuDatPhong (
    maDatPhong NVARCHAR(20),
    maPhong NVARCHAR(20),
    ngayNhanPhong DATETIME NOT NULL,
    ngayTraPhong DATETIME NOT NULL,
    PRIMARY KEY (maDatPhong, maPhong),
    FOREIGN KEY (maDatPhong) REFERENCES PhieuDatPhong(maDatPhong),
    FOREIGN KEY (maPhong) REFERENCES Phong(maPhong)
);






-- Bảng LOẠI KHUYẾN MÃI
CREATE TABLE LoaiKhuyenMai (
    maLoaiKM NVARCHAR(20) PRIMARY KEY,
    tenLoaiKM NVARCHAR(100) NOT NULL
);


-- Bảng KHUYẾN MÃI (sửa lại)
CREATE TABLE KhuyenMai (
    maKM NVARCHAR(20) PRIMARY KEY,
    tenKM NVARCHAR(100) NOT NULL,
    maLoaiKM NVARCHAR(20) NOT NULL,
    giaTri DECIMAL(18,2) NOT NULL,
    ngayBatDau DATE NOT NULL,
    ngayKetThuc DATE NOT NULL,
    FOREIGN KEY (maLoaiKM) REFERENCES LOAIKHUYENMAI(maLoaiKM)
);


-- Bảng HÓA ĐƠN – KHUYẾN MÃI
CREATE TABLE HoaDon_KhuyenMai (
    maHoaDon NVARCHAR(20) NOT NULL,
    maKM NVARCHAR(20) NOT NULL,
    ghiChu NVARCHAR(100),
    PRIMARY KEY (maHoaDon, maKM),
    FOREIGN KEY (maHoaDon) REFERENCES HOADON(maHoaDon),
    FOREIGN KEY (maKM) REFERENCES KHUYENMAI(maKM)
);

-- Bảng LOẠI DỊCH VỤ
CREATE TABLE LoaiDichVu (
    maLoaiDV NVARCHAR(20) PRIMARY KEY,
    tenLoaiDV NVARCHAR(100) NOT NULL
);


-- Bảng DỊCH VỤ
CREATE TABLE DichVu (
    maDV NVARCHAR(20) PRIMARY KEY,
    tenDV NVARCHAR(100) NOT NULL,
    giaDV DECIMAL(18,2) NOT NULL,
    maLoaiDV NVARCHAR(20) NOT NULL,
    maDVT NVARCHAR(20) NOT NULL,
    FOREIGN KEY (maLoaiDV) REFERENCES LOAIDICHVU(maLoaiDV),
    FOREIGN KEY (maDVT) REFERENCES DONVITINH(maDVT)
);
-- Bảng CHI TIẾT PHIẾU ĐẶT DỊCH VỤ
CREATE TABLE ChiTietPhieuDatDichVu (
    maDatPhong NVARCHAR(20) NOT NULL,   -- Mã phiếu đặt phòng
    maDV NVARCHAR(20) NOT NULL,         -- Mã dịch vụ
    soLuong INT NOT NULL,               -- Số lượng dịch vụ đặt
    gia DECIMAL(18,2) NOT NULL,         -- Giá tại thời điểm đặt
    ngayDat DATETIME NOT NULL,          -- Ngày đặt dịch vụ
    PRIMARY KEY (maDatPhong, maDV),     -- Khóa chính kết hợp
    FOREIGN KEY (maDatPhong) REFERENCES PhieuDatPhong(maDatPhong),
    FOREIGN KEY (maDV) REFERENCES DichVu(maDV)
);

-- Bảng CHI TIẾT HÓA ĐƠN – DỊCH VỤ
CREATE TABLE ChiTietHoaDonDichVu (
    maHD NVARCHAR(20) NOT NULL,
    maPhong NVARCHAR(20) NOT NULL,
    maDV NVARCHAR(20) NOT NULL,
    soLuong INT NOT NULL,
    gia DECIMAL(18,2) NOT NULL,	
    ngayDat DATETIME NOT NULL,
    PRIMARY KEY (maHD, maPhong, maDV),
    FOREIGN KEY (maHD) REFERENCES HoaDon(maHoaDon),
    FOREIGN KEY (maPhong) REFERENCES Phong(maPhong),
    FOREIGN KEY (maDV) REFERENCES DichVu(maDV)
);



-- Bảng CHI TIẾT HÓA ĐƠN – PHÒNG (sửa lại)
CREATE TABLE ChiTietHoaDonPhong ( 
    maHoaDon NVARCHAR(20) NOT NULL,
    maPhong NVARCHAR(20) NOT NULL,
    soLuong INT NOT NULL,      
    thoiGianNhan DATETIME NOT NULL,
    thoiGianTra DATETIME NOT NULL,
    donGia DECIMAL(18,2) NOT NULL,        
    FOREIGN KEY (maHoaDon) REFERENCES HoaDon(maHoaDon),
    FOREIGN KEY (maPhong) REFERENCES Phong(maPhong)
);








-- insert du lieu

-- KHÁCH HÀNG
INSERT INTO KHACHHANG VALUES
('KH001', N'Nguyễn Văn An', '1985-03-12', N'Nam', '079085123456', '0912345678', N'Việt Nam', 'an1@example.com', N'12 Lê Lợi, Quận 1, TP.HCM', N'Hồ Chí Minh'),
('KH002', N'Trần Thị Mai', '1992-07-25', N'Nữ', '001192654321', '0387654321', N'Việt Nam', 'mai2@example.com', N'45 Nguyễn Trãi, Quận 5, TP.HCM', N'Hà Nội'),
('KH003', N'Lê Quốc Hùng', '1978-11-03', N'Nam', '038078987654', '0701234567', N'Việt Nam', 'hung3@example.com', N'78 Trần Hưng Đạo, Quận 10, TP.HCM', N'Thanh Hóa'),
('KH004', N'Phạm Thị Lan', '2000-01-18', N'Nữ', '079300112233', '0965432109', N'Việt Nam', 'lan4@example.com', N'90 Hai Bà Trưng, Quận 3, TP.HCM', N'Hồ Chí Minh'),
('KH005', N'Đỗ Minh Tuấn', '1995-09-09', N'Nam', '040095445566', '0856789123', N'Việt Nam', 'tuan5@example.com', N'33 Võ Văn Tần, Quận 10, TP.HCM', N'Nghệ An'),
('KH006', N'Nguyễn Thị Hoa', '1989-04-22', N'Nữ', '002189778899', '0323456789', N'Việt Nam', 'hoa6@example.com', N'21 Nguyễn Huệ, Quận 1, TP.HCM', N'Hà Giang'),
('KH007', N'Võ Văn Bình', '1975-06-30', N'Nam', '027075112233', '0523456789', N'Việt Nam', 'binh7@example.com', N'88 Cách Mạng Tháng 8, Quận 3, TP.HCM', N'Bắc Ninh'),
('KH008', N'Nguyễn Thị Hạnh', '1998-12-05', N'Nữ', '031198223344', '0623456789', N'Việt Nam', 'hanh8@example.com', N'14 Điện Biên Phủ, Quận Bình Thạnh, TP.HCM', N'Hải Phòng'),
('KH009', N'Phan Văn Dũng', '1982-02-14', N'Nam', '036082556677', '0723456789', N'Việt Nam', 'dung9@example.com', N'55 Nguyễn Văn Cừ, Quận 5, TP.HCM', N'Nam Định'),
('KH010', N'Lý Thị Ngọc', '1991-10-20', N'Nữ', '046191889900', '0823456789', N'Việt Nam', 'ngoc10@example.com', N'77 Lý Thường Kiệt, Quận 10, TP.HCM', N'Thừa Thiên Huế'),
('KH011', N'Nguyễn Văn Phúc', '1987-07-11', N'Nam', '025087334455', '0923456789', N'Việt Nam', 'phuc11@example.com', N'19 Nguyễn Thị Minh Khai, Quận 1, TP.HCM', N'Phú Thọ'),
('KH012', N'Trần Thị Hồng', '1993-05-03', N'Nữ', '022193667788', '0312345678', N'Việt Nam', 'hong12@example.com', N'66 Võ Văn Kiệt, Quận 5, TP.HCM', N'Quảng Ninh'),
('KH013', N'Nguyễn Văn Khánh', '1979-09-27', N'Nam', '020079990011', '0412345678', N'Việt Nam', 'khanh13@example.com', N'101 Nguyễn Đình Chiểu, Quận 3, TP.HCM', N'Lạng Sơn'),
('KH014', N'Phạm Thị Yến', '1996-08-19', N'Nữ', '033196223344', '0512345678', N'Việt Nam', 'yen14@example.com', N'23 Lý Chính Thắng, Quận 3, TP.HCM', N'Hưng Yên'),
('KH015', N'Lê Văn Hoàng', '1984-01-07', N'Nam', '019084556671', '0612345678', N'Việt Nam', 'hoang15@example.com', N'12 Nguyễn Văn Linh, Quận 7, TP.HCM', N'Thái Nguyên'),
('KH016', N'Nguyễn Thị Thảo', '1990-04-14', N'Nữ', '015190889901', '0712345678', N'Việt Nam', 'thao16@example.com', N'88 Hoàng Văn Thụ, Quận Tân Bình, TP.HCM', N'Yên Bái'),
('KH017', N'Vũ Văn Hải', '1981-11-23', N'Nam', '017081112234', '0812345678', N'Việt Nam', 'hai17@example.com', N'45 Nguyễn Oanh, Quận Gò Vấp, TP.HCM', N'Hòa Bình'),
('KH018', N'Nguyễn Thị Cúc', '1997-06-09', N'Nữ', '014197445566', '0912345670', N'Việt Nam', 'cuc18@example.com', N'77 Phan Đăng Lưu, Quận Phú Nhuận, TP.HCM', N'Sơn La'),
('KH019', N'Phan Văn Long', '1983-02-28', N'Nam', '012083778899', '0398765432', N'Việt Nam', 'long19@example.com', N'11 Nguyễn Kiệm, Quận Phú Nhuận, TP.HCM', N'Lai Châu'),
('KH020', N'Trần Thị Thu', '1994-09-15', N'Nữ', '011194990012', '0934567890', N'Việt Nam', 'thu20@example.com', N'99 Nguyễn Thái Học, Quận 1, TP.HCM', N'Điện Biên'),
('KH021', N'Nguyễn Văn Sơn', '1986-04-10', N'Nam', '079086123457', '0911111111', N'Việt Nam', 'son21@example.com', N'12 Nguyễn Huệ, Quận 1, TP.HCM', N'Hồ Chí Minh'),
('KH022', N'Trần Thị Hương', '1993-09-22', N'Nữ', '001193654322', '0382222222', N'Việt Nam', 'huong22@example.com', N'45 Hai Bà Trưng, Quận 3, TP.HCM', N'Hà Nội'),
('KH023', N'Lê Văn Phát', '1977-12-30', N'Nam', '038077987656', '0703333333', N'Việt Nam', 'phat23@example.com', N'78 Nguyễn Trãi, Quận 5, TP.HCM', N'Thanh Hóa'),
('KH024', N'Phạm Thị Oanh', '2001-06-15', N'Nữ', '079301112235', '0964444444', N'Việt Nam', 'oanh24@example.com', N'90 Lý Thường Kiệt, Quận 10, TP.HCM', N'Hồ Chí Minh'),
('KH025', N'Đỗ Văn Lâm', '1994-11-05', N'Nam', '040094445568', '0855555555', N'Việt Nam', 'lam25@example.com', N'33 Võ Văn Tần, Quận 10, TP.HCM', N'Nghệ An'),
('KH026', N'Nguyễn Thị Vân', '1988-02-19', N'Nữ', '002188778890', '0326666666', N'Việt Nam', 'van26@example.com', N'21 Điện Biên Phủ, Quận Bình Thạnh, TP.HCM', N'Hà Giang'),
('KH027', N'Võ Văn Hậu', '1976-07-07', N'Nam', '027076112234', '0527777777', N'Việt Nam', 'hau27@example.com', N'88 Nguyễn Văn Cừ, Quận 5, TP.HCM', N'Bắc Ninh'),
('KH028', N'Nguyễn Thị Liên', '1999-03-28', N'Nữ', '031199223345', '0628888888', N'Việt Nam', 'lien28@example.com', N'14 Cách Mạng Tháng 8, Quận 3, TP.HCM', N'Hải Phòng'),
('KH029', N'Phan Văn Hòa', '1983-08-14', N'Nam', '036083556678', '0729999999', N'Việt Nam', 'hoa29@example.com', N'55 Nguyễn Văn Linh, Quận 7, TP.HCM', N'Nam Định'),
('KH030', N'Lý Thị Thanh', '1991-01-09', N'Nữ', '046191889901', '0821234567', N'Việt Nam', 'thanh30@example.com', N'77 Nguyễn Kiệm, Quận Phú Nhuận, TP.HCM', N'Thừa Thiên Huế'),
('KH031', N'Nguyễn Văn Tài', '1980-05-20', N'Nam', '025080334456', '0922345678', N'Việt Nam', 'tai31@example.com', N'19 Nguyễn Đình Chiểu, Quận 3, TP.HCM', N'Phú Thọ'),
('KH032', N'Trần Thị Quỳnh', '1995-12-02', N'Nữ', '022195667789', '0313456789', N'Việt Nam', 'quynh32@example.com', N'66 Nguyễn Văn Cừ, Quận 5, TP.HCM', N'Quảng Ninh'),
('KH033', N'Nguyễn Văn Duy', '1979-09-17', N'Nam', '020079990012', '0414567890', N'Việt Nam', 'duy33@example.com', N'101 Võ Văn Kiệt, Quận 1, TP.HCM', N'Lạng Sơn'),
('KH034', N'Phạm Thị Hòa', '1997-07-11', N'Nữ', '033197223345', '0515678901', N'Việt Nam', 'hoa34@example.com', N'23 Nguyễn Văn Trỗi, Quận Phú Nhuận, TP.HCM', N'Hưng Yên'),
('KH035', N'Lê Văn Hùng', '1984-02-25', N'Nam', '019084556679', '0616789012', N'Việt Nam', 'hung35@example.com', N'12 Nguyễn Văn Linh, Quận 7, TP.HCM', N'Thái Nguyên'),
('KH036', N'Nguyễn Thị Hằng', '1990-06-06', N'Nữ', '015190889902', '0717890123', N'Việt Nam', 'hang36@example.com', N'88 Hoàng Văn Thụ, Quận Tân Bình, TP.HCM', N'Yên Bái'),
('KH037', N'Vũ Văn Nam', '1981-03-03', N'Nam', '017081112235', '0818901234', N'Việt Nam', 'nam37@example.com', N'45 Nguyễn Oanh, Quận Gò Vấp, TP.HCM', N'Hòa Bình'),
('KH038', N'Nguyễn Thị Hậu', '1998-08-08', N'Nữ', '014198445567', '0919012345', N'Việt Nam', 'hau38@example.com', N'77 Phan Đăng Lưu, Quận Phú Nhuận, TP.HCM', N'Sơn La'),
('KH039', N'Phan Văn Quang', '1982-10-10', N'Nam', '012082778890', '0390123456', N'Việt Nam', 'quang39@example.com', N'11 Nguyễn Kiệm, Quận Phú Nhuận, TP.HCM', N'Lai Châu'),
('KH040', N'Trần Thị Minh', '1994-04-04', N'Nữ', '011194990013', '0931234567', N'Việt Nam', 'minh40@example.com', N'99 Nguyễn Thái Học, Quận 1, TP.HCM', N'Điện Biên'),
('KH041', N'Nguyễn Văn Lợi', '1986-03-15', N'Nam', '079086223344', '0912345001', N'Việt Nam', 'loi41@example.com', N'12 Nguyễn Huệ, Quận 1, TP.HCM', N'Hồ Chí Minh'),
('KH042', N'Trần Thị Hòa', '1992-07-20', N'Nữ', '001192334455', '0387654002', N'Việt Nam', 'hoa42@example.com', N'45 Hai Bà Trưng, Quận 3, TP.HCM', N'Hà Nội'),
('KH043', N'Lê Văn Hưng', '1977-11-11', N'Nam', '038077445567', '0701234003', N'Việt Nam', 'hung43@example.com', N'78 Nguyễn Trãi, Quận 5, TP.HCM', N'Thanh Hóa'),
('KH044', N'Phạm Thị Thúy', '2000-01-25', N'Nữ', '079300556678', '0965432004', N'Việt Nam', 'thuy44@example.com', N'90 Lý Thường Kiệt, Quận 10, TP.HCM', N'Hồ Chí Minh'),
('KH045', N'Đỗ Văn Khánh', '1995-09-09', N'Nam', '040095667789', '0856789005', N'Việt Nam', 'khanh45@example.com', N'33 Võ Văn Tần, Quận 10, TP.HCM', N'Nghệ An'),
('KH046', N'Nguyễn Thị Hạnh', '1989-04-22', N'Nữ', '002189778829', '0323456006', N'Việt Nam', 'hanh46@example.com', N'21 Điện Biên Phủ, Quận Bình Thạnh, TP.HCM', N'Hà Giang'),
('KH047', N'Võ Văn Tâm', '1975-06-30', N'Nam', '027075889900', '0523456007', N'Việt Nam', 'tam47@example.com', N'88 Nguyễn Văn Cừ, Quận 5, TP.HCM', N'Bắc Ninh'),
('KH048', N'Nguyễn Thị Vân', '1998-12-05', N'Nữ', '031198990011', '0623456008', N'Việt Nam', 'van48@example.com', N'14 Cách Mạng Tháng 8, Quận 3, TP.HCM', N'Hải Phòng'),
('KH049', N'Phan Văn Dũng', '1982-02-14', N'Nam', '036082112233', '0723456009', N'Việt Nam', 'dung49@example.com', N'55 Nguyễn Văn Linh, Quận 7, TP.HCM', N'Nam Định'),
('KH050', N'Lý Thị Ngọc', '1991-10-20', N'Nữ', '046191223344', '0823456010', N'Việt Nam', 'ngoc50@example.com', N'77 Nguyễn Kiệm, Quận Phú Nhuận, TP.HCM', N'Thừa Thiên Huế'),
('KH051', N'Nguyễn Văn Phúc', '1987-07-11', N'Nam', '025087334456', '0923456011', N'Việt Nam', 'phuc51@example.com', N'19 Nguyễn Đình Chiểu, Quận 3, TP.HCM', N'Phú Thọ'),
('KH052', N'Trần Thị Hồng', '1993-05-03', N'Nữ', '022193445566', '0312345012', N'Việt Nam', 'hong52@example.com', N'66 Nguyễn Văn Cừ, Quận 5, TP.HCM', N'Quảng Ninh'),
('KH053', N'Nguyễn Văn Khải', '1979-09-27', N'Nam', '020079556677', '0412345013', N'Việt Nam', 'khai53@example.com', N'101 Võ Văn Kiệt, Quận 1, TP.HCM', N'Lạng Sơn'),
('KH054', N'Phạm Thị Yến', '1996-08-19', N'Nữ', '033196667788', '0512345014', N'Việt Nam', 'yen54@example.com', N'23 Nguyễn Văn Trỗi, Quận Phú Nhuận, TP.HCM', N'Hưng Yên'),
('KH055', N'Lê Văn Hoàng', '1984-01-07', N'Nam', '019084778899', '0612345015', N'Việt Nam', 'hoang55@example.com', N'12 Nguyễn Văn Linh, Quận 7, TP.HCM', N'Thái Nguyên'),
('KH056', N'Nguyễn Thị Thảo', '1990-04-14', N'Nữ', '015190889900', '0712345016', N'Việt Nam', 'thao56@example.com', N'88 Hoàng Văn Thụ, Quận Tân Bình, TP.HCM', N'Yên Bái'),
('KH057', N'Vũ Văn Hải', '1981-11-23', N'Nam', '017081990011', '0812345017', N'Việt Nam', 'hai57@example.com', N'45 Nguyễn Oanh, Quận Gò Vấp, TP.HCM', N'Hòa Bình'),
('KH058', N'Nguyễn Thị Cúc', '1997-06-09', N'Nữ', '014197112233', '0912345018', N'Việt Nam', 'cuc58@example.com', N'77 Phan Đăng Lưu, Quận Phú Nhuận, TP.HCM', N'Sơn La'),
('KH059', N'Phan Văn Long', '1983-02-28', N'Nam', '012083223344', '0398765019', N'Việt Nam', 'long59@example.com', N'11 Nguyễn Kiệm, Quận Phú Nhuận, TP.HCM', N'Lai Châu'),
('KH060', N'Trần Thị Thu', '1994-09-15', N'Nữ', '011194334455', '0934565020', N'Việt Nam', 'thu60@example.com', N'99 Nguyễn Thái Học, Quận 1, TP.HCM', N'Điện Biên'),
('KH061', N'Nguyễn Văn Lâm', '1986-03-15', N'Nam', '079086334455', '0912345061', N'Việt Nam', 'lam61@example.com', N'12 Nguyễn Huệ, Quận 1, TP.HCM', N'Hồ Chí Minh'),
('KH062', N'Trần Thị Hồng', '1992-07-20', N'Nữ', '001192445566', '0387654062', N'Việt Nam', 'hong62@example.com', N'45 Hai Bà Trưng, Quận 3, TP.HCM', N'Hà Nội'),
('KH063', N'Lê Văn Phú', '1977-11-11', N'Nam', '038077556677', '0701234063', N'Việt Nam', 'phu63@example.com', N'78 Nguyễn Trãi, Quận 5, TP.HCM', N'Thanh Hóa'),
('KH064', N'Phạm Thị Thảo', '2000-01-25', N'Nữ', '079300667788', '0965432064', N'Việt Nam', 'thao64@example.com', N'90 Lý Thường Kiệt, Quận 10, TP.HCM', N'Hồ Chí Minh'),
('KH065', N'Đỗ Văn Minh', '1995-09-09', N'Nam', '040095778899', '0856789065', N'Việt Nam', 'minh65@example.com', N'33 Võ Văn Tần, Quận 10, TP.HCM', N'Nghệ An'),
('KH066', N'Nguyễn Thị Hạnh', '1989-04-22', N'Nữ', '002189889900', '0323456066', N'Việt Nam', 'hanh66@example.com', N'21 Điện Biên Phủ, Quận Bình Thạnh, TP.HCM', N'Hà Giang'),
('KH067', N'Võ Văn Tài', '1975-06-30', N'Nam', '027075990011', '0523456067', N'Việt Nam', 'tai67@example.com', N'88 Nguyễn Văn Cừ, Quận 5, TP.HCM', N'Bắc Ninh'),
('KH068', N'Nguyễn Thị Vân', '1998-12-05', N'Nữ', '031198112233', '0623456068', N'Việt Nam', 'van68@example.com', N'14 Cách Mạng Tháng 8, Quận 3, TP.HCM', N'Hải Phòng'),
('KH069', N'Phan Văn Dũng', '1982-02-14', N'Nam', '036082223344', '0723456069', N'Việt Nam', 'dung69@example.com', N'55 Nguyễn Văn Linh, Quận 7, TP.HCM', N'Nam Định'),
('KH070', N'Lý Thị Ngọc', '1991-10-20', N'Nữ', '046191334455', '0823456070', N'Việt Nam', 'ngoc70@example.com', N'77 Nguyễn Kiệm, Quận Phú Nhuận, TP.HCM', N'Thừa Thiên Huế'),
('KH071', N'Nguyễn Văn Phúc', '1987-07-11', N'Nam', '025087445566', '0923456071', N'Việt Nam', 'phuc71@example.com', N'19 Nguyễn Đình Chiểu, Quận 3, TP.HCM', N'Phú Thọ'),
('KH072', N'Trần Thị Hồng', '1993-05-03', N'Nữ', '022193556677', '0312345072', N'Việt Nam', 'hong72@example.com', N'66 Nguyễn Văn Cừ, Quận 5, TP.HCM', N'Quảng Ninh'),
('KH073', N'Nguyễn Văn Khải', '1979-09-27', N'Nam', '020079667788', '0412345073', N'Việt Nam', 'khai73@example.com', N'101 Võ Văn Kiệt, Quận 1, TP.HCM', N'Lạng Sơn'),
('KH074', N'Phạm Thị Yến', '1996-08-19', N'Nữ', '033196778899', '0512345074', N'Việt Nam', 'yen74@example.com', N'23 Nguyễn Văn Trỗi, Quận Phú Nhuận, TP.HCM', N'Hưng Yên'),
('KH075', N'Lê Văn Hoàng', '1984-01-07', N'Nam', '019084889900', '0612345075', N'Việt Nam', 'hoang75@example.com', N'12 Nguyễn Văn Linh, Quận 7, TP.HCM', N'Thái Nguyên'),
('KH076', N'Nguyễn Thị Thảo', '1990-04-14', N'Nữ', '015190990011', '0712345076', N'Việt Nam', 'thao76@example.com', N'88 Hoàng Văn Thụ, Quận Tân Bình, TP.HCM', N'Yên Bái'),
('KH077', N'Vũ Văn Hải', '1981-11-23', N'Nam', '017081223344', '0812345077', N'Việt Nam', 'hai77@example.com', N'45 Nguyễn Oanh, Quận Gò Vấp, TP.HCM', N'Hòa Bình'),
('KH078', N'Nguyễn Thị Cúc', '1997-06-09', N'Nữ', '014197334455', '0912345078', N'Việt Nam', 'cuc78@example.com', N'77 Phan Đăng Lưu, Quận Phú Nhuận, TP.HCM', N'Sơn La'),
('KH079', N'Phan Văn Long', '1983-02-28', N'Nam', '012083445566', '0398765079', N'Việt Nam', 'long79@example.com', N'11 Nguyễn Kiệm, Quận Phú Nhuận, TP.HCM', N'Lai Châu'),
('KH080', N'Trần Thị Thu', '1994-09-15', N'Nữ', '011194556677', '0934565080', N'Việt Nam', 'thu80@example.com', N'99 Nguyễn Thái Học, Quận 1, TP.HCM', N'Điện Biên'),
('KH081', N'Nguyễn Văn Sơn', '1986-04-10', N'Nam', '079086667788', '0912345081', N'Việt Nam', 'son81@example.com', N'12 Nguyễn Huệ, Quận 1, TP.HCM', N'Hồ Chí Minh'),
('KH082', N'Trần Thị Hương', '1993-09-22', N'Nữ', '001193778899', '0387655082', N'Việt Nam', 'huong82@example.com', N'45 Hai Bà Trưng, Quận 3, TP.HCM', N'Hà Nội'),
('KH083', N'Lê Văn Phát', '1977-12-30', N'Nam', '038077889900', '0701235083', N'Việt Nam', 'phat83@example.com', N'78 Nguyễn Trãi, Quận 5, TP.HCM', N'Thanh Hóa'),
('KH084', N'Phạm Thị Oanh', '2001-06-15', N'Nữ', '079301112233', '0965435084', N'Việt Nam', 'oanh84@example.com', N'90 Lý Thường Kiệt, Quận 10, TP.HCM', N'Hồ Chí Minh'),
('KH085', N'Đỗ Văn Lâm', '1994-11-05', N'Nam', '040094223344', '0856785085', N'Việt Nam', 'lam85@example.com', N'33 Võ Văn Tần, Quận 10, TP.HCM', N'Nghệ An'),
('KH086', N'Nguyễn Thị Vân', '1988-02-19', N'Nữ', '002188334455', '0323455086', N'Việt Nam', 'van86@example.com', N'21 Điện Biên Phủ, Quận Bình Thạnh, TP.HCM', N'Hà Giang'),
('KH087', N'Võ Văn Hậu', '1976-07-07', N'Nam', '027076445566', '0523456087', N'Việt Nam', 'hau87@example.com', N'88 Nguyễn Văn Cừ, Quận 5, TP.HCM', N'Bắc Ninh'),
('KH088', N'Nguyễn Thị Liên', '1999-03-28', N'Nữ', '031199556677', '0623456088', N'Việt Nam', 'lien88@example.com', N'14 Cách Mạng Tháng 8, Quận 3, TP.HCM', N'Hải Phòng'),
('KH089', N'Phan Văn Hòa', '1983-08-14', N'Nam', '036083667788', '0723456089', N'Việt Nam', 'hoa89@example.com', N'55 Nguyễn Văn Linh, Quận 7, TP.HCM', N'Nam Định'),
('KH090', N'Lý Thị Thanh', '1991-01-09', N'Nữ', '046191778899', '0823456090', N'Việt Nam', 'thanh90@example.com', N'77 Nguyễn Kiệm, Quận Phú Nhuận, TP.HCM', N'Thừa Thiên Huế'),
('KH091', N'Nguyễn Văn Tài', '1980-05-20', N'Nam', '025080889900', '0923456091', N'Việt Nam', 'tai91@example.com', N'19 Nguyễn Đình Chiểu, Quận 3, TP.HCM', N'Phú Thọ'),
('KH092', N'Trần Thị Quỳnh', '1995-12-02', N'Nữ', '022195990011', '0312345092', N'Việt Nam', 'quynh92@example.com', N'66 Nguyễn Văn Cừ, Quận 5, TP.HCM', N'Quảng Ninh'),
('KH093', N'Nguyễn Văn Duy', '1979-09-17', N'Nam', '020079112233', '0412345093', N'Việt Nam', 'duy93@example.com', N'101 Võ Văn Kiệt, Quận 1, TP.HCM', N'Lạng Sơn'),
('KH094', N'Phạm Thị Hòa', '1997-07-11', N'Nữ', '033197223344', '0512345094', N'Việt Nam', 'hoa94@example.com', N'23 Nguyễn Văn Trỗi, Quận Phú Nhuận, TP.HCM', N'Hưng Yên'),
('KH095', N'Lê Văn Hùng', '1984-02-25', N'Nam', '019084334455', '0612345095', N'Việt Nam', 'hung95@example.com', N'12 Nguyễn Văn Linh, Quận 7, TP.HCM', N'Thái Nguyên'),
('KH096', N'Nguyễn Thị Hằng', '1990-06-06', N'Nữ', '015190445566', '0712345096', N'Việt Nam', 'hang96@example.com', N'88 Hoàng Văn Thụ, Quận Tân Bình, TP.HCM', N'Yên Bái'),
('KH097', N'Vũ Văn Nam', '1981-03-03', N'Nam', '017081556677', '0812345097', N'Việt Nam', 'nam97@example.com', N'45 Nguyễn Oanh, Quận Gò Vấp, TP.HCM', N'Hòa Bình'),
('KH098', N'Nguyễn Thị Hậu', '1998-08-08', N'Nữ', '014198667788', '0912345098', N'Việt Nam', 'hau98@example.com', N'77 Phan Đăng Lưu, Quận Phú Nhuận, TP.HCM', N'Sơn La'),
('KH099', N'Phan Văn Quang', '1982-10-10', N'Nam', '012082778899', '0398765099', N'Việt Nam', 'quang99@example.com', N'11 Nguyễn Kiệm, Quận Phú Nhuận, TP.HCM', N'Lai Châu'),
('KH100', N'Trần Thị Minh', '1994-04-04', N'Nữ', '011194889900', '0934565100', N'Việt Nam', 'minh100@example.com', N'99 Nguyễn Thái Học, Quận 1, TP.HCM', N'Điện Biên');

--Đơn vị tính
INSERT INTO DONVITINH (maDVT, tenDVT) VALUES
('DVT001', N'Giờ'),
('DVT002', N'Lượt'),
('DVT003', N'Phần'),
('DVT004', N'Combo'),
('DVT005', N'Cái'),
('DVT006', N'Bộ'),
('DVT007', N'Ngày'),
('DVT008', N'Chuyến'),
('DVT009', N'Gói');

-- Loại phòng

INSERT INTO LOAIPHONG (maLoaiPhong, tenLoaiPhong, moTa, giaPhong)
VALUES
('LP001', N'Standard', N'Phòng tiêu chuẩn', 500000),
('LP002', N'Deluxe', N'Phòng cao cấp', 800000),
('LP003', N'Suite', N'Phòng hạng sang', 1200000);


INSERT INTO TRANGTHAIPHONG (maTrangThai, tenTrangThai, moTa)
VALUES
('TT001', N'Sẵn sàng',    N'Phòng trống, có thể nhận khách'),
('TT002', N'Chờ dọn dẹp', N'Phòng vừa trả, cần dọn'),
('TT003', N'Đang sử dụng',N'Khách đang lưu trú trong phòng'),
('TT004', N'Đặt trước',   N'Khách đã đặt phòng nhưng chưa nhận');


-- Trạng thái phiếu đặt phòng

INSERT INTO TrangThaiPhieuDatPhong (maTrangThai, tenTrangThai) VALUES
    ('TTP001', N'Chờ nhận phòng'),
    ('TTP002', N'Đã nhận phòng'),
    ('TTP003', N'Chờ nhận phòng (đã cọc)'),
    ('TTP004', N'Đã hủy'),
	('TTP005', N'Đã trả phòng');


-- Chức vụ
INSERT INTO ChucVu (maChucVu, tenChucVu)
VALUES 
('CV001', N'Quản lý'),
('CV002', N'Lễ tân');


-- Loại Dịch Vụ
INSERT INTO LOAIDICHVU (maLoaiDV, tenLoaiDV) VALUES
('LDV001', N'Ăn uống'),
('LDV002', N'Giặt ủi'),
('LDV003', N'Spa / Massage'),
('LDV004', N'Vận chuyển'),
('LDV005', N'Giải trí'),
('LDV006', N'Khác');




-- Loại khuyến mãi
INSERT INTO LOAIKHUYENMAI (maLoaiKM, tenLoaiKM) VALUES
('LKM001', N'Hóa đơn'),
('LKM002', N'Phòng'),
('LKM003', N'Dịch vụ');




-- Tầng 1
INSERT INTO PHONG (maPhong, soPhong, maLoaiPhong, maTrangThai, tang, hoatDong) VALUES
('P001', '101', 'LP001', 'TT001', 1, 1),
('P002', '102', 'LP001', 'TT001', 1, 1),
('P003', '103', 'LP001', 'TT001', 1, 1),
('P004', '104', 'LP001', 'TT001', 1, 1),
('P005', '105', 'LP001', 'TT001', 1, 1),
('P006', '106', 'LP001', 'TT001', 1, 1),
('P007', '107', 'LP001', 'TT001', 1, 1),
('P008', '108', 'LP001', 'TT001', 1, 1),
('P009', '109', 'LP001', 'TT001', 1, 1),
('P010', '110', 'LP001', 'TT001', 1, 1),
('P011', '111', 'LP001', 'TT001', 1, 1),
('P012', '112', 'LP001', 'TT001', 1, 1),
('P013', '113', 'LP001', 'TT001', 1, 1),
('P014', '114', 'LP001', 'TT001', 1, 1),
('P015', '115', 'LP001', 'TT001', 1, 1),
('P016', '116', 'LP001', 'TT001', 1, 1);


-- Tầng 2
INSERT INTO PHONG (maPhong, soPhong, maLoaiPhong, maTrangThai, tang, hoatDong)
VALUES
('P017', '201', 'LP001', 'TT001', 2, 1),
('P018', '202', 'LP001', 'TT001', 2, 1),
('P019', '203', 'LP001', 'TT001', 2, 1),
('P020', '204', 'LP001', 'TT001', 2, 1),
('P021', '205', 'LP001', 'TT001', 2, 1),
('P022', '206', 'LP001', 'TT001', 2, 1),
('P023', '207', 'LP001', 'TT001', 2, 1),
('P024', '208', 'LP001', 'TT001', 2, 1),
('P025', '209', 'LP001', 'TT001', 2, 1),
('P026', '210', 'LP001', 'TT001', 2, 1),
('P027', '211', 'LP001', 'TT001', 2, 1),
('P028', '212', 'LP001', 'TT001', 2, 1),
('P029', '213', 'LP001', 'TT001', 2, 1),
('P030', '214', 'LP001', 'TT001', 2, 1),
('P031', '215', 'LP001', 'TT001', 2, 1);

-- Tầng 3 (15 phòng: 301 → 315)
INSERT INTO PHONG (maPhong, soPhong, maLoaiPhong, maTrangThai, tang, hoatDong)
VALUES
('P032', '301', 'LP001', 'TT001', 3, 1),
('P033', '302', 'LP001', 'TT001', 3, 1),
('P034', '303', 'LP001', 'TT001', 3, 1),
('P035', '304', 'LP001', 'TT001', 3, 1),
('P036', '305', 'LP001', 'TT001', 3, 1),
('P037', '306', 'LP001', 'TT001', 3, 1),
('P038', '307', 'LP001', 'TT001', 3, 1),
('P039', '308', 'LP001', 'TT001', 3, 1),
('P040', '309', 'LP001', 'TT001', 3, 1),
('P041', '310', 'LP001', 'TT001', 3, 1),
('P042', '311', 'LP001', 'TT001', 3, 1),
('P043', '312', 'LP001', 'TT001', 3, 1),
('P044', '313', 'LP001', 'TT001', 3, 1),
('P045', '314', 'LP001', 'TT001', 3, 1),
('P046', '315', 'LP001', 'TT001', 3, 1);


-- Tầng 4 (15 phòng: 401 → 415)
INSERT INTO PHONG (maPhong, soPhong, maLoaiPhong, maTrangThai, tang, hoatDong)
VALUES
('P047', '401', 'LP001', 'TT001', 4, 1),
('P048', '402', 'LP001', 'TT001', 4, 1),
('P049', '403', 'LP001', 'TT001', 4, 1),
('P050', '404', 'LP001', 'TT001', 4, 1),
('P051', '405', 'LP001', 'TT001', 4, 1),
('P052', '406', 'LP001', 'TT001', 4, 1),
('P053', '407', 'LP001', 'TT001', 4, 1),
('P054', '408', 'LP001', 'TT001', 4, 1),
('P055', '409', 'LP001', 'TT001', 4, 1),
('P056', '410', 'LP001', 'TT001', 4, 1),
('P057', '411', 'LP001', 'TT001', 4, 1),
('P058', '412', 'LP001', 'TT001', 4, 1),
('P059', '413', 'LP001', 'TT001', 4, 1),
('P060', '414', 'LP001', 'TT001', 4, 1),
('P061', '415', 'LP001', 'TT001', 4, 1);

-- Tầng 5 (15 phòng: 501 → 515, giá cao hơn được quản lý qua LOAIPHONG)
INSERT INTO PHONG (maPhong, soPhong, maLoaiPhong, maTrangThai, tang, hoatDong)
VALUES
('P062', '501', 'LP001', 'TT001', 5, 1),
('P063', '502', 'LP001', 'TT001', 5, 1),
('P064', '503', 'LP001', 'TT001', 5, 1),
('P065', '504', 'LP001', 'TT001', 5, 1),
('P066', '505', 'LP001', 'TT001', 5, 1),
('P067', '506', 'LP001', 'TT001', 5, 1),
('P068', '507', 'LP001', 'TT001', 5, 1),
('P069', '508', 'LP001', 'TT001', 5, 1),
('P070', '509', 'LP001', 'TT001', 5, 1),
('P071', '510', 'LP001', 'TT001', 5, 1),
('P072', '511', 'LP001', 'TT001', 5, 1),
('P073', '512', 'LP001', 'TT001', 5, 1),
('P074', '513', 'LP001', 'TT001', 5, 1),
('P075', '514', 'LP001', 'TT001', 5, 1),
('P076', '515', 'LP001', 'TT001', 5, 1);

-- Tầng 6 (15 phòng: 601 → 615)
INSERT INTO PHONG (maPhong, soPhong, maLoaiPhong, maTrangThai, tang, hoatDong)
VALUES
('P077', '601', 'LP001', 'TT001', 6, 1),
('P078', '602', 'LP001', 'TT001', 6, 1),
('P079', '603', 'LP001', 'TT001', 6, 1),
('P080', '604', 'LP001', 'TT001', 6, 1),
('P081', '605', 'LP001', 'TT001', 6, 1),
('P082', '606', 'LP001', 'TT001', 6, 1),
('P083', '607', 'LP001', 'TT001', 6, 1),
('P084', '608', 'LP001', 'TT001', 6, 1),
('P085', '609', 'LP001', 'TT001', 6, 1),
('P086', '610', 'LP001', 'TT001', 6, 1),
('P087', '611', 'LP001', 'TT001', 6, 1),
('P088', '612', 'LP001', 'TT001', 6, 1),
('P089', '613', 'LP001', 'TT001', 6, 1),
('P090', '614', 'LP001', 'TT001', 6, 1),
('P091', '615', 'LP001', 'TT001', 6, 1);


-- Tầng 7 (15 phòng: 701 → 715)
INSERT INTO PHONG (maPhong, soPhong, maLoaiPhong, maTrangThai, tang, hoatDong)
VALUES
('P092', '701', 'LP002', 'TT001', 7, 1),
('P093', '702', 'LP002', 'TT001', 7, 1),
('P094', '703', 'LP002', 'TT001', 7, 1),
('P095', '704', 'LP002', 'TT001', 7, 1),
('P096', '705', 'LP002', 'TT001', 7, 1),
('P097', '706', 'LP002', 'TT001', 7, 1),
('P098', '707', 'LP002', 'TT001', 7, 1),
('P099', '708', 'LP002', 'TT001', 7, 1),
('P100', '709', 'LP002', 'TT001', 7, 1),
('P101', '710', 'LP002', 'TT001', 7, 1),
('P102', '711', 'LP002', 'TT001', 7, 1),
('P103', '712', 'LP002', 'TT001', 7, 1),
('P104', '713', 'LP002', 'TT001', 7, 1),
('P105', '714', 'LP002', 'TT001', 7, 1),
('P106', '715', 'LP002', 'TT001', 7, 1);


-- Tầng 8

INSERT INTO PHONG (maPhong, soPhong, maLoaiPhong, maTrangThai, tang, hoatDong)
VALUES
('P107', '801', 'LP002', 'TT001', 8, 1),
('P108', '802', 'LP002', 'TT001', 8, 1),
('P109', '803', 'LP002', 'TT001', 8, 1),
('P110', '804', 'LP002', 'TT001', 8, 1),
('P111', '805', 'LP002', 'TT001', 8, 1),
('P112', '806', 'LP002', 'TT001', 8, 1),
('P113', '807', 'LP002', 'TT001', 8, 1),
('P114', '808', 'LP002', 'TT001', 8, 1),
('P115', '809', 'LP002', 'TT001', 8, 1),
('P116', '810', 'LP002', 'TT001', 8, 1),
('P117', '811', 'LP002', 'TT001', 8, 1),
('P118', '812', 'LP002', 'TT001', 8, 1),
('P119', '813', 'LP002', 'TT001', 8, 1),
('P120', '814', 'LP002', 'TT001', 8, 1),
('P121', '815', 'LP002', 'TT001', 8, 1);


-- Tầng 9
INSERT INTO PHONG (maPhong, soPhong, maLoaiPhong, maTrangThai, tang, hoatDong)
VALUES
('P122', '901', 'LP002', 'TT001', 9, 1),
('P123', '902', 'LP002', 'TT001', 9, 1),
('P124', '903', 'LP002', 'TT001', 9, 1),
('P125', '904', 'LP002', 'TT001', 9, 1),
('P126', '905', 'LP002', 'TT001', 9, 1),
('P127', '906', 'LP002', 'TT001', 9, 1),
('P128', '907', 'LP002', 'TT001', 9, 1),
('P129', '908', 'LP002', 'TT001', 9, 1),
('P130', '909', 'LP002', 'TT001', 9, 1),
('P131', '910', 'LP002', 'TT001', 9, 1),
('P132', '911', 'LP002', 'TT001', 9, 1),
('P133', '912', 'LP002', 'TT001', 9, 1),
('P134', '913', 'LP002', 'TT001', 9, 1),
('P135', '914', 'LP002', 'TT001', 9, 1),
('P136', '915', 'LP002', 'TT001', 9, 1);


-- Tầng 10

INSERT INTO PHONG (maPhong, soPhong, maLoaiPhong, maTrangThai, tang, hoatDong)
VALUES
('P137', '1001', 'LP003', 'TT001', 10, 1),
('P138', '1002', 'LP003', 'TT001', 10, 1),
('P139', '1003', 'LP003', 'TT001', 10, 1),
('P140', '1004', 'LP003', 'TT001', 10, 1),
('P141', '1005', 'LP003', 'TT001', 10, 1),
('P142', '1006', 'LP003', 'TT001', 10, 1),
('P143', '1007', 'LP003', 'TT001', 10, 1),
('P144', '1008', 'LP003', 'TT001', 10, 1),
('P145', '1009', 'LP003', 'TT001', 10, 1),
('P146', '1010', 'LP003', 'TT001', 10, 1),
('P147', '1011', 'LP003', 'TT001', 10, 1),
('P148', '1012', 'LP003', 'TT001', 10, 1),
('P149', '1013', 'LP003', 'TT001', 10, 1),
('P150', '1014', 'LP003', 'TT001', 10, 1),
('P151', '1015', 'LP003', 'TT001', 10, 1);



-- NHÂN VIÊN
INSERT INTO NHANVIEN (
    maNV, hoTen, ngaySinh, gioiTinh, soDienThoai, soCCCD, maChucVu, 
    tenDangNhap, matKhau, diaChi, queQuan, luong, trangThai
) VALUES

('NV001', N'Nguyễn Văn Quản', '1980-05-12', N'Nam', '0912345001', '001080800123', 'CV001', 'quanly1', 'pass001', N'12 Nguyễn Trãi, Hà Nội', N'Hà Nội', 25000000, 1),
('NV002', N'Trần Thị Hạnh', '1985-07-20', N'Nữ', '0912345002', '079185850456', 'CV001', 'quanly2', 'pass002', N'45 Lê Lợi, TP.HCM', N'TP.HCM', 24000000, 1),

-- Lễ tân
('NV003', N'Lê Văn Bình', '1990-03-15', N'Nam', '0912345003', '048090900321', 'CV002', 'letan1', 'pass003', N'32 Nguyễn Văn Linh, Đà Nẵng', N'Đà Nẵng', 10000000, 1),
('NV004', N'Phạm Thị Hoa', '1992-09-10', N'Nữ', '0912345004', '001192920654', 'CV002', 'letan2', 'pass004', N'123 Giải Phóng, Hà Nội', N'Hà Nội', 10000000, 1),
('NV005', N'Nguyễn Văn Hùng', '1995-11-25', N'Nam', '0912345005', '079095950987', 'CV002', 'letan3', 'pass005', N'56 Lê Duẩn, TP.HCM', N'TP.HCM', 9500000, 1),
('NV006', N'Đỗ Thị Mai', '1993-04-18', N'Nữ', '0912345006', '048193930842', 'CV002', 'letan4', 'pass006', N'21 Nguyễn Tri Phương, Đà Nẵng', N'Đà Nẵng', 9500000, 1),
('NV007', N'Vũ Văn Nam', '1996-06-30', N'Nam', '0912345007', '001096960512', 'CV002', 'letan5', 'pass007', N'89 Trần Duy Hưng, Hà Nội', N'Hà Nội', 9000000, 1),
('NV008', N'Nguyễn Thị Lan', '1997-08-22', N'Nữ', '0912345008', '079197970345', 'CV002', 'letan6', 'pass008', N'22 Lý Tự Trọng, TP.HCM', N'TP.HCM', 9000000, 1),
('NV009', N'Phan Văn Dũng', '1988-12-05', N'Nam', '0912345009', '048088880754', 'CV002', 'letan7', 'pass009', N'77 Nguyễn Văn Linh, Đà Nẵng', N'Đà Nẵng', 8500000, 1),
('NV010', N'Lý Thị Ngọc', '1994-02-14', N'Nữ', '0912345010', '001194940671', 'CV002', 'letan8', 'pass010', N'90 Hoàng Hoa Thám, Hà Nội', N'Hà Nội', 8500000, 1);

-- PHIẾU ĐẶT PHÒNG
INSERT INTO PhieuDatPhong (maDatPhong, maKH, maNV, ngayXuatPhieu, maTrangThai, ghiChu)
VALUES
('DP001','KH001','NV003','2024-01-05 09:15:00','TTP002',null),
('DP002','KH002','NV004','2024-02-12 14:30:00','TTP002',null),
('DP003','KH003','NV005','2024-03-08 10:45:00','TTP002',null),
('DP004','KH004','NV006','2024-01-25 16:20:00','TTP002',null),
('DP005','KH005','NV007','2024-04-14 08:10:00','TTP002',null),
('DP006','KH006','NV008','2024-02-20 11:55:00','TTP002',null),
('DP007','KH007','NV009','2024-05-03 13:40:00','TTP002',null),
('DP008','KH008','NV010','2024-03-17 15:25:00','TTP002',null),
('DP009','KH009','NV003','2024-06-01 17:05:00','TTP002',null),
('DP010','KH010','NV004','2024-02-28 19:50:00','TTP002',null),

('DP011','KH011','NV005','2024-04-09 07:35:00','TTP002',null),
('DP012','KH012','NV006','2024-01-18 09:00:00','TTP002',null),
('DP013','KH013','NV007','2024-05-22 11:20:00','TTP002',null),
('DP014','KH014','NV008','2024-03-11 14:15:00','TTP002',null),
('DP015','KH015','NV009','2024-06-15 16:45:00','TTP002',null),
('DP016','KH016','NV010','2024-02-07 18:30:00','TTP002',null),
('DP017','KH017','NV003','2024-04-30 20:10:00','TTP002',null),
('DP018','KH018','NV004','2024-01-29 08:25:00','TTP002',null),
('DP019','KH019','NV005','2024-05-10 10:50:00','TTP002',null),
('DP020','KH020','NV006','2024-03-25 12:40:00','TTP002',null),

('DP021','KH021','NV007','2024-01-14 15:05:00','TTP002',null),
('DP022','KH022','NV008','2024-04-02 17:30:00','TTP002',null),
('DP023','KH023','NV009','2024-02-19 19:15:00','TTP002',null),
('DP024','KH024','NV010','2024-05-27 21:00:00','TTP002',null),
('DP025','KH025','NV003','2024-03-06 09:15:00','TTP002',null),
('DP026','KH026','NV004','2024-06-12 14:30:00','TTP002',null),
('DP027','KH027','NV005','2024-01-21 10:45:00','TTP002',null),
('DP028','KH028','NV006','2024-04-18 16:20:00','TTP002',null),
('DP029','KH029','NV007','2024-02-09 08:10:00','TTP002',null),
('DP030','KH030','NV008','2024-05-05 11:55:00','TTP002',null),

('DP031','KH031','NV009','2024-03-14 13:40:00','TTP002',null),
('DP032','KH032','NV010','2024-06-20 15:25:00','TTP002',null),
('DP033','KH033','NV003','2024-01-10 17:05:00','TTP002',null),
('DP034','KH034','NV004','2024-04-25 19:50:00','TTP002',null),
('DP035','KH035','NV005','2024-02-15 07:35:00','TTP002',null),
('DP036','KH036','NV006','2024-05-30 09:00:00','TTP002',null),
('DP037','KH037','NV007','2024-03-19 11:20:00','TTP002',null),
('DP038','KH038','NV008','2024-06-08 14:15:00','TTP002',null),
('DP039','KH039','NV009','2024-01-27 16:45:00','TTP002',null),
('DP040','KH040','NV010','2024-04-12 18:30:00','TTP002',null),

('DP041','KH041','NV003','2024-02-05 20:10:00','TTP002',null),
('DP042','KH042','NV004','2024-05-18 08:25:00','TTP002',null),
('DP043','KH043','NV005','2024-03-02 10:50:00','TTP002',null),
('DP044','KH044','NV006','2024-06-25 12:40:00','TTP002',null),
('DP045','KH045','NV007','2024-01-16 15:05:00','TTP002',null),
('DP046','KH046','NV008','2024-04-07 17:30:00','TTP002',null),
('DP047','KH047','NV009','2024-02-22 19:15:00','TTP002',null),
('DP048','KH048','NV010','2024-05-09 21:00:00','TTP002',null),
('DP049','KH049','NV003','2024-03-28 09:45:00','TTP002',null),
('DP050','KH050','NV004','2024-06-14 13:20:00','TTP002',null),

('DP051','KH051','NV005','2024-01-08 15:55:00','TTP002',NULL),
('DP052','KH052','NV006','2024-04-20 18:40:00','TTP002',NULL),
('DP053','KH053','NV007','2024-02-11 20:25:00','TTP002',NULL),
('DP054','KH054','NV008','2024-05-01 08:10:00','TTP002',NULL),
('DP055','KH055','NV009','2024-03-23 10:35:00','TTP002',NULL),
('DP056','KH056','NV010','2024-06-05 12:50:00','TTP002',NULL),
('DP057','KH057','NV003','2024-01-30 14:15:00','TTP002',NULL),
('DP058','KH058','NV004','2024-04-16 16:40:00','TTP002',NULL),
('DP059','KH059','NV005','2024-02-27 18:55:00','TTP002',NULL),
('DP060','KH060','NV006','2024-05-21 20:20:00','TTP002',NULL),
('DP061','KH061','NV007','2024-03-09 09:05:00','TTP002',NULL),
('DP062','KH062','NV008','2024-06-18 11:30:00','TTP002',NULL),
('DP063','KH063','NV009','2024-01-12 13:45:00','TTP002',NULL),
('DP064','KH064','NV010','2024-04-28 15:10:00','TTP002',NULL),
('DP065','KH065','NV003','2024-02-03 17:25:00','TTP002',NULL),
('DP066','KH066','NV004','2024-05-13 19:40:00','TTP002',NULL),
('DP067','KH067','NV005','2024-03-05 21:55:00','TTP002',NULL),
('DP068','KH068','NV006','2024-06-23 08:20:00','TTP002',NULL),
('DP069','KH069','NV007','2024-01-19 10:35:00','TTP002',NULL),
('DP070','KH070','NV008','2024-04-04 12:50:00','TTP002',NULL),
('DP071','KH071','NV009','2024-02-25 14:15:00','TTP002',NULL),
('DP072','KH072','NV010','2024-05-16 16:30:00','TTP002',NULL),
('DP073','KH073','NV003','2024-03-12 18:45:00','TTP002',NULL),
('DP074','KH074','NV004','2024-06-09 20:00:00','TTP002',NULL),
('DP075','KH075','NV005','2024-01-23 09:10:00','TTP002',NULL),
('DP076','KH076','NV006','2024-04-14 11:25:00','TTP002',NULL),
('DP077','KH077','NV007','2024-02-08 13:40:00','TTP002',NULL),
('DP078','KH078','NV008','2024-05-06 15:55:00','TTP002',NULL),
('DP079','KH079','NV009','2024-03-27 18:10:00','TTP002',NULL),
('DP080','KH080','NV010','2024-06-19 20:25:00','TTP002',NULL),
('DP081','KH081','NV003','2024-01-07 08:15:00','TTP002',NULL),
('DP082','KH082','NV004','2024-04-22 10:30:00','TTP002',NULL),
('DP083','KH083','NV005','2024-02-13 12:45:00','TTP002',NULL),
('DP084','KH084','NV006','2024-05-25 14:00:00','TTP002',NULL),
('DP085','KH085','NV007','2024-03-04 16:15:00','TTP002',NULL),
('DP086','KH086','NV008','2024-06-11 18:30:00','TTP002',NULL),
('DP087','KH087','NV009','2024-01-28 20:45:00','TTP002',NULL),
('DP088','KH088','NV010','2024-04-08 09:00:00','TTP002',NULL),
('DP089','KH089','NV003','2024-02-17 11:15:00','TTP002',NULL),
('DP090','KH090','NV004','2024-05-29 13:30:00','TTP002',NULL),
('DP091','KH091','NV005','2024-03-15 15:45:00','TTP002',NULL),
('DP092','KH092','NV006','2024-06-07 18:00:00','TTP002',NULL),
('DP093','KH093','NV007','2024-01-20 20:15:00','TTP002',NULL),
('DP094','KH094','NV008','2024-04-03 08:20:00','TTP002',NULL),
('DP095','KH095','NV009','2024-02-26 10:35:00','TTP002',NULL),
('DP096','KH096','NV010','2024-05-11 12:50:00','TTP002',NULL),
('DP097','KH097','NV003','2024-03-21 15:05:00','TTP002',NULL),
('DP098','KH098','NV004','2024-06-13 17:20:00','TTP002',NULL),
('DP099','KH099','NV005','2024-01-09 19:35:00','TTP002',NULL),
('DP100','KH100','NV006','2024-04-27 21:50:00','TTP002',NULL),
('DP101','KH001','NV007','2024-02-06 09:15:00','TTP002',NULL),
('DP102','KH002','NV008','2024-05-17 14:30:00','TTP002',NULL),
('DP103','KH003','NV009','2024-03-01 10:45:00','TTP002',NULL),
('DP104','KH004','NV010','2024-06-24 16:20:00','TTP002',NULL),
('DP105','KH005','NV003','2024-01-13 08:10:00','TTP002',NULL),
('DP106','KH006','NV004','2024-04-10 11:55:00','TTP002',NULL),
('DP107','KH007','NV005','2024-02-21 13:40:00','TTP002',NULL),
('DP108','KH008','NV006','2024-05-08 15:25:00','TTP002',NULL),
('DP109','KH009','NV007','2024-03-07 17:05:00','TTP002',NULL),
('DP110','KH010','NV008','2024-06-02 19:50:00','TTP002',NULL),
('DP111','KH011','NV009','2024-01-26 07:35:00','TTP002',NULL),
('DP112','KH012','NV010','2024-04-15 09:00:00','TTP002',NULL),
('DP113','KH013','NV003','2024-02-18 11:20:00','TTP002',NULL),
('DP114','KH014','NV004','2024-05-28 14:15:00','TTP002',NULL),
('DP115','KH015','NV005','2024-03-22 16:45:00','TTP002',NULL),
('DP116','KH016','NV006','2024-06-06 18:30:00','TTP002',NULL),
('DP117','KH017','NV007','2024-01-17 20:10:00','TTP002',NULL),
('DP118','KH018','NV008','2024-04-19 08:25:00','TTP002',NULL),
('DP119','KH019','NV009','2024-02-24 10:50:00','TTP002',NULL),
('DP120','KH020','NV010','2024-05-12 12:40:00','TTP002',NULL),
('DP121','KH021','NV003','2024-03-10 15:05:00','TTP002',NULL),
('DP122','KH022','NV004','2024-06-21 17:30:00','TTP002',NULL),
('DP123','KH023','NV005','2024-01-11 19:15:00','TTP002',NULL),
('DP124','KH024','NV006','2024-04-26 21:00:00','TTP002',NULL),
('DP125','KH025','NV007','2024-02-16 09:45:00','TTP002',NULL),
('DP126','KH026','NV008','2024-05-04 13:20:00','TTP002',NULL),
('DP127','KH027','NV009','2024-03-20 15:55:00','TTP002',NULL),
('DP128','KH028','NV010','2024-06-17 18:40:00','TTP002',NULL),
('DP129','KH029','NV003','2024-01-22 20:25:00','TTP002',NULL),
('DP130','KH030','NV004','2024-04-06 08:10:00','TTP002',NULL),
('DP131','KH031','NV005','2024-02-28 10:35:00','TTP002',NULL),
('DP132','KH032','NV006','2024-05-19 12:50:00','TTP002',NULL),
('DP133','KH033','NV007','2024-03-03 15:05:00','TTP002',NULL),
('DP134','KH034','NV008','2024-06-10 17:20:00','TTP002',NULL),
('DP135','KH035','NV009','2024-01-31 19:35:00','TTP002',NULL),
('DP136','KH036','NV010','2024-04-13 21:50:00','TTP002',NULL),
('DP137','KH037','NV003','2024-02-04 09:10:00','TTP002',NULL),
('DP138','KH038','NV004','2024-05-23 11:25:00','TTP002',NULL),
('DP139','KH039','NV005','2024-03-16 13:40:00','TTP002',NULL),
('DP140','KH040','NV006','2024-06-27 15:55:00','TTP002',NULL),
('DP141','KH041','NV007','2024-01-15 18:10:00','TTP002',NULL),
('DP142','KH042','NV008','2024-04-01 20:25:00','TTP002',NULL),
('DP143','KH043','NV009','2024-02-12 08:15:00','TTP002',NULL),
('DP144','KH044','NV010','2024-05-26 10:30:00','TTP002',NULL),
('DP145','KH045','NV003','2024-03-08 12:45:00','TTP002',NULL),
('DP146','KH046','NV004','2024-06-04 14:00:00','TTP002',NULL),
('DP147','KH047','NV005','2024-01-19 16:15:00','TTP002',NULL),
('DP148','KH048','NV006','2024-04-21 18:30:00','TTP002',NULL),
('DP149','KH049','NV007','2024-02-07 20:45:00','TTP002',NULL),
('DP150','KH050','NV008','2024-05-15 09:00:00','TTP002',NULL),
('DP151','KH051','NV009','2024-03-29 11:15:00','TTP002',NULL),
('DP152','KH052','NV010','2024-06-16 13:30:00','TTP002',NULL),
('DP153','KH053','NV003','2024-01-24 15:45:00','TTP002',NULL),
('DP154','KH054','NV004','2024-04-09 18:00:00','TTP002',NULL),
('DP155','KH055','NV005','2024-02-20 20:15:00','TTP002',NULL),
('DP156','KH056','NV006','2024-05-07 08:20:00','TTP002',NULL),
('DP157','KH057','NV007','2024-03-18 10:35:00','TTP002',NULL),
('DP158','KH058','NV008','2024-06-11 12:50:00','TTP002',NULL),
('DP159','KH059','NV009','2024-01-27 15:05:00','TTP002',NULL),
('DP160','KH060','NV010','2024-04-17 17:20:00','TTP002',NULL),
('DP161','KH061','NV003','2024-02-02 19:35:00','TTP002',NULL),
('DP162','KH062','NV004','2024-05-20 21:50:00','TTP002',NULL),
('DP163','KH063','NV005','2024-03-06 09:10:00','TTP002',NULL),
('DP164','KH064','NV006','2024-06-22 11:25:00','TTP002',NULL),
('DP165','KH065','NV007','2024-01-09 13:40:00','TTP002',NULL),
('DP166','KH066','NV008','2024-04-24 15:55:00','TTP002',NULL),
('DP167','KH067','NV009','2024-02-14 18:10:00','TTP002',NULL),
('DP168','KH068','NV010','2024-05-30 20:25:00','TTP002',NULL),
('DP169','KH069','NV003','2024-03-25 08:15:00','TTP002',NULL),
('DP170','KH070','NV004','2024-06-08 10:30:00','TTP002',NULL),
('DP171','KH071','NV005','2024-01-28 12:45:00','TTP002',NULL),
('DP172','KH072','NV006','2024-04-05 14:00:00','TTP002',NULL),
('DP173','KH073','NV007','2024-02-23 16:15:00','TTP002',NULL),
('DP174','KH074','NV008','2024-05-18 18:30:00','TTP002',NULL),
('DP175','KH075','NV009','2024-03-13 20:45:00','TTP002',NULL),
('DP176','KH076','NV010','2024-06-03 09:00:00','TTP002',NULL),
('DP177','KH077','NV003','2024-01-30 11:15:00','TTP002',NULL),
('DP178','KH078','NV004','2024-04-27 13:30:00','TTP002',NULL),
('DP179','KH079','NV005','2024-02-19 15:45:00','TTP002',NULL),
('DP180','KH080','NV006','2024-05-14 18:00:00','TTP002',NULL);




-- CHI TIẾT PHIẾU ĐẶT PHÒNG
INSERT INTO CHITIETPHIEUDATPHONG VALUES
('DP001','P001','2024-01-05 14:00:00','2024-01-07 12:00:00'),
('DP002','P002','2024-02-12 14:00:00','2024-02-14 12:00:00'),
('DP003','P003','2024-03-08 14:00:00','2024-03-10 12:00:00'),
('DP004','P004','2024-01-25 14:00:00','2024-01-27 12:00:00'),
('DP005','P005','2024-04-14 14:00:00','2024-04-16 12:00:00'),
('DP006','P006','2024-02-20 14:00:00','2024-02-22 12:00:00'),
('DP007','P007','2024-05-03 14:00:00','2024-05-05 12:00:00'),
('DP008','P008','2024-03-17 14:00:00','2024-03-19 12:00:00'),
('DP009','P009','2024-06-01 14:00:00','2024-06-03 12:00:00'),
('DP010','P010','2024-02-28 14:00:00','2024-03-01 12:00:00'),

-- DP011 có 2 phòng
('DP011','P011','2024-04-09 14:00:00','2024-04-11 12:00:00'),
('DP011','P012','2024-04-09 14:00:00','2024-04-11 12:00:00'),

('DP012','P013','2024-01-18 14:00:00','2024-01-20 12:00:00'),
('DP013','P014','2024-05-22 14:00:00','2024-05-24 12:00:00'),
('DP014','P015','2024-03-11 14:00:00','2024-03-13 12:00:00'),
('DP015','P016','2024-06-15 14:00:00','2024-06-17 12:00:00'),
('DP016','P017','2024-02-07 14:00:00','2024-02-09 12:00:00'),
('DP017','P018','2024-04-30 14:00:00','2024-05-02 12:00:00'),
('DP018','P019','2024-01-29 14:00:00','2024-01-31 12:00:00'),
('DP019','P020','2024-05-10 14:00:00','2024-05-12 12:00:00'),


('DP020','P021','2024-03-25 14:00:00','2024-03-27 12:00:00'),
('DP021','P022','2024-01-14 14:00:00','2024-01-16 12:00:00'),
('DP022','P023','2024-04-02 14:00:00','2024-04-04 12:00:00'),
('DP023','P024','2024-02-19 14:00:00','2024-02-21 12:00:00'),
('DP024','P025','2024-05-27 14:00:00','2024-05-29 12:00:00'),
('DP025','P026','2024-03-06 14:00:00','2024-03-08 12:00:00'),
('DP026','P027','2024-06-12 14:00:00','2024-06-14 12:00:00'),
('DP027','P028','2024-01-21 14:00:00','2024-01-23 12:00:00'),
('DP028','P029','2024-04-18 14:00:00','2024-04-20 12:00:00'),
('DP029','P030','2024-02-09 14:00:00','2024-02-11 12:00:00'),

('DP030','P031','2024-05-05 14:00:00','2024-05-07 12:00:00'),
('DP031','P032','2024-03-14 14:00:00','2024-03-16 12:00:00'),
('DP032','P033','2024-06-20 14:00:00','2024-06-22 12:00:00'),
('DP033','P034','2024-01-10 14:00:00','2024-01-12 12:00:00'),
('DP034','P035','2024-04-25 14:00:00','2024-04-27 12:00:00'),
('DP035','P036','2024-02-15 14:00:00','2024-02-17 12:00:00'),
('DP036','P037','2024-05-30 14:00:00','2024-06-01 12:00:00'),
('DP037','P038','2024-03-19 14:00:00','2024-03-21 12:00:00'),
('DP038','P039','2024-06-08 14:00:00','2024-06-10 12:00:00'),
('DP039','P040','2024-01-27 14:00:00','2024-01-29 12:00:00'),

('DP040','P041','2024-04-12 14:00:00','2024-04-14 12:00:00'),
('DP041','P042','2024-02-05 14:00:00','2024-02-07 12:00:00'),
('DP042','P043','2024-05-18 14:00:00','2024-05-20 12:00:00'),
('DP043','P044','2024-03-02 14:00:00','2024-03-04 12:00:00'),
('DP044','P045','2024-06-25 14:00:00','2024-06-27 12:00:00'),
('DP045','P046','2024-01-16 14:00:00','2024-01-18 12:00:00'),
('DP046','P047','2024-04-07 14:00:00','2024-04-09 12:00:00'),
('DP047','P048','2024-02-22 14:00:00','2024-02-24 12:00:00'),
('DP048','P049','2024-05-09 14:00:00','2024-05-11 12:00:00'),
('DP049','P050','2024-03-28 14:00:00','2024-03-30 12:00:00'),

('DP050','P001','2024-06-14 14:00:00','2024-06-16 12:00:00'),
('DP051','P002','2024-01-08 14:00:00','2024-01-10 12:00:00'),
('DP052','P003','2024-04-20 14:00:00','2024-04-22 12:00:00'),
('DP053','P004','2024-02-11 14:00:00','2024-02-13 12:00:00'),
('DP054','P005','2024-05-01 14:00:00','2024-05-03 12:00:00'),
('DP055','P006','2024-03-23 14:00:00','2024-03-25 12:00:00'),
('DP056','P007','2024-06-05 14:00:00','2024-06-07 12:00:00'),
('DP057','P008','2024-01-30 14:00:00','2024-02-01 12:00:00'),
('DP058','P009','2024-04-16 14:00:00','2024-04-18 12:00:00'),
('DP059','P010','2024-02-27 14:00:00','2024-02-29 12:00:00'),

('DP060','P011','2024-05-21 14:00:00','2024-05-23 12:00:00'),
('DP061','P012','2024-03-09 14:00:00','2024-03-11 12:00:00'),
('DP062','P013','2024-06-18 14:00:00','2024-06-20 12:00:00'),
('DP063','P014','2024-01-12 14:00:00','2024-01-14 12:00:00'),
('DP064','P015','2024-04-28 14:00:00','2024-04-30 12:00:00'),
('DP065','P016','2024-02-03 14:00:00','2024-02-05 12:00:00'),
('DP066','P017','2024-05-13 14:00:00','2024-05-15 12:00:00'),
('DP067','P018','2024-03-05 14:00:00','2024-03-07 12:00:00'),
('DP068','P019','2024-06-23 14:00:00','2024-06-25 12:00:00'),
('DP069','P020','2024-01-19 14:00:00','2024-01-21 12:00:00'),

('DP070','P021','2024-04-04 14:00:00','2024-04-06 12:00:00'),
('DP071','P022','2024-02-25 14:00:00','2024-02-27 12:00:00'),
('DP072','P023','2024-05-16 14:00:00','2024-05-18 12:00:00'),
('DP073','P024','2024-03-12 14:00:00','2024-03-14 12:00:00'),
('DP074','P025','2024-06-09 14:00:00','2024-06-11 12:00:00'),
('DP075','P026','2024-01-23 14:00:00','2024-01-25 12:00:00'),
('DP076','P027','2024-04-14 14:00:00','2024-04-16 12:00:00'),
('DP077','P028','2024-02-08 14:00:00','2024-02-10 12:00:00'),
('DP078','P029','2024-05-06 14:00:00','2024-05-08 12:00:00'),
('DP079','P030','2024-03-27 14:00:00','2024-03-29 12:00:00'),

('DP080','P031','2024-06-19 14:00:00','2024-06-21 12:00:00'),
('DP081','P032','2024-01-07 14:00:00','2024-01-09 12:00:00'),
('DP082','P033','2024-04-22 14:00:00','2024-04-24 12:00:00'),
('DP083','P034','2024-02-13 14:00:00','2024-02-15 12:00:00'),
('DP084','P035','2024-05-25 14:00:00','2024-05-27 12:00:00'),
('DP085','P036','2024-03-04 14:00:00','2024-03-06 12:00:00'),
('DP086','P037','2024-06-11 14:00:00','2024-06-13 12:00:00'),
('DP087','P038','2024-01-28 14:00:00','2024-01-30 12:00:00'),
('DP088','P039','2024-04-08 14:00:00','2024-04-10 12:00:00'),
('DP089','P040','2024-02-17 14:00:00','2024-02-19 12:00:00'),

('DP090','P041','2024-05-29 14:00:00','2024-05-31 12:00:00'),
('DP090','P042','2024-05-29 14:00:00','2024-05-31 12:00:00'),

('DP091','P043','2024-03-15 14:00:00','2024-03-17 12:00:00'),
('DP092','P044','2024-06-07 14:00:00','2024-06-09 12:00:00'),
('DP093','P045','2024-01-20 14:00:00','2024-01-22 12:00:00'),
('DP093','P046','2024-01-20 14:00:00','2024-01-22 12:00:00'),
('DP093','P047','2024-01-20 14:00:00','2024-01-22 12:00:00'),

('DP094','P048','2024-04-03 14:00:00','2024-04-05 12:00:00'),
('DP095','P049','2024-02-26 14:00:00','2024-02-28 12:00:00'),
('DP096','P050','2024-05-11 14:00:00','2024-05-13 12:00:00'),
('DP097','P001','2024-03-21 14:00:00','2024-03-23 12:00:00'),
('DP098','P002','2024-06-13 14:00:00','2024-06-15 12:00:00'),

('DP099','P003','2024-01-09 14:00:00','2024-01-11 12:00:00'),
('DP099','P004','2024-01-09 14:00:00','2024-01-11 12:00:00'),
('DP100','P005','2024-04-27 14:00:00','2024-04-29 12:00:00'),
('DP101','P006','2024-02-08 14:00:00','2024-02-10 12:00:00'),
('DP101','P007','2024-02-08 14:00:00','2024-02-10 12:00:00'),

('DP102','P008','2024-05-19 14:00:00','2024-05-21 12:00:00'),
('DP103','P009','2024-03-03 14:00:00','2024-03-05 12:00:00'),

-- DP104 có 3 phòng
('DP104','P010','2024-06-26 14:00:00','2024-06-28 12:00:00'),
('DP104','P011','2024-06-26 14:00:00','2024-06-28 12:00:00'),
('DP104','P012','2024-06-26 14:00:00','2024-06-28 12:00:00'),

('DP105','P013','2024-01-15 14:00:00','2024-01-17 12:00:00'),
('DP106','P014','2024-04-12 14:00:00','2024-04-14 12:00:00'),
('DP107','P015','2024-02-23 14:00:00','2024-02-25 12:00:00'),
('DP108','P016','2024-05-09 14:00:00','2024-05-11 12:00:00'),
('DP109','P017','2024-03-07 14:00:00','2024-03-09 12:00:00'),
('DP110','P018','2024-06-02 14:00:00','2024-06-04 12:00:00'),
('DP111','P019','2024-01-26 14:00:00','2024-01-28 12:00:00'),
('DP112','P020','2024-04-15 14:00:00','2024-04-17 12:00:00'),

-- DP113 có 2 phòng
('DP113','P021','2024-02-18 14:00:00','2024-02-20 12:00:00'),
('DP113','P022','2024-02-18 14:00:00','2024-02-20 12:00:00'),

('DP114','P023','2024-05-28 14:00:00','2024-05-30 12:00:00'),
('DP115','P024','2024-03-22 14:00:00','2024-03-24 12:00:00'),
('DP116','P025','2024-06-06 14:00:00','2024-06-08 12:00:00'),
('DP117','P026','2024-01-17 14:00:00','2024-01-19 12:00:00'),
('DP118','P027','2024-04-19 14:00:00','2024-04-21 12:00:00'),
('DP119','P028','2024-02-24 14:00:00','2024-02-26 12:00:00'),
('DP120','P029','2024-05-12 14:00:00','2024-05-14 12:00:00'),

('DP121','P030','2024-03-12 14:00:00','2024-03-14 12:00:00'),
('DP122','P031','2024-06-23 14:00:00','2024-06-25 12:00:00'),
('DP123','P032','2024-01-13 14:00:00','2024-01-15 12:00:00'),

-- DP124 có 2 phòng
('DP124','P033','2024-05-01 14:00:00','2024-05-03 12:00:00'),
('DP124','P034','2024-05-01 14:00:00','2024-05-03 12:00:00'),

('DP125','P035','2024-02-18 14:00:00','2024-02-20 12:00:00'),
('DP126','P036','2024-05-06 14:00:00','2024-05-08 12:00:00'),
('DP127','P037','2024-03-22 14:00:00','2024-03-24 12:00:00'),
('DP128','P038','2024-06-19 14:00:00','2024-06-21 12:00:00'),
('DP129','P039','2024-01-24 14:00:00','2024-01-26 12:00:00'),
('DP130','P040','2024-04-08 14:00:00','2024-04-10 12:00:00'),
('DP131','P041','2024-03-01 14:00:00','2024-03-03 12:00:00'),
('DP132','P042','2024-05-21 14:00:00','2024-05-23 12:00:00'),
('DP133','P043','2024-03-05 14:00:00','2024-03-07 12:00:00'),
('DP134','P044','2024-06-12 14:00:00','2024-06-14 12:00:00'),

-- DP135 có 3 phòng
('DP135','P045','2024-02-01 14:00:00','2024-02-03 12:00:00'),
('DP135','P046','2024-02-01 14:00:00','2024-02-03 12:00:00'),
('DP135','P047','2024-02-01 14:00:00','2024-02-03 12:00:00'),

('DP136','P048','2024-04-15 14:00:00','2024-04-17 12:00:00'),
('DP137','P049','2024-02-06 14:00:00','2024-02-08 12:00:00'),
('DP138','P050','2024-05-25 14:00:00','2024-05-27 12:00:00'),
('DP139','P001','2024-03-18 14:00:00','2024-03-20 12:00:00'),
('DP140','P002','2024-06-29 14:00:00','2024-07-01 12:00:00'),
('DP141','P003','2024-01-17 14:00:00','2024-01-19 12:00:00'),
('DP142','P004','2024-04-03 14:00:00','2024-04-05 12:00:00'),
('DP143','P005','2024-02-14 14:00:00','2024-02-16 12:00:00'),
('DP144','P006','2024-05-30 14:00:00','2024-06-01 12:00:00'),
('DP145','P007','2024-03-10 14:00:00','2024-03-12 12:00:00'),
('DP146','P008','2024-06-05 14:00:00','2024-06-07 12:00:00'),

-- DP147 có 2 phòng
('DP147','P009','2024-01-21 14:00:00','2024-01-23 12:00:00'),
('DP147','P010','2024-01-21 14:00:00','2024-01-23 12:00:00'),

('DP148','P011','2024-04-23 14:00:00','2024-04-25 12:00:00'),
('DP149','P012','2024-02-09 14:00:00','2024-02-11 12:00:00'),
('DP150','P013','2024-05-17 14:00:00','2024-05-19 12:00:00'),
('DP151','P014','2024-03-31 14:00:00','2024-04-02 12:00:00'),
('DP152','P015','2024-06-18 14:00:00','2024-06-20 12:00:00'),
('DP153','P016','2024-01-26 14:00:00','2024-01-28 12:00:00'),
('DP154','P017','2024-04-11 14:00:00','2024-04-13 12:00:00'),
('DP155','P018','2024-02-22 14:00:00','2024-02-24 12:00:00'),
('DP156','P019','2024-05-09 14:00:00','2024-05-11 12:00:00'),
('DP157','P020','2024-03-20 14:00:00','2024-03-22 12:00:00'),
('DP158','P021','2024-06-13 14:00:00','2024-06-15 12:00:00'),

-- DP159 có 2 phòng
('DP159','P022','2024-01-29 14:00:00','2024-01-31 12:00:00'),
('DP159','P023','2024-01-29 14:00:00','2024-01-31 12:00:00'),

('DP160','P024','2024-04-19 14:00:00','2024-04-21 12:00:00'),
('DP161','P025','2024-02-04 14:00:00','2024-02-06 12:00:00'),
('DP162','P026','2024-05-22 14:00:00','2024-05-24 12:00:00'),
('DP163','P027','2024-03-08 14:00:00','2024-03-10 12:00:00'),
('DP164','P028','2024-06-24 14:00:00','2024-06-26 12:00:00'),
('DP165','P029','2024-01-11 14:00:00','2024-01-13 12:00:00'),
('DP166','P030','2024-04-26 14:00:00','2024-04-28 12:00:00'),
('DP167','P031','2024-02-16 14:00:00','2024-02-18 12:00:00'),
('DP168','P032','2024-06-01 14:00:00','2024-06-03 12:00:00'),
('DP169','P033','2024-03-27 14:00:00','2024-03-29 12:00:00'),
('DP170','P034','2024-06-09 14:00:00','2024-06-11 12:00:00'),

-- DP171 có 3 phòng
('DP171','P035','2024-01-30 14:00:00','2024-02-01 12:00:00'),
('DP171','P036','2024-01-30 14:00:00','2024-02-01 12:00:00'),
('DP171','P037','2024-01-30 14:00:00','2024-02-01 12:00:00'),

('DP172','P038','2024-04-07 14:00:00','2024-04-09 12:00:00'),
('DP173','P039','2024-02-25 14:00:00','2024-02-27 12:00:00'),
('DP174','P040','2024-05-20 14:00:00','2024-05-22 12:00:00'),
('DP175','P041','2024-03-15 14:00:00','2024-03-17 12:00:00'),
('DP176','P042','2024-06-05 14:00:00','2024-06-07 12:00:00'),

('DP177','P043','2024-02-02 14:00:00','2024-02-04 12:00:00'),
-- DP177 có 2 phòng
('DP177','P045','2024-02-02 14:00:00','2024-02-04 12:00:00'),
('DP177','P046','2024-02-02 14:00:00','2024-02-04 12:00:00'),

('DP178','P047','2024-04-29 14:00:00','2024-05-01 12:00:00'),

-- DP179 có 3 phòng
('DP179','P048','2024-02-20 14:00:00','2024-02-22 12:00:00'),
('DP179','P049','2024-02-20 14:00:00','2024-02-22 12:00:00'),
('DP179','P050','2024-02-20 14:00:00','2024-02-22 12:00:00'),

('DP180','P001','2024-05-16 14:00:00','2024-05-18 12:00:00');




-- KHUYẾN MÃI
INSERT INTO KHUYENMAI (maKM, tenKM, maLoaiKM, giaTri, ngayBatDau, ngayKetThuc) VALUES
-- 🧾 HÓA ĐƠN
('KM01', N'Giảm 10% toàn bộ hóa đơn', 'LKM001', 10, '2024-06-30', '2025-07-05'),
('KM02', N'Giảm 15% cho khách đặt từ 3 phòng trở lên', 'LKM001', 15, '2024-02-20', '2025-02-23'),
('KM03', N'Giảm 30% cho khách lưu trú từ 5 đêm trở lên', 'LKM001', 30, '2025-11-15', '2025-11-30'),
('KM04', N'Giảm 5% cho hóa đơn trên 10 triệu', 'LKM001', 5, '2025-10-01', '2025-10-31'),

-- 🏨 PHÒNG
('KM05', N'Giảm 200k cho phòng Suite', 'LKM002', 200000, '2024-03-08', '2024-03-10'),
('KM06', N'Giảm 20% khi đặt phòng Deluxe', 'LKM002', 20, '2025-10-01', '2025-10-31'),
('KM07', N'Giảm 10% cho khách đặt phòng cuối tuần', 'LKM002', 10, '2025-11-01', '2025-11-30'),

-- 🍽️ DỊCH VỤ
('KM08', N'Giảm 5% dịch vụ spa', 'LKM003', 5, '2024-01-25', '2024-01-27'),
('KM09', N'Tặng 1 suất ăn sáng miễn phí', 'LKM003', 100000, '2024-04-14', '2024-04-16'),
('KM10', N'Giảm 50% dịch vụ giặt ủi', 'LKM003', 50, '2025-10-05', '2025-10-20');


-- HÓA ĐƠN
INSERT INTO HoaDon (maHoaDon, maNV, maKH, maDatPhong, ngayLap, thue, trangThai)
VALUES
('HD001','NV003','KH001','DP001','2024-01-07 10:00:00',0.10,N'Đã thanh toán'),
('HD002','NV004','KH002','DP002','2024-02-15 10:00:00',0.10,N'Đã thanh toán'),
('HD003','NV005','KH003','DP003','2024-03-09 10:00:00',0.10,N'Đã thanh toán'),
('HD004','NV006','KH004','DP004','2024-01-27 10:00:00',0.10,N'Đã thanh toán'),
('HD005','NV007','KH005','DP005','2024-04-16 10:00:00',0.10,N'Đã thanh toán'),
('HD006','NV008','KH006','DP006','2024-02-22 10:00:00',0.10,N'Đã thanh toán'),
('HD007','NV009','KH007','DP007','2024-05-05 10:00:00',0.10,N'Đã thanh toán'),
('HD008','NV010','KH008','DP008','2024-03-19 10:00:00',0.10,N'Đã thanh toán'),
('HD009','NV003','KH009','DP009','2024-06-03 10:00:00',0.10,N'Đã thanh toán'),
('HD010','NV004','KH010','DP010','2024-03-01 10:00:00',0.10,N'Đã thanh toán'),
('HD011','NV005','KH011','DP011','2024-04-11 10:00:00',0.10,N'Đã thanh toán'),
('HD012','NV006','KH012','DP012','2024-01-20 10:00:00',0.10,N'Đã thanh toán'),
('HD013','NV007','KH013','DP013','2024-05-24 10:00:00',0.10,N'Đã thanh toán'),
('HD014','NV008','KH014','DP014','2024-03-13 10:00:00',0.10,N'Đã thanh toán'),
('HD015','NV009','KH015','DP015','2024-06-17 10:00:00',0.10,N'Đã thanh toán'),
('HD016','NV010','KH016','DP016','2024-02-09 10:00:00',0.10,N'Đã thanh toán'),
('HD017','NV003','KH017','DP017','2024-05-02 10:00:00',0.10,N'Đã thanh toán'),
('HD018','NV004','KH018','DP018','2024-01-31 10:00:00',0.10,N'Đã thanh toán'),
('HD019','NV005','KH019','DP019','2024-05-12 10:00:00',0.10,N'Đã thanh toán'),
('HD020','NV006','KH020','DP020','2024-03-27 10:00:00',0.10,N'Đã thanh toán'),
('HD021','NV007','KH021','DP021','2024-01-16 10:00:00',0.10,N'Đã thanh toán'),
('HD022','NV008','KH022','DP022','2024-04-04 10:00:00',0.10,N'Đã thanh toán'),
('HD023','NV009','KH023','DP023','2024-02-21 10:00:00',0.10,N'Đã thanh toán'),
('HD024','NV010','KH024','DP024','2024-05-29 10:00:00',0.10,N'Đã thanh toán'),
('HD025','NV003','KH025','DP025','2024-03-08 10:00:00',0.10,N'Đã thanh toán'),
('HD026','NV004','KH026','DP026','2024-06-14 10:00:00',0.10,N'Đã thanh toán'),
('HD027','NV005','KH027','DP027','2024-01-23 10:00:00',0.10,N'Đã thanh toán'),
('HD028','NV006','KH028','DP028','2024-04-20 10:00:00',0.10,N'Đã thanh toán'),
('HD029','NV007','KH029','DP029','2024-02-11 10:00:00',0.10,N'Đã thanh toán'),
('HD030','NV008','KH030','DP030','2024-05-07 10:00:00',0.10,N'Đã thanh toán'),
('HD031','NV009','KH031','DP031','2024-03-16 10:00:00',0.10,N'Đã thanh toán'),
('HD032','NV010','KH032','DP032','2024-06-22 10:00:00',0.10,N'Đã thanh toán'),
('HD033','NV003','KH033','DP033','2024-01-12 10:00:00',0.10,N'Đã thanh toán'),
('HD034','NV004','KH034','DP034','2024-04-27 10:00:00',0.10,N'Đã thanh toán'),
('HD035','NV005','KH035','DP035','2024-02-17 10:00:00',0.10,N'Đã thanh toán'),
('HD036','NV006','KH036','DP036','2024-06-01 10:00:00',0.10,N'Đã thanh toán'),
('HD037','NV007','KH037','DP037','2024-03-21 10:00:00',0.10,N'Đã thanh toán'),
('HD038','NV008','KH038','DP038','2024-06-10 10:00:00',0.10,N'Đã thanh toán'),
('HD039','NV009','KH039','DP039','2024-01-29 10:00:00',0.10,N'Đã thanh toán'),
('HD040','NV010','KH040','DP040','2024-04-14 10:00:00',0.10,N'Đã thanh toán'),
('HD041','NV003','KH041','DP041','2024-02-07 10:00:00',0.10,N'Đã thanh toán'),
('HD042','NV004','KH042','DP042','2024-05-20 10:00:00',0.10,N'Đã thanh toán'),
('HD043','NV005','KH043','DP043','2024-03-04 10:00:00',0.10,N'Đã thanh toán'),
('HD044','NV006','KH044','DP044','2024-06-27 10:00:00',0.10,N'Đã thanh toán'),
('HD045','NV007','KH045','DP045','2024-01-18 10:00:00',0.10,N'Đã thanh toán'),
('HD046','NV008','KH046','DP046','2024-04-09 10:00:00',0.10,N'Đã thanh toán'),
('HD047','NV009','KH047','DP047','2024-02-24 10:00:00',0.10,N'Đã thanh toán'),
('HD048','NV010','KH048','DP048','2024-05-11 10:00:00',0.10,N'Đã thanh toán'),
('HD049','NV003','KH049','DP049','2024-03-30 10:00:00',0.10,N'Đã thanh toán'),
('HD050','NV004','KH050','DP050','2024-06-16 10:00:00',0.10,N'Đã thanh toán'),

('HD051','NV005','KH051','DP051','2024-01-10 10:00:00',0.10,N'Đã thanh toán'),
('HD052','NV006','KH052','DP052','2024-04-22 10:00:00',0.10,N'Đã thanh toán'),
('HD053','NV007','KH053','DP053','2024-02-13 10:00:00',0.10,N'Đã thanh toán'),
('HD054','NV008','KH054','DP054','2024-05-03 10:00:00',0.10,N'Đã thanh toán'),
('HD055','NV009','KH055','DP055','2024-03-25 10:00:00',0.10,N'Đã thanh toán'),
('HD056','NV010','KH056','DP056','2024-06-07 10:00:00',0.10,N'Đã thanh toán'),
('HD057','NV003','KH057','DP057','2024-02-01 10:00:00',0.10,N'Đã thanh toán'),
('HD058','NV004','KH058','DP058','2024-04-18 10:00:00',0.10,N'Đã thanh toán'),
('HD059','NV005','KH059','DP059','2024-02-29 10:00:00',0.10,N'Đã thanh toán'),
('HD060','NV006','KH060','DP060','2024-05-23 10:00:00',0.10,N'Đã thanh toán'),
('HD061','NV007','KH061','DP061','2024-03-11 10:00:00',0.10,N'Đã thanh toán'),
('HD062','NV008','KH062','DP062','2024-06-20 10:00:00',0.10,N'Đã thanh toán'),
('HD063','NV009','KH063','DP063','2024-01-14 10:00:00',0.10,N'Đã thanh toán'),
('HD064','NV010','KH064','DP064','2024-04-30 10:00:00',0.10,N'Đã thanh toán'),
('HD065','NV003','KH065','DP065','2024-02-05 10:00:00',0.10,N'Đã thanh toán'),
('HD066','NV004','KH066','DP066','2024-05-15 10:00:00',0.10,N'Đã thanh toán'),
('HD067','NV005','KH067','DP067','2024-03-07 10:00:00',0.10,N'Đã thanh toán'),
('HD068','NV006','KH068','DP068','2024-06-25 10:00:00',0.10,N'Đã thanh toán'),
('HD069','NV007','KH069','DP069','2024-01-21 10:00:00',0.10,N'Đã thanh toán'),
('HD070','NV008','KH070','DP070','2024-04-06 10:00:00',0.10,N'Đã thanh toán'),
('HD071','NV009','KH071','DP071','2024-02-27 10:00:00',0.10,N'Đã thanh toán'),
('HD072','NV010','KH072','DP072','2024-05-18 10:00:00',0.10,N'Đã thanh toán'),
('HD073','NV003','KH073','DP073','2024-03-14 10:00:00',0.10,N'Đã thanh toán'),
('HD074','NV004','KH074','DP074','2024-06-11 10:00:00',0.10,N'Đã thanh toán'),
('HD075','NV005','KH075','DP075','2024-01-25 10:00:00',0.10,N'Đã thanh toán'),
('HD076','NV006','KH076','DP076','2024-04-16 10:00:00',0.10,N'Đã thanh toán'),
('HD077','NV007','KH077','DP077','2024-02-10 10:00:00',0.10,N'Đã thanh toán'),
('HD078','NV008','KH078','DP078','2024-05-08 10:00:00',0.10,N'Đã thanh toán'),
('HD079','NV009','KH079','DP079','2024-03-29 10:00:00',0.10,N'Đã thanh toán'),
('HD080','NV010','KH080','DP080','2024-06-21 10:00:00',0.10,N'Đã thanh toán'),
('HD081','NV003','KH081','DP081','2024-01-09 10:00:00',0.10,N'Đã thanh toán'),
('HD082','NV004','KH082','DP082','2024-04-24 10:00:00',0.10,N'Đã thanh toán'),
('HD083','NV005','KH083','DP083','2024-02-15 10:00:00',0.10,N'Đã thanh toán'),
('HD084','NV006','KH084','DP084','2024-05-27 10:00:00',0.10,N'Đã thanh toán'),
('HD085','NV007','KH085','DP085','2024-03-06 10:00:00',0.10,N'Đã thanh toán'),
('HD086','NV008','KH086','DP086','2024-06-13 10:00:00',0.10,N'Đã thanh toán'),
('HD087','NV009','KH087','DP087','2024-01-30 10:00:00',0.10,N'Đã thanh toán'),
('HD088','NV010','KH088','DP088','2024-04-10 10:00:00',0.10,N'Đã thanh toán'),
('HD089','NV003','KH089','DP089','2024-02-19 10:00:00',0.10,N'Đã thanh toán'),
('HD090','NV004','KH090','DP090','2024-05-31 10:00:00',0.10,N'Đã thanh toán'),
('HD091','NV005','KH091','DP091','2024-03-17 10:00:00',0.10,N'Đã thanh toán'),
('HD092','NV006','KH092','DP092','2024-06-09 10:00:00',0.10,N'Đã thanh toán'),
('HD093','NV007','KH093','DP093','2024-01-22 10:00:00',0.10,N'Đã thanh toán'),
('HD094','NV008','KH094','DP094','2024-04-05 10:00:00',0.10,N'Đã thanh toán'),
('HD095','NV009','KH095','DP095','2024-02-28 10:00:00',0.10,N'Đã thanh toán'),
('HD096','NV010','KH096','DP096','2024-05-13 10:00:00',0.10,N'Đã thanh toán'),
('HD097','NV003','KH097','DP097','2024-03-23 10:00:00',0.10,N'Đã thanh toán'),
('HD098','NV004','KH098','DP098','2024-06-15 10:00:00',0.10,N'Đã thanh toán'),
('HD099','NV005','KH099','DP099','2024-01-11 10:00:00',0.10,N'Đã thanh toán'),
('HD100','NV006','KH100','DP100','2024-04-29 10:00:00',0.10,N'Đã thanh toán'),

('HD101','NV007','KH001','DP101','2024-02-08 09:15:00',0.10,N'Đã thanh toán'),
('HD102','NV008','KH002','DP102','2024-05-19 14:45:00',0.10,N'Đã thanh toán'),
('HD103','NV009','KH003','DP103','2024-03-03 11:30:00',0.10,N'Đã thanh toán'),
('HD104','NV010','KH004','DP104','2024-06-26 16:20:00',0.10,N'Đã thanh toán'),
('HD105','NV003','KH005','DP105','2024-01-15 19:05:00',0.10,N'Đã thanh toán'),
('HD106','NV004','KH006','DP106','2024-04-12 08:40:00',0.10,N'Đã thanh toán'),
('HD107','NV005','KH007','DP107','2024-02-23 13:25:00',0.10,N'Đã thanh toán'),
('HD108','NV006','KH008','DP108','2024-05-09 17:50:00',0.10,N'Đã thanh toán'),
('HD109','NV007','KH009','DP109','2024-03-07 10:10:00',0.10,N'Đã thanh toán'),
('HD110','NV008','KH010','DP110','2024-06-02 15:35:00',0.10,N'Đã thanh toán'),
('HD111','NV009','KH011','DP111','2024-01-26 18:20:00',0.10,N'Đã thanh toán'),
('HD112','NV010','KH012','DP112','2024-04-15 09:55:00',0.10,N'Đã thanh toán'),
('HD113','NV003','KH013','DP113','2024-02-18 14:05:00',0.10,N'Đã thanh toán'),
('HD114','NV004','KH014','DP114','2024-05-28 19:40:00',0.10,N'Đã thanh toán'),
('HD115','NV005','KH015','DP115','2024-03-22 11:15:00',0.10,N'Đã thanh toán'),
('HD116','NV006','KH016','DP116','2024-06-06 16:30:00',0.10,N'Đã thanh toán'),
('HD117','NV007','KH017','DP117','2024-01-17 08:50:00',0.10,N'Đã thanh toán'),
('HD118','NV008','KH018','DP118','2024-04-19 13:45:00',0.10,N'Đã thanh toán'),
('HD119','NV009','KH019','DP119','2024-02-24 17:25:00',0.10,N'Đã thanh toán'),
('HD120','NV010','KH020','DP120','2024-05-12 10:40:00',0.10,N'Đã thanh toán'),
('HD121','NV003','KH021','DP121','2024-03-12 15:55:00',0.10,N'Đã thanh toán'),
('HD122','NV004','KH022','DP122','2024-06-23 18:10:00',0.10,N'Đã thanh toán'),
('HD123','NV005','KH023','DP123','2024-01-13 09:20:00',0.10,N'Đã thanh toán'),
('HD124','NV006','KH024','DP124','2024-05-01 14:35:00',0.10,N'Đã thanh toán'),
('HD125','NV007','KH025','DP125','2024-02-18 19:00:00',0.10,N'Đã thanh toán'),
('HD126','NV008','KH026','DP126','2024-05-06 11:25:00',0.10,N'Đã thanh toán'),
('HD127','NV009','KH027','DP127','2024-03-22 16:15:00',0.10,N'Đã thanh toán'),
('HD128','NV010','KH028','DP128','2024-06-19 08:45:00',0.10,N'Đã thanh toán'),
('HD129','NV003','KH029','DP129','2024-01-24 13:10:00',0.10,N'Đã thanh toán'),
('HD130','NV004','KH030','DP130','2024-04-08 17:50:00',0.10,N'Đã thanh toán'),
('HD131','NV005','KH031','DP131','2024-03-01 10:30:00',0.10,N'Đã thanh toán'),
('HD132','NV006','KH032','DP132','2024-05-21 15:40:00',0.10,N'Đã thanh toán'),
('HD133','NV007','KH033','DP133','2024-03-05 18:25:00',0.10,N'Đã thanh toán'),
('HD134','NV008','KH034','DP134','2024-06-12 09:05:00',0.10,N'Đã thanh toán'),
('HD135','NV009','KH035','DP135','2024-02-01 14:20:00',0.10,N'Đã thanh toán'),
('HD136','NV010','KH036','DP136','2024-04-15 19:15:00',0.10,N'Đã thanh toán'),
('HD137','NV003','KH037','DP137','2024-02-06 11:40:00',0.10,N'Đã thanh toán'),
('HD138','NV004','KH038','DP138','2024-05-25 16:55:00',0.10,N'Đã thanh toán'),
('HD139','NV005','KH039','DP139','2024-03-18 08:35:00',0.10,N'Đã thanh toán'),
('HD140','NV006','KH040','DP140','2024-06-29 13:50:00',0.10,N'Đã thanh toán'),
('HD141','NV007','KH041','DP141','2024-01-17 17:05:00',0.10,N'Đã thanh toán'),
('HD142','NV008','KH042','DP142','2024-04-03 10:15:00',0.10,N'Đã thanh toán'),
('HD143','NV009','KH043','DP143','2024-02-14 15:25:00',0.10,N'Đã thanh toán'),
('HD144','NV010','KH044','DP144','2024-05-30 18:40:00',0.10,N'Đã thanh toán'),
('HD145','NV003','KH045','DP145','2024-03-10 09:50:00',0.10,N'Đã thanh toán'),
('HD146','NV004','KH046','DP146','2024-06-05 14:10:00',0.10,N'Đã thanh toán'),
('HD147','NV005','KH047','DP147','2024-01-21 19:30:00',0.10,N'Đã thanh toán'),
('HD148','NV006','KH048','DP148','2024-04-23 11:20:00',0.10,N'Đã thanh toán'),
('HD149','NV007','KH049','DP149','2024-02-09 16:45:00',0.10,N'Đã thanh toán'),
('HD150','NV008','KH050','DP150','2024-05-17 08:55:00',0.10,N'Đã thanh toán'),
('HD151','NV009','KH051','DP151','2024-03-31 09:25:00',0.10,N'Đã thanh toán'),
('HD152','NV010','KH052','DP152','2024-06-18 15:40:00',0.10,N'Đã thanh toán'),
('HD153','NV003','KH053','DP153','2024-01-26 11:10:00',0.10,N'Đã thanh toán'),
('HD154','NV004','KH054','DP154','2024-04-11 17:55:00',0.10,N'Đã thanh toán'),
('HD155','NV005','KH055','DP155','2024-02-22 13:20:00',0.10,N'Đã thanh toán'),
('HD156','NV006','KH056','DP156','2024-05-09 19:05:00',0.10,N'Đã thanh toán'),
('HD157','NV007','KH057','DP157','2024-03-20 10:45:00',0.10,N'Đã thanh toán'),
('HD158','NV008','KH058','DP158','2024-06-13 14:30:00',0.10,N'Đã thanh toán'),
('HD159','NV009','KH059','DP159','2024-01-29 18:15:00',0.10,N'Đã thanh toán'),
('HD160','NV010','KH060','DP160','2024-04-19 09:50:00',0.10,N'Đã thanh toán'),
('HD161','NV003','KH061','DP161','2024-02-04 16:25:00',0.10,N'Đã thanh toán'),
('HD162','NV004','KH062','DP162','2024-05-22 08:40:00',0.10,N'Đã thanh toán'),
('HD163','NV005','KH063','DP163','2024-03-08 12:55:00',0.10,N'Đã thanh toán'),
('HD164','NV006','KH064','DP164','2024-06-24 18:35:00',0.10,N'Đã thanh toán'),
('HD165','NV007','KH065','DP165','2024-01-11 10:20:00',0.10,N'Đã thanh toán'),
('HD166','NV008','KH066','DP166','2024-04-26 15:15:00',0.10,N'Đã thanh toán'),
('HD167','NV009','KH067','DP167','2024-02-16 19:45:00',0.10,N'Đã thanh toán'),
('HD168','NV010','KH068','DP168','2024-06-01 11:30:00',0.10,N'Đã thanh toán'),
('HD169','NV003','KH069','DP169','2024-03-27 16:10:00',0.10,N'Đã thanh toán'),
('HD170','NV004','KH070','DP170','2024-06-09 09:05:00',0.10,N'Đã thanh toán'),
('HD171','NV005','KH071','DP171','2024-01-30 13:50:00',0.10,N'Đã thanh toán'),
('HD172','NV006','KH072','DP172','2024-04-07 17:20:00',0.10,N'Đã thanh toán'),
('HD173','NV007','KH073','DP173','2024-02-25 08:55:00',0.10,N'Đã thanh toán'),
('HD174','NV008','KH074','DP174','2024-05-20 14:40:00',0.10,N'Đã thanh toán'),
('HD175','NV009','KH075','DP175','2024-03-15 18:05:00',0.10,N'Đã thanh toán'),
('HD176','NV010','KH076','DP176','2024-06-05 10:15:00',0.10,N'Đã thanh toán'),
('HD177','NV003','KH077','DP177','2024-02-02 15:35:00',0.10,N'Đã thanh toán'),
('HD178','NV004','KH078','DP178','2024-04-29 19:25:00',0.10,N'Đã thanh toán'),
('HD179','NV005','KH079','DP179','2024-02-20 11:45:00',0.10,N'Đã thanh toán'),
('HD180','NV006','KH080','DP180','2024-05-16 16:50:00',0.10,N'Đã thanh toán');



-- HÓA ĐƠN_KHUYẾN MÃI
INSERT INTO HOADON_KHUYENMAI (maHoaDon, maKM, ghiChu) VALUES
('HD001','KM01',N'Áp dụng giảm 10% toàn bộ hóa đơn'),
('HD179','KM02',N'Áp dụng giảm 15% khi đặt từ 3 phòng'),
('HD003','KM05',N'Áp dụng giảm 200k cho phòng Suite'),
('HD004','KM08',N'Áp dụng giảm 5% dịch vụ spa'),
('HD005','KM09',N'Tặng 1 suất ăn sáng miễn phí');


-- DỊCH VỤ
-- ĂN UỐNG (LDV001, đơn vị: Phần - DVT003 / Combo - DVT004 / Cái - DVT005)
INSERT INTO DICHVU (maDV, tenDV, giaDV, maLoaiDV, maDVT) VALUES
('DV001',N'Ăn sáng buffet',150000,'LDV001','DVT003'),
('DV002',N'Bữa trưa set menu',250000,'LDV001','DVT003'),
('DV003',N'Bữa tối tại phòng',300000,'LDV001','DVT003'),
('DV004',N'Nước uống chào mừng',50000,'LDV001','DVT003'),
('DV005',N'Trà chiều',120000,'LDV001','DVT003'),
('DV006',N'BBQ ngoài trời',500000,'LDV001','DVT004'),
('DV007',N'Cocktail tại quầy bar',180000,'LDV001','DVT004'),
('DV008',N'Bữa tối hải sản',600000,'LDV001','DVT004'),
('DV009',N'Đặt bàn nhà hàng cao cấp',100000,'LDV001','DVT004'),
('DV010',N'Combo ăn uống gia đình',800000,'LDV001','DVT005');

-- GIẶT ỦI (LDV002, đơn vị: Cái - DVT005)
INSERT INTO DICHVU (maDV, tenDV, giaDV, maLoaiDV, maDVT) VALUES
('DV011',N'Giặt áo sơ mi',30000,'LDV002','DVT005'),
('DV012',N'Giặt quần dài',40000,'LDV002','DVT005'),
('DV013',N'Giặt váy đầm',50000,'LDV002','DVT005'),
('DV014',N'Ủi quần áo',20000,'LDV002','DVT005'),
('DV015',N'Giặt khô cao cấp',100000,'LDV002','DVT005');

-- SPA / MASSAGE (LDV003, đơn vị: Lượt - DVT002 / Gói - DVT009)
INSERT INTO DICHVU (maDV, tenDV, giaDV, maLoaiDV, maDVT) VALUES
('DV016',N'Massage toàn thân 60 phút',400000,'LDV003','DVT002'),
('DV017',N'Massage Thái',450000,'LDV003','DVT002'),
('DV018',N'Massage đá nóng',500000,'LDV003','DVT002'),
('DV019',N'Massage chân',200000,'LDV003','DVT002'),
('DV020',N'Massage đầu và vai',250000,'LDV003','DVT002'),
('DV021',N'Massage tinh dầu',480000,'LDV003','DVT002'),
('DV022',N'Massage body 90 phút',600000,'LDV003','DVT002'),
('DV023',N'Chăm sóc da mặt',350000,'LDV003','DVT002'),
('DV024',N'Tắm bùn khoáng',550000,'LDV003','DVT002'),
('DV025',N'Xông hơi thảo dược',300000,'LDV003','DVT002'),
('DV026',N'Tắm onsen Nhật Bản',450000,'LDV003','DVT002'),
('DV027',N'Gói spa cặp đôi',900000,'LDV003','DVT009'),
('DV028',N'Gói spa VIP 2 giờ',1200000,'LDV003','DVT009'),
('DV029',N'Massage đá muối Himalaya',650000,'LDV003','DVT002'),
('DV030',N'Chăm sóc móng tay chân',200000,'LDV003','DVT002');

-- VẬN CHUYỂN (LDV004, đơn vị: Chuyến - DVT008 / Ngày - DVT007)
INSERT INTO DICHVU (maDV, tenDV, giaDV, maLoaiDV, maDVT) VALUES
('DV031',N'Đưa đón sân bay',400000,'LDV004','DVT008'),
('DV032',N'Thuê xe máy 1 ngày',200000,'LDV004','DVT007'),
('DV033',N'Thuê xe ô tô 4 chỗ',800000,'LDV004','DVT007'),
('DV034',N'Thuê xe ô tô 7 chỗ',1200000,'LDV004','DVT007'),
('DV035',N'Tour tham quan thành phố',1500000,'LDV004','DVT008');

-- GIẢI TRÍ (LDV005, đơn vị: Giờ - DVT001 / Lượt - DVT002 / Ngày - DVT007)
INSERT INTO DICHVU (maDV, tenDV, giaDV, maLoaiDV, maDVT) VALUES
('DV036',N'Thuê phòng karaoke',300000,'LDV005','DVT001'),
('DV037',N'Thuê sân tennis',250000,'LDV005','DVT001'),
('DV038',N'Thuê sân golf mini',500000,'LDV005','DVT001'),
('DV039',N'Thuê xe đạp đôi',100000,'LDV005','DVT007'),
('DV040',N'Xem phim tại rạp mini',150000,'LDV005','DVT002'),
('DV041',N'Thuê phòng chơi game VR',400000,'LDV005','DVT001'),
('DV042',N'Chơi bi-a',80000,'LDV005','DVT002'),
('DV043',N'Thuê bàn bóng bàn',100000,'LDV005','DVT001'),
('DV044',N'Thuê phòng hát acoustic',350000,'LDV005','DVT001'),
('DV045',N'Tour câu cá biển',2000000,'LDV005','DVT008');

-- KHÁC (LDV006, đơn vị: tùy dịch vụ)
INSERT INTO DICHVU (maDV, tenDV, giaDV, maLoaiDV, maDVT) VALUES
('DV046',N'Dịch vụ trông trẻ',300000,'LDV006','DVT002'),
('DV047',N'Thuê hội trường hội nghị',5000000,'LDV006','DVT007'),
('DV048',N'Thuê phòng họp nhỏ',1500000,'LDV006','DVT007'),
('DV049',N'Dịch vụ in ấn tài liệu',50000,'LDV006','DVT006'),
('DV050',N'Dịch vụ trang trí phòng honeymoon',800000,'LDV006','DVT009');



-- CHI TIẾT HÓA ĐƠN DỊCH VỤ
INSERT INTO CHITIETHOADONDICHVU (maHD, maPhong, maDV, soLuong, gia, ngayDat) VALUES
-- Ăn uống (DP001: 2024-01-05 -> 2024-01-07)
('HD001','P001','DV001',2,150000,'2024-01-06 07:30:00'),   -- Ăn sáng buffet
('HD001','P001','DV005',1,120000,'2024-01-06 15:00:00'),   -- Trà chiều

-- Ăn uống (DP002: 2024-02-12 -> 2024-02-14)
('HD002','P002','DV008',1,600000,'2024-02-13 19:15:00'),   -- Bữa tối hải sản
('HD002','P002','DV010',1,800000,'2024-02-13 12:00:00'),   -- Combo ăn uống gia đình

-- Giặt ủi (DP003: 2024-03-08 -> 2024-03-10)
('HD003','P003','DV011',3,30000,'2024-03-09 09:20:00'),    -- Giặt áo sơ mi
('HD003','P003','DV012',2,40000,'2024-03-09 10:10:00'),    -- Giặt quần dài

-- Giặt ủi (DP004: 2024-01-25 -> 2024-01-27)
('HD004','P004','DV013',1,50000,'2024-01-26 14:45:00'),    -- Giặt váy đầm
('HD004','P004','DV015',1,100000,'2024-01-26 16:30:00'),   -- Giặt khô cao cấp

-- Spa / Massage (DP005: 2024-04-14 -> 2024-04-16)
('HD005','P005','DV016',1,400000,'2024-04-15 11:00:00'),   -- Massage toàn thân
('HD005','P005','DV018',1,500000,'2024-04-15 17:20:00'),   -- Massage đá nóng

-- Spa / Massage (DP006: 2024-02-20 -> 2024-02-22)
('HD006','P006','DV019',2,200000,'2024-02-21 09:40:00'),   -- Massage chân
('HD006','P006','DV023',1,350000,'2024-02-21 15:10:00'),   -- Chăm sóc da mặt

-- Spa / Massage (DP007: 2024-05-03 -> 2024-05-05)
('HD007','P007','DV027',1,900000,'2024-05-04 13:30:00'),   -- Gói spa cặp đôi
('HD007','P007','DV030',1,200000,'2024-05-04 18:45:00'),   -- Chăm sóc móng tay chân

-- Vận chuyển (DP008: 2024-03-17 -> 2024-03-19)
('HD008','P008','DV031',1,400000,'2024-03-18 08:00:00'),   -- Đưa đón sân bay
('HD008','P008','DV032',2,200000,'2024-03-18 10:30:00'),   -- Thuê xe máy

-- Vận chuyển (DP009: 2024-06-01 -> 2024-06-03)
('HD009','P009','DV033',1,800000,'2024-06-02 09:15:00'),   -- Thuê ô tô 4 chỗ
('HD009','P009','DV034',1,1200000,'2024-06-02 14:50:00'),  -- Thuê ô tô 7 chỗ

-- Giải trí (DP010: 2024-02-28 -> 2024-03-01)
('HD010','P010','DV036',1,300000,'2024-02-29 20:00:00'),   -- Thuê phòng karaoke
('HD010','P010','DV041',1,400000,'2024-02-29 18:30:00');   -- Phòng game VR



-- CHI TIET HOA DON PHONG
-- HD001 -> DP001
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD001','P001',1,'2024-01-05 14:00:00','2024-01-07 12:00:00',500000);

-- HD002 -> DP002
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD002','P002',1,'2024-02-12 14:00:00','2024-02-14 12:00:00',800000);

-- HD003 -> DP003
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD003','P003',1,'2024-03-08 14:00:00','2024-03-10 12:00:00',800000);

-- HD004 -> DP004
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD004','P004',1,'2024-01-25 14:00:00','2024-01-27 12:00:00',1500000);

-- HD005 -> DP005
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD005','P005',1,'2024-04-14 14:00:00','2024-04-16 12:00:00',2000000);

-- HD006 -> DP006
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD006','P006',1,'2024-02-20 14:00:00','2024-02-22 12:00:00',500000);

-- HD007 -> DP007
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD007','P007',1,'2024-05-03 14:00:00','2024-05-05 12:00:00',800000);

-- HD008 -> DP008
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD008','P008',1,'2024-03-17 14:00:00','2024-03-19 12:00:00',1500000);

-- HD009 -> DP009
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD009','P009',1,'2024-06-01 14:00:00','2024-06-03 12:00:00',800000);

-- HD010 -> DP010
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD010','P010',1,'2024-02-28 14:00:00','2024-03-01 12:00:00',500000);

-- HD011 -> DP011 (2 phòng)
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD011','P011',1,'2024-04-09 14:00:00','2024-04-11 12:00:00',500000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD011','P012',1,'2024-04-09 14:00:00','2024-04-11 12:00:00',800000);

-- HD012 -> DP012
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD012','P013',1,'2024-01-18 14:00:00','2024-01-20 12:00:00',1500000);

-- HD013 -> DP013
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD013','P014',1,'2024-05-22 14:00:00','2024-05-24 12:00:00',800000);

-- HD014 -> DP014
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD014','P015',1,'2024-03-11 14:00:00','2024-03-13 12:00:00',500000);

-- HD015 -> DP015
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD015','P016',1,'2024-06-15 14:00:00','2024-06-17 12:00:00',2000000);

-- HD016 -> DP016
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD016','P017',1,'2024-02-07 14:00:00','2024-02-09 12:00:00',500000);

-- HD017 -> DP017
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD017','P018',1,'2024-04-30 14:00:00','2024-05-02 12:00:00',800000);

-- HD018 -> DP018
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD018','P019',1,'2024-01-29 14:00:00','2024-01-31 12:00:00',500000);

-- HD019 -> DP019
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD019','P020',1,'2024-05-10 14:00:00','2024-05-12 12:00:00',1500000);

-- HD020 -> DP020
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD020','P021',1,'2024-03-25 14:00:00','2024-03-27 12:00:00',800000);

-- HD021 -> DP021
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD021','P022',1,'2024-01-14 14:00:00','2024-01-16 12:00:00',500000);

-- HD022 -> DP022
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD022','P023',1,'2024-04-02 14:00:00','2024-04-04 12:00:00',800000);

-- HD023 -> DP023
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD023','P024',1,'2024-02-19 14:00:00','2024-02-21 12:00:00',1500000);

-- HD024 -> DP024
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD024','P025',1,'2024-05-27 14:00:00','2024-05-29 12:00:00',2000000);

-- HD025 -> DP025
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD025','P026',1,'2024-03-06 14:00:00','2024-03-08 12:00:00',800000);

-- HD026 -> DP026
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD026','P027',1,'2024-06-12 14:00:00','2024-06-14 12:00:00',500000);

-- HD027 -> DP027
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD027','P028',1,'2024-01-21 14:00:00','2024-01-23 12:00:00',800000);

-- HD028 -> DP028
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD028','P029',1,'2024-04-18 14:00:00','2024-04-20 12:00:00',1500000);

-- HD029 -> DP029
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD029','P030',1,'2024-02-09 14:00:00','2024-02-11 12:00:00',500000);

-- HD030 -> DP030
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD030','P031',1,'2024-05-05 14:00:00','2024-05-07 12:00:00',2000000);

-- HD031 -> DP031
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD031','P032',1,'2024-03-14 14:00:00','2024-03-16 12:00:00',800000);

-- HD032 -> DP032
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD032','P033',1,'2024-06-20 14:00:00','2024-06-22 12:00:00',500000);

-- HD033 -> DP033
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD033','P034',1,'2024-01-10 14:00:00','2024-01-12 12:00:00',1500000);

-- HD034 -> DP034
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD034','P035',1,'2024-04-25 14:00:00','2024-04-27 12:00:00',2000000);

-- HD035 -> DP035
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD035','P036',1,'2024-02-15 14:00:00','2024-02-17 12:00:00',800000);

-- HD036 -> DP036
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD036','P037',1,'2024-05-30 14:00:00','2024-06-01 12:00:00',500000);

-- HD037 -> DP037
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD037','P038',1,'2024-03-19 14:00:00','2024-03-21 12:00:00',1500000);

-- HD038 -> DP038
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD038','P039',1,'2024-06-08 14:00:00','2024-06-10 12:00:00',800000);

-- HD039 -> DP039
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD039','P040',1,'2024-01-27 14:00:00','2024-01-29 12:00:00',500000);

-- HD040 -> DP040
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD040','P041',1,'2024-04-12 14:00:00','2024-04-14 12:00:00',2000000);

-- HD041 -> DP041
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD041','P042',1,'2024-02-05 14:00:00','2024-02-07 12:00:00',500000);

-- HD042 -> DP042
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD042','P043',1,'2024-05-18 14:00:00','2024-05-20 12:00:00',800000);

-- HD043 -> DP043
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD043','P044',1,'2024-03-02 14:00:00','2024-03-04 12:00:00',1500000);

-- HD044 -> DP044
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD044','P045',1,'2024-06-25 14:00:00','2024-06-27 12:00:00',2000000);

-- HD045 -> DP045
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD045','P046',1,'2024-01-16 14:00:00','2024-01-18 12:00:00',500000);

-- HD046 -> DP046
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD046','P047',1,'2024-04-07 14:00:00','2024-04-09 12:00:00',800000);

-- HD047 -> DP047
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD047','P048',1,'2024-02-22 14:00:00','2024-02-24 12:00:00',1500000);

-- HD048 -> DP048
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD048','P049',1,'2024-05-09 14:00:00','2024-05-11 12:00:00',2000000);

-- HD049 -> DP049
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD049','P050',1,'2024-03-28 14:00:00','2024-03-30 12:00:00',800000);

-- HD050 -> DP050
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD050','P001',1,'2024-06-14 14:00:00','2024-06-16 12:00:00',500000);

-- HD051 -> DP051
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD051','P002',1,'2024-01-08 14:00:00','2024-01-10 12:00:00',800000);

-- HD052 -> DP052
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD052','P003',1,'2024-04-20 14:00:00','2024-04-22 12:00:00',1500000);

-- HD053 -> DP053
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD053','P004',1,'2024-02-11 14:00:00','2024-02-13 12:00:00',500000);

-- HD054 -> DP054
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD054','P005',1,'2024-05-01 14:00:00','2024-05-03 12:00:00',2000000);

-- HD055 -> DP055
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD055','P006',1,'2024-03-23 14:00:00','2024-03-25 12:00:00',500000);

-- HD056 -> DP056
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD056','P007',1,'2024-06-05 14:00:00','2024-06-07 12:00:00',800000);

-- HD057 -> DP057
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD057','P008',1,'2024-01-30 14:00:00','2024-02-01 12:00:00',1500000);

-- HD058 -> DP058
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD058','P009',1,'2024-04-16 14:00:00','2024-04-18 12:00:00',800000);

-- HD059 -> DP059
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD059','P010',1,'2024-02-27 14:00:00','2024-02-29 12:00:00',500000);

-- HD060 -> DP060
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD060','P011',1,'2024-05-21 14:00:00','2024-05-23 12:00:00',2000000);

-- HD061 -> DP061
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD061','P012',1,'2024-03-09 14:00:00','2024-03-11 12:00:00',800000);

-- HD062 -> DP062
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD062','P013',1,'2024-06-18 14:00:00','2024-06-20 12:00:00',1500000);

-- HD063 -> DP063
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD063','P014',1,'2024-01-12 14:00:00','2024-01-14 12:00:00',500000);

-- HD064 -> DP064
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD064','P015',1,'2024-04-28 14:00:00','2024-04-30 12:00:00',2000000);

-- HD065 -> DP065
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD065','P016',1,'2024-02-03 14:00:00','2024-02-05 12:00:00',500000);

-- HD066 -> DP066
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD066','P017',1,'2024-05-13 14:00:00','2024-05-15 12:00:00',800000);

-- HD067 -> DP067
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD067','P018',1,'2024-03-05 14:00:00','2024-03-07 12:00:00',1500000);

-- HD068 -> DP068
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD068','P019',1,'2024-06-23 14:00:00','2024-06-25 12:00:00',500000);

-- HD069 -> DP069
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD069','P020',1,'2024-01-19 14:00:00','2024-01-21 12:00:00',2000000);

-- HD070 -> DP070
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD070','P021',1,'2024-04-04 14:00:00','2024-04-06 12:00:00',800000);

-- HD071 -> DP071
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD071','P022',1,'2024-02-25 14:00:00','2024-02-27 12:00:00',500000);

-- HD072 -> DP072
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD072','P023',1,'2024-05-16 14:00:00','2024-05-18 12:00:00',1500000);

-- HD073 -> DP073
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD073','P024',1,'2024-03-12 14:00:00','2024-03-14 12:00:00',800000);

-- HD074 -> DP074
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD074','P025',1,'2024-06-09 14:00:00','2024-06-11 12:00:00',2000000);

-- HD075 -> DP075
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD075','P026',1,'2024-01-23 14:00:00','2024-01-25 12:00:00',500000);

-- HD076 -> DP076
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD076','P027',1,'2024-04-14 14:00:00','2024-04-16 12:00:00',800000);

-- HD077 -> DP077
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD077','P028',1,'2024-02-08 14:00:00','2024-02-10 12:00:00',1500000);

-- HD078 -> DP078
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD078','P029',1,'2024-05-06 14:00:00','2024-05-08 12:00:00',500000);

-- HD079 -> DP079
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD079','P030',1,'2024-03-27 14:00:00','2024-03-29 12:00:00',800000);

-- HD080 -> DP080
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD080','P031',1,'2024-06-19 14:00:00','2024-06-21 12:00:00',2000000);

-- HD081 -> DP081
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD081','P032',1,'2024-01-07 14:00:00','2024-01-09 12:00:00',500000);

-- HD082 -> DP082
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD082','P033',1,'2024-04-22 14:00:00','2024-04-24 12:00:00',800000);

-- HD083 -> DP083
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD083','P034',1,'2024-02-13 14:00:00','2024-02-15 12:00:00',1500000);

-- HD084 -> DP084
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD084','P035',1,'2024-05-25 14:00:00','2024-05-27 12:00:00',2000000);

-- HD085 -> DP085
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD085','P036',1,'2024-03-04 14:00:00','2024-03-06 12:00:00',500000);

-- HD086 -> DP086
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD086','P037',1,'2024-06-11 14:00:00','2024-06-13 12:00:00',800000);

-- HD087 -> DP087
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD087','P038',1,'2024-01-28 14:00:00','2024-01-30 12:00:00',1500000);

-- HD088 -> DP088
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD088','P039',1,'2024-04-08 14:00:00','2024-04-10 12:00:00',2000000);

-- HD089 -> DP089
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD089','P040',1,'2024-02-17 14:00:00','2024-02-19 12:00:00',500000);

-- HD090 -> DP090 (2 phòng)
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD090','P041',1,'2024-05-29 14:00:00','2024-05-31 12:00:00',800000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD090','P042',1,'2024-05-29 14:00:00','2024-05-31 12:00:00',500000);


-- HD091 -> DP091
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD091','P043',1,'2024-03-15 14:00:00','2024-03-17 12:00:00',1500000);

-- HD092 -> DP092
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD092','P044',1,'2024-06-07 14:00:00','2024-06-09 12:00:00',2000000);

-- HD093 -> DP093 (3 phòng)
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD093','P045',1,'2024-01-20 14:00:00','2024-01-22 12:00:00',500000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD093','P046',1,'2024-01-20 14:00:00','2024-01-22 12:00:00',800000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD093','P047',1,'2024-01-20 14:00:00','2024-01-22 12:00:00',1500000);

-- HD094 -> DP094
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD094','P048',1,'2024-04-03 14:00:00','2024-04-05 12:00:00',2000000);

-- HD095 -> DP095
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD095','P049',1,'2024-02-26 14:00:00','2024-02-28 12:00:00',500000);

-- HD096 -> DP096
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD096','P050',1,'2024-05-11 14:00:00','2024-05-13 12:00:00',800000);

-- HD097 -> DP097
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD097','P001',1,'2024-03-21 14:00:00','2024-03-23 12:00:00',500000);

-- HD098 -> DP098
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD098','P002',1,'2024-06-13 14:00:00','2024-06-15 12:00:00',800000);

-- HD099 -> DP099 (2 phòng)
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD099','P003',1,'2024-01-09 14:00:00','2024-01-11 12:00:00',500000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD099','P004',1,'2024-01-09 14:00:00','2024-01-11 12:00:00',800000);

-- HD100 -> DP100
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD100','P005',1,'2024-04-27 14:00:00','2024-04-29 12:00:00',2000000);

-- HD101 -> DP101 (2 phòng)
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD101','P006',1,'2024-02-08 14:00:00','2024-02-10 12:00:00',500000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD101','P007',1,'2024-02-08 14:00:00','2024-02-10 12:00:00',800000);

-- HD102 -> DP102
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD102','P008',1,'2024-05-19 14:00:00','2024-05-21 12:00:00',800000);

-- HD103 -> DP103
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD103','P009',1,'2024-03-03 14:00:00','2024-03-05 12:00:00',500000);

-- HD104 -> DP104 (3 phòng)
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD104','P010',1,'2024-06-26 14:00:00','2024-06-28 12:00:00',500000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD104','P011',1,'2024-06-26 14:00:00','2024-06-28 12:00:00',800000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD104','P012',1,'2024-06-26 14:00:00','2024-06-28 12:00:00',1500000);

-- HD105 -> DP105
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD105','P013',1,'2024-01-15 14:00:00','2024-01-17 12:00:00',2000000);

-- HD106 -> DP106
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD106','P014',1,'2024-04-12 14:00:00','2024-04-14 12:00:00',500000);

-- HD107 -> DP107
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD107','P015',1,'2024-02-23 14:00:00','2024-02-25 12:00:00',800000);

-- HD108 -> DP108
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD108','P016',1,'2024-05-09 14:00:00','2024-05-11 12:00:00',1500000);

-- HD109 -> DP109
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD109','P017',1,'2024-03-07 14:00:00','2024-03-09 12:00:00',500000);

-- HD110 -> DP110
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD110','P018',1,'2024-06-02 14:00:00','2024-06-04 12:00:00',2000000);

-- HD111 -> DP111
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD111','P019',1,'2024-01-26 14:00:00','2024-01-28 12:00:00',500000);


-- HD112 -> DP112
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD112','P020',1,'2024-04-15 14:00:00','2024-04-17 12:00:00',800000);

-- HD113 -> DP113 (2 phòng)
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD113','P021',1,'2024-02-18 14:00:00','2024-02-20 12:00:00',500000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD113','P022',1,'2024-02-18 14:00:00','2024-02-20 12:00:00',800000);

-- HD114 -> DP114
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD114','P023',1,'2024-05-28 14:00:00','2024-05-30 12:00:00',1500000);

-- HD115 -> DP115
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD115','P024',1,'2024-03-22 14:00:00','2024-03-24 12:00:00',2000000);

-- HD116 -> DP116
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD116','P025',1,'2024-06-06 14:00:00','2024-06-08 12:00:00',500000);

-- HD117 -> DP117
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD117','P026',1,'2024-01-17 14:00:00','2024-01-19 12:00:00',800000);

-- HD118 -> DP118
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD118','P027',1,'2024-04-19 14:00:00','2024-04-21 12:00:00',1500000);

-- HD119 -> DP119
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD119','P028',1,'2024-02-24 14:00:00','2024-02-26 12:00:00',500000);

-- HD120 -> DP120
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD120','P029',1,'2024-05-12 14:00:00','2024-05-14 12:00:00',2000000);

-- HD121 -> DP121
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD121','P030',1,'2024-03-12 14:00:00','2024-03-14 12:00:00',800000);

-- HD122 -> DP122
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD122','P031',1,'2024-06-23 14:00:00','2024-06-25 12:00:00',500000);

-- HD123 -> DP123
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD123','P032',1,'2024-01-13 14:00:00','2024-01-15 12:00:00',1500000);

-- HD124 -> DP124 (2 phòng)
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD124','P033',1,'2024-05-01 14:00:00','2024-05-03 12:00:00',500000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD124','P034',1,'2024-05-01 14:00:00','2024-05-03 12:00:00',800000);

-- HD125 -> DP125
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD125','P035',1,'2024-02-18 14:00:00','2024-02-20 12:00:00',2000000);

-- HD126 -> DP126
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD126','P036',1,'2024-05-06 14:00:00','2024-05-08 12:00:00',500000);

-- HD127 -> DP127
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD127','P037',1,'2024-03-22 14:00:00','2024-03-24 12:00:00',800000);

-- HD128 -> DP128
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD128','P038',1,'2024-06-19 14:00:00','2024-06-21 12:00:00',1500000);

-- HD129 -> DP129
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD129','P039',1,'2024-01-24 14:00:00','2024-01-26 12:00:00',500000);

-- HD130 -> DP130
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD130','P040',1,'2024-04-08 14:00:00','2024-04-10 12:00:00',2000000);

-- HD131 -> DP131
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD131','P041',1,'2024-03-01 14:00:00','2024-03-03 12:00:00',500000);

-- HD132 -> DP132
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD132','P042',1,'2024-05-21 14:00:00','2024-05-23 12:00:00',800000);

-- HD133 -> DP133
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD133','P043',1,'2024-03-05 14:00:00','2024-03-07 12:00:00',1500000);

-- HD134 -> DP134
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD134','P044',1,'2024-06-12 14:00:00','2024-06-14 12:00:00',2000000);

-- HD135 -> DP135 (3 phòng)
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD135','P045',1,'2024-02-01 14:00:00','2024-02-03 12:00:00',500000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD135','P046',1,'2024-02-01 14:00:00','2024-02-03 12:00:00',800000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD135','P047',1,'2024-02-01 14:00:00','2024-02-03 12:00:00',1500000);

-- HD136 -> DP136
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD136','P048',1,'2024-04-15 14:00:00','2024-04-17 12:00:00',2000000);

-- HD137 -> DP137
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD137','P049',1,'2024-02-06 14:00:00','2024-02-08 12:00:00',500000);

-- HD138 -> DP138
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD138','P050',1,'2024-05-25 14:00:00','2024-05-27 12:00:00',800000);

-- HD139 -> DP139
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD139','P001',1,'2024-03-18 14:00:00','2024-03-20 12:00:00',500000);

-- HD140 -> DP140
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD140','P002',1,'2024-06-29 14:00:00','2024-07-01 12:00:00',2000000);

-- HD141 -> DP141
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD141','P003',1,'2024-01-17 14:00:00','2024-01-19 12:00:00',500000);

-- HD142 -> DP142
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD142','P004',1,'2024-04-03 14:00:00','2024-04-05 12:00:00',800000);

-- HD143 -> DP143
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD143','P005',1,'2024-02-14 14:00:00','2024-02-16 12:00:00',1500000);

-- HD144 -> DP144
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD144','P006',1,'2024-05-30 14:00:00','2024-06-01 12:00:00',2000000);

-- HD145 -> DP145
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD145','P007',1,'2024-03-10 14:00:00','2024-03-12 12:00:00',500000);

-- HD146 -> DP146
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD146','P008',1,'2024-06-05 14:00:00','2024-06-07 12:00:00',800000);

-- HD147 -> DP147 (2 phòng)
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD147','P009',1,'2024-01-21 14:00:00','2024-01-23 12:00:00',500000);
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD147','P010',1,'2024-01-21 14:00:00','2024-01-23 12:00:00',800000);

-- HD148 -> DP148
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD148','P011',1,'2024-04-23 14:00:00','2024-04-25 12:00:00',1500000);

-- HD149 -> DP149
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD149','P012',1,'2024-02-09 14:00:00','2024-02-11 12:00:00',500000);

-- HD150 -> DP150
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD150','P013',1,'2024-05-17 14:00:00','2024-05-19 12:00:00',2000000);

-- HD151 -> DP151
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD151','P014',1,'2024-03-31 14:00:00','2024-04-02 12:00:00',800000);

-- HD152 -> DP152
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD152','P015',1,'2024-06-18 14:00:00','2024-06-20 12:00:00',1500000);

-- HD153 -> DP153
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD153','P016',1,'2024-01-26 14:00:00','2024-01-28 12:00:00',500000);

-- HD154 -> DP154
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD154','P017',1,'2024-04-11 14:00:00','2024-04-13 12:00:00',800000);

-- HD155 -> DP155
INSERT INTO ChiTietHoaDonPhong (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
VALUES ('HD155','P018',1,'2024-02-22 14:00:00','2024-02-24 12:00:00',1500000);

-- HD156 -> DP156
INSERT INTO ChiTietHoaDonPhong VALUES ('HD156','P019',1,'2024-05-09','2024-05-11',2000000);

-- HD157 -> DP157
INSERT INTO ChiTietHoaDonPhong VALUES ('HD157','P020',1,'2024-03-20','2024-03-22',500000);

-- HD158 -> DP158
INSERT INTO ChiTietHoaDonPhong VALUES ('HD158','P021',1,'2024-06-13','2024-06-15',800000);

-- HD159 -> DP159 (2 phòng)
INSERT INTO ChiTietHoaDonPhong VALUES ('HD159','P022',1,'2024-01-29','2024-01-31',500000);
INSERT INTO ChiTietHoaDonPhong VALUES ('HD159','P023',1,'2024-01-29','2024-01-31',800000);

-- HD160 -> DP160
INSERT INTO ChiTietHoaDonPhong VALUES ('HD160','P024',1,'2024-04-19','2024-04-21',2000000);

-- HD161 -> DP161
INSERT INTO ChiTietHoaDonPhong VALUES ('HD161','P025',1,'2024-02-04','2024-02-06',500000);

-- HD162 -> DP162
INSERT INTO ChiTietHoaDonPhong VALUES ('HD162','P026',1,'2024-05-22','2024-05-24',800000);

-- HD163 -> DP163
INSERT INTO ChiTietHoaDonPhong VALUES ('HD163','P027',1,'2024-03-08','2024-03-10',1500000);

-- HD164 -> DP164
INSERT INTO ChiTietHoaDonPhong VALUES ('HD164','P028',1,'2024-06-24','2024-06-26',2000000);

-- HD165 -> DP165
INSERT INTO ChiTietHoaDonPhong VALUES ('HD165','P029',1,'2024-01-11','2024-01-13',500000);

-- HD166 -> DP166
INSERT INTO ChiTietHoaDonPhong VALUES ('HD166','P030',1,'2024-04-26','2024-04-28',800000);

-- HD167 -> DP167
INSERT INTO ChiTietHoaDonPhong VALUES ('HD167','P031',1,'2024-02-16','2024-02-18',1500000);

-- HD168 -> DP168
INSERT INTO ChiTietHoaDonPhong VALUES ('HD168','P032',1,'2024-06-01','2024-06-03',2000000);

-- HD169 -> DP169
INSERT INTO ChiTietHoaDonPhong VALUES ('HD169','P033',1,'2024-03-27','2024-03-29',500000);

-- HD170 -> DP170
INSERT INTO ChiTietHoaDonPhong VALUES ('HD170','P034',1,'2024-06-09','2024-06-11',800000);

-- HD171 -> DP171 (3 phòng)
INSERT INTO ChiTietHoaDonPhong VALUES ('HD171','P035',1,'2024-01-30','2024-02-01',500000);
INSERT INTO ChiTietHoaDonPhong VALUES ('HD171','P036',1,'2024-01-30','2024-02-01',800000);
INSERT INTO ChiTietHoaDonPhong VALUES ('HD171','P037',1,'2024-01-30','2024-02-01',1500000);

-- HD172 -> DP172
INSERT INTO ChiTietHoaDonPhong VALUES ('HD172','P038',1,'2024-04-07','2024-04-09',2000000);

-- HD173 -> DP173
INSERT INTO ChiTietHoaDonPhong VALUES ('HD173','P039',1,'2024-02-25','2024-02-27',500000);

-- HD174 -> DP174
INSERT INTO ChiTietHoaDonPhong VALUES ('HD174','P040',1,'2024-05-20','2024-05-22',800000);

-- HD175 -> DP175
INSERT INTO ChiTietHoaDonPhong VALUES ('HD175','P041',1,'2024-03-15','2024-03-17',1500000);

-- HD176 -> DP176
INSERT INTO ChiTietHoaDonPhong VALUES ('HD176','P042',1,'2024-06-05','2024-06-07',2000000);

-- HD177 -> DP177 (2 phòng)
INSERT INTO ChiTietHoaDonPhong VALUES ('HD177','P043',1,'2024-02-02','2024-02-04',500000);
INSERT INTO ChiTietHoaDonPhong VALUES ('HD177','P045',1,'2024-02-02','2024-02-04',800000);

-- HD178 -> DP178
INSERT INTO ChiTietHoaDonPhong VALUES ('HD178','P047',1,'2024-04-29','2024-05-01',1500000);

-- HD179 -> DP179 (3 phòng)
INSERT INTO ChiTietHoaDonPhong VALUES ('HD179','P048',1,'2024-02-20','2024-02-22',500000);
INSERT INTO ChiTietHoaDonPhong VALUES ('HD179','P049',1,'2024-02-20','2024-02-22',800000);
INSERT INTO ChiTietHoaDonPhong VALUES ('HD179','P050',1,'2024-02-20','2024-02-22',1500000);

-- HD180 -> DP180
INSERT INTO ChiTietHoaDonPhong VALUES ('HD180','P001',1,'2024-05-16','2024-05-18',2000000);


ALTER TABLE ChiTietHoaDonPhong
ADD phuThu DECIMAL(18,2) DEFAULT 0;












