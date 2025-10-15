package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.DichVu;

public class DichVu_DAO {

    // ===== 1. Thêm dịch vụ =====
    public boolean themDichVu(DichVu dv) {
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        int n = 0;
        try {
            String sql = "INSERT INTO DICHVU (maDV, tenDV, giaDV, loaiDV) VALUES (?, ?, ?, ?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, dv.getMaDV());
            ps.setString(2, dv.getTenDV());
            ps.setDouble(3, dv.getGiaDV());
            ps.setString(4, dv.getLoaiDV());
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(ps, null);
        }
        return n > 0;
    }

    // ===== 2. Sửa dịch vụ =====
    public boolean suaDichVu(DichVu dv) {
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        int n = 0;
        try {
            String sql = "UPDATE DICHVU SET tenDV=?, giaDV=?, loaiDV=? WHERE maDV=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, dv.getTenDV());
            ps.setDouble(2, dv.getGiaDV());
            ps.setString(3, dv.getLoaiDV());
            ps.setString(4, dv.getMaDV());
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(ps, null);
        }
        return n > 0;
    }

    // ===== 3. Xóa dịch vụ =====
    public boolean xoaDichVu(String maDV) {
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        int n = 0;
        try {
            String sql = "DELETE FROM DICHVU WHERE maDV=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, maDV);
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(ps, null);
        }
        return n > 0;
    }

    // ===== 4. Tìm theo mã =====
    public DichVu timDichVuTheoMa(String maDV) {
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        DichVu dv = null;
        try {
            String sql = "SELECT maDV, tenDV, giaDV, loaiDV FROM DICHVU WHERE maDV=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, maDV);
            rs = ps.executeQuery();
            if (rs.next()) {
                dv = mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(ps, rs);
        }
        return dv;
    }

    // ===== 5. Lấy tất cả dịch vụ =====
    public List<DichVu> getAllDichVu() {
        List<DichVu> ds = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        Statement st = null;
        ResultSet rs = null;
        try {
            st = con.createStatement();
            rs = st.executeQuery("SELECT maDV, tenDV, giaDV, loaiDV FROM DICHVU ORDER BY maDV");
            while (rs.next()) ds.add(mapRow(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (st != null) try { st.close(); } catch (SQLException ignored) {}
            if (rs != null) try { rs.close(); } catch (SQLException ignored) {}
        }
        return ds;
    }

    // ===== 6. Tìm kiếm theo tên / loại (keyword) =====
    public List<DichVu> timKiemDichVu(String keyword) {
        List<DichVu> ds = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            String sql = """
                    SELECT maDV, tenDV, giaDV, loaiDV
                    FROM DICHVU
                    WHERE tenDV LIKE ? OR loaiDV LIKE ?
                    """;
            ps = con.prepareStatement(sql);
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            rs = ps.executeQuery();
            while (rs.next()) ds.add(mapRow(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(ps, rs);
        }
        return ds;
    }

    // ===== 7. Lọc theo loại (tiện cho combobox) =====
    public List<DichVu> getByLoai(String loaiDV) {
        List<DichVu> ds = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT maDV, tenDV, giaDV, loaiDV FROM DICHVU WHERE loaiDV = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, loaiDV);
            rs = ps.executeQuery();
            while (rs.next()) ds.add(mapRow(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(ps, rs);
        }
        return ds;
    }

    // ===== 8. Cập nhật giá nhanh (tuỳ chọn) =====
    public boolean capNhatGia(String maDV, double giaMoi) {
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        int n = 0;
        try {
            String sql = "UPDATE DICHVU SET giaDV=? WHERE maDV=?";
            ps = con.prepareStatement(sql);
            ps.setDouble(1, giaMoi);
            ps.setString(2, maDV);
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(ps, null);
        }
        return n > 0;
    }

    // ===== Helpers =====
    private static DichVu mapRow(ResultSet rs) throws SQLException {
        return new DichVu(
                rs.getString("maDV"),
                rs.getString("tenDV"),
                rs.getDouble("giaDV"),
                rs.getString("loaiDV")
        );
    }

    private static void close(PreparedStatement ps, ResultSet rs) {
        if (rs != null) try { rs.close(); } catch (SQLException ignored) {}
        if (ps != null) try { ps.close(); } catch (SQLException ignored) {}
    }
}
