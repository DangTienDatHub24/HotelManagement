package DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.ChucVu;
import entity.NhanVien;

public class QuanLyNhanVien_DAO {
	public List<NhanVien> timKiem(String tuKhoa, Boolean trangThai) {
		List<NhanVien> ds = new ArrayList<>();
		String sql = "SELECT n.maNV,n.hoTen,n.ngaySinh,n.gioiTinh,n.soDienThoai,n.soCCCD,n.tenDangNhap,n.trangThai,c.tenChucVu "
				+ "FROM NhanVien n JOIN ChucVu c ON c.maChucVu=n.maChucVu "
				+ "WHERE (n.maNV LIKE ? OR n.hoTen LIKE ? OR n.soDienThoai LIKE ? OR n.soCCCD LIKE ?) "
				+ "AND (? IS NULL OR n.trangThai=?) ORDER BY n.maNV";
		try (PreparedStatement ps=ConnectDB.getConnection().prepareStatement(sql)) {
			for(int i=1;i<=4;i++) ps.setString(i,"%"+tuKhoa.trim()+"%");
			if(trangThai==null) { ps.setNull(5,java.sql.Types.BIT); ps.setNull(6,java.sql.Types.BIT); }
			else { ps.setBoolean(5,trangThai); ps.setBoolean(6,trangThai); }
			try(ResultSet rs=ps.executeQuery()) {
				while(rs.next()) {
					NhanVien n=new NhanVien(); n.setMaNV(rs.getString("maNV")); n.setHoTen(rs.getString("hoTen"));
					java.sql.Date ngay=rs.getDate("ngaySinh"); n.setNgaySinh(ngay==null?null:ngay.toLocalDate());
					n.setGioiTinh(rs.getString("gioiTinh")); n.setSoDienThoai(rs.getString("soDienThoai")); n.setSoCCCD(rs.getString("soCCCD"));
					n.setTenDangNhap(rs.getString("tenDangNhap")); n.setTrangThai(rs.getBoolean("trangThai"));
					ChucVu c=new ChucVu(); c.setTenChucVu(rs.getString("tenChucVu")); n.setChucVu(c); ds.add(n);
				}
			}
		} catch(SQLException e) { throw new IllegalStateException("Không tìm được nhân viên.",e); }
		return ds;
	}
	
	private NhanVien nv;
	
	public String tenchucVutheomachucvu(String machucvu) {
		 String tenchucvu= "";
	        try {
	            ConnectDB.getInstance().connect();
	            Connection con = ConnectDB.getConnection();
	            String sql = "SELECT tenChucVu FROM ChucVu WHERE maChucVu = ?";
	            PreparedStatement stmt = con.prepareStatement(sql);
	            stmt.setString(1, machucvu);
	            ResultSet rs = stmt.executeQuery();
	            while (rs.next()) {
	                tenchucvu = rs.getString(1);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return tenchucvu;
	}
	public String machucvutheotenchucvu(String tenchucvu) {
		 String machucvu= "";
	        try {
	            ConnectDB.getInstance().connect();
	            Connection con = ConnectDB.getConnection();
	            String sql = "SELECT maChucVu FROM ChucVu WHERE tenChucVu = ?";
	            PreparedStatement stmt = con.prepareStatement(sql);
	            stmt.setString(1, tenchucvu);
	            ResultSet rs = stmt.executeQuery();
	            while (rs.next()) {
	                machucvu = rs.getString(1);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return machucvu;
	}
	public List<NhanVien> getallNhanVien (Boolean trangthai){
		List<NhanVien> dsnv = new ArrayList<NhanVien>();
		Connection con  = ConnectDB.getConnection();
		PreparedStatement ps = null;
		try {
			String sql = "select * from NHANVIEN where trangThai = ?";
			ps = con.prepareStatement(sql);
			ps.setBoolean(1,trangthai);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				ChucVu cv = new ChucVu();
				String machucVu = rs.getString(7);
				String tenchucvu = tenchucVutheomachucvu(machucVu);
				cv.setMaChucVu(machucVu);
				cv.setTenChucVu(tenchucvu);
				nv = new NhanVien();
				nv.setMaNV(rs.getString(1));
				nv.setHoTen(rs.getString(2));
				String ngaysinh = rs.getDate(3).toString();
				nv.setNgaySinh(LocalDate.parse(ngaysinh));
				nv.setGioiTinh(rs.getString(4));
				nv.setSoDienThoai(rs.getString(5));
				nv.setSoCCCD(rs.getString(6));
				nv.setChucVu(cv);
				nv.setTenDangNhap(rs.getString(8));
				nv.setMatKhau(rs.getString(9));
				nv.setDiaChi(rs.getString(10));
				nv.setQueQuan(rs.getString(11));
				nv.setLuong(Double.parseDouble(rs.getString(12)));
				nv.setTrangThai(rs.getBoolean(13));
				dsnv.add(nv);
			}
		} catch (SQLException e) {
				e.printStackTrace();
		}
		return dsnv;
	}
	public String taoMaNV() {
		String maNV = "";
		try {
			Connection con  = ConnectDB.getConnection();
			String sql = "select maNV from NhanVien order by maNV desc";
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery(sql);
			if(rs.next() ) {
				maNV = rs.getString(1);
			}
			
			if(maNV==null) {
				return "NV001";
			}
			
			int somaNV = Integer.parseInt(maNV.replaceAll("NV", ""));
			int somaNVmoi = somaNV + 1;
			maNV = String.format("NV%03d",somaNVmoi);
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		return maNV;
	}
	
	public boolean themNhanVien(NhanVien nv) {
	    Connection con = ConnectDB.getConnection();
	    PreparedStatement stmt = null;
	    int n = 0;
	    try {
	        String maMoi = taoMaNV();
	        nv.setMaNV(maMoi);

	        String sql = "INSERT INTO NHANVIEN ("
	                   + "maNV, hoTen, ngaySinh, gioiTinh, soDienThoai, soCCCD, maChucVu, "
	                   + "tenDangNhap, matKhau, diaChi, queQuan, luong, trangThai"
	                   + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
	        stmt = con.prepareStatement(sql);

	        stmt.setString(1, nv.getMaNV());
	        stmt.setString(2, nv.getHoTen());
	        stmt.setDate(3, java.sql.Date.valueOf(nv.getNgaySinh()));
	        stmt.setString(4, nv.getGioiTinh());
	        stmt.setString(5, nv.getSoDienThoai());
	        stmt.setString(6, nv.getSoCCCD());
	        stmt.setString(7, nv.getChucVu().getMaChucVu());
	        stmt.setString(8, nv.getTenDangNhap());
	        stmt.setString(9, nv.getMatKhau());
	        stmt.setString(10, nv.getDiaChi());
	        stmt.setString(11, nv.getQueQuan());
	        stmt.setDouble(12, nv.getLuong());
	        stmt.setBoolean(13, nv.isTrangThai());

	        n = stmt.executeUpdate();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return n > 0;
	}
	public boolean xoaNhanVien(String maNV) {
	    Connection con = ConnectDB.getConnection();
	    PreparedStatement stmt = null;
	    int n = 0;
	    try {
	        String sql = "UPDATE NhanVien SET trangThai = 0 WHERE maNV = ?";
	        stmt = con.prepareStatement(sql);
	        stmt.setString(1, maNV);

	        n = stmt.executeUpdate(); 
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return n > 0; 
	}
	public boolean suaNhanVien(NhanVien nv) {
	    Connection con = ConnectDB.getConnection();
	    PreparedStatement ps = null;
	    try {
	        String sql = "UPDATE NhanVien SET "
	                   + "hoTen=?, ngaySinh=?, gioiTinh=?, soDienThoai=?, soCCCD=?, "
	                   + "maChucVu=?, tenDangNhap=?, matKhau=?, diaChi=?, queQuan=?, "
	                   + "luong=?, trangThai=? "
	                   + "WHERE maNV=?";

	        ps = con.prepareStatement(sql);
	        ps.setString(1, nv.getHoTen());
	        ps.setDate(2, java.sql.Date.valueOf(nv.getNgaySinh())); 
	        ps.setString(3, nv.getGioiTinh());
	        ps.setString(4, nv.getSoDienThoai());
	        ps.setString(5, nv.getSoCCCD());
	        ps.setString(6, nv.getChucVu().getMaChucVu());
	        ps.setString(7, nv.getTenDangNhap());
	        ps.setString(8, nv.getMatKhau());
	        ps.setString(9, nv.getDiaChi());
	        ps.setString(10, nv.getQueQuan());
	        ps.setDouble(11, nv.getLuong());
	        ps.setBoolean(12, nv.isTrangThai());
	        ps.setString(13, nv.getMaNV()); 

	        return ps.executeUpdate() > 0;
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } 
	    return false;
	}
	public String getMaNVTheoTen(String tenNhanVien) {
		String maNV = "";
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "select maNV from KHANGHANG where tenNV = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, tenNhanVien);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				maNV = rs.getString("maKH");
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return maNV;
	}
	
	public NhanVien getNVTheoMa(String maNhanVien) {
		NhanVien nv = null;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "select * from NHANVIEN where maNV = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1,maNhanVien);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				 nv = new NhanVien();
				nv.setMaNV(rs.getString(1));
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return nv;
	}
}
