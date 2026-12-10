package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import connectDB.ConnectDB;
import entity.ChitietPhieuDatDichVu;
import entity.DichVu;
import entity.Phong;

public class DatDichVu_DAO {
    private String thongBaoLoi = "";
    public String getThongBaoLoi() { return thongBaoLoi; }

    public List<Phong> getPhongCuaPhieu(String maPhieu) {
        List<Phong> ds = new ArrayList<>();
        String sql = "SELECT p.maPhong,p.soPhong FROM Phong p JOIN ChiTietPhieuDatPhong ct "
                + "ON ct.maPhong=p.maPhong WHERE ct.maDatPhong=? ORDER BY p.soPhong";
        try (PreparedStatement ps = ConnectDB.getConnection().prepareStatement(sql)) {
            ps.setString(1, maPhieu);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Phong p = new Phong(); p.setMaPhong(rs.getString(1)); p.setSoPhong(rs.getString(2)); ds.add(p);
                }
            }
        } catch (SQLException e) { throw new IllegalStateException("Không tải được phòng của phiếu.", e); }
        return ds;
    }

    public List<ChitietPhieuDatDichVu> getDichVuCuaPhieu(String maPhieu) {
        List<ChitietPhieuDatDichVu> ds = new ArrayList<>();
        String sql = "SELECT ct.maPhong,p.soPhong,d.maDV,d.tenDV,ct.soLuong,ct.gia,ct.ngayDat "
                + "FROM ChiTietPhieuDatDichVu ct JOIN Phong p ON p.maPhong=ct.maPhong "
                + "JOIN DichVu d ON d.maDV=ct.maDV WHERE ct.maDatPhong=? "
                + "AND NOT EXISTS(SELECT 1 FROM HoaDon WHERE maDatPhong=?) "
                + "UNION ALL SELECT ct.maPhong,p.soPhong,d.maDV,d.tenDV,ct.soLuong,ct.gia,ct.ngayDat "
                + "FROM ChiTietHoaDonDichVu ct JOIN HoaDon h ON h.maHoaDon=ct.maHD "
                + "JOIN Phong p ON p.maPhong=ct.maPhong JOIN DichVu d ON d.maDV=ct.maDV WHERE h.maDatPhong=?";
        try (PreparedStatement ps = ConnectDB.getConnection().prepareStatement(sql)) {
            ps.setString(1, maPhieu); ps.setString(2, maPhieu); ps.setString(3, maPhieu);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Phong p = new Phong(); p.setMaPhong(rs.getString(1)); p.setSoPhong(rs.getString(2));
                    DichVu dv = new DichVu(); dv.setMaDV(rs.getString(3)); dv.setTenDV(rs.getString(4));
                    ChitietPhieuDatDichVu ct = new ChitietPhieuDatDichVu();
                    ct.setPhong(p); ct.setDichVu(dv); ct.setSoLuong(rs.getInt(5)); ct.setGia(rs.getDouble(6));
                    ct.setNgayDat(rs.getTimestamp(7).toLocalDateTime()); ds.add(ct);
                }
            }
        } catch (SQLException e) { throw new IllegalStateException("Không tải được dịch vụ của phiếu.", e); }
        return ds;
    }

    public boolean themDichVu(String maPhieu, String maPhong, String maDV, int soLuong) {
        if (soLuong < 1 || soLuong > 1000) { thongBaoLoi = "Số lượng phải từ 1 đến 1000."; return false; }
        return luuDichVu(maPhieu, maPhong, maDV, soLuong, false);
    }

    public boolean xoaDichVu(String maPhieu, String maPhong, String maDV) {
        return luuDichVu(maPhieu, maPhong, maDV, 0, true);
    }

    private boolean luuDichVu(String maPhieu, String maPhong, String maDV, int soLuong, boolean xoa) {
        Connection con = ConnectDB.getConnection();
        thongBaoLoi = "";
        try {
            con.setAutoCommit(false);
            String trangThai;
            try (PreparedStatement ps = con.prepareStatement("SELECT maTrangThai FROM PhieuDatPhong WITH(UPDLOCK,HOLDLOCK) WHERE maDatPhong=?")) {
                ps.setString(1, maPhieu);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) throw new SQLException("Không tìm thấy phiếu.");
                    trangThai = rs.getString(1);
                }
            }
            if (!"TTP001".equals(trangThai) && !"TTP002".equals(trangThai))
                throw new SQLException("Phiếu đã hủy hoặc đã thanh toán, không được thay đổi dịch vụ.");
            try (PreparedStatement ps = con.prepareStatement("SELECT 1 FROM ChiTietPhieuDatPhong WHERE maDatPhong=? AND maPhong=?")) {
                ps.setString(1, maPhieu); ps.setString(2, maPhong);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) throw new SQLException("Phòng không thuộc phiếu này.");
                }
            }
            String bang = "ChiTietPhieuDatDichVu", cotMa = "maDatPhong", ma = maPhieu;
            if ("TTP002".equals(trangThai)) {
                bang = "ChiTietHoaDonDichVu"; cotMa = "maHD";
                try (PreparedStatement ps = con.prepareStatement("SELECT maHoaDon FROM HoaDon WITH(UPDLOCK,HOLDLOCK) "
                        + "WHERE maDatPhong=? AND trangThai=N'Chưa thanh toán'")) {
                    ps.setString(1, maPhieu);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) throw new SQLException("Không có hóa đơn chưa thanh toán.");
                        ma = rs.getString(1);
                        if (rs.next()) throw new SQLException("Phiếu có nhiều hóa đơn, vui lòng kiểm tra dữ liệu.");
                    }
                }
            }
            if (xoa) {
                String sql = "DELETE FROM " + bang + " WHERE " + cotMa + "=? AND maPhong=? AND maDV=? AND ngayDat>=DATEADD(minute,-2,GETDATE())";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, ma); ps.setString(2, maPhong); ps.setString(3, maDV);
                    if (ps.executeUpdate() == 0) throw new SQLException("Chỉ được xóa dịch vụ trong 2 phút sau khi đặt.");
                }
            } else {
                double gia;
                try (PreparedStatement ps = con.prepareStatement("SELECT giaDV FROM DichVu WHERE maDV=?")) {
                    ps.setString(1, maDV);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) throw new SQLException("Không tìm thấy dịch vụ.");
                        gia = rs.getDouble(1);
                    }
                }
                String sql = "UPDATE " + bang + " SET soLuong=soLuong+? WHERE " + cotMa + "=? AND maPhong=? AND maDV=? AND soLuong<=1000-?";
                int soDong;
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, soLuong); ps.setString(2, ma); ps.setString(3, maPhong); ps.setString(4, maDV); ps.setInt(5, soLuong);
                    soDong = ps.executeUpdate();
                }
                if (soDong == 0) {
                    sql = "INSERT " + bang + "(" + cotMa + ",maPhong,maDV,soLuong,gia,ngayDat) VALUES(?,?,?,?,?,GETDATE())";
                    try (PreparedStatement ps = con.prepareStatement(sql)) {
                        ps.setString(1, ma); ps.setString(2, maPhong); ps.setString(3, maDV); ps.setInt(4, soLuong); ps.setDouble(5, gia);
                        ps.executeUpdate();
                    }
                }
            }
            con.commit(); return true;
        } catch (SQLException e) {
            thongBaoLoi = xoa ? e.getMessage() : "Không thêm được dịch vụ. Kiểm tra phiếu, phòng và tổng số lượng (tối đa 1000).";
            try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            return false;
        } finally {
            try { con.setAutoCommit(true); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}
