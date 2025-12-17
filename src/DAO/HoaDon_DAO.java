package DAO;

import java.sql.*;
import java.time.YearMonth;
import java.util.*;
import connectDB.ConnectDB;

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
            SELECT DAY(hd.ngayLap) AS Ngay,
                   SUM(ISNULL(ctp.donGia,0) + ISNULL(ctdv.gia * ctdv.soLuong,0)) * 1.1 AS TongTien
            FROM HoaDon hd
            LEFT JOIN ChiTietHoaDonPhong ctp ON hd.maHoaDon = ctp.maHoaDon
            LEFT JOIN ChiTietHoaDonDichVu ctdv ON hd.maHoaDon = ctdv.maHD
            WHERE MONTH(hd.ngayLap) = ? AND YEAR(hd.ngayLap) = ?
            GROUP BY DAY(hd.ngayLap)
        """;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, thang);
            ps.setInt(2, nam);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int ngay = rs.getInt("Ngay");
                    double tong = rs.getDouble("TongTien");
                    result.put(ngay, tong);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Bổ sung đủ ngày trong tháng (nếu không có dữ liệu => 0)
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
            SELECT MONTH(hd.ngayLap) AS Thang,
                   SUM(ISNULL(ctp.donGia,0) + ISNULL(ctdv.gia * ctdv.soLuong,0)) * 1.1 AS TongTien
            FROM HoaDon hd
            LEFT JOIN ChiTietHoaDonPhong ctp ON hd.maHoaDon = ctp.maHoaDon
            LEFT JOIN ChiTietHoaDonDichVu ctdv ON hd.maHoaDon = ctdv.maHD
            WHERE YEAR(hd.ngayLap) = ?
            GROUP BY MONTH(hd.ngayLap)
        """;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, nam);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int thang = rs.getInt("Thang");
                    double tong = rs.getDouble("TongTien");
                    result.put(thang, tong);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Bổ sung đủ 12 tháng
        for (int i = 1; i <= 12; i++) {
            result.putIfAbsent(i, 0.0);
        }

        return result;
    }

    // ===== Thống kê doanh thu theo NĂM =====
    public Map<Integer, Double> thongKeTheoNam() {
        Map<Integer, Double> result = new TreeMap<>();

        String sql = """
            SELECT YEAR(hd.ngayLap) AS Nam,
                   SUM(ISNULL(ctp.donGia,0) + ISNULL(ctdv.gia * ctdv.soLuong,0)) * 1.1 AS TongTien
            FROM HoaDon hd
            LEFT JOIN ChiTietHoaDonPhong ctp ON hd.maHoaDon = ctp.maHoaDon
            LEFT JOIN ChiTietHoaDonDichVu ctdv ON hd.maHoaDon = ctdv.maHD
            GROUP BY YEAR(hd.ngayLap)
            ORDER BY Nam
        """;

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int nam = rs.getInt("Nam");
                double tong = rs.getDouble("TongTien");
                result.put(nam, tong);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
}