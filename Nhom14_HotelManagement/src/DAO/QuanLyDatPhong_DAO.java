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
	 public KhachHang getallthongtindatphong(String maphong) {
		    Connection con = ConnectDB.getConnection();
		    PreparedStatement stmt = null;
		    ResultSet rs = null;
		    KhachHang khachHang = null;
		    
		    try {
		        String sql = "SELECT TOP 1\r\n"
		                + "    pd.maDatPhong,\r\n"
		                + "    pd.ngayXuatPhieu,\r\n"
		                + "    pd.trangThai AS trangThaiPhieuDat,\r\n"
		                + "    kh.maKH,\r\n"
		                + "    kh.hoTen,\r\n"
		                + "    kh.soCCCD,\r\n"
		                + "    kh.gioiTinh,\r\n"
		                + "    kh.ngaySinh,\r\n"
		                + "    kh.quocTich,\r\n"
		                + "    kh.diaChi,\r\n"
		                + "    kh.soDienThoai,\r\n"
		                + "    kh.email,\r\n"
		                + "    ct.maPhong,\r\n"
		                + "    ct.ngayNhanPhong,\r\n"
		                + "    ct.ngayTraPhong,\r\n"
		                + "    lp.tenLoaiPhong,\r\n"
		                + "    lp.giaPhong,\r\n"
		                + "    hd.maHoaDon,\r\n"
		                + "    hd.trangThai AS trangThaiHoaDon,\r\n"
		                + "    cthdp.soLuong AS soPhong,\r\n"
		                + "    cthdp.donGia,\r\n"
		                + "    cthdp.thoiGianNhan,\r\n"
		                + "    cthdp.thoiGianTra,\r\n"
		                + "    dv.tenDV,\r\n"
		                + "    cthddv.soLuong AS soLuongDV,\r\n"
		                + "    cthddv.gia AS giaDV,\r\n"
		                + "    cthddv.ngayDat AS ngayDatDV\r\n"
		                + "FROM PhieuDatPhong pd\r\n"
		                + "JOIN KhachHang kh ON pd.maKH = kh.maKH\r\n"
		                + "JOIN ChiTietPhieuDatPhong ct ON pd.maDatPhong = ct.maDatPhong\r\n"
		                + "JOIN Phong p ON ct.maPhong = p.maPhong\r\n"
		                + "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong\r\n"
		                + "LEFT JOIN HoaDon hd ON hd.maDatPhong = pd.maDatPhong\r\n"
		                + "LEFT JOIN ChiTietHoaDonPhong cthdp ON hd.maHoaDon = cthdp.maHoaDon AND cthdp.maPhong = p.maPhong\r\n"
		                + "LEFT JOIN ChiTietHoaDonDichVu cthddv ON hd.maHoaDon = cthddv.maHD AND cthddv.maPhong = p.maPhong\r\n"
		                + "LEFT JOIN DichVu dv ON cthddv.maDV = dv.maDV\r\n"
		                + "WHERE ct.maPhong = ?\r\n"
		                + "ORDER BY pd.ngayXuatPhieu DESC";
		        
		        stmt = con.prepareStatement(sql);
		        stmt.setString(1, maphong);  // Tham số maPhong
		        
		        rs = stmt.executeQuery();  // THAY executeUpdate() → executeQuery()
		        
		        if (rs.next()) {
		            // CHỈ LẤY THÔNG TIN KHÁCH HÀNG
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
		            // queQuan không có trong SELECT → set null hoặc "" nếu cần
		            khachHang.setQueQuan(rs.getString("queQuan"));  // Nếu thêm vào SQL
		        }
		        
		    } catch (SQLException e) {
		        e.printStackTrace();
		    } finally {
		        // Đóng kết nối
		        try {
		            if (rs != null) rs.close();
		            if (stmt != null) stmt.close();
		            if (con != null) con.close();
		        } catch (SQLException e) {
		            e.printStackTrace();
		        }
		    }
		    
		    return khachHang;
		}
	 public ArrayList<LocalDateTime> getcheckincheckot(String maphong){
		    Connection con = ConnectDB.getConnection();
		    PreparedStatement stmt = null;
		    ResultSet rs = null;
		    ArrayList<LocalDateTime> times = new ArrayList<>();
		    
		    try {
		        String sql = "SELECT TOP 1 " +
		                "ct.ngayNhanPhong, ct.ngayTraPhong " +
		                "FROM PhieuDatPhong pd " +
		                "JOIN ChiTietPhieuDatPhong ct ON pd.maDatPhong = ct.maDatPhong " +
		                "WHERE ct.maPhong = ? " +
		                "ORDER BY pd.ngayXuatPhieu DESC";

		        
		        stmt = con.prepareStatement(sql);
		        stmt.setString(1, maphong);
		        
		        rs = stmt.executeQuery();
		        
		        if (rs.next()) {
		            // CHỈ LẤY CHECK-IN VÀ CHECK-OUT
		            Timestamp checkIn = rs.getTimestamp("ngayNhanPhong");
		            Timestamp checkOut = rs.getTimestamp("ngayTraPhong");
		            
		            // Convert sang LocalDateTime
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
		    return times;  // Trả về ArrayList[checkIn, checkOut]
		}
	 public ArrayList<ChiTietHoaDonDichVu> getAllThongTinDichVu(String maPhong) {
		    ArrayList<ChiTietHoaDonDichVu> list = new ArrayList<>();

		    String sql = "SELECT dv.tenDV, ldv.tenLoaiDV, cthddv.soLuong, dvt.tenDVT, cthddv.gia, cthddv.ngayDat " +
		                 "FROM HoaDon hd " +
		                 "JOIN ChiTietHoaDonDichVu cthddv ON hd.maHoaDon = cthddv.maHD " +
		                 "JOIN PhieuDatPhong dp ON hd.maDatPhong = dp.maDatPhong " +
		                 "JOIN DichVu dv ON dv.maDV = cthddv.maDV " +
		                 "JOIN Phong p ON p.maPhong = cthddv.maPhong " +
		                 "JOIN DonViTinh dvt ON dvt.maDVT = dv.maDVT " +
		                 "JOIN LoaiDichVu ldv ON ldv.maLoaiDV = dv.maLoaiDV " +
		                 "WHERE p.maPhong = ? " +
		                 "ORDER BY dp.maDatPhong DESC";

		    try (Connection con = ConnectDB.getConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setString(1, maPhong);

		        try (ResultSet rs = ps.executeQuery()) {
		            while (rs.next()) {
		                String tenDV = rs.getString("tenDV");
		                String tenLoaiDV = rs.getString("tenLoaiDV");
		                int soLuong = rs.getInt("soLuong");
		                String tenDVT = rs.getString("tenDVT");
		                double gia = rs.getDouble("gia");
		                Timestamp ts = rs.getTimestamp("ngayDat");
		                LocalDateTime ngayDat = ts != null ? ts.toLocalDateTime() : LocalDateTime.now();

		                // Tạo đối tượng DichVu
		                DichVu dv = new DichVu();
		                dv.setTenDV(tenDV);

		                // Gắn loại dịch vụ
		                LoaiDichVu ldv = new LoaiDichVu();
		                ldv.setTenLoaiDV(tenLoaiDV);
		                dv.setLoaiDichVu(ldv);

		                // Gắn đơn vị tính
		                DonViTinh dvt = new DonViTinh();
		                dvt.setTenDVT(tenDVT);
		                dv.setDonViTinh(dvt);

		                // Tạo đối tượng ChiTietHoaDonDichVu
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
}

