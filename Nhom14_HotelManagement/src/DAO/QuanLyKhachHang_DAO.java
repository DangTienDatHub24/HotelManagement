package DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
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
				String maKH = rs.getString(1);
				String tenKh = rs.getString(2);
				LocalDate ngaySinh = rs.getDate(3).toLocalDate();
				String gioiTinh = rs.getString(4);
				String cccd = rs.getString(5);
				String sdt = rs.getString(6);
				String quocTich = rs.getString(7);
				String email = rs.getString(8);
				String diaChi = rs.getString(9);
				String queQuan = rs.getString(10);
				
				kh = new KhachHang(maKH,tenKh,ngaySinh,gioiTinh,cccd,sdt,quocTich,email,diaChi,queQuan);
				
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return kh;
	}
	
	public boolean kiemTraKhachHangTrongDB(String soCCCD) {
		Connection con = ConnectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		boolean tonTai = false;
		try {
			stmt = con.prepareStatement("select * from KHACHHANG where soCCCD = ?");
			stmt.setString(1, soCCCD);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				tonTai= true;
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return tonTai;
	}
}
