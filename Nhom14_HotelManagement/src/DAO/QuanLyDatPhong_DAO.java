package DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;

import com.sun.jdi.connect.Connector;

import connectDB.ConnectDB;
import entity.ChiTietHoaDonDichVu;
import entity.ChiTietHoaDonPhong;
import entity.ChiTietPhieuDatPhong;
import entity.DichVu;
import entity.DonViTinh;
import entity.HoaDon;
import entity.KhachHang;
import entity.LoaiDichVu;
import entity.LoaiPhong;
import entity.PhieuDatPhong;
import entity.Phong;
import entity.TrangThaiPhong;

public class QuanLyDatPhong_DAO {
	ArrayList<Phong> dsPhong;
	Phong phong;
	ArrayList<Integer> dsTang;
	

	
	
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

	        String sql = "SELECT p.maPhong, p.soPhong, lp.tenLoaiPhong, lp.giaPhong, tt.tenTrangThai, p.tang " +
	                     "FROM Phong p " +
	                     "JOIN TrangThaiPhong tt ON p.maTrangThai = tt.maTrangThai " +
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
	            String tenTrangThai = rs.getString(5);
	            int tang = rs.getInt(6);

	            LoaiPhong lp = new LoaiPhong();
	            lp.setTenLoaiPhong(tenLoaiPhong);
	            lp.setGiaPhong(giaPhong);

	            TrangThaiPhong tt = new TrangThaiPhong();
	            tt.setTenTrangThai(tenTrangThai);

	            Phong p = new Phong(maPhong, soPhong, lp, tt, tang, true);
	            dsPhong.add(p);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dsPhong;
	}

	
	public ArrayList<Integer> getAllTangFromDb(){
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "Select distinct tang from PHONG order by tang ASC";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				dsTang.add(rs.getInt("tang"));
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return dsTang;
	}
	
	
	public ArrayList<Phong> getPhongTheoTang(int tang) {
	    ArrayList<Phong> dsPhongTang = new ArrayList<>();
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();
	        String sql = "select p.maPhong, p.soPhong, lp.tenLoaiPhong,lp.giaPhong, tt.tenTrangThai from "
	        		+ " Phong p join TrangThaiPhong tt on p.maTrangThai = tt.maTrangThai join LoaiPhong lp on p.maLoaiPhong = lp.maLoaiPhong where p.tang = ? and p.hoatDong = ?";
	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setInt(1, tang);
	        stmt.setBoolean(2, true);
	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	           String maPhong = rs.getString(1);
	           String soPhong = rs.getString(2);	        
	           String tenLoaiPhong = rs.getString(3);
	           double giaPhong = rs.getDouble(4);
	           String tenTrangThai = rs.getString(5);
	          
	           LoaiPhong lp = new LoaiPhong();
	           lp.setTenLoaiPhong(tenLoaiPhong);
	           lp.setGiaPhong(giaPhong);
	           TrangThaiPhong tt = new TrangThaiPhong();
	           tt.setTenTrangThai(tenTrangThai);
	           
	           Phong p = new Phong(maPhong,soPhong,lp,tt,tang,true);
	           dsPhongTang.add(p);
	          
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dsPhongTang;
	}
	
	public ArrayList<Phong> getPhongTrongTheoTang(int tang) {
	    ArrayList<Phong> dsPhongTrong = new ArrayList<>();
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();

	        String sql = "select p.maPhong, p.soPhong, lp.tenLoaiPhong,lp.giaPhong, tt.tenTrangThai, p.tang from Phong p join TrangThaiPhong tt on p.maTrangThai = tt.maTrangThai "
	        		+ "join LoaiPhong lp on p.maLoaiPhong = lp.maLoaiPhong where p.tang = ? and tt.tenTrangThai = ? and p.hoatDong = ?";

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setInt(1, tang);
	        stmt.setString(2, "Sẵn sàng");
	        stmt.setBoolean(3, true);
	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {
	            String maPhong = rs.getString(1);
	            String soPhong = rs.getString(2);
	            String tenLoaiPhong = rs.getString(3);
	            double giaPhong = rs.getDouble(4);
	           String tenTrangThai = rs.getString(5);
	           int tangphong = rs.getInt(6);
	           LoaiPhong lp = new LoaiPhong();
	           lp.setTenLoaiPhong(tenLoaiPhong);
	           lp.setGiaPhong(giaPhong);
	           TrangThaiPhong tt = new TrangThaiPhong();
	           tt.setTenTrangThai(tenTrangThai);
	            
	            Phong p = new Phong(maPhong, soPhong, lp, tt, tangphong, true);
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
	
		public ArrayList<DichVu> getAllDichVu(){
			ArrayList<DichVu> dsDichVu = new ArrayList<>();
			try {
				ConnectDB.getInstance().connect();
				Connection con = ConnectDB.getConnection();
				String sql = "select dv.maDV, dv.tenDV, dv.giaDV,ldv.maLoaiDV ,ldv.tenLoaiDV,dvt.maDVT ,dvt.tenDVT "
						+ "from DichVu dv join LoaiDichVu ldv on dv.maLoaiDV = ldv.maLoaiDV "
						+ "	join DonViTinh dvt on dvt.maDVT = dv.maDVT";
				Statement statement = con.createStatement();
				ResultSet rs = statement.executeQuery(sql);
				while(rs.next()) {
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
					
					DichVu dv = new DichVu(madv,tenDV,giaDV,ldv,dvt);
					dsDichVu.add(dv);
				}
			}catch (SQLException e) {
				e.printStackTrace();
			}
			return dsDichVu;
		}
	
	public ArrayList<DichVu> getDichVuTheoLoai(String loaiDV){
		ArrayList<DichVu> dsDvTheoLoai = new ArrayList<>();
		try {
			ConnectDB.getInstance().connect();
			Connection con =  ConnectDB.getConnection();
			String sql = "select dv.maDV, dv.tenDV, dv.giaDV,ldv.maLoaiDV ,ldv.tenLoaiDV,dvt.maDVT ,dvt.tenDVT "
					+ "from DichVu dv join LoaiDichVu ldv on dv.maLoaiDV = ldv.maLoaiDV "
					+ "	join DonViTinh dvt on dvt.maDVT = dv.maDVT where ldv.tenLoaiDV = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1,loaiDV);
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
				
				DichVu dv = new DichVu(madv,tenDV,giaDV,ldv,dvt);
				dsDvTheoLoai.add(dv);
			}
		}catch (SQLException e) {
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
				tang =  rs.getInt("tang");
			}
		}catch (SQLException e) {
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
				tonTai= true;
			}
		}catch (SQLException e) {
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
		}catch (SQLException e) {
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
		}catch (SQLException e) {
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
			stmt = con.prepareStatement("insert into PHIEUDATPHONG (maDatPhong,maKH,maNV,ngayXuatPhieu, trangThai) values (?,?,?,?,?)");
			stmt.setString(1, pd.getMaDatPhong());
			stmt.setString(2, pd.getKhachHang().getMaKH());
			stmt.setString(3,pd.getNhanVien().getMaNV());
			stmt.setTimestamp(4,Timestamp.valueOf(pd.getNgayXuatPhieu()));
			stmt.setString(5, "Đã nhận phòng");
			n = stmt.executeUpdate();
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return n>0;
	}
	
	public boolean taoChiTietDatPhong(ChiTietPhieuDatPhong ctdp) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			String sql = "insert into CHITIETPHIEUDATPHONG(maDatPhong,maPhong,ngayNhanPhong,ngayTraPhong) values(?,?,?,?)";
			stmt=con.prepareStatement(sql);
			stmt.setString(1, ctdp.getPhieuDatPhong().getMaDatPhong());
			stmt.setString(2, ctdp.getPhong().getMaPhong());
			stmt.setTimestamp(3, Timestamp.valueOf(ctdp.getNgayNhanPhong()));
			stmt.setTimestamp(4, Timestamp.valueOf(ctdp.getNgayTraPhong()));
			
			n = stmt.executeUpdate();
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return n>0;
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
			}catch (SQLException e) {
				e.printStackTrace();
			}
			return n>0;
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
		 }catch (SQLException e) {
			e.printStackTrace();
		}
		 
		 if (maHoaDon == null) {
			 return "HD001";
		 }
		 
		 int soHoaDon = Integer.parseInt(maHoaDon.replaceAll("HD",""));
		 int soHoaDonMoi = soHoaDon+1;
		 String maHoaDonCuoiCung = String.format("HD%03d",soHoaDonMoi );
		 return maHoaDonCuoiCung;
	 }
	 
	 public boolean taoHoaDon(HoaDon hd) {
		    Connection con = ConnectDB.getConnection();
		    PreparedStatement stmt = null;
		    int n = 0;
		    try {
		        String sql = "INSERT INTO HoaDon(maHoaDon, maDatPhong, maKH, maNV, ngayLap, trangThai) "
		                   + "VALUES(?,?,?,?,?,?)";
		        stmt = con.prepareStatement(sql);
		        stmt.setString(1, hd.getMaHoaDon());
		        stmt.setString(2, hd.getPhieuDatPhong().getMaDatPhong());
		        stmt.setString(3, hd.getKhachHang().getMaKH());
		        stmt.setString(4, hd.getNhanVien().getMaNV());
		        stmt.setTimestamp(5, Timestamp.valueOf(hd.getNgayLap()));
		        stmt.setString(6, hd.getTrangThai());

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
		    Connection con = ConnectDB.getConnection();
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
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return maDV;
	 }

	 
}

