package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.ChiTietPhieuDatPhong;
import entity.PhieuDatPhong;
import entity.Phong;

public class ChiTietPhieuDatPhong_DAO {
	public ChiTietPhieuDatPhong_DAO() {
		
	}
	public ChiTietPhieuDatPhong getChiTietDatPhong(String maDatPhong) {
        ConnectDB.getInstance();
        Connection con = ConnectDB.getConnection();
        ChiTietPhieuDatPhong ct = null;
        
        String sql = "select top 1 ctpdp.ngayNhanPhong, ctpdp.ngayTraPhong "
                + "from ChiTietPhieuDatPhong ctpdp "
                + "where ctpdp.maDatPhong = ?";
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, maDatPhong);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                ct = new ChiTietPhieuDatPhong();
                if (rs.getTimestamp("ngayNhanPhong") != null)
                    ct.setNgayNhanPhong(rs.getTimestamp("ngayNhanPhong").toLocalDateTime());
                if (rs.getTimestamp("ngayTraPhong") != null)
                    ct.setNgayTraPhong(rs.getTimestamp("ngayTraPhong").toLocalDateTime());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ct;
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

	            // Tạo đối tượng Phong
	            Phong phong = new Phong();
	            phong.setMaPhong(rs.getString("maPhong"));

	            // Tạo đối tượng PhieuDatPhong
	            PhieuDatPhong pdp = new PhieuDatPhong();
	            pdp.setMaDatPhong(maDatPhong);

	            // Tạo chi tiết phiếu đặt phòng
	            ChiTietPhieuDatPhong ct = new ChiTietPhieuDatPhong();
	            ct.setPhieuDatPhong(pdp);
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
}
