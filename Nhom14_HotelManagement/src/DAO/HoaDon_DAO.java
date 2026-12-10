package DAO;

import java.sql.*;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;
import connectDB.ConnectDB;
import entity.*;

public class HoaDon_DAO {
    private String thongBaoLoi = "";
    public String getThongBaoLoi() { return thongBaoLoi; }

    // Gom tien phong va dich vu rieng tung hoa don, tranh nhan ban cac dong khi JOIN.
    private static final String SQL_TIEN = """
        SELECT h.maHoaDon,h.maDatPhong,h.maNV,h.maKH,h.ngayLap,h.thue,h.trangThai,
               COALESCE(h.ngayThanhToan,h.ngayLap) ngayGhiNhan,k.hoTen tenKH,n.hoTen tenNV,pd.tienCoc,
               ISNULL(p.tienPhong,0) tienPhong,ISNULL(d.tienDichVu,0) tienDichVu,
               ISNULL(p.phuThu,0) phuThu,ISNULL(g.giamGia,0) giamGia,
               t.tienTruocThue + ROUND(t.tienTruocThue*h.thue,2) tongTien
        FROM HoaDon h JOIN KhachHang k ON k.maKH=h.maKH JOIN NhanVien n ON n.maNV=h.maNV
        JOIN PhieuDatPhong pd ON pd.maDatPhong=h.maDatPhong
        OUTER APPLY (
            SELECT SUM(ct.donGia*ct.soLuong*CASE WHEN DATEDIFF(day,ct.thoiGianNhan,ct.thoiGianTra)<1
                       THEN 1 ELSE DATEDIFF(day,ct.thoiGianNhan,ct.thoiGianTra) END) tienPhong,
                   SUM(ISNULL(ct.phuThu,0)) phuThu
            FROM ChiTietHoaDonPhong ct WHERE ct.maHoaDon=h.maHoaDon
        ) p
        OUTER APPLY (SELECT SUM(ct.soLuong*ct.gia) tienDichVu FROM ChiTietHoaDonDichVu ct WHERE ct.maHD=h.maHoaDon) d
        OUTER APPLY (
            SELECT SUM(CASE WHEN km.maLoaiKM='LKM002' AND km.kieuGiam='PHAN_TRAM' THEN km.giaTri ELSE 0 END) tyLePhong,
                   SUM(CASE WHEN km.maLoaiKM='LKM003' AND km.kieuGiam='PHAN_TRAM' THEN km.giaTri ELSE 0 END) tyLeDichVu,
                   SUM(CASE WHEN km.maLoaiKM NOT IN ('LKM002','LKM003') AND km.kieuGiam='PHAN_TRAM' THEN km.giaTri ELSE 0 END) tyLeHoaDon,
                   SUM(CASE WHEN km.maLoaiKM='LKM002' AND km.kieuGiam='SO_TIEN' THEN km.giaTri ELSE 0 END) tienPhong,
                   SUM(CASE WHEN km.maLoaiKM='LKM003' AND km.kieuGiam='SO_TIEN' THEN km.giaTri ELSE 0 END) tienDichVu,
                   SUM(CASE WHEN km.maLoaiKM NOT IN ('LKM002','LKM003') AND km.kieuGiam='SO_TIEN' THEN km.giaTri ELSE 0 END) tienHoaDon
            FROM HoaDon_KhuyenMai hk JOIN KhuyenMai km ON km.maKM=hk.maKM WHERE hk.maHoaDon=h.maHoaDon
        ) kmG
        CROSS APPLY (SELECT ISNULL(kmG.tienPhong,0)+ISNULL(kmG.tyLePhong,0)*ISNULL(p.tienPhong,0)/100.0 giamPhong,
                    ISNULL(kmG.tienDichVu,0)+ISNULL(kmG.tyLeDichVu,0)*ISNULL(d.tienDichVu,0)/100.0 giamDichVu,
                    ISNULL(kmG.tienHoaDon,0)+ISNULL(kmG.tyLeHoaDon,0)*(ISNULL(p.tienPhong,0)+ISNULL(d.tienDichVu,0)+ISNULL(p.phuThu,0))/100.0 giamHoaDon) g0
        CROSS APPLY (SELECT CASE WHEN g0.giamPhong>ISNULL(p.tienPhong,0) THEN ISNULL(p.tienPhong,0) ELSE g0.giamPhong END
                    + CASE WHEN g0.giamDichVu>ISNULL(d.tienDichVu,0) THEN ISNULL(d.tienDichVu,0) ELSE g0.giamDichVu END
                    + CASE WHEN g0.giamHoaDon>ISNULL(p.tienPhong,0)+ISNULL(d.tienDichVu,0)+ISNULL(p.phuThu,0)
                      THEN ISNULL(p.tienPhong,0)+ISNULL(d.tienDichVu,0)+ISNULL(p.phuThu,0) ELSE g0.giamHoaDon END giamGia) g
        CROSS APPLY (SELECT ROUND(CASE WHEN ISNULL(p.tienPhong,0)+ISNULL(d.tienDichVu,0)+ISNULL(p.phuThu,0)-ISNULL(g.giamGia,0)>0
                    THEN ISNULL(p.tienPhong,0)+ISNULL(d.tienDichVu,0)+ISNULL(p.phuThu,0)-ISNULL(g.giamGia,0) ELSE 0 END,2) tienTruocThue) t
        """;

    public List<ThongTinHoaDon> timHoaDon(String tuKhoa, String trangThai) {
        List<ThongTinHoaDon> ds = new ArrayList<>();
        String sql = SQL_TIEN + " WHERE (h.maHoaDon LIKE ? OR h.maDatPhong LIKE ? OR k.hoTen LIKE ?) "
                + "AND (?='' OR h.trangThai=?) ORDER BY h.ngayLap DESC,h.maHoaDon DESC";
        try (PreparedStatement ps = ConnectDB.getConnection().prepareStatement(sql)) {
            String key = "%" + (tuKhoa == null ? "" : tuKhoa.trim()) + "%";
            for (int i=1; i<=3; i++) ps.setString(i,key);
            ps.setString(4,trangThai); ps.setString(5,trangThai);
            try (ResultSet rs = ps.executeQuery()) { while (rs.next()) ds.add(docHoaDon(rs)); }
        } catch (SQLException e) { throw new IllegalStateException("Không tải được hóa đơn.",e); }
        return ds;
    }

    public ThongTinHoaDon getThongTinHoaDon(String maHD) {
        try (PreparedStatement ps = ConnectDB.getConnection().prepareStatement(SQL_TIEN + " WHERE h.maHoaDon=?")) {
            ps.setString(1,maHD);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? docHoaDon(rs) : null; }
        } catch (SQLException e) { throw new IllegalStateException("Không tải được chi tiết hóa đơn.",e); }
    }

    private ThongTinHoaDon docHoaDon(ResultSet rs) throws SQLException {
        KhachHang k = new KhachHang(); k.setMaKH(rs.getString("maKH")); k.setHoTen(rs.getString("tenKH"));
        NhanVien n = new NhanVien(); n.setMaNV(rs.getString("maNV")); n.setHoTen(rs.getString("tenNV"));
        PhieuDatPhong p = new PhieuDatPhong(); p.setMaDatPhong(rs.getString("maDatPhong")); p.setTienCoc(rs.getDouble("tienCoc"));
        HoaDon h = new HoaDon(rs.getString("maHoaDon"),n,k,p,rs.getTimestamp("ngayLap").toLocalDateTime(),rs.getDouble("thue"),rs.getString("trangThai"));
        return new ThongTinHoaDon(h,rs.getDouble("tienPhong"),rs.getDouble("tienDichVu"),rs.getDouble("phuThu"),rs.getDouble("giamGia"));
    }

    public List<Object[]> getChiTietPhong(String maHD) {
        List<Object[]> ds = new ArrayList<>();
        String sql = "SELECT p.soPhong,c.thoiGianNhan,c.thoiGianTra,c.soLuong,c.donGia,ISNULL(c.phuThu,0),c.ngayTraThucTe,c.maPhong "
                + "FROM ChiTietHoaDonPhong c JOIN Phong p ON p.maPhong=c.maPhong WHERE c.maHoaDon=? ORDER BY p.soPhong";
        try (PreparedStatement ps = ConnectDB.getConnection().prepareStatement(sql)) {
            ps.setString(1,maHD);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(new Object[]{rs.getString(1),rs.getTimestamp(2).toLocalDateTime(),rs.getTimestamp(3).toLocalDateTime(),
                        rs.getInt(4),rs.getDouble(5),rs.getDouble(6),rs.getTimestamp(7),rs.getString(8)});
            }
        } catch (SQLException e) { throw new IllegalStateException("Không tải được tiền phòng.",e); }
        return ds;
    }

    public List<Object[]> getChiTietDichVu(String maHD) {
        List<Object[]> ds = new ArrayList<>();
        try (PreparedStatement ps = ConnectDB.getConnection().prepareStatement("SELECT p.soPhong,d.tenDV,c.soLuong,c.gia,c.soLuong*c.gia "
                + "FROM ChiTietHoaDonDichVu c JOIN DichVu d ON d.maDV=c.maDV JOIN Phong p ON p.maPhong=c.maPhong WHERE c.maHD=?")) {
            ps.setString(1,maHD);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(new Object[]{rs.getString(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),rs.getDouble(5)});
            }
        } catch (SQLException e) { throw new IllegalStateException("Không tải được tiền dịch vụ.",e); }
        return ds;
    }

    public static double tinhPhuThu(LocalDateTime henTra, LocalDateTime traThucTe, double donGia, int soLuong) {
        if (!traThucTe.isAfter(henTra)) return 0;
        long soNgayTre = ChronoUnit.DAYS.between(henTra.toLocalDate(),traThucTe.toLocalDate());
        LocalTime gio = traThucTe.toLocalTime();
        double tyLe = gio.isAfter(LocalTime.of(18,0)) ? 1 : gio.isAfter(LocalTime.of(15,0)) ? 0.5 : gio.isAfter(LocalTime.NOON) ? 0.3 : 0;
        return Math.round(donGia*soLuong*(soNgayTre+tyLe)*100)/100.0;
    }

    public ThongTinHoaDon xemTruocThanhToan(String maHD, LocalDateTime thoiGianTra) {
        ThongTinHoaDon tt = getThongTinHoaDon(maHD);
        if (tt == null || !"Chưa thanh toán".equals(tt.getHoaDon().getTrangThai())) return tt;
        double phuThu = 0;
        for (Object[] row : getChiTietPhong(maHD))
            phuThu += tinhPhuThu((LocalDateTime)row[2],thoiGianTra,(double)row[4],(int)row[3]);
        double giamGia = tinhGiamGia(maHD,tt.getTienPhong(),tt.getTienDichVu(),phuThu);
        return new ThongTinHoaDon(tt.getHoaDon(),tt.getTienPhong(),tt.getTienDichVu(),phuThu,giamGia);
    }

    private double tinhGiamGia(String maHD, double tienPhong, double tienDV, double phuThu) {
        double[] tyLe=new double[3],soTien=new double[3];
        double[] tienApDung={tienPhong,tienDV,tienPhong+tienDV+phuThu};
        try (PreparedStatement ps = ConnectDB.getConnection().prepareStatement("SELECT k.maLoaiKM,k.giaTri,k.kieuGiam FROM HoaDon_KhuyenMai h JOIN KhuyenMai k ON k.maKM=h.maKM WHERE h.maHoaDon=?")) {
            ps.setString(1,maHD);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String loai = rs.getString(1);
                    int viTri="LKM002".equals(loai)?0:"LKM003".equals(loai)?1:2;
                    if("SO_TIEN".equals(rs.getString(3))) soTien[viTri]+=rs.getDouble(2);
                    else tyLe[viTri]+=rs.getDouble(2);
                }
            }
        } catch (SQLException e) { throw new IllegalStateException("Không tính được khuyến mãi.",e); }
        double tong=0;
        for(int i=0;i<3;i++) tong+=Math.min(tienApDung[i],soTien[i]+tienApDung[i]*tyLe[i]/100);
        return tong;
    }

    public boolean thanhToan(String maHD, LocalDateTime thoiGianTra, double soTienDaXacNhan) {
        Connection con = ConnectDB.getConnection(); thongBaoLoi = "";
        try {
            con.setAutoCommit(false);
            String maPhieu;
            try (PreparedStatement ps = con.prepareStatement("SELECT maDatPhong FROM HoaDon WHERE maHoaDon=?")) {
                ps.setString(1,maHD);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) throw new SQLException("Không tìm thấy hóa đơn.");
                    maPhieu = rs.getString(1);
                }
            }
            try (PreparedStatement ps = con.prepareStatement("UPDATE PhieuDatPhong SET maTrangThai='TTP004' WHERE maDatPhong=? AND maTrangThai='TTP002'")) {
                ps.setString(1,maPhieu);
                if (ps.executeUpdate()!=1) throw new SQLException("Chỉ thanh toán phiếu đang nhận phòng.");
            }
            try (PreparedStatement ps = con.prepareStatement("SELECT maHoaDon FROM HoaDon WITH(UPDLOCK,HOLDLOCK) WHERE maHoaDon=? AND trangThai=N'Chưa thanh toán'")) {
                ps.setString(1,maHD);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) throw new SQLException("Hóa đơn đã thanh toán hoặc không hợp lệ.");
                }
            }
            List<Object[]> dsPhong = getChiTietPhong(maHD);
            if (dsPhong.isEmpty()) throw new SQLException("Hóa đơn chưa có phòng.");
            if (thoiGianTra == null) throw new SQLException("Chưa có giờ trả phòng.");
            try (PreparedStatement ps=con.prepareStatement("SELECT 1 FROM HoaDon_KhuyenMai h JOIN KhuyenMai k ON k.maKM=h.maKM "
                    + "WHERE h.maHoaDon=? AND (?<k.ngayBatDau OR ?>k.ngayKetThuc)")) {
                ps.setString(1,maHD); ps.setDate(2,java.sql.Date.valueOf(thoiGianTra.toLocalDate())); ps.setDate(3,java.sql.Date.valueOf(thoiGianTra.toLocalDate()));
                try(ResultSet rs=ps.executeQuery()) { if(rs.next()) throw new SQLException("Khuyến mãi không còn hiệu lực. Vui lòng chọn lại hoặc bỏ mã."); }
            }
            for (Object[] row : dsPhong) {
                if (thoiGianTra == null || thoiGianTra.isBefore((LocalDateTime)row[1])) throw new SQLException("Giờ trả phòng không được trước giờ nhận.");
                double phuThu = tinhPhuThu((LocalDateTime)row[2],thoiGianTra,(double)row[4],(int)row[3]);
                try (PreparedStatement ps = con.prepareStatement("UPDATE ChiTietHoaDonPhong SET phuThu=?,ngayTraThucTe=? WHERE maHoaDon=? AND maPhong=?")) {
                    ps.setDouble(1,phuThu); ps.setTimestamp(2,Timestamp.valueOf(thoiGianTra)); ps.setString(3,maHD); ps.setString(4,(String)row[7]); ps.executeUpdate();
                }
            }
            ThongTinHoaDon tt = getThongTinHoaDon(maHD);
            if (!Double.isFinite(soTienDaXacNhan) || Math.abs(tt.getTongTien()-soTienDaXacNhan)>0.009)
                throw new SQLException("Số tiền đã thay đổi. Vui lòng mở lại chi tiết để xác nhận.");
            try (PreparedStatement ps = con.prepareStatement("UPDATE HoaDon SET trangThai=N'Đã thanh toán',ngayThanhToan=? WHERE maHoaDon=?")) {
                ps.setTimestamp(1,Timestamp.valueOf(thoiGianTra)); ps.setString(2,maHD); ps.executeUpdate();
            }
            try (PreparedStatement ps = con.prepareStatement("UPDATE p SET maTrangThai='TT003' FROM Phong p JOIN ChiTietHoaDonPhong c ON c.maPhong=p.maPhong "
                    + "WHERE c.maHoaDon=? AND NOT EXISTS(SELECT 1 FROM ChiTietPhieuDatPhong ct JOIN PhieuDatPhong d ON d.maDatPhong=ct.maDatPhong "
                    + "WHERE ct.maPhong=p.maPhong AND d.maTrangThai='TTP002')")) {
                ps.setString(1,maHD); ps.executeUpdate();
            }
            con.commit(); return true;
        } catch (SQLException | IllegalStateException e) {
            thongBaoLoi=e.getMessage();
            try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            return false;
        } finally { try { con.setAutoCommit(true); } catch (SQLException e) { e.printStackTrace(); } }
    }

    public Map<Integer,Double> thongKeTheoNgay(int thang,int nam) {
        YearMonth m=YearMonth.of(nam,thang);
        Map<Integer,Double> ds=thongKe("DAY",m.atDay(1),m.plusMonths(1).atDay(1));
        for (int i=1;i<=m.lengthOfMonth();i++) ds.putIfAbsent(i,0.0);
        return ds;
    }
    public Map<Integer,Double> thongKeTheoThang(int nam) {
        Map<Integer,Double> ds=thongKe("MONTH",LocalDate.of(nam,1,1),LocalDate.of(nam+1,1,1));
        for (int i=1;i<=12;i++) ds.putIfAbsent(i,0.0);
        return ds;
    }
    public Map<Integer,Double> thongKeTheoNam() { return thongKe("YEAR",null,null); }

    public List<Object[]> thongKeKhachHang(Integer nam) {
        List<Object[]> ds=new ArrayList<>();
        String sql="SELECT maKH,MAX(tenKH) tenKH,COUNT(*) soHoaDon,SUM(tongTien) tongChiTieu,MAX(ngayGhiNhan) lanCuoi "
                +"FROM ("+SQL_TIEN+") h WHERE trangThai=N'Đã thanh toán' "
                +(nam==null?"":"AND ngayGhiNhan>=? AND ngayGhiNhan<? ")
                +"GROUP BY maKH ORDER BY tongChiTieu DESC,maKH";
        try(PreparedStatement ps=ConnectDB.getConnection().prepareStatement(sql)) {
            if(nam!=null) { ps.setDate(1,java.sql.Date.valueOf(LocalDate.of(nam,1,1))); ps.setDate(2,java.sql.Date.valueOf(LocalDate.of(nam+1,1,1))); }
            try(ResultSet rs=ps.executeQuery()) {
                while(rs.next()) ds.add(new Object[]{rs.getString(1),rs.getString(2),rs.getLong(3),rs.getDouble(4),rs.getTimestamp(5).toLocalDateTime()});
            }
        } catch(SQLException e) { throw new IllegalStateException("Không thống kê được khách hàng.",e); }
        return ds;
    }

    private Map<Integer,Double> thongKe(String ky,LocalDate from,LocalDate to) {
        Map<Integer,Double> ds=new TreeMap<>();
        String sql="SELECT "+ky+"(ngayGhiNhan) ky,SUM(tongTien) tong FROM ("+SQL_TIEN+") h WHERE trangThai=N'Đã thanh toán' "
                +(from==null ? "" : "AND ngayGhiNhan>=? AND ngayGhiNhan<? ")+"GROUP BY "+ky+"(ngayGhiNhan) ORDER BY ky";
        try (PreparedStatement ps=ConnectDB.getConnection().prepareStatement(sql)) {
            if (from!=null) { ps.setDate(1,java.sql.Date.valueOf(from)); ps.setDate(2,java.sql.Date.valueOf(to)); }
            try (ResultSet rs=ps.executeQuery()) { while(rs.next()) ds.put(rs.getInt(1),rs.getDouble(2)); }
        } catch(SQLException e) { throw new IllegalStateException("Không tải được doanh thu.",e); }
        return ds;
    }
}
