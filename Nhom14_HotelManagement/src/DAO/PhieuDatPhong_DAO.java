package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.KhachHang;
import entity.NhanVien;
import entity.PhieuDatPhong;
import entity.TrangThaiPhieuDat;

public class PhieuDatPhong_DAO {
	private String thongBaoLoi = "";

	public String getThongBaoLoi() { return thongBaoLoi; }

	public String getMaPhieuCuaPhong(String maPhong, java.time.LocalDateTime from, java.time.LocalDateTime to) {
		String sql = "SELECT TOP 1 d.maDatPhong FROM PhieuDatPhong d JOIN ChiTietPhieuDatPhong c ON c.maDatPhong=d.maDatPhong "
				+ "WHERE c.maPhong=? AND d.maTrangThai IN ('TTP001','TTP002') AND c.ngayNhanPhong<? AND c.ngayTraPhong>? "
				+ "ORDER BY CASE WHEN d.maTrangThai='TTP002' THEN 0 ELSE 1 END,c.ngayNhanPhong,d.maDatPhong";
		try (PreparedStatement ps=ConnectDB.getConnection().prepareStatement(sql)) {
			ps.setString(1,maPhong); ps.setTimestamp(2,java.sql.Timestamp.valueOf(to)); ps.setTimestamp(3,java.sql.Timestamp.valueOf(from));
			try(ResultSet rs=ps.executeQuery()) { return rs.next()?rs.getString(1):null; }
		} catch(SQLException e) { throw new IllegalStateException("Không tải được phiếu của phòng.",e); }
	}
	public PhieuDatPhong_DAO() {

	}

	public List<PhieuDatPhong> getAllPhieuDatPhong() {
		List<PhieuDatPhong> ds = new ArrayList<>();
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		String sql = "SELECT p.maDatPhong, p.ngayXuatPhieu, p.maTrangThai, p.ghiChu, p.tienCoc, p.daHoanCoc, " +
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
                p.setTienCoc(rs.getDouble("tienCoc")); p.setDaHoanCoc(rs.getBoolean("daHoanCoc"));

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
		String sql = "SELECT p.maDatPhong, p.ngayXuatPhieu, p.maTrangThai, p.ghiChu, p.tienCoc, p.daHoanCoc, " +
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
                p.setTienCoc(rs.getDouble("tienCoc")); p.setDaHoanCoc(rs.getBoolean("daHoanCoc"));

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
		return huyPhieuDatPhong(maDatPhong, false);
	}

	public boolean huyPhieuDatPhong(String maDatPhong, boolean xacNhanDaHoanCoc) {
		Connection con = ConnectDB.getConnection();
		thongBaoLoi = "";
		try {
			con.setAutoCommit(false);
			String sql = "UPDATE PhieuDatPhong SET maTrangThai = 'TTP003',daHoanCoc=CASE WHEN tienCoc>0 THEN 1 ELSE 0 END "
					+ "WHERE maDatPhong = ? AND maTrangThai = 'TTP001' AND (tienCoc=0 OR ?=1)";
			try (PreparedStatement ps = con.prepareStatement(sql)) {
				ps.setString(1, maDatPhong);
				ps.setBoolean(2, xacNhanDaHoanCoc);
				if (ps.executeUpdate() != 1) throw new SQLException("Chỉ được hủy phiếu đang chờ. Phiếu có tiền cọc cần xác nhận đã hoàn cọc.");
			}
			// Không giải phóng phòng đang phục vụ một phiếu khác.
			String phong = "UPDATE p SET maTrangThai = 'TT001' FROM Phong p "
					+ "JOIN ChiTietPhieuDatPhong ct ON ct.maPhong = p.maPhong "
					+ "WHERE ct.maDatPhong = ? AND p.maTrangThai = 'TT004' "
					+ "AND NOT EXISTS (SELECT 1 FROM ChiTietPhieuDatPhong c "
					+ "JOIN PhieuDatPhong d ON d.maDatPhong = c.maDatPhong "
					+ "WHERE c.maPhong = p.maPhong AND d.maTrangThai IN ('TTP001','TTP002'))";
			try (PreparedStatement ps = con.prepareStatement(phong)) {
				ps.setString(1, maDatPhong); ps.executeUpdate();
			}
			con.commit();
			return true;
		} catch (SQLException e) {
			thongBaoLoi = e.getMessage();
			try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
			return false;
		} finally {
			try { con.setAutoCommit(true); } catch (SQLException e) { e.printStackTrace(); }
		}
	}

	public boolean thanhToanPhieuDatPhong(String maDatPhong) {
        HoaDon_DAO dao = new HoaDon_DAO();
        for (entity.ThongTinHoaDon tt : dao.timHoaDon(maDatPhong, "Ch\u01b0a thanh to\u00e1n")) {
            if (maDatPhong.equals(tt.getHoaDon().getPhieuDatPhong().getMaDatPhong())) {
                java.time.LocalDateTime now = java.time.LocalDateTime.now();
                entity.ThongTinHoaDon duKien = dao.xemTruocThanhToan(tt.getHoaDon().getMaHoaDon(), now);
                boolean ok = dao.thanhToan(tt.getHoaDon().getMaHoaDon(), now, duKien.getTongTien());
                thongBaoLoi = dao.getThongBaoLoi(); return ok;
            }
        }
        thongBaoLoi = "Khong co hoa don chua thanh toan."; return false;
    }

    public boolean capNhatTrangThai(String maDatPhong, String maTrangThai) {
        if ("TTP002".equals(maTrangThai)) return nhanPhong(maDatPhong);
        if ("TTP003".equals(maTrangThai)) return huyPhieuDatPhong(maDatPhong);
        if ("TTP004".equals(maTrangThai)) return thanhToanPhieuDatPhong(maDatPhong);
        thongBaoLoi = "Chuyen trang thai khong hop le."; return false;
    }

	public boolean nhanPhong(String maDatPhong) {
		Connection con = ConnectDB.getConnection();
		thongBaoLoi = "";
		try {
			con.setAutoCommit(false);
			try (PreparedStatement ps = con.prepareStatement(
					"UPDATE PhieuDatPhong SET maTrangThai = 'TTP002' WHERE maDatPhong = ? AND maTrangThai = 'TTP001'")) {
				ps.setString(1, maDatPhong);
				if (ps.executeUpdate() != 1) throw new SQLException("Phiếu không còn ở trạng thái chờ nhận phòng.");
			}
			String kiemTra = "SELECT ct.maPhong FROM ChiTietPhieuDatPhong ct "
					+ "JOIN Phong p WITH (UPDLOCK, HOLDLOCK) ON p.maPhong = ct.maPhong "
					+ "WHERE ct.maDatPhong = ? AND (p.hoatDong = 0 OR p.maTrangThai = 'TT003' "
					+ "OR ct.ngayNhanPhong > GETDATE() OR ct.ngayTraPhong <= GETDATE() "
					+ "OR EXISTS (SELECT 1 FROM ChiTietPhieuDatPhong c JOIN PhieuDatPhong d "
					+ "ON d.maDatPhong = c.maDatPhong WHERE c.maPhong = ct.maPhong "
					+ "AND d.maTrangThai = 'TTP002' AND d.maDatPhong <> ct.maDatPhong))";
			try (PreparedStatement ps = con.prepareStatement(kiemTra)) {
				ps.setString(1, maDatPhong);
				try (ResultSet rs = ps.executeQuery()) {
					if (rs.next()) throw new SQLException("Phòng chưa sẵn sàng hoặc chưa đến thời gian nhận phòng.");
				}
			}
			lapHoaDonKhiNhanPhong(con, maDatPhong);
			try (PreparedStatement ps = con.prepareStatement("UPDATE p SET maTrangThai = 'TT002' FROM Phong p "
					+ "JOIN ChiTietPhieuDatPhong ct ON ct.maPhong = p.maPhong WHERE ct.maDatPhong = ?")) {
				ps.setString(1, maDatPhong);
				if (ps.executeUpdate() == 0) throw new SQLException("Phiếu chưa có phòng.");
			}
			con.commit();
			return true;
		} catch (SQLException e) {
			thongBaoLoi = e.getMessage();
			try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
			return false;
		} finally {
			try { con.setAutoCommit(true); } catch (SQLException e) { e.printStackTrace(); }
		}
	}

	void lapHoaDonKhiNhanPhong(Connection con, String maDatPhong) throws SQLException {
		String maHD;
		try (PreparedStatement ps = con.prepareStatement("SELECT ISNULL(MAX(TRY_CONVERT(int, SUBSTRING(maHoaDon,3,18))),0) + 1 "
				+ "FROM HoaDon WITH (UPDLOCK, HOLDLOCK)"); ResultSet rs = ps.executeQuery()) {
			rs.next(); maHD = String.format("HD%03d", rs.getInt(1));
		}
		String sql = "INSERT HoaDon(maHoaDon,maNV,maKH,maDatPhong,ngayLap,thue,trangThai) "
				+ "SELECT ?,maNV,maKH,maDatPhong,GETDATE(),0.1,N'Chưa thanh toán' FROM PhieuDatPhong "
				+ "WHERE maDatPhong = ? AND NOT EXISTS (SELECT 1 FROM HoaDon WHERE maDatPhong = ?)";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, maHD); ps.setString(2, maDatPhong); ps.setString(3, maDatPhong);
			if (ps.executeUpdate() != 1) throw new SQLException("Phiếu đã có hóa đơn, vui lòng kiểm tra lại.");
		}
		sql = "INSERT ChiTietHoaDonPhong(maHoaDon,maPhong,soLuong,thoiGianNhan,thoiGianTra,donGia,phuThu) "
				+ "SELECT ?,ct.maPhong,1,ct.ngayNhanPhong,ct.ngayTraPhong,ISNULL(ct.donGia,lp.giaPhong),0 "
				+ "FROM ChiTietPhieuDatPhong ct JOIN Phong p ON p.maPhong = ct.maPhong "
				+ "JOIN LoaiPhong lp ON lp.maLoaiPhong = p.maLoaiPhong WHERE ct.maDatPhong = ?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, maHD); ps.setString(2, maDatPhong);
			if (ps.executeUpdate() == 0) throw new SQLException("Phiếu chưa có phòng.");
		}
		sql = "INSERT ChiTietHoaDonDichVu(maHD,maPhong,maDV,soLuong,gia,ngayDat) "
				+ "SELECT ?,maPhong,maDV,soLuong,gia,ngayDat FROM ChiTietPhieuDatDichVu WHERE maDatPhong = ?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, maHD); ps.setString(2, maDatPhong); ps.executeUpdate();
		}
	}
}
