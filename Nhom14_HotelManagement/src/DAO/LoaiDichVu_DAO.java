package DAO;

import connectDB.ConnectDB;
import entity.LoaiDichVu;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoaiDichVu_DAO {

    // Lấy tất cả
    public List<LoaiDichVu> getAll() {
        List<LoaiDichVu> ds = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        if (con == null) return ds;

        String sql = "SELECT maLoaiDV, tenLoaiDV FROM LoaiDichVu ORDER BY maLoaiDV";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) ds.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return ds;
    }

    // Tìm theo mã
    public LoaiDichVu findById(String ma) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return null;

        String sql = "SELECT maLoaiDV, tenLoaiDV FROM LoaiDichVu WHERE maLoaiDV=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ma);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    // Thêm
    public boolean insert(LoaiDichVu x) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return false;

        String sql = "INSERT INTO LoaiDichVu(maLoaiDV, tenLoaiDV) VALUES(?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, x.getMaLoaiDV());
            ps.setString(2, x.getTenLoaiDV());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // Sửa
    public boolean update(LoaiDichVu x) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return false;

        String sql = "UPDATE LoaiDichVu SET tenLoaiDV=? WHERE maLoaiDV=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, x.getTenLoaiDV());
            ps.setString(2, x.getMaLoaiDV());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // Xóa
    public boolean delete(String ma) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return false;

        String sql = "DELETE FROM LoaiDichVu WHERE maLoaiDV=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ma);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // Tìm kiếm theo từ khóa (mã / tên)
    public List<LoaiDichVu> search(String keyword) {
        List<LoaiDichVu> ds = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        if (con == null) return ds;

        String sql = """
                     SELECT maLoaiDV, tenLoaiDV
                     FROM LoaiDichVu
                     WHERE maLoaiDV LIKE ? OR tenLoaiDV LIKE ?
                     ORDER BY maLoaiDV
                     """;
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw); ps.setString(2, kw);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(mapRow(rs));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return ds;
    }

    // Map 1 dòng
    private static LoaiDichVu mapRow(ResultSet rs) throws SQLException {
        return new LoaiDichVu(
                rs.getString("maLoaiDV"),
                rs.getString("tenLoaiDV")
        );
    }
}
