package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.ChiTietHoaDonDichVu;
import entity.DichVu;
import entity.HoaDon;
import entity.Phong;

public class ChiTietHoaDonDichVu_DAO {
	 /**
     * Lấy danh sách chi tiết dịch vụ đã sử dụng trong hóa đơn
     * @param maHoaDon Mã hóa đơn cần lấy chi tiết dịch vụ
     * @return List<ChiTietHoaDonDichVu> chứa thông tin dịch vụ, phòng, số lượng, giá...
     */
    public List<ChiTietHoaDonDichVu> getChiTietDichVuTheoHoaDon(String maHoaDon) {
        List<ChiTietHoaDonDichVu> list = new ArrayList<>();
        try {
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT cthd.*, dv.tenDV, dv.giaDV, p.soPhong " +
                         "FROM ChiTietHoaDonDichVu cthd " +
                         "JOIN DichVu dv ON cthd.maDV = dv.maDV " +
                         "JOIN Phong p ON cthd.maPhong = p.maPhong " +
                         "WHERE cthd.maHD = ? " +
                         "ORDER BY cthd.ngayDat";

            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, maHoaDon);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ChiTietHoaDonDichVu cthd = new ChiTietHoaDonDichVu();

                // Lấy thông tin dịch vụ
                DichVu dv = new DichVu();
                dv.setMaDV(rs.getString("maDV"));
                dv.setTenDV(rs.getString("tenDV"));
                dv.setGiaDV(rs.getDouble("giaDV"));
                cthd.setDichVu(dv);

                // Lấy thông tin phòng
                Phong p = new Phong();
                p.setMaPhong(rs.getString("maPhong"));
                p.setSoPhong(rs.getString("soPhong"));
                cthd.setPhong(p);

                // Các trường khác
                cthd.setSoLuong(rs.getInt("soLuong"));
                cthd.setGia(rs.getDouble("gia")); // giá tại thời điểm ghi nhận
                cthd.setNgayDat(rs.getTimestamp("ngayDat").toLocalDateTime());

                // Gán mã hóa đơn (nếu cần)
                HoaDon hd = new HoaDon();
                hd.setMaHoaDon(maHoaDon);
                cthd.setHoaDon(hd);

                list.add(cthd);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
