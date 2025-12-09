package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


import connectDB.ConnectDB;
import entity.ChiTietHoaDonDichVu;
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
	            "WHERE p.maTrangThai = 'TTP005' AND k.soDienThoai = ?"; 
	            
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
	            "WHERE p.maTrangThai = 'TTP005'"; 
	            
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

	public List<String> getDanhSachPhongDat(String maDatPhong) {
		List<String> dsPhong = new ArrayList<>();
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "SELECT p.soPhong FROM ChiTietPhieuDatPhong ct " +
				"JOIN Phong p ON ct.maPhong = p.maPhong " +
				"WHERE ct.maDatPhong = ?";
		try {
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maDatPhong);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				dsPhong.add(rs.getString("soPhong"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsPhong;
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

	// Lấy danh sách dịch vụ từ HoaDon theo maDatPhong (tất cả phòng)
	public ArrayList<ChitietPhieuDatDichVu> getDanhSachDichVuTheoDatPhong(String maDatPhong) {
		ArrayList<ChitietPhieuDatDichVu> list = new ArrayList<>();
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();

		String sql = "SELECT dv.tenDV, ldv.tenLoaiDV, cthddv.soLuong, dvt.tenDVT, cthddv.gia, cthddv.ngayDat, p.soPhong " +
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
				ChitietPhieuDatDichVu ct = new ChitietPhieuDatDichVu();
				ct.setSoLuong(rs.getInt("soLuong"));
				ct.setGia(rs.getDouble("gia"));

				Phong p = new Phong();
				p.setSoPhong(rs.getString("soPhong"));
				ct.setPhong(p);
				
				// Xử lý ngày đặt (có thể null)
				Timestamp ts = rs.getTimestamp("ngayDat");
				if (ts != null) {
					ct.setNgayDat(ts.toLocalDateTime());
				}

				// Tạo đối tượng DichVu với thông tin đầy đủ
				DichVu dv = new DichVu();
				dv.setTenDV(rs.getString("tenDV"));

				// Tạo đối tượng LoaiDichVu
				LoaiDichVu ldv = new LoaiDichVu();
				ldv.setTenLoaiDV(rs.getString("tenLoaiDV"));
				dv.setLoaiDichVu(ldv);

				// Tạo đối tượng DonViTinh
				DonViTinh dvt = new DonViTinh();
				dvt.setTenDVT(rs.getString("tenDVT"));
				dv.setDonViTinh(dvt);

				ct.setDichVu(dv);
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
}
