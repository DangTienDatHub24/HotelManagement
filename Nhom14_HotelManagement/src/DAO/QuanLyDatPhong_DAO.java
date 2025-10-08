package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.Phong;

public class QuanLyDatPhong_DAO {
	ArrayList<Phong> dsPhong;
	Phong phong;
	ArrayList<Integer> dsTang;
	
	public QuanLyDatPhong_DAO() {
		dsPhong = new ArrayList<Phong>();
		phong = new Phong();
		dsTang = new ArrayList<Integer>();
		
	}
	
	public ArrayList<Phong> getAllPhongFromDb(){
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "Select * from PHONG order by maPhong asc";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maPhong = rs.getString(1);
				String soPhong = rs.getString(2);
				String loaiPhong = rs.getString(3);
				String trangThai = rs.getString(4);
				double giaPhong = rs.getDouble(5);
				int tang = rs.getInt(6);
				Phong phong = new Phong(maPhong,soPhong,loaiPhong,trangThai,giaPhong,tang);
				dsPhong.add(phong);
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return dsPhong;
	}
	
	public ArrayList<Integer> getAllTangFromDb(){
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "Select distinct tang from PHONG order by tang ASC";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				dsTang.add(rs.getInt("tang"));
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return dsTang;
	}
	
	public int getSoPhongTrenMotTang(int tang) {
		int soLuong = 0;
		Connection con =  ConnectDB.getConnection();
		PreparedStatement stmt = null;
		try {
			stmt = con.prepareStatement("select count(*) from PHONG where tang = ?");
			stmt.setInt(1, tang);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				soLuong = rs.getInt(1);
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return soLuong;
	}
	
	public ArrayList<Phong> getPhongTheoTang(int tang) {
	    ArrayList<Phong> dsPhongTang = new ArrayList<>();
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();
	        String sql = "SELECT * FROM PHONG WHERE tang = ?";
	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setInt(1, tang);
	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	            String maPhong = rs.getString(1);
	            String soPhong = rs.getString(2);
	            String loaiPhong = rs.getString(3);
	            String trangThai = rs.getString(4);
	            double giaPhong = rs.getDouble(5);
	            int tangPhong = rs.getInt(6);
	            Phong p = new Phong(maPhong, soPhong, loaiPhong, trangThai, giaPhong, tangPhong);
	            dsPhongTang.add(p);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dsPhongTang;
	}

}
