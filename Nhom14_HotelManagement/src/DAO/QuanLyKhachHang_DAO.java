package DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.KhachHang;
import entity.NhanVien;

public class QuanLyKhachHang_DAO {
	ArrayList<KhachHang> dsKh;
	public QuanLyKhachHang_DAO() {
		dsKh = new ArrayList<KhachHang>();
	}
	
	public boolean taoKhachHang(KhachHang kh) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			stmt = con.prepareStatement("insert into KHACHHANG (maKH,hoTen,ngaySinh,gioiTinh,soCCCD,soDienThoai,quocTich,email,diaChi,queQuan) values (?,?,?,?,?,?,?,?,?,?)");
			stmt.setString(1, kh.getMaKH());
			stmt.setString(2, kh.getHoTen());
			stmt.setDate(3,Date.valueOf(kh.getNgaySinh()));
			stmt.setString(4,kh.getGioiTinh());
			stmt.setString(5,kh.getSoCCCD());
			stmt.setString(6, kh.getSoDienThoai());
			stmt.setString(7, kh.getQuocTich());
			stmt.setString(8, kh.getEmail());
			stmt.setString(9,kh.getDiaChi());
			stmt.setString(10,kh.getQueQuan());
			n = stmt.executeUpdate();
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return n>0;
	}
	
	public String getMaKhTheoCCCD(String soCCCD) {
		String maKH = "";
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "select maKh from KHACHHANG where soCCCD = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, soCCCD);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				maKH = rs.getString("maKH");
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return maKH;
	}
	
	public KhachHang getKHTheoCCCD(String soCCCD) {
		KhachHang kh = null;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "select * from KHACHHANG where soCCCD = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1,soCCCD);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				 kh = new KhachHang();
				 kh.setMaKH(rs.getString("1"));
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return kh;
	}
}
