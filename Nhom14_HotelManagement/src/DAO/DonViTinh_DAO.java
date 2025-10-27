package DAO;

import connectDB.ConnectDB;
import entity.DonViTinh;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DonViTinh_DAO {

    // Lấy tất cả
    public List<DonViTinh> getAll() {
        List<DonViTinh> ds = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        if (con == null) return ds;

        String sql = "SELECT maDVT, tenDVT FROM DonViTinh ORDER BY maDVT";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) ds.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return ds;
    }

    // Tìm theo mã
    public DonViTinh findById(String ma) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return null;

        String sql = "SELECT maDVT, tenDVT FROM DonViTinh WHERE maDVT=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ma);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    // Thêm
    public boolean insert(DonViTinh x) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return false;

        String sql = "INSERT INTO DonViTinh(maDVT, tenDVT) VALUES(?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, x.getMaDVT());
            ps.setString(2, x.getTenDVT());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // Sửa
    public boolean update(DonViTinh x) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return false;

        String sql = "UPDATE DonViTinh SET tenDVT=? WHERE maDVT=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, x.getTenDVT());
            ps.setString(2, x.getMaDVT());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // Xóa
    public boolean delete(String ma) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return false;

        String sql = "DELETE FROM DonViTinh WHERE maDVT=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ma);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // Tìm kiếm theo từ khóa (mã / tên)
    public List<DonViTinh> search(String keyword) {
        List<DonViTinh> ds = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        if (con == null) return ds;

        String sql = """
                     SELECT maDVT, tenDVT
                     FROM DonViTinh
                     WHERE maDVT LIKE ? OR tenDVT LIKE ?
                     ORDER BY maDVT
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
    private static DonViTinh mapRow(ResultSet rs) throws SQLException {
        return new DonViTinh(
                rs.getString("maDVT"),
                rs.getString("tenDVT")
        );
    }
}
