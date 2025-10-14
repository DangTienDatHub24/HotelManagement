package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.PhieuDatPhong;
import entity.Phong;

public class QuanLyPhong_DAO {

    // ===== 1. Thêm phòng =====
    public boolean themPhong(Phong p) {
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        int n = 0;
        try {
            String sql = "INSERT INTO PHONG (maPhong, soPhong, loaiPhong, trangThai, giaPhong, tang) VALUES (?, ?, ?, ?, ?, ?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, p.getMaPhong());
            ps.setString(2, p.getSoPhong());
            ps.setString(3, p.getLoaiPhong());
            ps.setString(4, p.getTrangThai());
            ps.setDouble(5, p.getGiaPhong());
            ps.setInt(6, p.getTang());
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return n > 0;
    }

    // ===== 2. Sửa phòng =====
    public boolean suaPhong(Phong p) {
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        int n = 0;
        try {
            String sql = "UPDATE PHONG SET soPhong=?, loaiPhong=?, trangThai=?, giaPhong=?, tang=? WHERE maPhong=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, p.getSoPhong());
            ps.setString(2, p.getLoaiPhong());
            ps.setString(3, p.getTrangThai());
            ps.setDouble(4, p.getGiaPhong());
            ps.setInt(5, p.getTang());
            ps.setString(6, p.getMaPhong());
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return n > 0;
    }

    // ===== 3. Xóa phòng =====
    public boolean xoaPhong(String maPhong) {
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        int n = 0;
        try {
            String sql = "DELETE FROM PHONG WHERE maPhong = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, maPhong);
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return n > 0;
    }

    // ===== 4. Tìm phòng theo mã =====
    public Phong timPhongTheoMa(String maPhong) {
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Phong p = null;
        try {
            String sql = "SELECT * FROM PHONG WHERE maPhong = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, maPhong);
            rs = ps.executeQuery();
            if (rs.next()) {
                p = new Phong(
                        rs.getString("maPhong"),
                        rs.getString("soPhong"),
                        rs.getString("loaiPhong"),
                        rs.getString("trangThai"),
                        rs.getDouble("giaPhong"),
                        rs.getInt("tang")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return p;
    }

    // ===== 5. Lấy danh sách tất cả phòng =====
    public List<Phong> getAllPhong() {
        List<Phong> dsPhong = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        Statement stmt = null;
        ResultSet rs = null;

        try {
            stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT * FROM PHONG");
            while (rs.next()) {
                Phong p = new Phong(
                        rs.getString("maPhong"),
                        rs.getString("soPhong"),
                        rs.getString("loaiPhong"),
                        rs.getString("trangThai"),
                        rs.getDouble("giaPhong"),
                        rs.getInt("tang")
                );
                dsPhong.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return dsPhong;
    }

    // ===== 6. Tìm kiếm phòng theo loại hoặc trạng thái =====
    public List<Phong> timKiemPhong(String keyword) {
        List<Phong> dsPhong = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT * FROM PHONG WHERE loaiPhong LIKE ? OR trangThai LIKE ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            rs = ps.executeQuery();
            while (rs.next()) {
                Phong p = new Phong(
                        rs.getString("maPhong"),
                        rs.getString("soPhong"),
                        rs.getString("loaiPhong"),
                        rs.getString("trangThai"),
                        rs.getDouble("giaPhong"),
                        rs.getInt("tang")
                );
                dsPhong.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return dsPhong;
    }
    
    public boolean thayDoiTrangThaiPhong(String trangThai, String maPhong) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			stmt = con.prepareStatement("update PHONG set trangThai = ? where maPhong = ?");
			stmt.setString(1, trangThai);
			stmt.setString(2, maPhong);
			n = stmt.executeUpdate();
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return n>0;
	}
}
