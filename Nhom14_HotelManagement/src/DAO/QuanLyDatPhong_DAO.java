package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.DichVu;
import entity.DonViTinh;
import entity.LoaiDichVu;
import entity.Phong;

public class QuanLyDatPhong_DAO {
	ArrayList<Phong> dsPhong;
	Phong phong;
	ArrayList<Integer> dsTang;
	ArrayList<DichVu> dsDichVu;
	
	public QuanLyDatPhong_DAO() {
		dsPhong = new ArrayList<Phong>();
		phong = new Phong();
		dsTang = new ArrayList<Integer>();
		dsDichVu = new ArrayList<DichVu>();
		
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
	
	public ArrayList<Phong> getPhongTrongTheoTang(int tang){
		ArrayList<Phong> dsPhongTrong = new ArrayList<Phong>();
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			String sql = "SELECT * FROM PHONG WHERE tang = ? and trangThai = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setInt(1, tang);
			stmt.setString(2, "Sẵn sàng");
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				  String maPhong = rs.getString(1);
		            String soPhong = rs.getString(2);
		            String loaiPhong = rs.getString(3);
		            String trangThai = rs.getString(4);
		            double giaPhong = rs.getDouble(5);
		            int tangPhong = rs.getInt(6);
		            Phong p = new Phong(maPhong, soPhong, loaiPhong, trangThai, giaPhong, tangPhong);
		            dsPhongTrong.add(p);
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return dsPhongTrong;
	}
	
	public ArrayList<DichVu> getDsDichVu() {
	    ArrayList<DichVu> dsDichVu = new ArrayList<>();

	    try {
	        ConnectDB.getInstance();
	        Connection con = ConnectDB.getConnection();
	        String sql = "SELECT * FROM DICHVU ORDER BY maDV ASC";
	        Statement statement = con.createStatement();
	        ResultSet rs = statement.executeQuery(sql);

	        while (rs.next()) {
	            String maDV = rs.getString("maDV");
	            String tenDV = rs.getString("tenDV");
	            double giaDV = rs.getDouble("giaDV");
	            String maLoaiDV = rs.getString("maLoaiDV");
	            String maDVT = rs.getString("maDVT");

	            // Tạo đối tượng con
	            LoaiDichVu loaiDV = new LoaiDichVu(maLoaiDV, null);
	            DonViTinh donViTinh = new DonViTinh(maDVT, null);

	            // Truyền vào constructor
	            DichVu dv = new DichVu(maDV, tenDV, giaDV, loaiDV, donViTinh);
	            dsDichVu.add(dv);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return dsDichVu;
	}


}
