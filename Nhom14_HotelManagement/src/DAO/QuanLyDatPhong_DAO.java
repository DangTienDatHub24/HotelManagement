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
import entity.ChiTietPhieuDatPhong;
import entity.DichVu;
import entity.KhachHang;
import entity.PhieuDatPhong;
import entity.Phong;

public class QuanLyDatPhong_DAO {
	ArrayList<Phong> dsPhong;
	Phong phong;
	ArrayList<Integer> dsTang;
	

	
	
	public QuanLyDatPhong_DAO() {
		dsPhong = new ArrayList<Phong>();
		phong = new Phong();
		dsTang = new ArrayList<Integer>();
	
		
	}
	
	public ArrayList<Phong> getAllPhongFromDb(){
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "Select * from PHONG order by maPhong asc";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maPhong = rs.getString(1);
				String soPhong = rs.getString(2);
				String loaiPhong = rs.getString(3);
				String trangThai = rs.getString(4);
				double giaPhong = rs.getDouble(5);
				int tang = rs.getInt(6);
				Phong phong = new Phong(maPhong,soPhong,loaiPhong,trangThai,giaPhong,tang);
				dsPhong.add(phong);
			}
		}catch (SQLException e) {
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
	        String sql = "select p.maPhong, p.soPhong, p.maLoaiPhong,lp.tenLoaiPhong,lp.giaPhong, tt.maTrangThai, tt.tenTrangThai,p.tang,p.hoatDong from"
	        		+ " Phong p join TrangThaiPhong tt on p.maTrangThai = tt.maTrangThai join LoaiPhong lp on p.maLoaiPhong = lp.maLoaiPhong where p.tang = ?";
	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setInt(1, tang);
	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	            String maPhong = rs.getString(1);
	            String soPhong = rs.getString(2);
	            String loaiPhong = rs.getString(3);
	            String trangThai = rs.getString(4);
	            double giaPhong = rs.getDouble(5);
	            int tangPhong = rs.getInt(6);
	            Phong p = new Phong(maPhong, soPhong, loaiPhong, trangThai, giaPhong, tangPhong);
	            dsPhongTang.add(p);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dsPhongTang;
	}
	
	public ArrayList<Phong> getPhongTrongTheoTang(int tang){
		ArrayList<Phong> dsPhongTrong = new ArrayList<Phong>();
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getConnection();
			String sql = "SELECT * FROM PHONG WHERE tang = ? and trangThai = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setInt(1, tang);
			stmt.setString(2, "Sẵn sàng");
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				  String maPhong = rs.getString(1);
		            String soPhong = rs.getString(2);
		            String loaiPhong = rs.getString(3);
		            String trangThai = rs.getString(4);
		            double giaPhong = rs.getDouble(5);
		            int tangPhong = rs.getInt(6);
		            Phong p = new Phong(maPhong, soPhong, loaiPhong, trangThai, giaPhong, tangPhong);
		            dsPhongTrong.add(p);
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return dsPhongTrong;
	}
	
	public ArrayList<String> getDsLoaiDichVu() {
	    ArrayList<String> dsLoaiDichVu = new ArrayList<>();
	    try {
	        ConnectDB.getInstance().connect();
	        Connection con = ConnectDB.getConnection();
	        String sql = "select distinct loaiDV from DICHVU";
	        Statement statement = con.createStatement();
	        ResultSet rs = statement.executeQuery(sql);
	        while (rs.next()) {
	            dsLoaiDichVu.add(rs.getString("loaiDV")); 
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
			String sql = "Select * from DICHVU";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while(rs.next()) {
				String madv = rs.getString(1);
				String tenDV = rs.getString(2);
				double giaDV = rs.getDouble(3);
				String loaiDV = rs.getString(4);
				DichVu dv = new DichVu(madv,tenDV,giaDV,loaiDV);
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
			String sql = "Select * from DICHVU where loaiDV = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1,loaiDV);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String madv = rs.getString(1);
				String tenDV = rs.getString(2);
				double giaDV = rs.getDouble(3);
				String loaidv = rs.getString(4);
				DichVu dv = new DichVu(madv,tenDV,giaDV,loaidv);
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
			stmt = con.prepareStatement("insert into PHIEUDATPHONG (maDatPhong,maKH,maNV,ngayXuatPhieu) values (?,?,?,?)");
			stmt.setString(1, pd.getMaDatPhong());
			stmt.setString(2, pd.getKhachHang().getMaKH());
			stmt.setString(3,pd.getNhanVien().getMaNV());
			stmt.setTimestamp(4,Timestamp.valueOf(pd.getNgayXuatPhieu()));
			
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
				stmt = con.prepareStatement("update PHONG set trangThai = ? where maPhong = ?");
				stmt.setString(1, trangThai);
				stmt.setString(2, maPhong);
				n = stmt.executeUpdate();
			}catch (SQLException e) {
				e.printStackTrace();
			}
			return n>0;
		}
}
