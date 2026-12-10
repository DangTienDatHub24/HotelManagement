package DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.KhachHang;
import entity.NhanVien;

public class QuanLyKhachHang_DAO {
	ArrayList<KhachHang> dsKh;
	public QuanLyKhachHang_DAO() {
		dsKh = new ArrayList<KhachHang>();
	}
	
	public boolean taoKhachHang(KhachHang kh) {
		Connection con = ConnectDB.getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			stmt = con.prepareStatement("insert into KHACHHANG (maKH,hoTen,ngaySinh,gioiTinh,soCCCD,soDienThoai,quocTich,email,diaChi,queQuan) values (?,?,?,?,?,?,?,?,?,?)");
			stmt.setString(1, kh.getMaKH());
			stmt.setString(2, kh.getHoTen());
			stmt.setDate(3,Date.valueOf(kh.getNgaySinh()));
			stmt.setString(4,kh.getGioiTinh());
			stmt.setString(5,kh.getSoCCCD());
			stmt.setString(6, kh.getSoDienThoai());
			stmt.setString(7, kh.getQuocTich());
			stmt.setString(8, kh.getEmail());
			stmt.setString(9,kh.getDiaChi());
			stmt.setString(10,kh.getQueQuan());
			n = stmt.executeUpdate();
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return n>0;
	}
	
	public String getMaKhTheoCCCD(String soCCCD) {
		String maKH = "";
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "select maKh from KHACHHANG where soCCCD = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, soCCCD);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				maKH = rs.getString("maKH");
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return maKH;
	}
	
	public KhachHang getKHTheoCCCD(String soCCCD) {
		KhachHang kh = null;
		try {
			ConnectDB.getInstance().connect(); 
			Connection con = ConnectDB.getConnection();

			String sql = "select * from KHACHHANG where soCCCD = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1,soCCCD);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maKH = rs.getString(1);
				String tenKh = rs.getString(2);
				LocalDate ngaySinh = rs.getDate(3).toLocalDate();
				String gioiTinh = rs.getString(4);
				String cccd = rs.getString(5);
				String sdt = rs.getString(6);
				String quocTich = rs.getString(7);
				String email = rs.getString(8);
				String diaChi = rs.getString(9);
				String queQuan = rs.getString(10);
				
				kh = new KhachHang(maKH,tenKh,ngaySinh,gioiTinh,cccd,sdt,quocTich,email,diaChi,queQuan);
				
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return kh;
	}
	
	public KhachHang getKHTheoSDT(String soDT) {
	    KhachHang kh = null;
	    try {
	    	ConnectDB.getInstance().connect(); 
	    	Connection con = ConnectDB.getConnection();

	        String sql = "SELECT * FROM KHACHHANG WHERE soDienThoai = ?";
	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, soDT);
	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	            String maKH = rs.getString(1);
	            String tenKh = rs.getString(2);
	            LocalDate ngaySinh = rs.getDate(3).toLocalDate();
	            String gioiTinh = rs.getString(4);
	            String cccd = rs.getString(5);
	            String sdt = rs.getString(6);
	            String quocTich = rs.getString(7);
	            String email = rs.getString(8);
	            String diaChi = rs.getString(9);
	            String queQuan = rs.getString(10);

	            kh = new KhachHang(maKH, tenKh, ngaySinh, gioiTinh, cccd, sdt, quocTich, email, diaChi, queQuan);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return kh;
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
	
	
	    public boolean themKhachHang(KhachHang kh) {
	        String sql = "INSERT INTO KHACHHANG (maKH, hoTen, ngaySinh, gioiTinh, soCCCD, soDienThoai, quocTich, email, diaChi, queQuan) " +
	                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
	        try (Connection con = ConnectDB.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, kh.getMaKH());
	            ps.setString(2, kh.getHoTen());
	            ps.setDate(3, kh.getNgaySinh() == null ? null : Date.valueOf(kh.getNgaySinh()));
	            ps.setString(4, kh.getGioiTinh());
	            ps.setString(5, kh.getSoCCCD());
	            ps.setString(6, kh.getSoDienThoai());
	            ps.setString(7, kh.getQuocTich());
	            ps.setString(8, kh.getEmail());
	            ps.setString(9, kh.getDiaChi());
	            ps.setString(10, kh.getQueQuan());
	            return ps.executeUpdate() > 0;
	        } catch (SQLException e) {
	            e.printStackTrace(); return false;
	        }
	    }

	    // Sửa
	    public boolean suaKhachHang(KhachHang kh) {
	        String sql = "UPDATE KHACHHANG SET hoTen=?, ngaySinh=?, gioiTinh=?, soCCCD=?, soDienThoai=?, quocTich=?, email=?, diaChi=?, queQuan=? " +
	                     "WHERE maKH=?";
	        try (Connection con = ConnectDB.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, kh.getHoTen());
	            ps.setDate(2, kh.getNgaySinh() == null ? null : Date.valueOf(kh.getNgaySinh()));
	            ps.setString(3, kh.getGioiTinh());
	            ps.setString(4, kh.getSoCCCD());
	            ps.setString(5, kh.getSoDienThoai());
	            ps.setString(6, kh.getQuocTich());
	            ps.setString(7, kh.getEmail());
	            ps.setString(8, kh.getDiaChi());
	            ps.setString(9, kh.getQueQuan());
	            ps.setString(10, kh.getMaKH());
	            return ps.executeUpdate() > 0;
	        } catch (SQLException e) {
	            e.printStackTrace(); return false;
	        }
	    }

	    // Xóa
	    public boolean xoaKhachHang(String maKH) {
	        String sql = "DELETE FROM KHACHHANG WHERE maKH=?";
	        try (Connection con = ConnectDB.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, maKH);
	            return ps.executeUpdate() > 0;
	        } catch (SQLException e) {
	            e.printStackTrace(); return false;
	        }
	    }

	    // Tìm theo mã
	    public KhachHang timTheoMa(String maKH) {
	        String sql = "SELECT * FROM KHACHHANG WHERE maKH=?";
	        try (Connection con = ConnectDB.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, maKH);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) return map(rs);
	            }
	        } catch (SQLException e) { e.printStackTrace(); }
	        return null;
	    }

	    // Lấy tất cả
	    public List<KhachHang> getAll() {
	        List<KhachHang> list = new ArrayList<>();
	        String sql = "SELECT * FROM KHACHHANG ORDER BY maKH";
	        try {
	            ConnectDB.getInstance().connect(); 
	            Connection con = ConnectDB.getConnection();
	            Statement st = con.createStatement();
	            ResultSet rs = st.executeQuery(sql);
	            while (rs.next()) {
	                list.add(map(rs)); 
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return list;
	    }


	    // Tìm kiếm theo tên/điện thoại/CCCD
	    public List<KhachHang> search(String keyword) {
	        List<KhachHang> list = new ArrayList<>();
	        String sql = "SELECT * FROM KHACHHANG WHERE maKH LIKE ? OR hoTen LIKE ? OR soDienThoai LIKE ? OR soCCCD LIKE ? ORDER BY maKH";
	        Connection con = ConnectDB.getConnection();
	        try (PreparedStatement ps = con.prepareStatement(sql)) {
	            String kw = "%" + keyword + "%";
	            ps.setString(1, kw); ps.setString(2, kw); ps.setString(3, kw);
	            ps.setString(4, kw);
	            try (ResultSet rs = ps.executeQuery()) {
	                while (rs.next()) list.add(map(rs));
	            }
	        } catch (SQLException e) { e.printStackTrace(); }
	        return list;
	    }

	    private KhachHang map(ResultSet rs) throws SQLException {
	        Date d = rs.getDate("ngaySinh");
	        LocalDate ns = (d == null ? null : d.toLocalDate());
	        return new KhachHang(
	                rs.getString("maKH"),
	                rs.getString("hoTen"),
	                ns,
	                rs.getString("gioiTinh"),
	                rs.getString("soCCCD"),
	                rs.getString("soDienThoai"),
	                rs.getString("quocTich"),
	                rs.getString("email"),
	                rs.getString("diaChi"),
	                rs.getString("queQuan")
	        );
	    }
	}

