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
	        String sql = "SELECT maNV, hoTen, cv.tenChucVu  FROM NHANVIEN "
	            + " nv join ChucVu cv on nv.maChucVu = cv.maChucVu WHERE tenDangNhap = ? AND matKhau = ? AND nv.trangThai = 1";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, username);
	        ps.setString(2, password);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            nv = new NhanVien();
	            nv.setMaNV(rs.getString("maNV"));
	            nv.setHoTen(rs.getString("hoTen"));
	            ChucVu cv = new ChucVu();
	            cv.setTenChucVu(rs.getString("tenChucVu"));
	            nv.setChucVu(cv);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return nv;
	}

	public NhanVien getTaiKhoan(String maNV) {
		String sql = "SELECT nv.maNV,nv.hoTen,nv.tenDangNhap,cv.tenChucVu FROM NhanVien nv "
				+ "JOIN ChucVu cv ON cv.maChucVu=nv.maChucVu WHERE nv.maNV=? AND nv.trangThai=1";
		try (PreparedStatement ps=ConnectDB.getConnection().prepareStatement(sql)) {
			ps.setString(1,maNV);
			try(ResultSet rs=ps.executeQuery()) {
				if(!rs.next()) return null;
				NhanVien nv=new NhanVien(); nv.setMaNV(rs.getString(1)); nv.setHoTen(rs.getString(2)); nv.setTenDangNhap(rs.getString(3));
				ChucVu cv=new ChucVu(); cv.setTenChucVu(rs.getString(4)); nv.setChucVu(cv); return nv;
			}
		} catch(SQLException e) { throw new IllegalStateException("Không tải được thông tin tài khoản.",e); }
	}

	public boolean doiMatKhau(String maNV,String matKhauCu,String matKhauMoi) {
		if(maNV==null || matKhauCu==null || matKhauMoi==null || matKhauMoi.length()<6 || matKhauMoi.length()>50
				|| !matKhauMoi.equals(matKhauMoi.trim()) || matKhauMoi.equals(matKhauCu)) return false;
		try(PreparedStatement ps=ConnectDB.getConnection().prepareStatement("UPDATE NhanVien SET matKhau=? WHERE maNV=? AND matKhau=? AND trangThai=1")) {
			ps.setString(1,matKhauMoi); ps.setString(2,maNV); ps.setString(3,matKhauCu); return ps.executeUpdate()==1;
		} catch(SQLException e) { throw new IllegalStateException("Không cập nhật được mật khẩu.",e); }
	}

}
