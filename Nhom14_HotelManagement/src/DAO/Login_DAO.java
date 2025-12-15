package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.ChucVu;
import entity.NhanVien;
import entity.Phong;

public class Login_DAO {
	
	public NhanVien checkNhanVien(String username, String password) {
	    NhanVien nv = null;
	    try {
	        ConnectDB.getInstance();
	        Connection con = ConnectDB.getConnection();

	        String sql = "SELECT nv.maNV, nv.hoTen, nv.ngaySinh, nv.gioiTinh, nv.soDienThoai, "
	                + "nv.soCCCD, nv.tenDangNhap, nv.diaChi, nv.queQuan, "
	                + "cv.tenChucVu "
	                + "FROM NHANVIEN nv "
	                + "JOIN ChucVu cv ON nv.maChucVu = cv.maChucVu "
	                + "WHERE nv.tenDangNhap = ? AND nv.matKhau = ?";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, username);
	        ps.setString(2, password);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            nv = new NhanVien();

	            nv.setMaNV(rs.getString("maNV"));
	            nv.setHoTen(rs.getString("hoTen"));
	            nv.setNgaySinh(rs.getDate("ngaySinh").toLocalDate());
	            nv.setGioiTinh(rs.getString("gioiTinh"));
	            nv.setSoDienThoai(rs.getString("soDienThoai"));
	            nv.setSoCCCD(rs.getString("soCCCD"));
	            nv.setTenDangNhap(rs.getString("tenDangNhap"));
	            nv.setDiaChi(rs.getString("diaChi"));
	            nv.setQueQuan(rs.getString("queQuan"));

	            // Gọi class ChucVu
	            ChucVu cv = new ChucVu();
	            cv.setTenChucVu(rs.getString("tenChucVu"));
	            nv.setChucVu(cv);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return nv;
	}


}
