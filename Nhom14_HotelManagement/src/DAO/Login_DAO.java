package DAO;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.NhanVien;
import entity.Phong;

public class Login_DAO {
	ArrayList<NhanVien> dsNV;
	public Login_DAO() {
		dsNV = new ArrayList<NhanVien>();
	}
	public ArrayList<NhanVien> getAllNhanVien() {
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "select * from NhanVien order By maNV asc";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maNV = rs.getString(1);
				String hoTen = rs.getString(2);
				LocalDate ngaySinh = rs.getDate(3).toLocalDate();
				String gioiTinh = rs.getString(4);
				String soDienThoai = rs.getString(5);
				String chucVu = rs.getString(6);
				String tenDangNhap = rs.getString(7);
				String matKhau = rs.getString(8);
				double luong = rs.getDouble(9);
				NhanVien nv = new NhanVien(maNV, hoTen, ngaySinh, gioiTinh, soDienThoai,
						 chucVu, tenDangNhap, matKhau,luong);
				dsNV.add(nv);
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return dsNV;
	}
}
