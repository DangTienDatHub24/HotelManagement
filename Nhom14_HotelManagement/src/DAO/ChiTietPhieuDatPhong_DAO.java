package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import connectDB.ConnectDB;
import entity.ChiTietPhieuDatPhong;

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
}
