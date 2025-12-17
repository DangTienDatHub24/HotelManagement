package DAO;

import java.sql.*;
import java.time.YearMonth;
import java.util.*;
import connectDB.ConnectDB;
import entity.ChiTietHoaDonDichVu;
import entity.ChiTietHoaDonPhong;
import entity.ChitietPhieuDatDichVu;
import entity.DichVu;
import entity.DonViTinh;
import entity.HoaDon;
import entity.KhachHang;
import entity.LoaiDichVu;
import entity.NhanVien;
import entity.PhieuDatPhong;
import entity.Phong;

public class HoaDon_DAO {
    private Connection con;

    public HoaDon_DAO() {
        ConnectDB.getInstance().connect();
        con = ConnectDB.getConnection();
    }

    // ===== Thống kê doanh thu theo NGÀY trong 1 tháng cụ thể =====
    public Map<Integer, Double> thongKeTheoNgay(int thang, int nam) {
        Map<Integer, Double> result = new TreeMap<>();

        String sql = """
            SELECT Ngay, SUM(TongTien) * 1.1 AS TongTien
            FROM (
                SELECT DAY(hd.ngayLap) AS Ngay,
                       SUM(ISNULL(ctp.donGia,0)) 
                       + SUM(ISNULL(ctdv.gia * ctdv.soLuong,0)) AS TongTien
                FROM HoaDon hd
                LEFT JOIN ChiTietHoaDonPhong ctp ON hd.maHoaDon = ctp.maHoaDon
                LEFT JOIN ChiTietHoaDonDichVu ctdv ON hd.maHoaDon = ctdv.maHD
                WHERE MONTH(hd.ngayLap) = ? AND YEAR(hd.ngayLap) = ?
                GROUP BY hd.maHoaDon, DAY(hd.ngayLap)
            ) AS X
            GROUP BY Ngay
            ORDER BY Ngay
        """;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, thang);
            ps.setInt(2, nam);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.put(rs.getInt("Ngay"), rs.getDouble("TongTien"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Bổ sung ngày thiếu
        int soNgay = YearMonth.of(nam, thang).lengthOfMonth();
        for (int i = 1; i <= soNgay; i++) {
            result.putIfAbsent(i, 0.0);
        }

        return result;
    }

    // ===== Thống kê doanh thu theo THÁNG trong 1 năm =====
    public Map<Integer, Double> thongKeTheoThang(int nam) {
        Map<Integer, Double> result = new TreeMap<>();

        String sql = """
            SELECT Thang, SUM(TongTien) * 1.1 AS TongTien
            FROM (
                SELECT MONTH(hd.ngayLap) AS Thang,
                       SUM(ISNULL(ctp.donGia,0)) 
                       + SUM(ISNULL(ctdv.gia * ctdv.soLuong,0)) AS TongTien
                FROM HoaDon hd
                LEFT JOIN ChiTietHoaDonPhong ctp ON hd.maHoaDon = ctp.maHoaDon
                LEFT JOIN ChiTietHoaDonDichVu ctdv ON hd.maHoaDon = ctdv.maHD
                WHERE YEAR(hd.ngayLap) = ?
                GROUP BY hd.maHoaDon, MONTH(hd.ngayLap)
            ) AS X
            GROUP BY Thang
            ORDER BY Thang
        """;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, nam);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.put(rs.getInt("Thang"), rs.getDouble("TongTien"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        for (int i = 1; i <= 12; i++) {
            result.putIfAbsent(i, 0.0);
        }

        return result;
    }

    // ===== Thống kê doanh thu theo NĂM =====
    public Map<Integer, Double> thongKeTheoNam() {
        Map<Integer, Double> result = new TreeMap<>();

        String sql = """
            SELECT Nam, SUM(TongTien) * 1.1 AS TongTien
            FROM (
                SELECT YEAR(hd.ngayLap) AS Nam,
                       SUM(ISNULL(ctp.donGia,0)) 
                       + SUM(ISNULL(ctdv.gia * ctdv.soLuong,0)) AS TongTien
                FROM HoaDon hd
                LEFT JOIN ChiTietHoaDonPhong ctp ON hd.maHoaDon = ctp.maHoaDon
                LEFT JOIN ChiTietHoaDonDichVu ctdv ON hd.maHoaDon = ctdv.maHD
                GROUP BY hd.maHoaDon, YEAR(hd.ngayLap)
            ) AS X
            GROUP BY Nam
            ORDER BY Nam
        """;

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                result.put(rs.getInt("Nam"), rs.getDouble("TongTien"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
    public List<HoaDon> getAllHoaDon() {
        List<HoaDon> list = new ArrayList<>();
        String sql = """
            SELECT hd.maHoaDon, hd.ngayLap, hd.thue, hd.trangThai,
                   kh.maKH, kh.hoTen AS tenKH,
                   nv.maNV, nv.hoTen AS tenNV,
                   pdp.maDatPhong
            FROM HoaDon hd
            JOIN KhachHang kh ON hd.maKH = kh.maKH
            JOIN NhanVien nv ON hd.maNV = nv.maNV
            JOIN PhieuDatPhong pdp ON hd.maDatPhong = pdp.maDatPhong
            ORDER BY hd.ngayLap DESC
        """;

        try (Connection con = ConnectDB.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setMaHoaDon(rs.getString("maHoaDon"));
                hd.setNgayLap(rs.getTimestamp("ngayLap").toLocalDateTime());
                hd.setThue(rs.getDouble("thue"));
                hd.setTrangThai(rs.getString("trangThai"));

                KhachHang kh = new KhachHang();
                kh.setMaKH(rs.getString("maKH"));
                kh.setHoTen(rs.getString("tenKH"));
                hd.setKhachHang(kh);

                NhanVien nv = new NhanVien();
                nv.setMaNV(rs.getString("maNV"));
                nv.setHoTen(rs.getString("tenNV"));
                hd.setNhanVien(nv);

                PhieuDatPhong pdp = new PhieuDatPhong();
                pdp.setMaDatPhong(rs.getString("maDatPhong"));
                hd.setPhieuDatPhong(pdp);

                list.add(hd);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public List<HoaDon> getHoaDonTheoTrangThai(String trangThai) {
        List<HoaDon> list = new ArrayList<>();
        String sql = """
            SELECT hd.maHoaDon, hd.ngayLap, hd.thue, hd.trangThai,
                   kh.maKH, kh.hoTen AS tenKH,
                   nv.maNV, nv.hoTen AS tenNV,
                   pdp.maDatPhong
            FROM HoaDon hd
            JOIN KhachHang kh ON hd.maKH = kh.maKH
            JOIN NhanVien nv ON hd.maNV = nv.maNV
            JOIN PhieuDatPhong pdp ON hd.maDatPhong = pdp.maDatPhong
            WHERE hd.trangThai = ?
            ORDER BY hd.ngayLap DESC
        """;

        try (Connection con = ConnectDB.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, trangThai);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setMaHoaDon(rs.getString("maHoaDon"));
                hd.setNgayLap(rs.getTimestamp("ngayLap").toLocalDateTime());
                hd.setThue(rs.getDouble("thue"));
                hd.setTrangThai(rs.getString("trangThai"));

                KhachHang kh = new KhachHang();
                kh.setMaKH(rs.getString("maKH"));
                kh.setHoTen(rs.getString("tenKH"));
                hd.setKhachHang(kh);

                NhanVien nv = new NhanVien();
                nv.setMaNV(rs.getString("maNV"));
                nv.setHoTen(rs.getString("tenNV"));
                hd.setNhanVien(nv);

                PhieuDatPhong pdp = new PhieuDatPhong();
                pdp.setMaDatPhong(rs.getString("maDatPhong"));
                hd.setPhieuDatPhong(pdp);

                list.add(hd);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public List<HoaDon> timKiemHoaDon(String tuKhoa) {
        List<HoaDon> list = new ArrayList<>();
        String sql = """
            SELECT hd.maHoaDon, hd.ngayLap, hd.thue, hd.trangThai,
                   kh.maKH, kh.hoTen AS tenKH, kh.soCCCD, kh.soDienThoai,
                   nv.maNV, nv.hoTen AS tenNV,
                   pdp.maDatPhong
            FROM HoaDon hd
            JOIN KhachHang kh ON hd.maKH = kh.maKH
            JOIN NhanVien nv ON hd.maNV = nv.maNV
            JOIN PhieuDatPhong pdp ON hd.maDatPhong = pdp.maDatPhong
            WHERE hd.maHoaDon LIKE ?
               OR kh.hoTen LIKE ?
               OR kh.soCCCD LIKE ?
               OR kh.soDienThoai LIKE ?
            ORDER BY hd.ngayLap DESC
        """;

        try (Connection con = ConnectDB.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            String pattern = "%" + tuKhoa + "%";
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            stmt.setString(3, pattern);
            stmt.setString(4, pattern);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setMaHoaDon(rs.getString("maHoaDon"));
                hd.setNgayLap(rs.getTimestamp("ngayLap").toLocalDateTime());
                hd.setThue(rs.getDouble("thue"));
                hd.setTrangThai(rs.getString("trangThai"));

                KhachHang kh = new KhachHang();
                kh.setMaKH(rs.getString("maKH"));
                kh.setHoTen(rs.getString("tenKH"));
                hd.setKhachHang(kh);

                NhanVien nv = new NhanVien();
                nv.setMaNV(rs.getString("maNV"));
                nv.setHoTen(rs.getString("tenNV"));
                hd.setNhanVien(nv);

                PhieuDatPhong pdp = new PhieuDatPhong();
                pdp.setMaDatPhong(rs.getString("maDatPhong"));
                hd.setPhieuDatPhong(pdp);

                list.add(hd);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public List<String> getDanhSachPhongTheoHoaDon(String maHoaDon) {
        List<String> list = new ArrayList<>();
        String sql = """
            SELECT p.soPhong
            FROM ChiTietHoaDonPhong cthp
            JOIN Phong p ON cthp.maPhong = p.maPhong
            WHERE cthp.maHoaDon = ?
        """;

        try (Connection con = ConnectDB.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, maHoaDon);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("soPhong"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public ArrayList<ChitietPhieuDatDichVu> getDanhSachDichVuTheoHoaDon(String maHoaDon) {
        ArrayList<ChitietPhieuDatDichVu> list = new ArrayList<>();
        ConnectDB.getInstance();
        Connection con = ConnectDB.getConnection();

        String sql = """
            SELECT dv.tenDV, ldv.tenLoaiDV, cthddv.soLuong, dvt.tenDVT,
                   cthddv.gia, cthddv.ngayDat, p.soPhong
            FROM ChiTietHoaDonDichVu cthddv
            JOIN DichVu dv ON dv.maDV = cthddv.maDV
            JOIN LoaiDichVu ldv ON ldv.maLoaiDV = dv.maLoaiDV
            JOIN DonViTinh dvt ON dvt.maDVT = dv.maDVT
            JOIN Phong p ON p.maPhong = cthddv.maPhong
            WHERE cthddv.maHD = ?
            ORDER BY cthddv.ngayDat DESC
        """;

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, maHoaDon);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ChitietPhieuDatDichVu ct = new ChitietPhieuDatDichVu();
                ct.setSoLuong(rs.getInt("soLuong"));
                ct.setGia(rs.getDouble("gia"));

                // Phòng
                Phong p = new Phong();
                p.setSoPhong(rs.getString("soPhong"));
                ct.setPhong(p);

                // Ngày đặt
                Timestamp ts = rs.getTimestamp("ngayDat");
                if (ts != null) {
                    ct.setNgayDat(ts.toLocalDateTime());
                }

                // Dịch vụ
                DichVu dv = new DichVu();
                dv.setTenDV(rs.getString("tenDV"));

                // Loại dịch vụ
                LoaiDichVu ldv = new LoaiDichVu();
                ldv.setTenLoaiDV(rs.getString("tenLoaiDV"));
                dv.setLoaiDichVu(ldv);

                // Đơn vị tính
                DonViTinh dvt = new DonViTinh();
                dvt.setTenDVT(rs.getString("tenDVT"));
                dv.setDonViTinh(dvt);

                ct.setDichVu(dv);

                list.add(ct);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
   
    /**
     * Tính tổng tiền của một hóa đơn (bao gồm tiền phòng + tiền dịch vụ + thuế)
     * @param maHoaDon Mã hóa đơn cần tính
     * @return Tổng tiền (double)
     */
    public double tinhTongTienHoaDon(String maHoaDon) {
        double tongTien = 0.0;

        try {
            Connection con = ConnectDB.getConnection();

            // 1. Tiền phòng từ ChiTietHoaDonPhong
            String sqlPhong = "SELECT SUM(soLuong * donGia) AS tongPhong " +
                              "FROM ChiTietHoaDonPhong " +
                              "WHERE maHoaDon = ?";
            PreparedStatement stmtPhong = con.prepareStatement(sqlPhong);
            stmtPhong.setString(1, maHoaDon);
            ResultSet rsPhong = stmtPhong.executeQuery();
            if (rsPhong.next()) {
                tongTien += rsPhong.getDouble("tongPhong");
            }

            // 2. Tiền dịch vụ từ ChiTietHoaDonDichVu
            String sqlDichVu = "SELECT SUM(soLuong * gia) AS tongDichVu " +
                               "FROM ChiTietHoaDonDichVu " +
                               "WHERE maHD = ?";
            PreparedStatement stmtDV = con.prepareStatement(sqlDichVu);
            stmtDV.setString(1, maHoaDon);
            ResultSet rsDV = stmtDV.executeQuery();
            if (rsDV.next()) {
                tongTien += rsDV.getDouble("tongDichVu");
            }

            // 3. Thuế VAT (đã có cột thue trong bảng HoaDon)
            String sqlThue = "SELECT thue FROM HoaDon WHERE maHoaDon = ?";
            PreparedStatement stmtThue = con.prepareStatement(sqlThue);
            stmtThue.setString(1, maHoaDon);
            ResultSet rsThue = stmtThue.executeQuery();
            if (rsThue.next()) {
                tongTien += rsThue.getDouble("thue");
            }

            // Nếu bạn có khuyến mãi (HoaDon_KhuyenMai) → trừ đi ở đây (tùy chọn)
            // Ví dụ:
            /*
            String sqlKM = "SELECT SUM(km.giaTri) AS giamGia " +
                           "FROM HoaDon_KhuyenMai hdkm " +
                           "JOIN KhuyenMai km ON hdkm.maKM = km.maKM " +
                           "WHERE hdkm.maHoaDon = ?";
            PreparedStatement stmtKM = con.prepareStatement(sqlKM);
            stmtKM.setString(1, maHoaDon);
            ResultSet rsKM = stmtKM.executeQuery();
            if (rsKM.next()) {
                tongTien -= rsKM.getDouble("giamGia");
            }
            */

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tongTien;
    }
    /**
     * Tính tổng tiền phòng của một hóa đơn (từ bảng ChiTietHoaDonPhong)
     * @param maHoaDon Mã hóa đơn cần tính
     * @return Tổng tiền phòng (double)
     */
    public double tinhTongTienPhong(String maHoaDon) {
        double tongTienPhong = 0.0;
        try {
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT SUM(soLuong * donGia) AS tongPhong " +
                         "FROM ChiTietHoaDonPhong " +
                         "WHERE maHoaDon = ?";

            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, maHoaDon);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                tongTienPhong = rs.getDouble("tongPhong");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tongTienPhong;
    }
    /**
     * Lấy danh sách chi tiết phòng đã sử dụng trong một hóa đơn
     * @param maHoaDon Mã hóa đơn
     * @return List<ChiTietHoaDonPhong> chứa thông tin phòng, ngày nhận, ngày trả, đơn giá...
     */
    public List<ChiTietHoaDonPhong> getChiTietPhongTheoHoaDon(String maHoaDon) {
        List<ChiTietHoaDonPhong> list = new ArrayList<>();
        try {
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT cthp.*, p.soPhong " +
                         "FROM ChiTietHoaDonPhong cthp " +
                         "JOIN Phong p ON cthp.maPhong = p.maPhong " +
                         "WHERE cthp.maHoaDon = ? " +
                         "ORDER BY cthp.thoiGianNhan";

            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, maHoaDon);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ChiTietHoaDonPhong ct = new ChiTietHoaDonPhong();

                // Thông tin phòng
                Phong phong = new Phong();
                phong.setMaPhong(rs.getString("maPhong"));
                phong.setSoPhong(rs.getString("soPhong"));
                ct.setPhong(phong);

                // Các trường khác
                ct.setSoLuong(rs.getInt("soLuong"));
                ct.setDonGia(rs.getDouble("donGia"));
                ct.setThoiGianNhan(rs.getTimestamp("thoiGianNhan").toLocalDateTime());
                ct.setThoiGianTra(rs.getTimestamp("thoiGianTra").toLocalDateTime());

                // Gán mã hóa đơn
                HoaDon hd = new HoaDon();
                hd.setMaHoaDon(maHoaDon);
                ct.setHoaDon(hd);

                list.add(ct);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public double getTongPhuThuTheoMaHoaDon(String maHoaDon) {
        double tongPhuThu = 0;

        try {
            Connection con = ConnectDB.getConnection();

            String sql = """
                SELECT SUM(phuThu) AS tongPhuThu
                FROM ChiTietHoaDonPhong
                WHERE maHoaDon = ?
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maHoaDon);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                tongPhuThu = rs.getDouble("tongPhuThu");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tongPhuThu;
    }
}