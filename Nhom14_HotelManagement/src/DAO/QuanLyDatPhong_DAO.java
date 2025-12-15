package DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import com.sun.jdi.connect.Connector;


import connectDB.ConnectDB;
import entity.ChiTietHoaDonDichVu;
import entity.ChiTietHoaDonPhong;
import entity.ChiTietPhieuDatPhong;
import entity.ChitietPhieuDatDichVu;
import entity.ChitietPhieuDatDichVu;
import entity.DichVu;
import entity.DonViTinh;
import entity.HoaDon;
import entity.KhachHang;
import entity.KhuyenMai;
import entity.LoaiDichVu;
import entity.LoaiKhuyenMai;
import entity.LoaiPhong;
import entity.NhanVien;
import entity.PhieuDatPhong;
import entity.Phong;
public class QuanLyDatPhong_DAO {
	ArrayList<Phong> dsPhong;
	Phong phong;
	ArrayList<Integer> dsTang;
	private HoaDon hoaDon;

	public QuanLyDatPhong_DAO() {
		dsPhong = new ArrayList<Phong>();
		phong = new Phong();
		dsTang = new ArrayList<Integer>();

	}

	public ArrayList<Phong> getAllPhongFromDb() {
		ArrayList<Phong> dsPhong = new ArrayList<>();
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();

			String sql = "SELECT p.maPhong, p.soPhong, lp.tenLoaiPhong, lp.giaPhong, p.tang " +
					"FROM Phong p " +
					
					"JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong " +
					"WHERE p.hoatDong = ? " +
					"ORDER BY p.maPhong ASC";

			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setBoolean(1, true);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				String maPhong = rs.getString(1);
				String soPhong = rs.getString(2);
				String tenLoaiPhong = rs.getString(3);
				double giaPhong = rs.getDouble(4);
				int tang = rs.getInt(5);

				LoaiPhong lp = new LoaiPhong();
				lp.setTenLoaiPhong(tenLoaiPhong);
				lp.setGiaPhong(giaPhong);

			
				

				Phong p = new Phong(maPhong, soPhong, lp, tang, true);
				dsPhong.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsPhong;
	}
	
	public ArrayList<Phong> getPhongTheoKhoang(LocalDateTime from, LocalDateTime to) {
	    ArrayList<Phong> dsPhong = new ArrayList<>();
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql =
	            "SELECT p.maPhong, p.soPhong, lp.tenLoaiPhong, lp.giaPhong, " +
	            "CASE " +
	            "   WHEN EXISTS ( " +
	            "       SELECT 1 FROM ChiTietPhieuDatPhong ct " +
	            "       JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
	            "       WHERE ct.maPhong = p.maPhong " +
	            "         AND pd.maTrangThai IN ('TTP001','TTP003') " +
	            "         AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ? " +
	            "   ) THEN N'Đặt trước' " +
	            "   WHEN EXISTS ( " +
	            "       SELECT 1 FROM ChiTietPhieuDatPhong ct " +
	            "       JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
	            "       WHERE ct.maPhong = p.maPhong " +
	            "         AND pd.maTrangThai = 'TTP002' " +
	            "         AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ? " +
	            "   ) THEN N'Đang sử dụng' " +
	            "   ELSE N'Sẵn sàng' " +
	            "END AS tenTrangThai, p.tang " +
	            "FROM Phong p " +
	            "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong " +
	            "WHERE p.hoatDong = 1 " +
	            "ORDER BY p.maPhong ASC";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setTimestamp(1, Timestamp.valueOf(to));   // cho TTP001 + TTP003
	        stmt.setTimestamp(2, Timestamp.valueOf(from));
	        stmt.setTimestamp(3, Timestamp.valueOf(to));   // cho TTP002
	        stmt.setTimestamp(4, Timestamp.valueOf(from));

	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	            String maPhong = rs.getString("maPhong");
	            String soPhong = rs.getString("soPhong");
	            String tenLoaiPhong = rs.getString("tenLoaiPhong");
	            double giaPhong = rs.getDouble("giaPhong");
	            String tenTrangThai = rs.getString("tenTrangThai");
	            int tang = rs.getInt("tang");

	            LoaiPhong lp = new LoaiPhong();
	            lp.setTenLoaiPhong(tenLoaiPhong);
	            lp.setGiaPhong(giaPhong);

	            Phong p = new Phong(maPhong, soPhong, lp, tang, true);
	         
	            dsPhong.add(p);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dsPhong;
	}
	
	public ArrayList<Phong> getPhongTheoKhoangVaTang(int tang, LocalDateTime from, LocalDateTime to) {
	    ArrayList<Phong> dsPhong = new ArrayList<>();
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql =
	            "SELECT p.maPhong, p.soPhong, lp.tenLoaiPhong, lp.giaPhong, " +
	            "CASE " +
	            "   WHEN EXISTS ( " +
	            "       SELECT 1 FROM ChiTietPhieuDatPhong ct " +
	            "       JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
	            "       WHERE ct.maPhong = p.maPhong " +
	            "         AND pd.maTrangThai IN ('TTP001','TTP003') " +
	            "         AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ? " +
	            "   ) THEN N'Đặt trước' " +
	            "   WHEN EXISTS ( " +
	            "       SELECT 1 FROM ChiTietPhieuDatPhong ct " +
	            "       JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
	            "       WHERE ct.maPhong = p.maPhong " +
	            "         AND pd.maTrangThai = 'TTP002' " +
	            "         AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ? " +
	            "   ) THEN N'Đang sử dụng' " +
	            "   ELSE N'Sẵn sàng' " +
	            "END AS tenTrangThai, p.tang " +
	            "FROM Phong p " +
	            "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong " +
	            "WHERE p.hoatDong = 1 AND p.tang = ? " +
	            "ORDER BY p.maPhong ASC";

	        PreparedStatement stmt = con.prepareStatement(sql);
	     
	        stmt.setTimestamp(1, Timestamp.valueOf(to));
	        stmt.setTimestamp(2, Timestamp.valueOf(from));
	      
	        stmt.setTimestamp(3, Timestamp.valueOf(to));
	        stmt.setTimestamp(4, Timestamp.valueOf(from));
	       
	        stmt.setInt(5, tang);

	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	            String maPhong = rs.getString("maPhong");
	            String soPhong = rs.getString("soPhong");
	            String tenLoaiPhong = rs.getString("tenLoaiPhong");
	            double giaPhong = rs.getDouble("giaPhong");
	            String tenTrangThai = rs.getString("tenTrangThai");
	            int tangPhong = rs.getInt("tang");

	            LoaiPhong lp = new LoaiPhong();
	            lp.setTenLoaiPhong(tenLoaiPhong);
	            lp.setGiaPhong(giaPhong);

	           Phong p = new Phong(maPhong, soPhong, lp, tangPhong, true);
	           
	            dsPhong.add(p);
	        }

	        rs.close();
	        stmt.close();
	        con.close();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dsPhong;
	}

	public boolean kiemTraPhongRanh(String maPhong, LocalDateTime from, LocalDateTime to) {
	    boolean phongRanh = true;
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql =
	            "SELECT COUNT(*) AS soLuong " +
	            "FROM ChiTietPhieuDatPhong ct " +
	            "JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
	            "WHERE ct.maPhong = ? " +
	            "  AND pd.maTrangThai IN ('TTP001','TTP002','TTP003') " + 
	            "  AND ct.ngayNhanPhong < ? " +
	            "  AND ct.ngayTraPhong > ?";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, maPhong);
	        stmt.setTimestamp(2, Timestamp.valueOf(to));
	        stmt.setTimestamp(3, Timestamp.valueOf(from));

	        ResultSet rs = stmt.executeQuery();
	        if (rs.next()) {
	            int soLuong = rs.getInt("soLuong");
				if (soLuong > 0) {
					phongRanh = false; 
				}
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return phongRanh;
	}
	


	public String getTrangThaiPhongTheoKhoang(LocalDateTime from, LocalDateTime to, String maPhong) {
	    String trangThai = "Sẵn sàng";

	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql =
	            "SELECT CASE " +
	            "   WHEN EXISTS ( " +
	            "       SELECT 1 FROM ChiTietPhieuDatPhong ct " +
	            "       JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
	            "       WHERE ct.maPhong = p.maPhong " +
	            "         AND pd.maTrangThai IN ('TTP001','TTP003') " +
	            "         AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ? " +
	            "   ) THEN N'Đặt trước' " +
	            "   WHEN EXISTS ( " +
	            "       SELECT 1 FROM ChiTietPhieuDatPhong ct " +
	            "       JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
	            "       WHERE ct.maPhong = p.maPhong " +
	            "         AND pd.maTrangThai = 'TTP002' " +
	            "         AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ? " +
	            "   ) THEN N'Đang sử dụng' " +
	            "   ELSE N'Sẵn sàng' " +
	            "END AS trangThaiPhong " +
	            "FROM Phong p " +
	            "WHERE p.maPhong = ? AND p.hoatDong = 1";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        // cho TTP001 + TTP003
	        stmt.setTimestamp(1, Timestamp.valueOf(to));
	        stmt.setTimestamp(2, Timestamp.valueOf(from));
	        // cho TTP002
	        stmt.setTimestamp(3, Timestamp.valueOf(to));
	        stmt.setTimestamp(4, Timestamp.valueOf(from));
	        stmt.setString(5, maPhong);

	        ResultSet rs = stmt.executeQuery();
	        if (rs.next()) {
	            trangThai = rs.getString("trangThaiPhong");
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return trangThai;
	}



	public ArrayList<Integer> getAllTangFromDb() {	
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "Select distinct tang from PHONG order by tang ASC";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				dsTang.add(rs.getInt("tang"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsTang;
	}

	public ArrayList<Phong> getPhongTheoTang(int tang) {
	    ArrayList<Phong> dsPhongTang = new ArrayList<>();
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql = "SELECT p.maPhong, p.soPhong, lp.tenLoaiPhong, lp.giaPhong, p.tang " +
	                     "FROM Phong p " +
	                     "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong " +
	                     "WHERE p.tang = ? AND p.hoatDong = ? " +
	                     "ORDER BY p.maPhong ASC";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setInt(1, tang);
	        stmt.setBoolean(2, true);

	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	            String maPhong = rs.getString(1);
	            String soPhong = rs.getString(2);
	            String tenLoaiPhong = rs.getString(3);
	            double giaPhong = rs.getDouble(4);
	            int tangPhong = rs.getInt(5);

	            LoaiPhong lp = new LoaiPhong();
	            lp.setTenLoaiPhong(tenLoaiPhong);
	            lp.setGiaPhong(giaPhong);

	            Phong p = new Phong(maPhong, soPhong, lp, tangPhong, true);
	            dsPhongTang.add(p);
	        }

	        rs.close();
	        stmt.close();
	        con.close();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dsPhongTang;
	}

//	public ArrayList<Phong> getPhongTrongTheoTang(int tang, String maPhong) {
//		ArrayList<Phong> dsPhongTrong = new ArrayList<>();
//		try {
//			ConnectDB.getInstance().connect();
//			Connection con = ConnectDB.getConnection();
//
//			String sql = "SELECT p.maPhong, p.soPhong, lp.tenLoaiPhong, lp.giaPhong, tt.tenTrangThai, p.tang "
//					+ "FROM Phong p "
//					+ "JOIN TrangThaiPhong tt ON p.maTrangThai = tt.maTrangThai "
//					+ "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong "
//					+ "WHERE p.tang = ? AND tt.tenTrangThai = ? AND p.hoatDong = ? "
//					+ "AND p.maPhong <> ?";
//
//			PreparedStatement stmt = con.prepareStatement(sql);
//			stmt.setInt(1, tang);
//			stmt.setString(2, "Sẵn sàng");
//			stmt.setBoolean(3, true);
//			stmt.setString(4, maPhong);
//			ResultSet rs = stmt.executeQuery();
//
//			while (rs.next()) {
//				String maphong = rs.getString(1);
//				String soPhong = rs.getString(2);
//				String tenLoaiPhong = rs.getString(3);
//				double giaPhong = rs.getDouble(4);
//				String tenTrangThai = rs.getString(5);
//				int tangphong = rs.getInt(6);
//				LoaiPhong lp = new LoaiPhong();
//				lp.setTenLoaiPhong(tenLoaiPhong);
//				lp.setGiaPhong(giaPhong);
//				
//
//				Phong p = new Phong(maphong, soPhong, lp, tangphong, true);
//				dsPhongTrong.add(p);
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return dsPhongTrong;
//	}
	
	public ArrayList<Phong> getAllPhongTrong(LocalDateTime from, LocalDateTime to) {
	    ArrayList<Phong> dsPhongTrong = new ArrayList<>();
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql =
	            "SELECT p.maPhong, p.soPhong, lp.tenLoaiPhong, lp.giaPhong, p.tang " +
	            "FROM Phong p " +
	            "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong " +
	            "WHERE p.hoatDong = 1 " +
	            "AND NOT EXISTS ( " +
	            "    SELECT 1 FROM ChiTietPhieuDatPhong ct " +
	            "    JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
	            "    WHERE ct.maPhong = p.maPhong " +
	            "      AND pd.maTrangThai IN ('TTP001','TTP002','TTP003') " + // phiếu còn hiệu lực
	            "      AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ? " +   // giao nhau với khoảng đặt mới
	            ") " +
	            "ORDER BY p.maPhong ASC";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setTimestamp(1, Timestamp.valueOf(to));
	        stmt.setTimestamp(2, Timestamp.valueOf(from));

	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	            String maPhong = rs.getString("maPhong");
	            String soPhong = rs.getString("soPhong");
	            String tenLoaiPhong = rs.getString("tenLoaiPhong");
	            double giaPhong = rs.getDouble("giaPhong");
	            int tangphong = rs.getInt("tang");

	            LoaiPhong lp = new LoaiPhong();
	            lp.setTenLoaiPhong(tenLoaiPhong);
	            lp.setGiaPhong(giaPhong);

	            Phong p = new Phong(maPhong, soPhong, lp, tangphong, true);
	            dsPhongTrong.add(p);
	        }

	        rs.close();
	        stmt.close();
	        con.close();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dsPhongTrong;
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

	public int getTangTheoPhong(String soPhong) {
		int tang = 0;
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			String sql = "SELECT tang from PHONG where soPhong = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, soPhong);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				tang = rs.getInt("tang");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return tang;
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
				tonTai = true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return tonTai;
	}

	public String taoMaKhachHang() {
		String maKH = "";
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "select top 1 maKH from KHACHHANG order by maKH desc";
			Statement state = con.createStatement();
			ResultSet rs = state.executeQuery(sql);
			while (rs.next()) {
				maKH = rs.getString("maKH");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		if (maKH == null || maKH.isEmpty()) {
			return "KH001";
		}

		String layHaiSoCuoi = maKH.replaceAll("KH", "");
		int soMaMoi = Integer.parseInt(layHaiSoCuoi) + 1;
		String maCuoiCung = String.format("KH%03d", soMaMoi);
		return maCuoiCung;
	}

	public String taoMaPhieuDat() {
		String maPhieuDat = "";
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "select top 1 maDatPhong from PHIEUDATPHONG order by maDatPhong desc";
			Statement state = con.createStatement();
			ResultSet rs = state.executeQuery(sql);
			while (rs.next()) {
				maPhieuDat = rs.getString("maDatPhong");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		if (maPhieuDat == null || maPhieuDat.isEmpty()) {
			return "DP001";
		}

		String layHaiSoCuoi = maPhieuDat.replaceAll("DP", "");
		int soPhieuMoi = Integer.parseInt(layHaiSoCuoi) + 1;
		String maPhieuCuoiCung = String.format("DP%03d", soPhieuMoi);
		return maPhieuCuoiCung;
	}

	public boolean taoPhieuDatPhong(PhieuDatPhong pd) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			stmt = con.prepareStatement(
					"insert into PHIEUDATPHONG (maDatPhong,maKH,maNV,maTrangThai,ngayXuatPhieu) values (?,?,?,?,?)");
			stmt.setString(1, pd.getMaDatPhong());
			stmt.setString(2, pd.getKhachHang().getMaKH());
			stmt.setString(3, pd.getNhanVien().getMaNV());
			stmt.setString(4, pd.getTrangThai().getMaTrangThai());
			stmt.setTimestamp(5, Timestamp.valueOf(pd.getNgayXuatPhieu()));
			n = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	public boolean taoChiTietDatPhong(ChiTietPhieuDatPhong ctdp) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			String sql = "insert into CHITIETPHIEUDATPHONG(maDatPhong,maPhong,ngayNhanPhong,ngayTraPhong, tienCocPhong) values(?,?,?,?,?)";
			stmt = con.prepareStatement(sql);
			stmt.setString(1, ctdp.getPhieuDatPhong().getMaDatPhong());
			stmt.setString(2, ctdp.getPhong().getMaPhong());
			stmt.setTimestamp(3, Timestamp.valueOf(ctdp.getNgayNhanPhong()));
			stmt.setTimestamp(4, Timestamp.valueOf(ctdp.getNgayTraPhong()));
			stmt.setDouble(5, ctdp.getTienCoc());

			n = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	public boolean capNhatTrangThaiPhong(String trangThai, String maPhong) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			stmt = con.prepareStatement("update PHONG set maTrangThai = ? where maPhong = ?");
			stmt.setString(1, trangThai);
			stmt.setString(2, maPhong);
			n = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	public String taoMaHoaDon() {
		String maHoaDon = "";
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "select top 1 maHoaDon from HoaDon order by maHoaDon desc";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			if (rs.next()) {
				maHoaDon = rs.getString(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		if (maHoaDon == null) {
			return "HD001";
		}

		int soHoaDon = Integer.parseInt(maHoaDon.replaceAll("HD", ""));
		int soHoaDonMoi = soHoaDon + 1;
		String maHoaDonCuoiCung = String.format("HD%03d", soHoaDonMoi);
		return maHoaDonCuoiCung;
	}

	public boolean taoHoaDon(HoaDon hd) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			String sql = "INSERT INTO HoaDon(maHoaDon, maDatPhong, maKH, maNV, ngayLap, thue, trangThai) "
					+ "VALUES(?,?,?,?,?,?,?)";
			stmt = con.prepareStatement(sql);
			stmt.setString(1, hd.getMaHoaDon());
			stmt.setString(2, hd.getPhieuDatPhong().getMaDatPhong());
			stmt.setString(3, hd.getKhachHang().getMaKH());
			stmt.setString(4, hd.getNhanVien().getMaNV());
			stmt.setTimestamp(5, Timestamp.valueOf(hd.getNgayLap()));
			stmt.setDouble(6, 0.1);
			stmt.setString(7, hd.getTrangThai());

			n = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	public boolean taoChiTietHoaDonPhong(ChiTietHoaDonPhong cthdp) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			String sql = "INSERT INTO ChiTietHoaDonPhong(maHoaDon, maPhong, soLuong, thoiGianNhan, thoiGianTra, donGia) "
					+ "VALUES(?,?,?,?,?,?)";
			stmt = con.prepareStatement(sql);
			stmt.setString(1, cthdp.getHoaDon().getMaHoaDon());
			stmt.setString(2, cthdp.getPhong().getMaPhong());
			stmt.setInt(3, cthdp.getSoLuong());
			stmt.setTimestamp(4, Timestamp.valueOf(cthdp.getThoiGianNhan()));
			stmt.setTimestamp(5, Timestamp.valueOf(cthdp.getThoiGianTra()));
			stmt.setDouble(6, cthdp.getDonGia());

			n = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	public boolean taoChiTietHoaDonDichVu(ChiTietHoaDonDichVu cthddv) {
		Connection con = ConnectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			String sql = "INSERT INTO ChiTietHoaDonDichVu(maHD, maPhong, maDV, soLuong, gia, ngayDat) "
					+ "VALUES(?,?,?,?,?,?)";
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

	public String getMaDichVuTheoTen(String tenDichVu) {
		String maDV = "";
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			String sql = "select maDV from DichVu where tenDV = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, tenDichVu);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				maDV = rs.getString(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return maDV;
	}
	// public KhachHang getallthongtindatphong(String maphong) {
	// Connection con = ConnectDB.getConnection();
	// PreparedStatement stmt = null;
	// ResultSet rs = null;
	// KhachHang khachHang = null;
	//
	// try {
	// String sql = "SELECT TOP 1 "
	// + " pd.maDatPhong, "
	// + " pd.ngayXuatPhieu, "
	// + " pd.trangThai AS trangThaiPhieuDat, "
	// + " kh.maKH, "
	// + " kh.hoTen, "
	// + " kh.soCCCD, "
	// + " kh.gioiTinh, "
	// + " kh.ngaySinh, "
	// + " kh.quocTich, "
	// + " kh.diaChi, "
	// + " kh.soDienThoai, "
	// + " kh.email, "
	// + " kh.queQuan, " // thêm cột quê quán
	// + " ct.maPhong, "
	// + " ct.ngayNhanPhong, "
	// + " ct.ngayTraPhong, "
	// + " lp.tenLoaiPhong, "
	// + " lp.giaPhong, "
	// + " hd.maHoaDon, "
	// + " hd.trangThai AS trangThaiHoaDon, "
	// + " cthdp.soLuong AS soPhong, "
	// + " cthdp.donGia, "
	// + " cthdp.thoiGianNhan, "
	// + " cthdp.thoiGianTra, "
	// + " dv.tenDV, "
	// + " cthddv.soLuong AS soLuongDV, "
	// + " cthddv.gia AS giaDV, "
	// + " cthddv.ngayDat AS ngayDatDV "
	// + "FROM PhieuDatPhong pd "
	// + "JOIN KhachHang kh ON pd.maKH = kh.maKH "
	// + "JOIN ChiTietPhieuDatPhong ct ON pd.maDatPhong = ct.maDatPhong "
	// + "JOIN Phong p ON ct.maPhong = p.maPhong "
	// + "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong "
	// + "LEFT JOIN HoaDon hd ON hd.maDatPhong = pd.maDatPhong "
	// + "LEFT JOIN ChiTietHoaDonPhong cthdp ON hd.maHoaDon = cthdp.maHoaDon AND
	// cthdp.maPhong = p.maPhong "
	// + "LEFT JOIN ChiTietHoaDonDichVu cthddv ON hd.maHoaDon = cthddv.maHD AND
	// cthddv.maPhong = p.maPhong "
	// + "LEFT JOIN DichVu dv ON cthddv.maDV = dv.maDV "
	// + "WHERE ct.maPhong = ? "
	// + "ORDER BY pd.ngayXuatPhieu DESC";
	//
	// stmt = con.prepareStatement(sql);
	// stmt.setString(1, maphong); // Tham số maPhong
	//
	// rs = stmt.executeQuery(); // THAY executeUpdate() → executeQuery()
	//
	// if (rs.next()) {
	// // CHỈ LẤY THÔNG TIN KHÁCH HÀNG
	// khachHang = new KhachHang();
	// khachHang.setMaKH(rs.getString("maKH"));
	// khachHang.setHoTen(rs.getString("hoTen"));
	// khachHang.setNgaySinh(rs.getDate("ngaySinh").toLocalDate());
	// khachHang.setGioiTinh(rs.getString("gioiTinh"));
	// khachHang.setSoCCCD(rs.getString("soCCCD"));
	// khachHang.setSoDienThoai(rs.getString("soDienThoai"));
	// khachHang.setQuocTich(rs.getString("quocTich"));
	// khachHang.setEmail(rs.getString("email"));
	// khachHang.setDiaChi(rs.getString("diaChi"));
	// // queQuan không có trong SELECT → set null hoặc "" nếu cần
	// khachHang.setQueQuan(rs.getString("queQuan")); // Nếu thêm vào SQL
	// }
	//
	// } catch (SQLException e) {
	// e.printStackTrace();
	// }
	//
	// return khachHang;
	// }
	//
	//
	//

	public KhachHang getallthongtindatphong(String maphong) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		KhachHang khachHang = null;

		try {
			String sql = "SELECT TOP 1 "
					+ "pd.maDatPhong, "
					+ "pd.ngayXuatPhieu, "
					+ "kh.maKH, "
					+ "kh.hoTen, "
					+ "kh.soCCCD, "
					+ "kh.gioiTinh, "
					+ "kh.ngaySinh, "
					+ "kh.quocTich, "
					+ "kh.diaChi, "
					+ "kh.soDienThoai, "
					+ "kh.email, "
					+ "kh.queQuan "
					+ "FROM PhieuDatPhong pd "
					+ "JOIN KhachHang kh ON pd.maKH = kh.maKH "
					+ "JOIN ChiTietPhieuDatPhong ctpdp ON ctpdp.maDatPhong = pd.maDatPhong "
					+ "JOIN Phong p ON p.maPhong = ctpdp.maPhong "
					+ "WHERE ctpdp.maPhong = ? "
					+ "ORDER BY pd.maDatPhong DESC";

			stmt = con.prepareStatement(sql);
			stmt.setString(1, maphong);

			rs = stmt.executeQuery();

			if (rs.next()) {
				khachHang = new KhachHang();
				khachHang.setMaKH(rs.getString("maKH"));
				khachHang.setHoTen(rs.getString("hoTen"));
				khachHang.setNgaySinh(rs.getDate("ngaySinh").toLocalDate());
				khachHang.setGioiTinh(rs.getString("gioiTinh"));
				khachHang.setSoCCCD(rs.getString("soCCCD"));
				khachHang.setSoDienThoai(rs.getString("soDienThoai"));
				khachHang.setQuocTich(rs.getString("quocTich"));
				khachHang.setEmail(rs.getString("email"));
				khachHang.setDiaChi(rs.getString("diaChi"));
				khachHang.setQueQuan(rs.getString("queQuan"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return khachHang;
	}

	public ArrayList<LocalDateTime> getCheckInCheckOut(String maPhong) {
		ArrayList<LocalDateTime> times = new ArrayList<>();
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			String sql = "SELECT TOP 1 ct.ngayNhanPhong, ct.ngayTraPhong " +
					"FROM PhieuDatPhong pd " +
					"JOIN ChiTietPhieuDatPhong ct ON pd.maDatPhong = ct.maDatPhong " +
					"WHERE ct.maPhong = ? " +
					"ORDER BY pd.ngayXuatPhieu DESC";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maPhong);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				Timestamp checkIn = rs.getTimestamp("ngayNhanPhong");
				Timestamp checkOut = rs.getTimestamp("ngayTraPhong");

				if (checkIn != null) {
					times.add(checkIn.toLocalDateTime());
				}
				if (checkOut != null) {
					times.add(checkOut.toLocalDateTime());
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return times;
	}
	
	public ArrayList<LocalDateTime> getCheckInCheckOutDatTruoc(String maPhong, LocalDateTime tuNgay, LocalDateTime denNgay) {
	    ArrayList<LocalDateTime> times = new ArrayList<>();
	    try {
	    	 ConnectDB.getInstance().connect();
		        Connection con = ConnectDB.getConnection();
	        String sql = "SELECT ct.ngayNhanPhong, ct.ngayTraPhong " +
	                     "FROM PhieuDatPhong pd " +
	                     "JOIN ChiTietPhieuDatPhong ct ON pd.maDatPhong = ct.maDatPhong " +
	                     "WHERE ct.maPhong = ? " +
	                     "  AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ? " +
	                     "ORDER BY ct.ngayNhanPhong ASC";
	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, maPhong);
	        stmt.setTimestamp(2, Timestamp.valueOf(denNgay));
	        stmt.setTimestamp(3, Timestamp.valueOf(tuNgay));
	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	            Timestamp checkIn = rs.getTimestamp("ngayNhanPhong");
	            Timestamp checkOut = rs.getTimestamp("ngayTraPhong");
	            if (checkIn != null) times.add(checkIn.toLocalDateTime());
	            if (checkOut != null) times.add(checkOut.toLocalDateTime());
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return times;
	}


	public ArrayList<ChiTietHoaDonDichVu> getAllThongTinDichVu(String maPhong, String maHoaDon) {
		ArrayList<ChiTietHoaDonDichVu> list = new ArrayList<>();

		String sql = "SELECT hd.maHoaDon, dv.tenDV, ldv.tenLoaiDV, cthddv.soLuong, dvt.tenDVT, cthddv.gia, cthddv.ngayDat "
				+
				"FROM HoaDon hd " +
				"JOIN ChiTietHoaDonDichVu cthddv ON hd.maHoaDon = cthddv.maHD " +
				"JOIN PhieuDatPhong dp ON hd.maDatPhong = dp.maDatPhong " +
				"JOIN DichVu dv ON dv.maDV = cthddv.maDV " +
				"JOIN Phong p ON p.maPhong = cthddv.maPhong " +
				"JOIN DonViTinh dvt ON dvt.maDVT = dv.maDVT " +
				"JOIN LoaiDichVu ldv ON ldv.maLoaiDV = dv.maLoaiDV " +
				"WHERE p.maPhong = ? AND hd.maHoaDon = ?";

		try (Connection con = ConnectDB.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, maPhong);
			ps.setString(2, maHoaDon);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					String tenDV = rs.getString("tenDV");
					String tenLoaiDV = rs.getString("tenLoaiDV");
					int soLuong = rs.getInt("soLuong");
					String tenDVT = rs.getString("tenDVT");
					double gia = rs.getDouble("gia");
					Timestamp ts = rs.getTimestamp("ngayDat");
					LocalDateTime ngayDat = ts != null ? ts.toLocalDateTime() : LocalDateTime.now();

					DichVu dv = new DichVu();
					dv.setTenDV(tenDV);

					LoaiDichVu ldv = new LoaiDichVu();
					ldv.setTenLoaiDV(tenLoaiDV);
					dv.setLoaiDichVu(ldv);

					DonViTinh dvt = new DonViTinh();
					dvt.setTenDVT(tenDVT);
					dv.setDonViTinh(dvt);

					ChiTietHoaDonDichVu cthddv = new ChiTietHoaDonDichVu();
					cthddv.setDichVu(dv);
					cthddv.setSoLuong(soLuong);
					cthddv.setGia(gia);
					cthddv.setNgayDat(ngayDat);

					list.add(cthddv);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}

	public String getHoaDonMoiNhatTheoMaPhong(String maPhong) {
		String maHoaDonMoiNhat = "";

		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();

			String sql = "SELECT TOP 1 hd.maHoaDon " +
					"FROM HoaDon hd " +
					"JOIN ChiTietPhieuDatPhong ctpd ON hd.maDatPhong = ctpd.maDatPhong " +
					"JOIN Phong p ON p.maPhong = ctpd.maPhong " +
					"WHERE p.maPhong = ? " +
					"ORDER BY hd.maHoaDon DESC";

			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maPhong);

			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				maHoaDonMoiNhat = rs.getString("maHoaDon");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return maHoaDonMoiNhat;
	}

	public String getMaPhongTheoSoPhong(String soPhong) {
		String maPhong = null;
		String sql = "SELECT maPhong FROM Phong WHERE soPhong = ?";

		try (Connection con = ConnectDB.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, soPhong);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					maPhong = rs.getString("maPhong");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return maPhong;
	}

	public HoaDon getallthongtinhoadon(String maPhong) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			String sql = "SELECT TOP 1 "
					+ "kh.hoTen, kh.soCCCD, kh.soDienThoai, "
					+ "p.soPhong, lp.tenLoaiPhong, "
					+ "nv.maNV, dp.maDatPhong, "
					+ "km.maLoaiKM, km.giaTri, km.ngayBatDau, km.ngayKetThuc "
					+ "FROM HoaDon hd "
					+ "JOIN PhieuDatPhong dp ON hd.maDatPhong = dp.maDatPhong "
					+ "JOIN ChiTietHoaDonPhong cthdp ON cthdp.maHoaDon = hd.maHoaDon "
					+ "JOIN NhanVien nv ON nv.maNV = dp.maNV "
					+ "JOIN KhachHang kh ON kh.maKH = dp.maKH "
					+ "JOIN Phong p ON cthdp.maPhong = p.maPhong "
					+ "JOIN LoaiPhong lp ON lp.maLoaiPhong = p.maLoaiPhong "
					+ "LEFT JOIN HoaDon_KhuyenMai hdkm ON hdkm.maHoaDon = hd.maHoaDon "
					+ "LEFT JOIN KhuyenMai km ON hdkm.maKM = km.maKM "
					+ "WHERE p.maPhong = ? "
					+ "ORDER BY dp.maDatPhong DESC";

			stmt = con.prepareStatement(sql);
			stmt.setString(1, maPhong);

			rs = stmt.executeQuery();
			if (rs.next()) {
				// Khách hàng
				KhachHang kh = new KhachHang();
				kh.setHoTen(rs.getString("hoTen"));
				kh.setSoCCCD(rs.getString("soCCCD"));
				kh.setSoDienThoai(rs.getString("soDienThoai"));

				// Phòng
				Phong phong = new Phong();
				phong.setSoPhong(rs.getString("soPhong"));
				LoaiPhong lp = new LoaiPhong();
				lp.setTenLoaiPhong(rs.getString("tenLoaiPhong"));
				phong.setLoaiPhong(lp);

				// Nhân viên
				NhanVien nv = new NhanVien();
				nv.setMaNV(rs.getString("maNV"));

				// Khuyến mãi (có thể null)

				String mlkm = rs.getString("maLoaiKM");
				LoaiKhuyenMai maloaikm = new LoaiKhuyenMai();
				maloaikm.setMaLoaiKM(mlkm);

				KhuyenMai km = null;
				if (rs.getString("maLoaiKM") != null) {
					km = new KhuyenMai();
					km.setLoaiKhuyenMai(maloaikm);
					km.setGiaTri(rs.getDouble("giaTri"));
					km.setNgayBatDau(rs.getDate("ngayBatDau").toLocalDate());
					km.setNgayKetThuc(rs.getDate("ngayKetThuc").toLocalDate());
				}

				PhieuDatPhong pdb = new PhieuDatPhong();
				String madatphong = rs.getString("maDatPhong");
				pdb.setMaDatPhong(madatphong);

				// Hóa đơn
				hoaDon = new HoaDon();
				hoaDon.setPhieuDatPhong(pdb);
				hoaDon.setKhachHang(kh);
				hoaDon.setNhanVien(nv);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return hoaDon;
	}

	public String getmadatphongtheomaphong(String maphong,LocalDateTime tuNgay, LocalDateTime denNgay) {
		String maDatPhong = null;
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			 String sql = "SELECT pdp.maDatPhong " +
	                 "FROM PhieuDatPhong pdp " +
	                 "JOIN ChiTietPhieuDatPhong ct ON pdp.maDatPhong = ct.maDatPhong " +
	                 "WHERE ct.maPhong = ? " +
	                 "  AND ct.ngayTraPhong >= ? " +
	                 "  AND ct.ngayNhanPhong <= ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maphong);
			stmt.setTimestamp(2, Timestamp.valueOf(tuNgay));
			stmt.setTimestamp(3, Timestamp.valueOf(denNgay));

			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				maDatPhong = rs.getString("maDatPhong");
			}
		} catch (SQLException e) {
			e.printStackTrace();

		}
		return maDatPhong;
	}

	public Phong getallthongtinphongdadat(String maphong) {
		Phong p = new Phong();
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			String sql = "SELECT TOP 1 p.soPhong, l.tenLoaiPhong, l.giaPhong " +
					"FROM ChiTietPhieuDatPhong c " +
					"INNER JOIN Phong p ON c.maPhong = p.maPhong " +
					"INNER JOIN LoaiPhong l ON l.maLoaiPhong = p.maLoaiPhong " +
					"WHERE p.maPhong = ? " +
					"ORDER BY c.maDatPhong DESC";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, maphong);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				String sophong = rs.getString(1);
				String tenphong = rs.getString(2);
				Double gia = rs.getDouble(3);
				LoaiPhong lp = new LoaiPhong();
				lp.setTenLoaiPhong(tenphong);
				lp.setGiaPhong(gia);

				p.setSoPhong(sophong);
				p.setLoaiPhong(lp);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return p;
	}

	public boolean taochitietphieudatdichvu(ChitietPhieuDatDichVu ctpddv) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			String sql = "INSERT INTO ChiTietPhieuDatDichVu(maDatPhong, maDV, maPhong, soLuong, gia, ngayDat) "
					+ "VALUES(?,?,?,?,?,?)";
			stmt = con.prepareStatement(sql);
			stmt.setString(1, ctpddv.getPhieuDatPhong().getMaDatPhong());
			stmt.setString(2, ctpddv.getDichVu().getMaDV());
			stmt.setString(3, ctpddv.getPhong().getMaPhong());
			stmt.setInt(4, ctpddv.getSoLuong());
			stmt.setDouble(5, ctpddv.getGia());
			stmt.setTimestamp(6, Timestamp.valueOf(ctpddv.getNgayDat()));

			n = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	public ArrayList<ChitietPhieuDatDichVu> getAllThongTinDichVuDatTruoc(String maDatPhong, String maPhong) {
	    ArrayList<ChitietPhieuDatDichVu> list = new ArrayList<>();

	    String sql = "SELECT pdp.maDatPhong, dv.tenDV, ldv.tenLoaiDV, " +
	             "       ctpddv.soLuong, dvt.tenDVT, ctpddv.gia, ctpddv.ngayDat " +
	             "FROM PhieuDatPhong pdp " +
	             "JOIN ChiTietPhieuDatPhong ct ON pdp.maDatPhong = ct.maDatPhong " +
	             "JOIN ChiTietPhieuDatDichVu ctpddv ON pdp.maDatPhong = ctpddv.maDatPhong AND ct.maPhong = ctpddv.maPhong " +
	             "JOIN DichVu dv ON dv.maDV = ctpddv.maDV " +
	             "JOIN Phong p ON p.maPhong = ctpddv.maPhong " +
	             "JOIN LoaiDichVu ldv ON ldv.maLoaiDV = dv.maLoaiDV " +
	             "JOIN DonViTinh dvt ON dvt.maDVT = dv.maDVT " +
	             "WHERE pdp.maDatPhong = ? AND p.maPhong = ? " +
	             "  AND ctpddv.ngayDat BETWEEN ct.ngayNhanPhong AND ct.ngayTraPhong";

	    try (Connection con = ConnectDB.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, maDatPhong);
	        ps.setString(2, maPhong);

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                String tenDV = rs.getString("tenDV");
	                String tenLoaiDV = rs.getString("tenLoaiDV");
	                int soLuong = rs.getInt("soLuong");
	                String tenDVT = rs.getString("tenDVT");
	                double gia = rs.getDouble("gia");
	                Timestamp ts = rs.getTimestamp("ngayDat");
	                LocalDateTime ngayDat = ts != null ? ts.toLocalDateTime() : LocalDateTime.now();

	                DichVu dv = new DichVu();
	                dv.setTenDV(tenDV);

	                LoaiDichVu ldv = new LoaiDichVu();
	                ldv.setTenLoaiDV(tenLoaiDV);
	                dv.setLoaiDichVu(ldv);

	                DonViTinh dvt = new DonViTinh();
	                dvt.setTenDVT(tenDVT);
	                dv.setDonViTinh(dvt);

	                ChitietPhieuDatDichVu ctpddv = new ChitietPhieuDatDichVu();
	                ctpddv.setDichVu(dv);
	                ctpddv.setSoLuong(soLuong);
	                ctpddv.setGia(gia);
	                ctpddv.setNgayDat(ngayDat);

	                list.add(ctpddv);
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return list;
	}

	public boolean capNhatTrangThaiHoaDon(String maHoaDon, String trangThai) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;

		try {
			String sql = "UPDATE HoaDon SET trangThai = ? WHERE maHoaDon = ?";
			stmt = con.prepareStatement(sql);
			stmt.setString(1, trangThai);
			stmt.setString(2, maHoaDon);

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

	public boolean capNhatPhuThuTheoMaHoaDon(double phuThu, String maHoaDon) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;

		try {
			String sql = "UPDATE ChiTietHoaDonPhong SET phuThu = ? WHERE maHoaDon = ?";
			stmt = con.prepareStatement(sql);
			stmt.setDouble(1, phuThu);
			stmt.setString(2, maHoaDon);

			n = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	public boolean capNhatChiTietPhieuDatPhong(String maPhongcu, String maPhongMoi) {
//		Connection con = ConnectDB.getConnection();
//		PreparedStatement stmt = null;
//		int n = 0;
//		String madatphong = getmadatphongtheomaphong(maPhongcu);
//		try {
//			String sql = "UPDATE ChiTietPhieuDatPhong SET maPhong = ? WHERE maDatPhong = ?";
//			stmt = con.prepareStatement(sql);
//			stmt.setString(1, maPhongMoi);
//			stmt.setString(2, madatphong);
//
//			n = stmt.executeUpdate();
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return n > 0;
//	}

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

	public boolean xoaDichVuTrongChiTietHoaDonDichVu(String maDV, String maHD) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;

		try {
			String sql = "DELETE FROM ChiTietHoaDonDichVu WHERE maDV = ? AND maHD = ?";
			stmt = con.prepareStatement(sql);
			stmt.setString(1, maDV);
			stmt.setString(2, maHD);

			n = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return n > 0;
	}

//	public boolean capNhatTrangThaiPhieuDaHuy(String maTrangThai, String ghiChu, String maPhong) {
//		Connection con = ConnectDB.getConnection();
//		PreparedStatement stmt = null;
//		int n = 0;
//		String maDatPhong = getmadatphongtheomaphong(maPhong);
//		try {
//			String sql = "UPDATE PhieuDatPhong SET maTrangThai = ?, ghiChu = ? WHERE maDatPhong = ?";
//			stmt = con.prepareStatement(sql);
//			stmt.setString(1, maTrangThai);
//			stmt.setString(2, ghiChu);
//			stmt.setString(3, maDatPhong);
//
//			n = stmt.executeUpdate();
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return n > 0;
//	}
	
	public int countPhongDangSuDung(LocalDateTime from, LocalDateTime to) {
	    int count = 0;
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql = "SELECT COUNT(DISTINCT p.maPhong) " +
	                     "FROM Phong p " +
	                     "JOIN ChiTietPhieuDatPhong ct ON ct.maPhong = p.maPhong " +
	                     "JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
	                     "WHERE p.hoatDong = 1 " +
	                     "AND pd.maTrangThai = 'TTP002' " +
	                     "AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ?";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setTimestamp(1, Timestamp.valueOf(to));
	        stmt.setTimestamp(2, Timestamp.valueOf(from));

	        ResultSet rs = stmt.executeQuery();
	        if (rs.next()) count = rs.getInt(1);

	        rs.close(); stmt.close(); con.close();
	    } catch (SQLException e) { e.printStackTrace(); }
	    return count;
	}
	
	public int countPhongDatTruoc(LocalDateTime from, LocalDateTime to) {
	    int count = 0;
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql = "SELECT COUNT(DISTINCT p.maPhong) " +
	                     "FROM Phong p " +
	                     "JOIN ChiTietPhieuDatPhong ct ON ct.maPhong = p.maPhong " +
	                     "JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
	                     "WHERE p.hoatDong = 1 " +
	                     "AND pd.maTrangThai IN ('TTP001','TTP003') " +
	                     "AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ?";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setTimestamp(1, Timestamp.valueOf(to));
	        stmt.setTimestamp(2, Timestamp.valueOf(from));

	        ResultSet rs = stmt.executeQuery();
	        if (rs.next()) count = rs.getInt(1);

	        rs.close(); stmt.close(); con.close();
	    } catch (SQLException e) { e.printStackTrace(); }
	    return count;
	}
	
	public int countPhongSanSang(LocalDateTime from, LocalDateTime to) {
	    int count = 0;
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql = "SELECT COUNT(p.maPhong) " +
	                     "FROM Phong p " +
	                     "WHERE p.hoatDong = 1 " +
	                     "AND p.maPhong NOT IN ( " +
	                     "   SELECT ct.maPhong " +
	                     "   FROM ChiTietPhieuDatPhong ct " +
	                     "   JOIN PhieuDatPhong pd ON ct.maDatPhong = pd.maDatPhong " +
	                     "   WHERE pd.maTrangThai IN ('TTP001','TTP002','TTP003') " +
	                     "   AND ct.ngayNhanPhong < ? AND ct.ngayTraPhong > ? " +
	                     ")";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setTimestamp(1, Timestamp.valueOf(to));
	        stmt.setTimestamp(2, Timestamp.valueOf(from));

	        ResultSet rs = stmt.executeQuery();
	        if (rs.next()) count = rs.getInt(1);

	        rs.close(); stmt.close(); con.close();
	    } catch (SQLException e) { e.printStackTrace(); }
	    return count;
	}
}