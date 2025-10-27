package DAO;

import connectDB.ConnectDB;
import entity.KhachHang;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class quanlyKH_DAO {

    // Thêm
    public boolean themKhachHang(KhachHang kh) {
        String sql = "INSERT INTO KHACHHANG (maKH, hoTen, ngaySinh, gioiTinh, soCCCD, soDienThoai, quocTich, email, diaChi, queQuan) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, kh.getMaKH());
            ps.setString(2, kh.getHoTen());
            ps.setDate(3, kh.getNgaySinh() == null ? null : Date.valueOf(kh.getNgaySinh()));
            ps.setString(4, kh.getGioiTinh());
            ps.setString(5, kh.getSoCCCD());
            ps.setString(6, kh.getSoDienThoai());
            ps.setString(7, kh.getQuocTich());
            ps.setString(8, kh.getEmail());
            ps.setString(9, kh.getDiaChi());
            ps.setString(10, kh.getQueQuan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); return false;
        }
    }

    // Sửa
    public boolean suaKhachHang(KhachHang kh) {
        String sql = "UPDATE KHACHHANG SET hoTen=?, ngaySinh=?, gioiTinh=?, soCCCD=?, soDienThoai=?, quocTich=?, email=?, diaChi=?, queQuan=? " +
                     "WHERE maKH=?";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, kh.getHoTen());
            ps.setDate(2, kh.getNgaySinh() == null ? null : Date.valueOf(kh.getNgaySinh()));
            ps.setString(3, kh.getGioiTinh());
            ps.setString(4, kh.getSoCCCD());
            ps.setString(5, kh.getSoDienThoai());
            ps.setString(6, kh.getQuocTich());
            ps.setString(7, kh.getEmail());
            ps.setString(8, kh.getDiaChi());
            ps.setString(9, kh.getQueQuan());
            ps.setString(10, kh.getMaKH());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); return false;
        }
    }

    // Xóa
    public boolean xoaKhachHang(String maKH) {
        String sql = "DELETE FROM KHACHHANG WHERE maKH=?";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maKH);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); return false;
        }
    }

    // Tìm theo mã
    public KhachHang timTheoMa(String maKH) {
        String sql = "SELECT * FROM KHACHHANG WHERE maKH=?";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maKH);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    // Lấy tất cả
    public List<KhachHang> getAll() {
        List<KhachHang> list = new ArrayList<>();
        String sql = "SELECT * FROM KHACHHANG ORDER BY maKH";
        try (Connection con = ConnectDB.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // Tìm kiếm theo tên/điện thoại/CCCD
    public List<KhachHang> search(String keyword) {
        List<KhachHang> list = new ArrayList<>();
        String sql = "SELECT * FROM KHACHHANG WHERE hoTen LIKE ? OR soDienThoai LIKE ? OR soCCCD LIKE ?";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw); ps.setString(2, kw); ps.setString(3, kw);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    private KhachHang map(ResultSet rs) throws SQLException {
        Date d = rs.getDate("ngaySinh");
        LocalDate ns = (d == null ? null : d.toLocalDate());
        return new KhachHang(
                rs.getString("maKH"),
                rs.getString("hoTen"),
                ns,
                rs.getString("gioiTinh"),
                rs.getString("soCCCD"),
                rs.getString("soDienThoai"),
                rs.getString("quocTich"),
                rs.getString("email"),
                rs.getString("diaChi"),
                rs.getString("queQuan")
        );
    }
}

