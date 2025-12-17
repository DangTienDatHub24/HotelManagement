package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


import connectDB.ConnectDB;
import entity.ChiTietHoaDonDichVu;
import entity.ChiTietHoaDonPhong;
import entity.ChiTietPhieuDatPhong;
import entity.ChitietPhieuDatDichVu;
import entity.DichVu;
import entity.DonViTinh;
import entity.HoaDon;
import entity.KhachHang;
import entity.LoaiDichVu;
import entity.LoaiPhong;
import entity.NhanVien;
import entity.PhieuDatPhong;
import entity.Phong;
import entity.TrangThaiPhieuDat;

public class PhieuDatPhong_DAO {
	public PhieuDatPhong_DAO() {

	}

	public List<PhieuDatPhong> getAllPhieuDatPhong() {
		List<PhieuDatPhong> ds = new ArrayList<>();
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "SELECT p.maDatPhong, p.ngayXuatPhieu, p.maTrangThai, p.ghiChu, " +
				"k.maKH, k.hoTen, k.soCCCD, k.soDienThoai, " +
				"n.maNV, n.hoTen as tenNV, " +
				"tt.tenTrangThai " +
				"FROM PhieuDatPhong p " +
				"JOIN KhachHang k ON p.maKH = k.maKH "+
				"JOIN NhanVien n ON p.maNV = n.maNV " +
				"JOIN TrangThaiPhieuDatPhong tt ON p.maTrangThai = tt.maTrangThai";
		try {
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				PhieuDatPhong p = new PhieuDatPhong();
				p.setMaDatPhong(rs.getString("maDatPhong"));
				p.setNgayXuatPhieu(rs.getTimestamp("ngayXuatPhieu").toLocalDateTime());
				p.setGhiChu(rs.getString("ghiChu"));

				
				TrangThaiPhieuDat tt = new TrangThaiPhieuDat();
				tt.setMaTrangThai(rs.getString("maTrangThai"));
				tt.setTenTrangThai(rs.getString("tenTrangThai"));
				p.setTrangThai(tt);

				KhachHang k = new KhachHang();
				k.setMaKH(rs.getString("maKH"));
				k.setHoTen(rs.getString("hoTen"));
				k.setSoCCCD(rs.getString("soCCCD"));
				k.setSoDienThoai(rs.getString("soDienThoai"));
				p.setKhachHang(k);

				NhanVien n = new NhanVien();
				n.setMaNV(rs.getString("maNV"));
				n.setHoTen(rs.getString("tenNV"));
				p.setNhanVien(n);
				
				ds.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ds;
	}
	public List<PhieuDatPhong> getPhieuChoNhanPhong1(String sdt) {
	    List<PhieuDatPhong> ds = new ArrayList<>();
	    ConnectDB.getInstance();
	    Connection con = ConnectDB.getConnection();
	    
	    // Khắc phục lỗi SQL: Xóa 'WHERE' thứ hai và đảm bảo các điều kiện được nối bằng 'AND'
	    String sql = "SELECT p.maDatPhong, p.ngayXuatPhieu, p.maTrangThai, p.ghiChu, " +
	            "k.maKH, k.hoTen, k.soCCCD, k.soDienThoai, " +
	            "n.maNV, n.hoTen as tenNV, " +
	            "tt.tenTrangThai " +
	            "FROM PhieuDatPhong p " +
	            "JOIN KhachHang k ON p.maKH = k.maKH " +
	            "JOIN NhanVien n ON p.maNV = n.maNV " +
	            "JOIN TrangThaiPhieuDatPhong tt ON p.maTrangThai = tt.maTrangThai " +
	            "WHERE p.maTrangThai = 'TTP001' AND k.soDienThoai = ?"; 
	            
	    try {
	        // SỬ DỤNG PreparedStatement để truyền tham số
	        PreparedStatement ps = con.prepareStatement(sql);
	        
	        // 1. Gán tham số 'sdt' vào dấu '?' thứ nhất
	        ps.setString(1, sdt);
	        
	        // 2. Thực thi truy vấn
	        ResultSet rs = ps.executeQuery();
	        
	        while (rs.next()) {
	            PhieuDatPhong p = new PhieuDatPhong();
	            p.setMaDatPhong(rs.getString("maDatPhong"));
	            p.setNgayXuatPhieu(rs.getTimestamp("ngayXuatPhieu").toLocalDateTime());
	            p.setGhiChu(rs.getString("ghiChu"));

	            // Thiết lập Trạng Thái
	            TrangThaiPhieuDat tt = new TrangThaiPhieuDat();
	            tt.setMaTrangThai(rs.getString("maTrangThai"));
	            tt.setTenTrangThai(rs.getString("tenTrangThai"));
	            p.setTrangThai(tt);

	            // Thiết lập Khách Hàng
	            KhachHang k = new KhachHang();
	            k.setMaKH(rs.getString("maKH"));
	            k.setHoTen(rs.getString("hoTen"));
	            k.setSoCCCD(rs.getString("soCCCD"));
	            k.setSoDienThoai(rs.getString("soDienThoai"));
	            p.setKhachHang(k);

	            // Thiết lập Nhân Viên
	            NhanVien n = new NhanVien();
	            n.setMaNV(rs.getString("maNV"));
	            n.setHoTen(rs.getString("tenNV"));
	            p.setNhanVien(n);
	            
	            ds.add(p);
	        }
	        
	        // Đảm bảo đóng PreparedStatement sau khi sử dụng
	        ps.close(); 
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return ds;
	}
	public List<PhieuDatPhong> getPhieuChoNhanPhong2() {
	    List<PhieuDatPhong> ds = new ArrayList<>();
	    ConnectDB.getInstance();
	    Connection con = ConnectDB.getConnection();
	    
	    // Khắc phục lỗi SQL: Xóa 'WHERE' thứ hai và đảm bảo các điều kiện được nối bằng 'AND'
	    String sql = "SELECT p.maDatPhong, p.ngayXuatPhieu, p.maTrangThai, p.ghiChu, " +
	            "k.maKH, k.hoTen, k.soCCCD, k.soDienThoai, " +
	            "n.maNV, n.hoTen as tenNV, " +
	            "tt.tenTrangThai " +
	            "FROM PhieuDatPhong p " +
	            "JOIN KhachHang k ON p.maKH = k.maKH " +
	            "JOIN NhanVien n ON p.maNV = n.maNV " +
	            "JOIN TrangThaiPhieuDatPhong tt ON p.maTrangThai = tt.maTrangThai " +
	            "WHERE p.maTrangThai = 'TTP001'"; 
	            
	    try {
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				PhieuDatPhong p = new PhieuDatPhong();
				p.setMaDatPhong(rs.getString("maDatPhong"));
				p.setNgayXuatPhieu(rs.getTimestamp("ngayXuatPhieu").toLocalDateTime());
				p.setGhiChu(rs.getString("ghiChu"));

				
				TrangThaiPhieuDat tt = new TrangThaiPhieuDat();
				tt.setMaTrangThai(rs.getString("maTrangThai"));
				tt.setTenTrangThai(rs.getString("tenTrangThai"));
				p.setTrangThai(tt);

				KhachHang k = new KhachHang();
				k.setMaKH(rs.getString("maKH"));
				k.setHoTen(rs.getString("hoTen"));
				k.setSoCCCD(rs.getString("soCCCD"));
				k.setSoDienThoai(rs.getString("soDienThoai"));
				p.setKhachHang(k);

				NhanVien n = new NhanVien();
				n.setMaNV(rs.getString("maNV"));
				n.setHoTen(rs.getString("tenNV"));
				p.setNhanVien(n);
				
				ds.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ds;
	}
	public List<PhieuDatPhong> getPhieuDaNhanPhong1(String sdt) {
	    List<PhieuDatPhong> ds = new ArrayList<>();
	    ConnectDB.getInstance();
	    Connection con = ConnectDB.getConnection();
	    
	    // Khắc phục lỗi SQL: Xóa 'WHERE' thứ hai và đảm bảo các điều kiện được nối bằng 'AND'
	    String sql = "SELECT p.maDatPhong, p.ngayXuatPhieu, p.maTrangThai, p.ghiChu, " +
	            "k.maKH, k.hoTen, k.soCCCD, k.soDienThoai, " +
	            "n.maNV, n.hoTen as tenNV, " +
	            "tt.tenTrangThai " +
	            "FROM PhieuDatPhong p " +
	            "JOIN KhachHang k ON p.maKH = k.maKH " +
	            "JOIN NhanVien n ON p.maNV = n.maNV " +
	            "JOIN TrangThaiPhieuDatPhong tt ON p.maTrangThai = tt.maTrangThai " +
	            "WHERE p.maTrangThai = 'TTP002' AND k.soDienThoai = ?"; 
	            
	    try {
	        // SỬ DỤNG PreparedStatement để truyền tham số
	        PreparedStatement ps = con.prepareStatement(sql);
	        
	        // 1. Gán tham số 'sdt' vào dấu '?' thứ nhất
	        ps.setString(1, sdt);
	        
	        // 2. Thực thi truy vấn
	        ResultSet rs = ps.executeQuery();
	        
	        while (rs.next()) {
	            PhieuDatPhong p = new PhieuDatPhong();
	            p.setMaDatPhong(rs.getString("maDatPhong"));
	            p.setNgayXuatPhieu(rs.getTimestamp("ngayXuatPhieu").toLocalDateTime());
	            p.setGhiChu(rs.getString("ghiChu"));

	            // Thiết lập Trạng Thái
	            TrangThaiPhieuDat tt = new TrangThaiPhieuDat();
	            tt.setMaTrangThai(rs.getString("maTrangThai"));
	            tt.setTenTrangThai(rs.getString("tenTrangThai"));
	            p.setTrangThai(tt);

	            // Thiết lập Khách Hàng
	            KhachHang k = new KhachHang();
	            k.setMaKH(rs.getString("maKH"));
	            k.setHoTen(rs.getString("hoTen"));
	            k.setSoCCCD(rs.getString("soCCCD"));
	            k.setSoDienThoai(rs.getString("soDienThoai"));
	            p.setKhachHang(k);

	            // Thiết lập Nhân Viên
	            NhanVien n = new NhanVien();
	            n.setMaNV(rs.getString("maNV"));
	            n.setHoTen(rs.getString("tenNV"));
	            p.setNhanVien(n);
	            
	            ds.add(p);
	        }
	        
	        // Đảm bảo đóng PreparedStatement sau khi sử dụng
	        ps.close(); 
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return ds;
	}
	public List<PhieuDatPhong> getPhieuDaNhanPhong2() {
	    List<PhieuDatPhong> ds = new ArrayList<>();
	    ConnectDB.getInstance();
	    Connection con = ConnectDB.getConnection();
	    
	    // Khắc phục lỗi SQL: Xóa 'WHERE' thứ hai và đảm bảo các điều kiện được nối bằng 'AND'
	    String sql = "SELECT p.maDatPhong, p.ngayXuatPhieu, p.maTrangThai, p.ghiChu, " +
	            "k.maKH, k.hoTen, k.soCCCD, k.soDienThoai, " +
	            "n.maNV, n.hoTen as tenNV, " +
	            "tt.tenTrangThai " +
	            "FROM PhieuDatPhong p " +
	            "JOIN KhachHang k ON p.maKH = k.maKH " +
	            "JOIN NhanVien n ON p.maNV = n.maNV " +
	            "JOIN TrangThaiPhieuDatPhong tt ON p.maTrangThai = tt.maTrangThai " +
	            "WHERE p.maTrangThai = 'TTP002'"; 
	            
	    try {
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				PhieuDatPhong p = new PhieuDatPhong();
				p.setMaDatPhong(rs.getString("maDatPhong"));
				p.setNgayXuatPhieu(rs.getTimestamp("ngayXuatPhieu").toLocalDateTime());
				p.setGhiChu(rs.getString("ghiChu"));

				
				TrangThaiPhieuDat tt = new TrangThaiPhieuDat();
				tt.setMaTrangThai(rs.getString("maTrangThai"));
				tt.setTenTrangThai(rs.getString("tenTrangThai"));
				p.setTrangThai(tt);

				KhachHang k = new KhachHang();
				k.setMaKH(rs.getString("maKH"));
				k.setHoTen(rs.getString("hoTen"));
				k.setSoCCCD(rs.getString("soCCCD"));
				k.setSoDienThoai(rs.getString("soDienThoai"));
				p.setKhachHang(k);

				NhanVien n = new NhanVien();
				n.setMaNV(rs.getString("maNV"));
				n.setHoTen(rs.getString("tenNV"));
				p.setNhanVien(n);
				
				ds.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ds;
	}
	public List<PhieuDatPhong> getPhieuDaHuyPhong1(String sdt) {
	    List<PhieuDatPhong> ds = new ArrayList<>();
	    ConnectDB.getInstance();
	    Connection con = ConnectDB.getConnection();
	    
	    // Khắc phục lỗi SQL: Xóa 'WHERE' thứ hai và đảm bảo các điều kiện được nối bằng 'AND'
	    String sql = "SELECT p.maDatPhong, p.ngayXuatPhieu, p.maTrangThai, p.ghiChu, " +
	            "k.maKH, k.hoTen, k.soCCCD, k.soDienThoai, " +
	            "n.maNV, n.hoTen as tenNV, " +
	            "tt.tenTrangThai " +
	            "FROM PhieuDatPhong p " +
	            "JOIN KhachHang k ON p.maKH = k.maKH " +
	            "JOIN NhanVien n ON p.maNV = n.maNV " +
	            "JOIN TrangThaiPhieuDatPhong tt ON p.maTrangThai = tt.maTrangThai " +
	            "WHERE p.maTrangThai = 'TTP003' AND k.soDienThoai = ?"; 
	            
	    try {
	        // SỬ DỤNG PreparedStatement để truyền tham số
	        PreparedStatement ps = con.prepareStatement(sql);
	        
	        // 1. Gán tham số 'sdt' vào dấu '?' thứ nhất
	        ps.setString(1, sdt);
	        
	        // 2. Thực thi truy vấn
	        ResultSet rs = ps.executeQuery();
	        
	        while (rs.next()) {
	            PhieuDatPhong p = new PhieuDatPhong();
	            p.setMaDatPhong(rs.getString("maDatPhong"));
	            p.setNgayXuatPhieu(rs.getTimestamp("ngayXuatPhieu").toLocalDateTime());
	            p.setGhiChu(rs.getString("ghiChu"));

	            // Thiết lập Trạng Thái
	            TrangThaiPhieuDat tt = new TrangThaiPhieuDat();
	            tt.setMaTrangThai(rs.getString("maTrangThai"));
	            tt.setTenTrangThai(rs.getString("tenTrangThai"));
	            p.setTrangThai(tt);

	            // Thiết lập Khách Hàng
	            KhachHang k = new KhachHang();
	            k.setMaKH(rs.getString("maKH"));
	            k.setHoTen(rs.getString("hoTen"));
	            k.setSoCCCD(rs.getString("soCCCD"));
	            k.setSoDienThoai(rs.getString("soDienThoai"));
	            p.setKhachHang(k);

	            // Thiết lập Nhân Viên
	            NhanVien n = new NhanVien();
	            n.setMaNV(rs.getString("maNV"));
	            n.setHoTen(rs.getString("tenNV"));
	            p.setNhanVien(n);
	            
	            ds.add(p);
	        }
	        
	        // Đảm bảo đóng PreparedStatement sau khi sử dụng
	        ps.close(); 
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return ds;
	}
	public List<PhieuDatPhong> getPhieuDaHuyPhong2() {
	    List<PhieuDatPhong> ds = new ArrayList<>();
	    ConnectDB.getInstance();
	    Connection con = ConnectDB.getConnection();
	    
	    // Khắc phục lỗi SQL: Xóa 'WHERE' thứ hai và đảm bảo các điều kiện được nối bằng 'AND'
	    String sql = "SELECT p.maDatPhong, p.ngayXuatPhieu, p.maTrangThai, p.ghiChu, " +
	            "k.maKH, k.hoTen, k.soCCCD, k.soDienThoai, " +
	            "n.maNV, n.hoTen as tenNV, " +
	            "tt.tenTrangThai " +
	            "FROM PhieuDatPhong p " +
	            "JOIN KhachHang k ON p.maKH = k.maKH " +
	            "JOIN NhanVien n ON p.maNV = n.maNV " +
	            "JOIN TrangThaiPhieuDatPhong tt ON p.maTrangThai = tt.maTrangThai " +
	            "WHERE p.maTrangThai = 'TTP003'"; 
	            
	    try {
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				PhieuDatPhong p = new PhieuDatPhong();
				p.setMaDatPhong(rs.getString("maDatPhong"));
				p.setNgayXuatPhieu(rs.getTimestamp("ngayXuatPhieu").toLocalDateTime());
				p.setGhiChu(rs.getString("ghiChu"));

				
				TrangThaiPhieuDat tt = new TrangThaiPhieuDat();
				tt.setMaTrangThai(rs.getString("maTrangThai"));
				tt.setTenTrangThai(rs.getString("tenTrangThai"));
				p.setTrangThai(tt);

				KhachHang k = new KhachHang();
				k.setMaKH(rs.getString("maKH"));
				k.setHoTen(rs.getString("hoTen"));
				k.setSoCCCD(rs.getString("soCCCD"));
				k.setSoDienThoai(rs.getString("soDienThoai"));
				p.setKhachHang(k);

				NhanVien n = new NhanVien();
				n.setMaNV(rs.getString("maNV"));
				n.setHoTen(rs.getString("tenNV"));
				p.setNhanVien(n);
				
				ds.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ds;
	}
	public List<PhieuDatPhong> getPhieuDaTraPhong1(String sdt) {
	    List<PhieuDatPhong> ds = new ArrayList<>();
	    ConnectDB.getInstance();
	    Connection con = ConnectDB.getConnection();
	    
	    // Khắc phục lỗi SQL: Xóa 'WHERE' thứ hai và đảm bảo các điều kiện được nối bằng 'AND'
	    String sql = "SELECT p.maDatPhong, p.ngayXuatPhieu, p.maTrangThai, p.ghiChu, " +
	            "k.maKH, k.hoTen, k.soCCCD, k.soDienThoai, " +
	            "n.maNV, n.hoTen as tenNV, " +
	            "tt.tenTrangThai " +
	            "FROM PhieuDatPhong p " +
	            "JOIN KhachHang k ON p.maKH = k.maKH " +
	            "JOIN NhanVien n ON p.maNV = n.maNV " +
	            "JOIN TrangThaiPhieuDatPhong tt ON p.maTrangThai = tt.maTrangThai " +
	            "WHERE p.maTrangThai = 'TTP004' AND k.soDienThoai = ?"; 
	            
	    try {
	        // SỬ DỤNG PreparedStatement để truyền tham số
	        PreparedStatement ps = con.prepareStatement(sql);
	        
	        // 1. Gán tham số 'sdt' vào dấu '?' thứ nhất
	        ps.setString(1, sdt);
	        
	        // 2. Thực thi truy vấn
	        ResultSet rs = ps.executeQuery();
	        
	        while (rs.next()) {
	            PhieuDatPhong p = new PhieuDatPhong();
	            p.setMaDatPhong(rs.getString("maDatPhong"));
	            p.setNgayXuatPhieu(rs.getTimestamp("ngayXuatPhieu").toLocalDateTime());
	            p.setGhiChu(rs.getString("ghiChu"));

	            // Thiết lập Trạng Thái
	            TrangThaiPhieuDat tt = new TrangThaiPhieuDat();
	            tt.setMaTrangThai(rs.getString("maTrangThai"));
	            tt.setTenTrangThai(rs.getString("tenTrangThai"));
	            p.setTrangThai(tt);

	            // Thiết lập Khách Hàng
	            KhachHang k = new KhachHang();
	            k.setMaKH(rs.getString("maKH"));
	            k.setHoTen(rs.getString("hoTen"));
	            k.setSoCCCD(rs.getString("soCCCD"));
	            k.setSoDienThoai(rs.getString("soDienThoai"));
	            p.setKhachHang(k);

	            // Thiết lập Nhân Viên
	            NhanVien n = new NhanVien();
	            n.setMaNV(rs.getString("maNV"));
	            n.setHoTen(rs.getString("tenNV"));
	            p.setNhanVien(n);
	            
	            ds.add(p);
	        }
	        
	        // Đảm bảo đóng PreparedStatement sau khi sử dụng
	        ps.close(); 
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return ds;
	}
	public List<PhieuDatPhong> getPhieuDaTraPhong2() {
	    List<PhieuDatPhong> ds = new ArrayList<>();
	    ConnectDB.getInstance();
	    Connection con = ConnectDB.getConnection();
	    
	    // Khắc phục lỗi SQL: Xóa 'WHERE' thứ hai và đảm bảo các điều kiện được nối bằng 'AND'
	    String sql = "SELECT p.maDatPhong, p.ngayXuatPhieu, p.maTrangThai, p.ghiChu, " +
	            "k.maKH, k.hoTen, k.soCCCD, k.soDienThoai, " +
	            "n.maNV, n.hoTen as tenNV, " +
	            "tt.tenTrangThai " +
	            "FROM PhieuDatPhong p " +
	            "JOIN KhachHang k ON p.maKH = k.maKH " +
	            "JOIN NhanVien n ON p.maNV = n.maNV " +
	            "JOIN TrangThaiPhieuDatPhong tt ON p.maTrangThai = tt.maTrangThai " +
	            "WHERE p.maTrangThai = 'TTP004'"; 
	            
	    try {
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				PhieuDatPhong p = new PhieuDatPhong();
				p.setMaDatPhong(rs.getString("maDatPhong"));
				p.setNgayXuatPhieu(rs.getTimestamp("ngayXuatPhieu").toLocalDateTime());
				p.setGhiChu(rs.getString("ghiChu"));

				
				TrangThaiPhieuDat tt = new TrangThaiPhieuDat();
				tt.setMaTrangThai(rs.getString("maTrangThai"));
				tt.setTenTrangThai(rs.getString("tenTrangThai"));
				p.setTrangThai(tt);

				KhachHang k = new KhachHang();
				k.setMaKH(rs.getString("maKH"));
				k.setHoTen(rs.getString("hoTen"));
				k.setSoCCCD(rs.getString("soCCCD"));
				k.setSoDienThoai(rs.getString("soDienThoai"));
				p.setKhachHang(k);

				NhanVien n = new NhanVien();
				n.setMaNV(rs.getString("maNV"));
				n.setHoTen(rs.getString("tenNV"));
				p.setNhanVien(n);
				
				ds.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ds;
	}
	
	public List<PhieuDatPhong> timKiemPhieuDatPhong(String tuKhoa) {
		List<PhieuDatPhong> ds = new ArrayList<>();
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "SELECT p.maDatPhong, p.ngayXuatPhieu, p.maTrangThai, p.ghiChu, " +
				"k.maKH, k.hoTen, k.soCCCD, k.soDienThoai, " +
				"n.maNV, n.hoTen as tenNV, " +
				"tt.tenTrangThai " +
				"FROM PhieuDatPhong p " +
				"JOIN KhachHang k ON p.maKH = k.maKH " +
				"JOIN NhanVien n ON p.maNV = n.maNV " +
				"JOIN TrangThaiPhieuDatPhong tt ON p.maTrangThai = tt.maTrangThai " +
				"WHERE p.maDatPhong LIKE ? OR k.soCCCD LIKE ? OR k.hoTen LIKE ? OR k.soDienThoai LIKE ?";
		try {
			PreparedStatement stmt = con.prepareStatement(sql);
			String query = "%" + tuKhoa + "%";
			stmt.setString(1, query);
			stmt.setString(2, query);
			stmt.setString(3, query);
			stmt.setString(4, query);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				PhieuDatPhong p = new PhieuDatPhong();
				p.setMaDatPhong(rs.getString("maDatPhong"));
				p.setNgayXuatPhieu(rs.getTimestamp("ngayXuatPhieu").toLocalDateTime());
				p.setGhiChu(rs.getString("ghiChu"));

				TrangThaiPhieuDat tt = new TrangThaiPhieuDat();
				tt.setMaTrangThai(rs.getString("maTrangThai"));
				tt.setTenTrangThai(rs.getString("tenTrangThai"));
				p.setTrangThai(tt);

				KhachHang k = new KhachHang();
				k.setMaKH(rs.getString("maKH"));
				k.setHoTen(rs.getString("hoTen"));
				k.setSoCCCD(rs.getString("soCCCD"));
				k.setSoDienThoai(rs.getString("soDienThoai"));
				p.setKhachHang(k);

				NhanVien n = new NhanVien();
				n.setMaNV(rs.getString("maNV"));
				n.setHoTen(rs.getString("tenNV"));
				p.setNhanVien(n);

				ds.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ds;
	}
	// Lấy ngày nhận phòng và ngày trả phòng
	public String[] getNgayNhanTraPhong(String maDatPhong) {
		String[] result = new String[2]; // [0]: ngayNhan, [1]: ngayTra
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "SELECT TOP 1 ngayNhanPhong, ngayTraPhong FROM ChiTietPhieuDatPhong WHERE maDatPhong = ?";
		try {
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maDatPhong);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				if (rs.getTimestamp("ngayNhanPhong") != null) {
					result[0] = rs.getTimestamp("ngayNhanPhong").toLocalDateTime()
							.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
				}
				if (rs.getTimestamp("ngayTraPhong") != null) {
					result[1] = rs.getTimestamp("ngayTraPhong").toLocalDateTime()
							.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}

	public boolean huyPhieuDatPhong(String maDatPhong) {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		// Lấy maTrangThai 'DA_HUY' từ bảng TrangThaiPhieuDatPhong
		String sql = "UPDATE PhieuDatPhong SET maTrangThai = (SELECT maTrangThai FROM TrangThaiPhieuDatPhong WHERE tenTrangThai = N'Đã hủy') WHERE maDatPhong = ?";
		try {
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maDatPhong);
			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	// Method mới để cập nhật trạng thái theo mã trạng thái
	public boolean capNhatTrangThai(String maDatPhong, String maTrangThai) {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "UPDATE PhieuDatPhong SET maTrangThai = ? WHERE maDatPhong = ?";
		try {
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maTrangThai);
			stmt.setString(2, maDatPhong);
			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean nhanPhong(String maDatPhong) {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "UPDATE PhieuDatPhong SET maTrangThai = (SELECT maTrangThai FROM TrangThaiPhieuDatPhong WHERE tenTrangThai = N'Đã nhận phòng') WHERE maDatPhong = ?";
		try {
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maDatPhong);
			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	public boolean chuyenDichVuDatTruocSangHoaDon(String maDatPhong, String maHoaDon) {
	    ConnectDB.getInstance();
	    Connection con = ConnectDB.getConnection();

	    try {
	        con.setAutoCommit(false); // BẮT ĐẦU TRANSACTION

	        // 1. Lấy danh sách dịch vụ đặt trước
	        String sqlSelect = """
	            SELECT maPhong, maDV, soLuong, gia, ngayDat
	            FROM ChiTietPhieuDatDichVu
	            WHERE maDatPhong = ?
	        """;

	        PreparedStatement stmtSelect = con.prepareStatement(sqlSelect);
	        stmtSelect.setString(1, maDatPhong);
	        ResultSet rs = stmtSelect.executeQuery();

	        // 2. Chuyển từng dịch vụ sang ChiTietHoaDonDichVu
	        String sqlInsert = """
	            INSERT INTO ChiTietHoaDonDichVu(maHD, maPhong, maDV, soLuong, gia, ngayDat)
	            VALUES (?, ?, ?, ?, ?, ?)
	        """;

	        PreparedStatement stmtInsert = con.prepareStatement(sqlInsert);

	        while (rs.next()) {
	            stmtInsert.setString(1, maHoaDon);
	            stmtInsert.setString(2, rs.getString("maPhong"));
	            stmtInsert.setString(3, rs.getString("maDV"));
	            stmtInsert.setInt(4, rs.getInt("soLuong"));
	            stmtInsert.setDouble(5, rs.getDouble("gia"));
	            stmtInsert.setTimestamp(6, rs.getTimestamp("ngayDat"));

	            stmtInsert.executeUpdate();
	        }

	        // 3. Xóa dịch vụ đặt trước (nếu muốn)
	        String sqlDelete = "DELETE FROM ChiTietPhieuDatDichVu WHERE maDatPhong = ?";
	        PreparedStatement stmtDelete = con.prepareStatement(sqlDelete);
	        stmtDelete.setString(1, maDatPhong);
	        stmtDelete.executeUpdate();

	        con.commit(); // HOÀN TẤT TRANSACTION
	        return true;

	    } catch (SQLException e) {
	        e.printStackTrace();
	        try { con.rollback(); } catch (SQLException ex) {}
	    }

	    return false;
	}
	public ArrayList<ChitietPhieuDatDichVu> getDanhSachDichVutuCTPDDVTheoDatPhong(String maDatPhong) {
	    ArrayList<ChitietPhieuDatDichVu> list = new ArrayList<>();
	    ConnectDB.getInstance();
	    Connection con = ConnectDB.getConnection();

	    String sql = """
	        SELECT dv.maDV, dv.tenDV, ldv.tenLoaiDV, dvt.tenDVT,
	               ctdv.soLuong, ctdv.gia, ctdv.ngayDat,
	               p.maPhong, p.soPhong
	        FROM ChiTietPhieuDatDichVu ctdv
	        JOIN DichVu dv ON dv.maDV = ctdv.maDV
	        JOIN LoaiDichVu ldv ON ldv.maLoaiDV = dv.maLoaiDV
	        JOIN DonViTinh dvt ON dvt.maDVT = dv.maDVT
	        JOIN Phong p ON p.maPhong = ctdv.maPhong
	        WHERE ctdv.maDatPhong = ?
	        ORDER BY ctdv.ngayDat DESC
	    """;

	    try {
	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, maDatPhong);
	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {

	            ChitietPhieuDatDichVu ct = new ChitietPhieuDatDichVu();

	            // Phòng
	            Phong phong = new Phong();
	            phong.setMaPhong(rs.getString("maPhong"));
	            phong.setSoPhong(rs.getString("soPhong"));
	            ct.setPhong(phong);

	            // Dịch vụ
	            DichVu dv = new DichVu();
	            dv.setMaDV(rs.getString("maDV"));
	            dv.setTenDV(rs.getString("tenDV"));

	            LoaiDichVu ldv = new LoaiDichVu();
	            ldv.setTenLoaiDV(rs.getString("tenLoaiDV"));
	            dv.setLoaiDichVu(ldv);

	            DonViTinh dvt = new DonViTinh();
	            dvt.setTenDVT(rs.getString("tenDVT"));
	            dv.setDonViTinh(dvt);

	            ct.setDichVu(dv);

	            // Số lượng – giá – ngày đặt
	            ct.setSoLuong(rs.getInt("soLuong"));
	            ct.setGia(rs.getDouble("gia"));

	            Timestamp ts = rs.getTimestamp("ngayDat");
	            if (ts != null) {
	                ct.setNgayDat(ts.toLocalDateTime());
	            }

	            list.add(ct);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	// Lấy danh sách dịch vụ từ HoaDon theo maDatPhong (tất cả phòng)
	public ArrayList<ChiTietHoaDonDichVu> getDanhSachDichVuTheoDatPhong(String maDatPhong) {
	    ArrayList<ChiTietHoaDonDichVu> list = new ArrayList<>();
	    ConnectDB.getInstance();
	    Connection con = ConnectDB.getConnection();

	    String sql =
	        "SELECT dv.maDV, dv.tenDV, ldv.tenLoaiDV, dvt.tenDVT, " +
	        "       cthddv.soLuong, cthddv.gia, cthddv.ngayDat, p.maPhong, p.soPhong, hd.maHoaDon " +
	        "FROM HoaDon hd " +
	        "JOIN ChiTietHoaDonDichVu cthddv ON hd.maHoaDon = cthddv.maHD " +
	        "JOIN DichVu dv ON dv.maDV = cthddv.maDV " +
	        "JOIN LoaiDichVu ldv ON ldv.maLoaiDV = dv.maLoaiDV " +
	        "JOIN DonViTinh dvt ON dvt.maDVT = dv.maDVT " +
	        "JOIN Phong p ON p.maPhong = cthddv.maPhong " +
	        "WHERE hd.maDatPhong = ? " +
	        "ORDER BY cthddv.ngayDat DESC";

	    try {
	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, maDatPhong);
	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {

	            ChiTietHoaDonDichVu ct = new ChiTietHoaDonDichVu();

	            // Hóa đơn
	            HoaDon hd = new HoaDon();
	            hd.setMaHoaDon(rs.getString("maHoaDon"));
	            ct.setHoaDon(hd);

	            // Phòng
	            Phong phong = new Phong();
	            phong.setMaPhong(rs.getString("maPhong"));
	            phong.setSoPhong(rs.getString("soPhong"));
	            ct.setPhong(phong);

	            // Dịch vụ
	            DichVu dv = new DichVu();
	            dv.setMaDV(rs.getString("maDV"));
	            dv.setTenDV(rs.getString("tenDV"));

	            LoaiDichVu ldv = new LoaiDichVu();
	            ldv.setTenLoaiDV(rs.getString("tenLoaiDV"));
	            dv.setLoaiDichVu(ldv);

	            DonViTinh dvt = new DonViTinh();
	            dvt.setTenDVT(rs.getString("tenDVT"));
	            dv.setDonViTinh(dvt);

	            ct.setDichVu(dv);

	            // Số lượng – giá – ngày đặt
	            ct.setSoLuong(rs.getInt("soLuong"));
	            ct.setGia(rs.getDouble("gia"));

	            Timestamp ts = rs.getTimestamp("ngayDat");
	            if (ts != null) {
	                ct.setNgayDat(ts.toLocalDateTime());
	            }

	            list.add(ct);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	public ArrayList<String> getDsLoaiDichVu() {
		ArrayList<String> dsLoaiDichVu = new ArrayList<>();
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			String sql = "SELECT DISTINCT tenLoaiDV, maLoaiDV FROM LoaiDichVu ORDER BY maLoaiDV ASC";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				dsLoaiDichVu.add(rs.getString("tenLoaiDV"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsLoaiDichVu;
	}
	public ArrayList<DichVu> getAllDichVu() {
		ArrayList<DichVu> dsDichVu = new ArrayList<>();
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			String sql = "select dv.maDV, dv.tenDV, dv.giaDV,ldv.maLoaiDV ,ldv.tenLoaiDV,dvt.maDVT ,dvt.tenDVT "
					+ "from DichVu dv join LoaiDichVu ldv on dv.maLoaiDV = ldv.maLoaiDV "
					+ "	join DonViTinh dvt on dvt.maDVT = dv.maDVT";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String madv = rs.getString(1);
				String tenDV = rs.getString(2);
				double giaDV = rs.getDouble(3);
				String maloaidv = rs.getString(4);
				String tenloaidv = rs.getString(5);
				String madvt = rs.getString(6);
				String tendvt = rs.getString(7);

				LoaiDichVu ldv = new LoaiDichVu();
				ldv.setMaLoaiDV(maloaidv);
				ldv.setTenLoaiDV(tenloaidv);
				DonViTinh dvt = new DonViTinh();
				dvt.setMaDVT(madvt);
				dvt.setTenDVT(tendvt);

				DichVu dv = new DichVu(madv, tenDV, giaDV, ldv, dvt);
				dsDichVu.add(dv);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsDichVu;
	}
	public ArrayList<DichVu> getDichVuTheoLoai(String loaiDV) {
		ArrayList<DichVu> dsDvTheoLoai = new ArrayList<>();
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			String sql = "select dv.maDV, dv.tenDV, dv.giaDV,ldv.maLoaiDV ,ldv.tenLoaiDV,dvt.maDVT ,dvt.tenDVT "
					+ "from DichVu dv join LoaiDichVu ldv on dv.maLoaiDV = ldv.maLoaiDV "
					+ "	join DonViTinh dvt on dvt.maDVT = dv.maDVT where ldv.tenLoaiDV = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, loaiDV);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String madv = rs.getString(1);
				String tenDV = rs.getString(2);
				double giaDV = rs.getDouble(3);
				String maloaidv = rs.getString(4);
				String tenloaidv = rs.getString(5);
				String madvt = rs.getString(6);
				String tendvt = rs.getString(7);

				LoaiDichVu ldv = new LoaiDichVu();
				ldv.setMaLoaiDV(maloaidv);
				ldv.setTenLoaiDV(tenloaidv);
				DonViTinh dvt = new DonViTinh();
				dvt.setMaDVT(madvt);
				dvt.setTenDVT(tendvt);

				DichVu dv = new DichVu(madv, tenDV, giaDV, ldv, dvt);
				dsDvTheoLoai.add(dv);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsDvTheoLoai;
	}
	// Trong class DAO (ví dụ PhieuDatPhong_DAO hoặc DichVu_DAO)

	public DichVu getDichVuTheoTen(String tenDV) {
	    DichVu dv = null;
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();
	        String sql = "SELECT dv.maDV, dv.tenDV, dv.giaDV, ldv.maLoaiDV, ldv.tenLoaiDV, "
	                   + "dvt.maDVT, dvt.tenDVT "
	                   + "FROM DichVu dv "
	                   + "JOIN LoaiDichVu ldv ON dv.maLoaiDV = ldv.maLoaiDV "
	                   + "JOIN DonViTinh dvt ON dv.maDVT = dvt.maDVT "
	                   + "WHERE dv.tenDV = ?";
	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, tenDV);
	        ResultSet rs = stmt.executeQuery();
	        if (rs.next()) {
	            String maDV = rs.getString("maDV");
	            String ten = rs.getString("tenDV");
	            double gia = rs.getDouble("giaDV");
	            String maLoaiDV = rs.getString("maLoaiDV");
	            String tenLoaiDV = rs.getString("tenLoaiDV");
	            String maDVT = rs.getString("maDVT");
	            String tenDVT = rs.getString("tenDVT");

	            LoaiDichVu ldv = new LoaiDichVu(maLoaiDV, tenLoaiDV);
	            DonViTinh dvt = new DonViTinh(maDVT, tenDVT);

	            dv = new DichVu(maDV, ten, gia, ldv, dvt);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dv;
	}

	public Phong getPhongTheoTen(String soPhong) {
	    Phong phong = null;
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();
	        String sql = "SELECT p.maPhong, p.soPhong, p.tang, p.hoatDong, "
	                   + "lp.maLoaiPhong, lp.tenLoaiPhong, lp.moTa, lp.giaPhong "
	                   + "FROM Phong p "
	                   + "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong "
	                   + "WHERE p.soPhong = ?";
	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, soPhong);
	        ResultSet rs = stmt.executeQuery();
	        if (rs.next()) {
	            String maPhong = rs.getString("maPhong");
	            String soPhongDb = rs.getString("soPhong");
	            int tang = rs.getInt("tang");
	            boolean hoatDong = rs.getBoolean("hoatDong");

	            String maLoaiPhong = rs.getString("maLoaiPhong");
	            String tenLoaiPhong = rs.getString("tenLoaiPhong");
	            String moTa = rs.getString("moTa");
	            double giaPhong = rs.getDouble("giaPhong");

	            LoaiPhong loaiPhong = new LoaiPhong(maLoaiPhong, tenLoaiPhong, moTa, giaPhong);

	            phong = new Phong(maPhong, soPhongDb, loaiPhong, tang, hoatDong);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return phong;
	}
	public boolean themDichVuVaoChiTietHoaDon(ChiTietHoaDonDichVu cthddv) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;

		try {
			String sql = "INSERT INTO ChiTietHoaDonDichVu(maHD, maPhong, maDV, soLuong, gia, ngayDat) VALUES (?, ?, ?, ?, ?, ?)";
			stmt = con.prepareStatement(sql);
			stmt.setString(1, cthddv.getHoaDon().getMaHoaDon());
			stmt.setString(2, cthddv.getPhong().getMaPhong());
			stmt.setString(3, cthddv.getDichVu().getMaDV());
			stmt.setInt(4, cthddv.getSoLuong());
			stmt.setDouble(5, cthddv.getGia());
			stmt.setTimestamp(6, Timestamp.valueOf(cthddv.getNgayDat()));

			n = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return n > 0;
	}
	public boolean themDichVuVaoChiTietPhieuDatDichVu(ChitietPhieuDatDichVu ctpddv) {
	    Connection con = ConnectDB.getConnection();
	    PreparedStatement stmt = null;
	    int n = 0;

	    try {
	        String sql = "INSERT INTO ChiTietPhieuDatDichVu(maDatPhong, maPhong, maDV, soLuong, gia, ngayDat) "
	                   + "VALUES (?, ?, ?, ?, ?, ?)";

	        stmt = con.prepareStatement(sql);
	        stmt.setString(1, ctpddv.getPhieuDatPhong().getMaDatPhong());
	        stmt.setString(2, ctpddv.getPhong().getMaPhong());
	        stmt.setString(3, ctpddv.getDichVu().getMaDV());
	        stmt.setInt(4, ctpddv.getSoLuong());
	        stmt.setDouble(5, ctpddv.getGia());
	        stmt.setTimestamp(6, Timestamp.valueOf(ctpddv.getNgayDat()));

	        n = stmt.executeUpdate();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return n > 0;
	}
	public String getMaHoaDonTheoMaPhong(String maPhong) {
		String maHoaDon = "";
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			String sql = "SELECT TOP 1 hd.maHoaDon " +
					"FROM PhieuDatPhong pdp " +
					"JOIN ChiTietPhieuDatPhong ctpdp ON pdp.maDatPhong = ctpdp.maDatPhong " +
					"JOIN Phong p ON p.maPhong = ctpdp.maPhong " +
					"JOIN HoaDon hd ON hd.maDatPhong = pdp.maDatPhong " +
					"WHERE p.maPhong = ? " +
					"ORDER BY pdp.maDatPhong DESC";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maPhong);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				maHoaDon = rs.getString("maHoaDon");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return maHoaDon;
	}
	public String getMaPhongtheosoPhong(String soPhong) {
	    String maPhong = "";
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();
	        
	        String sql = "SELECT maPhong "
	                   + "FROM Phong "
	                   + "WHERE soPhong = ?";
	        
	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, soPhong);
	        ResultSet rs = stmt.executeQuery();
	        
	        if (rs.next()) {
	            maPhong = rs.getString("maPhong");
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return maPhong;
	}
	
	public Double getGiaDVtheotenDV(String tenDV) {
		Double giaDV = 0.0;
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			String sql = "select giaDV "
						+ "from DichVu "
						+ "where tenDV = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, tenDV);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				giaDV = rs.getDouble("giaDV");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return giaDV;
	}
	public String getMaDVtheotenDV(String tenDV) {
		String maDV = "";
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			String sql = "select maDV "
						+ "from DichVu "
						+ "where tenDV = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, tenDV);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				maDV = rs.getString("maDV");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return maDV;
	}
	public String getHoaDonTheoMaDatPhong(String maDatPhong) {
	    String maHoaDon = "";

	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql = "SELECT TOP 1 hd.maHoaDon " +
	                     "FROM HoaDon hd " +
	                     "WHERE hd.maDatPhong = ? " +
	                     "ORDER BY hd.maHoaDon DESC";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, maDatPhong);

	        ResultSet rs = stmt.executeQuery();
	        if (rs.next()) {
	            maHoaDon = rs.getString("maHoaDon");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return maHoaDon;
	}
	public boolean capNhatTrangThaiPhieu(String maDatPhong, String maTrangThaiMoi) {
	    boolean isUpdated = false;

	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql = "UPDATE PhieuDatPhong " +
	                     "SET maTrangThai = ? " +
	                     "WHERE maDatPhong = ?";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, maTrangThaiMoi);
	        stmt.setString(2, maDatPhong);

	        int rowsAffected = stmt.executeUpdate();
	        if (rowsAffected > 0) {
	            isUpdated = true; // cập nhật thành công
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return isUpdated;
	}
	public int getSoNgayOTheoMaDatPhong(String maDatPhong) {
	    int soNgayO = 0;

	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql = "SELECT TOP 1 DATEDIFF(DAY, ngayNhanPhong, ngayTraPhong) AS soNgayO " +
	                     "FROM ChiTietPhieuDatPhong " +
	                     "WHERE maDatPhong = ? " +
	                     "ORDER BY maDatPhong DESC";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, maDatPhong);

	        ResultSet rs = stmt.executeQuery();
	        if (rs.next()) {
	            soNgayO = rs.getInt("soNgayO");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return soNgayO;
	}
	public double getTongTienPhongTheoMaDatPhong(String maDatPhong, int soNgayO) {
	    double tongTienPhong = 0;

	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql = "SELECT lp.giaPhong " +
	                     "FROM ChiTietPhieuDatPhong ctpd " +
	                     "JOIN Phong p ON ctpd.maPhong = p.maPhong " +
	                     "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong " +
	                     "WHERE ctpd.maDatPhong = ?";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, maDatPhong);

	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	            double giaPhong = rs.getDouble("giaPhong");
	            tongTienPhong += giaPhong; // cộng giá từng phòng trong 1 ngày
	        }

	        // nhân với số ngày ở (đã lấy từ hàm riêng của bạn)
	        tongTienPhong = tongTienPhong * soNgayO;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return tongTienPhong;
	}
	public boolean capNhatNgayTraPhong(String maDatPhong, LocalDateTime ngayTraThucTe) {
	    boolean isUpdated = false;

	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql = "UPDATE ChiTietPhieuDatPhong " +
	                     "SET ngayTraPhong = ? " +
	                     "WHERE maDatPhong = ?";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setTimestamp(1, java.sql.Timestamp.valueOf(ngayTraThucTe));
	        stmt.setString(2, maDatPhong);

	        int rowsAffected = stmt.executeUpdate();
	        if (rowsAffected > 0) {
	            isUpdated = true; // cập nhật thành công
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return isUpdated;
	}
	public ArrayList<Phong> getPhongTrongTheoTang(int tang, String maPhong, LocalDateTime from, LocalDateTime to) {
	    ArrayList<Phong> dsPhongTrong = new ArrayList<>();
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql =
	            "SELECT p.maPhong, p.soPhong, lp.tenLoaiPhong, lp.giaPhong, p.tang " +
	            "FROM Phong p " +
	            "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong " +
	            "WHERE p.tang = ? AND p.hoatDong = 1 AND p.maPhong <> ? " +
	            "AND NOT EXISTS ( " +
	            "    SELECT 1 FROM ChiTietPhieuDatPhong ct " +
	            "    JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
	            "    WHERE ct.maPhong = p.maPhong " +
	            "      AND pd.maTrangThai IN ('TTP001','TTP002','TTP003') " + // phiếu còn hiệu lực
	            "      AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ? " +   // giao nhau với khoảng đặt mới
	            ") " +
	            "ORDER BY p.maPhong ASC";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setInt(1, tang);
	        stmt.setString(2, maPhong);
	        stmt.setTimestamp(3, Timestamp.valueOf(to));
	        stmt.setTimestamp(4, Timestamp.valueOf(from));

	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	            String maphong = rs.getString("maPhong");
	            String soPhong = rs.getString("soPhong");
	            String tenLoaiPhong = rs.getString("tenLoaiPhong");
	            double giaPhong = rs.getDouble("giaPhong");
	            int tangphong = rs.getInt("tang");

	            LoaiPhong lp = new LoaiPhong();
	            lp.setTenLoaiPhong(tenLoaiPhong);
	            lp.setGiaPhong(giaPhong);

	            Phong p = new Phong(maphong, soPhong, lp, tangphong, true);
	            dsPhongTrong.add(p);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dsPhongTrong;
	}
	public List<String> getDanhSachPhongDat(String maDatPhong) {
	    List<String> list = new ArrayList<>();

	    try {
	        Connection con = ConnectDB.getConnection();
	        String sql = "SELECT maPhong FROM ChiTietPhieuDatPhong WHERE maDatPhong = ?";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, maDatPhong);

	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            list.add(rs.getString("maPhong"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	public ArrayList<Phong> getDanhSachPhongDat2(String maDatPhong) {
	    ArrayList<Phong> list = new ArrayList<>();

	    try {
	        Connection con = ConnectDB.getConnection();

	        String sql = """
	            SELECT p.maPhong, p.soPhong, lp.giaPhong,
	                   lp.maLoaiPhong, lp.tenLoaiPhong
	            FROM ChiTietPhieuDatPhong ctpdp
	            JOIN Phong p ON p.maPhong = ctpdp.maPhong
	            JOIN LoaiPhong lp ON lp.maLoaiPhong = p.maLoaiPhong
	            WHERE ctpdp.maDatPhong = ?
	              AND ctpdp.tienCocPhong > 0
	        """;

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, maDatPhong);

	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {

	            // Tạo đối tượng LoaiPhong
	            LoaiPhong lp = new LoaiPhong();
	            lp.setMaLoaiPhong(rs.getString("maLoaiPhong"));
	            lp.setTenLoaiPhong(rs.getString("tenLoaiPhong"));
	            lp.setGiaPhong(rs.getDouble("giaPhong"));

	            // Tạo đối tượng Phong
	            Phong p = new Phong();
	            p.setMaPhong(rs.getString("maPhong"));
	            p.setSoPhong(rs.getString("soPhong"));
	            p.setLoaiPhong(lp);

	            list.add(p);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	public String getSoPhongByMaPhong(String maPhong) {
	    String soPhong = null;

	    try {
	        Connection con = ConnectDB.getConnection();
	        String sql = "SELECT soPhong FROM Phong WHERE maPhong = ?";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, maPhong);

	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            soPhong = rs.getString("soPhong");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return soPhong;
	}
	public ArrayList<Phong> getPhongTrongTheoTang2(int tang, List<String> dsPhongLoaiTru,
            LocalDateTime from, LocalDateTime to) {

		ArrayList<Phong> dsPhongTrong = new ArrayList<>();

		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();

			// Tạo chuỗi điều kiện loại trừ nhiều phòng
			String placeholders = String.join(",", Collections.nCopies(dsPhongLoaiTru.size(), "?"));

			String sql =
					"SELECT p.maPhong, p.soPhong, lp.tenLoaiPhong, lp.giaPhong, p.tang " +
							"FROM Phong p " +
							"JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong " +
							"WHERE p.hoatDong = 1 " +
							(tang > 0 ? "AND p.tang = ? " : "") +
							(dsPhongLoaiTru.isEmpty() ? "" : "AND p.maPhong NOT IN (" + placeholders + ") ") +
							"AND NOT EXISTS ( " +
							"    SELECT 1 FROM ChiTietPhieuDatPhong ct " +
							"    JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
							"    WHERE ct.maPhong = p.maPhong " +
							"      AND pd.maTrangThai IN ('TTP001','TTP002','TTP003') " +
							"      AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ? " +
							") " +
							"ORDER BY p.soPhong ASC";

			PreparedStatement stmt = con.prepareStatement(sql);

			int index = 1;
	
			// Nếu lọc theo tầng
			if (tang > 0) {
				stmt.setInt(index++, tang);
			}

			// Set danh sách phòng loại trừ
			for (String mp : dsPhongLoaiTru) {
				stmt.setString(index++, mp);
			}

			// Set thời gian kiểm tra giao nhau
			stmt.setTimestamp(index++, Timestamp.valueOf(to));
			stmt.setTimestamp(index++, Timestamp.valueOf(from));

			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				String maPhong = rs.getString("maPhong");
				String soPhong = rs.getString("soPhong");
				String tenLoaiPhong = rs.getString("tenLoaiPhong");
				double giaPhong = rs.getDouble("giaPhong");
				int tangPhong = rs.getInt("tang");

				LoaiPhong lp = new LoaiPhong();
				lp.setTenLoaiPhong(tenLoaiPhong);
				lp.setGiaPhong(giaPhong);

				Phong p = new Phong(maPhong, soPhong, lp, tangPhong, true);
				dsPhongTrong.add(p);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return dsPhongTrong;
	}
	public LocalDateTime getNgayTraPhong(String maDatPhong) {
	    try {
	        Connection con = ConnectDB.getConnection();
	        String sql = "SELECT TOP 1 ngayTraPhong FROM ChiTietPhieuDatPhong WHERE maDatPhong = ? ORDER BY ngayTraPhong DESC";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, maDatPhong);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return rs.getTimestamp("ngayTraPhong").toLocalDateTime();
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}
	public LocalDateTime getNgayNhanPhong(String maDatPhong) {
	    try {
	        Connection con = ConnectDB.getConnection();
	        String sql = """
	            SELECT TOP 1 ngayNhanPhong
	            FROM ChiTietPhieuDatPhong
	            WHERE maDatPhong = ?
	            ORDER BY ngayNhanPhong ASC
	        """;

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, maDatPhong);

	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return rs.getTimestamp("ngayNhanPhong").toLocalDateTime();
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}
	public double getGiaPhong(String maPhong) {
	    try {
	        Connection con = ConnectDB.getConnection();
	        String sql = """
	            SELECT lp.giaPhong
	            FROM Phong p
	            JOIN LoaiPhong lp ON lp.maLoaiPhong = p.maLoaiPhong
	            WHERE p.maPhong = ?
	        """;

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, maPhong);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) return rs.getDouble("giaPhong");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return 0;
	}


//	public boolean doiPhongDat(String maDatPhong, String maPhongCu, String maPhongMoi,
//            LocalDateTime thoiGianDoi, boolean mienPhiPhongCu) {
//
//		Connection con = null;
//
//		try {
//			con = ConnectDB.getConnection();
//			con.setAutoCommit(false);
//
//			// 0. Lấy mã hóa đơn từ mã đặt phòng
//			String maHoaDon = null;
//			String sqlGetHD = "SELECT maHoaDon FROM HoaDon WHERE maDatPhong = ?";
//			try (PreparedStatement ps = con.prepareStatement(sqlGetHD)) {
//				ps.setString(1, maDatPhong);
//				ResultSet rs = ps.executeQuery();
//				if (rs.next()) {
//					maHoaDon = rs.getString("maHoaDon");
//				} else {
//					throw new SQLException("Không tìm thấy hóa đơn của phiếu đặt phòng");
//				}
//			}
//
//			// 1. Lấy thông tin phòng cũ
//			String sqlGet = """
//					SELECT ngayNhanPhong, ngayTraPhong, tienCocPhong
//					FROM ChiTietPhieuDatPhong
//					WHERE maDatPhong = ? AND maPhong = ?
//					""";
//
//			LocalDateTime ngayNhan = null;
//			LocalDateTime ngayTra = null;
//			double tienCoc = 0;
//
//			try (PreparedStatement ps = con.prepareStatement(sqlGet)) {
//				ps.setString(1, maDatPhong);
//				ps.setString(2, maPhongCu);
//				ResultSet rs = ps.executeQuery();
//
//				if (!rs.next()) {
//					throw new SQLException("Không tìm thấy chi tiết phòng cũ");
//				}
//
//				ngayNhan = rs.getTimestamp("ngayNhanPhong").toLocalDateTime();
//				ngayTra = rs.getTimestamp("ngayTraPhong").toLocalDateTime();
//				tienCoc = rs.getDouble("tienCocPhong");
//			}
//
//			// 2. Cập nhật phòng cũ trong ChiTietPhieuDatPhong
//			String sqlUpdateOld = """
//					UPDATE ChiTietPhieuDatPhong
//					SET ngayTraPhong = ?
//					WHERE maDatPhong = ? AND maPhong = ?
//					""";
//
//			try (PreparedStatement ps = con.prepareStatement(sqlUpdateOld)) {
//				ps.setTimestamp(1, Timestamp.valueOf(thoiGianDoi));
//				ps.setString(2, maDatPhong);
//				ps.setString(3, maPhongCu);
//				ps.executeUpdate();
//			}
//
//			// ✅ 2.1 Cập nhật phòng cũ trong ChiTietHoaDonPhong (THEO YÊU CẦU)
//			String sqlUpdateOldHD = """
//					UPDATE ChiTietHoaDonPhong
//					SET thoiGianTra = ?,
//					donGia = CASE
//					WHEN ? = 1 THEN 0       -- nếu tick miễn phí → giá = 0
//					ELSE donGia * 0.5       -- nếu không tick → giá = 50%
//					END
//					WHERE maHoaDon = ? AND maPhong = ?
//					""";
//
//			try (PreparedStatement ps = con.prepareStatement(sqlUpdateOldHD)) {
//				ps.setTimestamp(1, Timestamp.valueOf(thoiGianDoi));
//				ps.setInt(2, mienPhiPhongCu ? 1 : 0);
//				ps.setString(3, maHoaDon);
//				ps.setString(4, maPhongCu);
//				ps.executeUpdate();
//			}
//
//			// 3. Thêm phòng mới vào ChiTietPhieuDatPhong
//			String sqlInsertNew = """
//					INSERT INTO ChiTietPhieuDatPhong
//					(maDatPhong, maPhong, ngayNhanPhong, ngayTraPhong, tienCocPhong)
//					VALUES (?, ?, ?, ?, ?)
//					""";
//
//			try (PreparedStatement ps = con.prepareStatement(sqlInsertNew)) {
//				ps.setString(1, maDatPhong);
//				ps.setString(2, maPhongMoi);
//				ps.setTimestamp(3, Timestamp.valueOf(thoiGianDoi));
//				ps.setTimestamp(4, Timestamp.valueOf(ngayTra));
//				ps.setDouble(5, tienCoc);
//				ps.executeUpdate();
//			}
//
//// ✅ 3.1 Thêm phòng mới vào ChiTietHoaDonPhong
//			String sqlInsertNewHD = """
//					INSERT INTO ChiTietHoaDonPhong
//					(maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
//					SELECT ?, ?, 1, ?, ?, lp.giaPhong
//					FROM Phong p
//					JOIN LoaiPhong lp ON lp.maLoaiPhong = p.maLoaiPhong
//					WHERE p.maPhong = ?
//					""";
//
//			try (PreparedStatement ps = con.prepareStatement(sqlInsertNewHD)) {
//				ps.setString(1, maHoaDon);
//				ps.setString(2, maPhongMoi);
//				ps.setTimestamp(3, Timestamp.valueOf(thoiGianDoi));
//				ps.setTimestamp(4, Timestamp.valueOf(ngayTra));
//				ps.setString(5, maPhongMoi);
//				ps.executeUpdate();
//			}
//
//			con.commit();
//			return true;
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			if (con != null) try { con.rollback(); } catch (SQLException ignored) {}
//			return false;
//
//		} finally {
//			if (con != null) try {
//				con.setAutoCommit(true);
//				con.close();
//			} catch (SQLException ignored) {}
//		}
//}
//	public List<String> getDanhSachMaPhongDat(String maDatPhong) {
//        List<String> list = new ArrayList<>();
//        String sql = "SELECT maPhong FROM ChiTietPhieuDatPhong WHERE maDatPhong = ?";
//        try (Connection con = ConnectDB.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//            ps.setString(1, maDatPhong);
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                list.add(rs.getString("maPhong"));
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return list;
//    }
	public String getTrangThaiPhieu(String maDatPhong) {
	    String trangThai = null;

	    try {
	        Connection con = ConnectDB.getConnection();

	        String sql = """
	            SELECT tt.tenTrangThai
	            FROM PhieuDatPhong p
	            JOIN TrangThaiPhieuDatPhong tt ON tt.maTrangThai = p.maTrangThai
	            WHERE p.maDatPhong = ?
	        """;

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, maDatPhong);

	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            trangThai = rs.getString("tenTrangThai");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return trangThai; // có thể trả về null nếu không tìm thấy
	}
	public boolean doiPhongDat(String maDatPhong, String maPhongCu, String maPhongMoi,
            LocalDateTime thoiGianDoi, boolean mienPhiPhongCu) {

Connection con = null;

try {
con = ConnectDB.getConnection();
con.setAutoCommit(false);

// ============================================================
// 0. LẤY TRẠNG THÁI PHIẾU ĐẶT
// ============================================================
String trangThai = getTrangThaiPhieu(maDatPhong);
boolean daNhanPhong = trangThai.equalsIgnoreCase("Đã nhận phòng");

// ============================================================
// 1. NẾU ĐÃ NHẬN PHÒNG → LẤY MÃ HÓA ĐƠN
// ============================================================
String maHoaDon = null;

if (daNhanPhong) {
String sqlGetHD = "SELECT maHoaDon FROM HoaDon WHERE maDatPhong = ?";
try (PreparedStatement ps = con.prepareStatement(sqlGetHD)) {
 ps.setString(1, maDatPhong);
 ResultSet rs = ps.executeQuery();
 if (rs.next()) {
     maHoaDon = rs.getString("maHoaDon");
 } else {
     throw new SQLException("Phiếu đã nhận phòng nhưng không có hóa đơn!");
 }
}
}

// ============================================================
// 2. LẤY THÔNG TIN PHÒNG CŨ
// ============================================================
String sqlGet = """
SELECT ngayNhanPhong, ngayTraPhong, tienCocPhong
FROM ChiTietPhieuDatPhong
WHERE maDatPhong = ? AND maPhong = ?
""";

LocalDateTime ngayTra = null;
double tienCoc = 0;

try (PreparedStatement ps = con.prepareStatement(sqlGet)) {
ps.setString(1, maDatPhong);
ps.setString(2, maPhongCu);
ResultSet rs = ps.executeQuery();

if (!rs.next()) throw new SQLException("Không tìm thấy chi tiết phòng cũ");

ngayTra = rs.getTimestamp("ngayTraPhong").toLocalDateTime();
tienCoc = rs.getDouble("tienCocPhong");
}

// ============================================================
// 3. CẬP NHẬT PHÒNG CŨ TRONG CHI TIẾT PHIẾU ĐẶT
// ============================================================
String sqlUpdateOld = """
UPDATE ChiTietPhieuDatPhong
SET ngayTraPhong = ?
WHERE maDatPhong = ? AND maPhong = ?
""";

try (PreparedStatement ps = con.prepareStatement(sqlUpdateOld)) {
ps.setTimestamp(1, Timestamp.valueOf(thoiGianDoi));
ps.setString(2, maDatPhong);
ps.setString(3, maPhongCu);
ps.executeUpdate();
}

// ⭐⭐⭐ THÊM MỚI: NẾU PHIẾU ĐANG CHỜ NHẬN → TIỀN CỌC PHÒNG CŨ = 0 ⭐⭐⭐
if (!daNhanPhong) {
String sqlUpdateCoc = """
 UPDATE ChiTietPhieuDatPhong
 SET tienCocPhong = 0
 WHERE maDatPhong = ? AND maPhong = ?
""";

try (PreparedStatement ps = con.prepareStatement(sqlUpdateCoc)) {
 ps.setString(1, maDatPhong);
 ps.setString(2, maPhongCu);
 ps.executeUpdate();
}

// Vì chưa nhận phòng → phòng mới sẽ nhận lại tiền cọc
// Không thay đổi giá trị "tienCoc" ở đây
}

// ============================================================
// 4. NẾU ĐÃ NHẬN PHÒNG → CẬP NHẬT HÓA ĐƠN PHÒNG CŨ
// ============================================================
if (daNhanPhong) {
String sqlUpdateOldHD = """
 UPDATE ChiTietHoaDonPhong
 SET thoiGianTra = ?,
     donGia = CASE
                 WHEN ? = 1 THEN 0
                 ELSE donGia * 0.5
              END
 WHERE maHoaDon = ? AND maPhong = ?
""";

try (PreparedStatement ps = con.prepareStatement(sqlUpdateOldHD)) {
 ps.setTimestamp(1, Timestamp.valueOf(thoiGianDoi));
 ps.setInt(2, mienPhiPhongCu ? 1 : 0);
 ps.setString(3, maHoaDon);
 ps.setString(4, maPhongCu);
 ps.executeUpdate();
}
}

// ============================================================
// 5. THÊM PHÒNG MỚI VÀO CHI TIẾT PHIẾU ĐẶT
// ============================================================
String sqlInsertNew = """
INSERT INTO ChiTietPhieuDatPhong
(maDatPhong, maPhong, ngayNhanPhong, ngayTraPhong, tienCocPhong)
VALUES (?, ?, ?, ?, ?)
""";

try (PreparedStatement ps = con.prepareStatement(sqlInsertNew)) {
ps.setString(1, maDatPhong);
ps.setString(2, maPhongMoi);
ps.setTimestamp(3, Timestamp.valueOf(thoiGianDoi));
ps.setTimestamp(4, Timestamp.valueOf(ngayTra));
ps.setDouble(5, tienCoc); // phòng mới nhận lại tiền cọc
ps.executeUpdate();
}

// ============================================================
// 6. NẾU ĐÃ NHẬN PHÒNG → THÊM PHÒNG MỚI VÀO HÓA ĐƠN
// ============================================================
if (daNhanPhong) {

String sqlInsertNewHD = """
 INSERT INTO ChiTietHoaDonPhong
 (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
 SELECT ?, ?, 1, ?, ?, lp.giaPhong
 FROM Phong p
 JOIN LoaiPhong lp ON lp.maLoaiPhong = p.maLoaiPhong
 WHERE p.maPhong = ?
""";

try (PreparedStatement ps = con.prepareStatement(sqlInsertNewHD)) {
 ps.setString(1, maHoaDon);
 ps.setString(2, maPhongMoi);
 ps.setTimestamp(3, Timestamp.valueOf(thoiGianDoi));
 ps.setTimestamp(4, Timestamp.valueOf(ngayTra));
 ps.setString(5, maPhongMoi);
 ps.executeUpdate();
}
}

con.commit();
return true;

} catch (Exception e) {
e.printStackTrace();
if (con != null) try { con.rollback(); } catch (SQLException ignored) {}
return false;

} finally {
if (con != null) try {
con.setAutoCommit(true);
con.close();
} catch (SQLException ignored) {}
}
}
	public LocalDateTime getNgayNhanPhongDuKien(String maDatPhong) {
	    LocalDateTime ngayNhan = null;

	    try {
	        Connection con = ConnectDB.getConnection();

	        String sql = """
	            SELECT TOP 1 ngayNhanPhong
	            FROM ChiTietPhieuDatPhong
	            WHERE maDatPhong = ?
	            ORDER BY ngayNhanPhong ASC
	        """;

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, maDatPhong);

	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            ngayNhan = rs.getTimestamp("ngayNhanPhong").toLocalDateTime();
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return ngayNhan;
	}
    // 2. Lấy mã phòng từ số phòng
    public String getMaPhongTheoSoPhong(String soPhong) {
        String sql = "SELECT maPhong FROM Phong WHERE soPhong = ?";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, soPhong);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("maPhong");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    /**
     * Khi nhận phòng (check-in), chuyển toàn bộ dịch vụ đã đặt trước từ
     * ChiTietPhieuDatDichVu sang ChiTietHoaDonDichVu
     * @param maDatPhong Mã phiếu đặt phòng
     * @param maHoaDon   Mã hóa đơn mới tạo
     * @return true nếu chuyển thành công, false nếu có lỗi
     */
    /**
     * Khi nhận phòng (check-in), chuyển toàn bộ dịch vụ đã đặt trước từ
     * ChiTietPhieuDatDichVu sang ChiTietHoaDonDichVu
     * @param maDatPhong Mã phiếu đặt phòng
     * @param maHoaDon   Mã hóa đơn mới tạo
     * @return true nếu chuyển thành công, false nếu có lỗi
     */
    public boolean chuyenDichVuTuPhieuSangHoaDon(String maDatPhong, String maHoaDon) {
        Connection con = ConnectDB.getConnection();
        PreparedStatement stmt = null;
        int n = 0;
        try {
            // Sửa lại câu SQL: lấy đúng cột maPhong từ bảng ChiTietPhieuDatDichVu
            String sql = "INSERT INTO ChiTietHoaDonDichVu (maHD, maPhong, maDV, soLuong, gia, ngayDat) " +
                         "SELECT ?, maPhong, maDV, soLuong, gia, ngayDat " +
                         "FROM ChiTietPhieuDatDichVu " +
                         "WHERE maDatPhong = ?";

            stmt = con.prepareStatement(sql);
            stmt.setString(1, maHoaDon);
            stmt.setString(2, maDatPhong);

            n = stmt.executeUpdate(); // n = số dòng dịch vụ được chuyển
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            // KHÔNG đóng con.close() để bạn tiếp tục dùng connection
        }
        return n > 0;
    }
    public List<ChiTietPhieuDatPhong> getDanhSachChiTietPhong(String maDatPhong) {
        List<ChiTietPhieuDatPhong> list = new ArrayList<>();

        try {
            Connection con = ConnectDB.getConnection();
            String sql = """
                SELECT maPhong, ngayNhanPhong, ngayTraPhong, tienCocPhong
                FROM ChiTietPhieuDatPhong
                WHERE maDatPhong = ?
                ORDER BY ngayNhanPhong ASC
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maDatPhong);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {

                Phong phong = new Phong();
                phong.setMaPhong(rs.getString("maPhong"));
                ChiTietPhieuDatPhong ct = new ChiTietPhieuDatPhong();
                PhieuDatPhong phieu = new PhieuDatPhong();
                phieu.setMaDatPhong(maDatPhong);
                ct.setPhieuDatPhong(phieu);
                ct.setPhong(phong);
                ct.setNgayNhanPhong(rs.getTimestamp("ngayNhanPhong").toLocalDateTime());
                ct.setNgayTraPhong(rs.getTimestamp("ngayTraPhong").toLocalDateTime());
                ct.setTienCoc(rs.getDouble("tienCocPhong"));

                list.add(ct);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public List<ChiTietHoaDonPhong> getChiTietPhongTheoMaDatPhong(String maDatPhong) {
        List<ChiTietHoaDonPhong> list = new ArrayList<>();

        try {
            Connection con = ConnectDB.getConnection();
            String sql = """
                SELECT cthdp.maHoaDon, cthdp.maPhong, cthdp.soLuong,
                       cthdp.thoiGianNhan, cthdp.thoiGianTra, cthdp.donGia
                FROM ChiTietHoaDonPhong cthdp
                JOIN HoaDon hd ON hd.maHoaDon = cthdp.maHoaDon
                WHERE hd.maDatPhong = ?
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maDatPhong);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                // Tạo đối tượng HoaDon (chỉ set mã)
                HoaDon hd = new HoaDon();
                hd.setMaHoaDon(rs.getString("maHoaDon"));

                // Tạo đối tượng Phong (chỉ set mã)
                Phong p = new Phong();
                p.setMaPhong(rs.getString("maPhong"));

                // Tạo đối tượng ChiTietHoaDonPhong
                ChiTietHoaDonPhong ct = new ChiTietHoaDonPhong();
                ct.setHoaDon(hd);
                ct.setPhong(p);
                ct.setSoLuong(rs.getInt("soLuong"));
                ct.setDonGia(rs.getDouble("donGia"));
                ct.setThoiGianNhan(rs.getTimestamp("thoiGianNhan").toLocalDateTime());
                ct.setThoiGianTra(rs.getTimestamp("thoiGianTra").toLocalDateTime());

                list.add(ct);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public boolean themChiTietHoaDonPhong(ChiTietHoaDonPhong ct) {
        try {
            Connection con = ConnectDB.getConnection();

            String sql = """
                INSERT INTO ChiTietHoaDonPhong
                (maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia)
                VALUES (?, ?, ?, ?, ?, ?)
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, ct.getHoaDon().getMaHoaDon());
            ps.setString(2, ct.getPhong().getMaPhong());
            ps.setInt(3, ct.getSoLuong());
            ps.setTimestamp(4, Timestamp.valueOf(ct.getThoiGianNhan()));
            ps.setTimestamp(5, ct.getThoiGianTra() == null ? null : Timestamp.valueOf(ct.getThoiGianTra()));
            ps.setDouble(6, ct.getDonGia());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public LocalDateTime getNgayNhanPhongTheoMaDatPhong(String maDatPhong) {
        LocalDateTime ngayNhan = null;

        try {
            Connection con = ConnectDB.getConnection();

            String sql = """
                SELECT MIN(ngayNhanPhong) AS ngayNhanPhong
                FROM ChiTietPhieuDatPhong
                WHERE maDatPhong = ?
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maDatPhong);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Timestamp ts = rs.getTimestamp("ngayNhanPhong");
                if (ts != null) {
                    ngayNhan = ts.toLocalDateTime();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ngayNhan;
    }
    public LocalDateTime getNgayTraPhongTheoMaDatPhong(String maDatPhong) {
        LocalDateTime ngayTra = null;

        try {
            Connection con = ConnectDB.getConnection();

            String sql = """
                SELECT MAX(ngayTraPhong) AS ngayTraPhong
                FROM ChiTietPhieuDatPhong
                WHERE maDatPhong = ?
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maDatPhong);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Timestamp ts = rs.getTimestamp("ngayTraPhong");
                if (ts != null) {
                    ngayTra = ts.toLocalDateTime();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ngayTra;
    }
    public double getTongTienCocTheoMaDatPhong(String maDatPhong) {
        double tongCoc = 0;

        try {
            Connection con = ConnectDB.getConnection();

            String sql = """
                SELECT SUM(tienCocPhong) AS tongCoc
                FROM ChiTietPhieuDatPhong
                WHERE maDatPhong = ?
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maDatPhong);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                tongCoc = rs.getDouble("tongCoc");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tongCoc;
    }
    public boolean capNhatPhuThuTheoMaDatPhong(String maDatPhong, double phuThu) {
        try {
            Connection con = ConnectDB.getConnection();

            String sql = """
                UPDATE ChiTietHoaDonPhong
                SET phuThu = ?
                WHERE maHoaDon IN (
                    SELECT maHoaDon FROM HoaDon WHERE maDatPhong = ?
                )
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, phuThu);
            ps.setString(2, maDatPhong);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
}
