package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.NhanVien;

public class QuanLyNhanVien_DAO {
	ArrayList<NhanVien> dsNV;
	public QuanLyNhanVien_DAO() {
		dsNV = new ArrayList<NhanVien>();
	}
	
	public String getMaNVTheoTen(String tenNhanVien) {
		String maNV = "";
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "select maNV from KHANGHANG where tenNV = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, tenNhanVien);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				maNV = rs.getString("maKH");
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return maNV;
	}
	
	public NhanVien getNVTheoMa(String maNhanVien) {
		NhanVien nv = null;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "select * from NHANVIEN where maNV = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1,maNhanVien);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				 nv = new NhanVien();
				nv.setMaNV(rs.getString(1));
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return nv;
	}
}
