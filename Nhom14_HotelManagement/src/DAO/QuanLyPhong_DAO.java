package DAO;

import java.sql.*;
import java.util.*;

import connectDB.ConnectDB;
import entity.*;

public class QuanLyPhong_DAO {

//    public List<Phong> getAllPhong() {
//        List<Phong> list = new ArrayList<>();
//        try {
//            Connection con = ConnectDB.getConnection();
//            String sql = "SELECT p.maPhong, p.soPhong, p.tang, p.hoatDong, " +
//                         "lp.maLoaiPhong, lp.tenLoaiPhong, lp.giaPhong, " +
//                         "tt.maTrangThai, tt.tenTrangThai " +
//                         "FROM Phong p " +
//                         "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong " +
//                         "JOIN TrangThaiPhong tt ON p.maTrangThai = tt.maTrangThai";
//            Statement st = con.createStatement();
//            ResultSet rs = st.executeQuery(sql);
//            while (rs.next()) {
//                LoaiPhong lp = new LoaiPhong(rs.getString("maLoaiPhong"), rs.getString("tenLoaiPhong"), null, rs.getDouble("giaPhong"));
//                TrangThaiPhong tt = new TrangThaiPhong(rs.getString("maTrangThai"), rs.getString("tenTrangThai"), null);
//                Phong p = new Phong(rs.getString("maPhong"), rs.getString("soPhong"), lp, tt, rs.getInt("tang"), rs.getBoolean("hoatDong"));
//                list.add(p);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return list;
//    }
//    
    public String getMaLoaiPhongTheoTenLoai(String tenLoai) {
        String maLoaiPhong = "";
        try {
            ConnectDB.getInstance().connect();
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT maLoaiPhong FROM LoaiPhong WHERE tenLoaiPhong = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, tenLoai);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                maLoaiPhong = rs.getString("maLoaiPhong");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maLoaiPhong;
    }
    
    public String getMaTrangThaiTheoTenTrangThai(String tenTrangThai) {
        String maTrangThai = "";
        try {
            ConnectDB.getInstance().connect();
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT maTrangThai FROM TrangThaiPhong WHERE tenTrangThai = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, tenTrangThai);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                maTrangThai = rs.getString("maTrangThai");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maTrangThai;
    }

//    public boolean themPhong(Phong p) {
//        try {
//            Connection con = ConnectDB.getConnection();
//            String sql = "INSERT INTO Phong VALUES (?, ?, ?, ?, ?, ?)";
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setString(1, p.getMaPhong());
//            ps.setString(2, p.getSoPhong());
//            ps.setString(3, p.getLoaiPhong().getMaLoaiPhong());
//            ps.setString(4, p.getTrangThai().getMaTrangThai());
//            ps.setInt(5, p.getTang());
//            ps.setBoolean(6, p.isHoatDong());
//            return ps.executeUpdate() > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return false;
//    }
//    
//
//    public boolean suaPhong(Phong p) {
//        try {
//            Connection con = ConnectDB.getConnection();
//            String sql = "UPDATE Phong SET soPhong=?, maLoaiPhong=?, maTrangThai=?, tang=? WHERE maPhong=?";
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setString(1, p.getSoPhong());
//            ps.setString(2, p.getLoaiPhong().getMaLoaiPhong());
//            ps.setString(3, p.getTrangThai().getMaTrangThai());
//            ps.setInt(4, p.getTang());
//            ps.setString(5, p.getMaPhong());
//            return ps.executeUpdate() > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return false;
//    }

    public boolean anPhong(String maPhong) {
        try {
            Connection con = ConnectDB.getConnection();
            String sql = "UPDATE Phong SET hoatDong = 0 WHERE maPhong = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maPhong);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public String taoMaPhong() {
        String mp = "";
        try {
       	 ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "select top 1 maPhong from PHONG order by maPhong desc";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			if (rs.next()) {
				 mp = rs.getString(1);
				}
			if (mp == null) {
				return "P001";	
			}
			
			int soCuaPhong = Integer.parseInt(mp.replaceAll("P", ""));
			int soMoi = soCuaPhong + 1;
			 mp = String.format("P%03d",soMoi);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
        return mp;
   }
}