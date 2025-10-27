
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
	        		+ " nv join ChucVu cv on nv.maChucVu = cv.maChucVu WHERE tenDangNhap = ? AND matKhau = ?";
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

}
