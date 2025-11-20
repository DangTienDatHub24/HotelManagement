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
import entity.ChitietPhieuDatDichVu;
import entity.DichVu;
import entity.DonViTinh;
import entity.KhachHang;
import entity.LoaiDichVu;
import entity.NhanVien;
import entity.PhieuDatPhong;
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
				"JOIN KhachHang k ON p.maKH = k.maKH " +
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

	public boolean thanhToanPhieuDatPhong(String maDatPhong) {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		// Lấy maTrangThai 'DA_THANH_TOAN' từ bảng TrangThaiPhieuDatPhong
		String sql = "UPDATE PhieuDatPhong SET maTrangThai = (SELECT maTrangThai FROM TrangThaiPhieuDatPhong WHERE tenTrangThai = N'Đã thanh toán') WHERE maDatPhong = ?";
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
		String sql = "UPDATE PhieuDatPhong SET maTrangThai = (SELECT maTrangThai FROM TrangThaiPhieuDatPhong WHERE tenTrangThai = N'Đã nhận') WHERE maDatPhong = ?";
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

		String sql = "SELECT dv.tenDV, ldv.tenLoaiDV, cthddv.soLuong, dvt.tenDVT, cthddv.gia, cthddv.ngayDat " +
				"FROM HoaDon hd " +
				"JOIN ChiTietHoaDonDichVu cthddv ON hd.maHoaDon = cthddv.maHD " +
				"JOIN DichVu dv ON dv.maDV = cthddv.maDV " +
				"JOIN LoaiDichVu ldv ON ldv.maLoaiDV = dv.maLoaiDV " +
				"JOIN DonViTinh dvt ON dvt.maDVT = dv.maDVT " +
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
}
