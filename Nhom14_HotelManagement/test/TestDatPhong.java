package test;

import java.sql.*;
import java.time.LocalDateTime;
import DAO.PhieuDatPhong_DAO;
import DAO.QuanLyDatPhong_DAO;
import connectDB.ConnectDB;

/** Chay tren database test rieng, khong chay tren du lieu su dung that. */
public class TestDatPhong {
    static Connection con;
    private static int soCa;

    public static void main(String[] args) throws Exception {
        con = ConnectDB.getConnection();
        if (!con.getCatalog().toLowerCase().contains("test"))
            throw new IllegalStateException("Chi chay test tren database co chu Test trong ten.");
        PhieuDatPhong_DAO dao = new PhieuDatPhong_DAO();
        QuanLyDatPhong_DAO phongDAO = new QuanLyDatPhong_DAO();
        try {
            for (int i = 1; i <= 4; i++) taoDuLieu(i);
            LocalDateTime from = LocalDateTime.now();
            LocalDateTime to = from.plusHours(2);
            check(!phongDAO.kiemTraPhongRanh("P990001", from, to), "Phieu cho nhan giu lich phong");
            check("DP990001".equals(dao.getMaPhieuCuaPhong("P990001",from,to)), "Mo dung phieu theo phong va khoang gio");
            check(dao.huyPhieuDatPhong("DP990001"), "Huy phieu cho nhan");
            check(phongDAO.kiemTraPhongRanh("P990001", from, to), "Huy xong khong con giu lich");
            check(dao.getMaPhieuCuaPhong("P990001",from,to)==null, "Khong mo phieu da huy tu so do phong");
            check(!dao.huyPhieuDatPhong("DP990001"), "Khong huy lan hai");
            check(!dao.nhanPhong("DP990001"), "Khong nhan phieu da huy");

            exec("INSERT ChiTietPhieuDatDichVu(maDatPhong,maPhong,maDV,soLuong,gia,ngayDat) "
                    + "SELECT 'DP990002','P990002',MIN(maDV),2,15000,GETDATE() FROM DichVu");
            check(dao.nhanPhong("DP990002"), "Nhan phong: " + dao.getThongBaoLoi());
            check(count("SELECT COUNT(*) FROM HoaDon WHERE maDatPhong='DP990002'") == 1, "Tao dung mot hoa don");
            check(count("SELECT COUNT(*) FROM ChiTietHoaDonPhong ct JOIN HoaDon h ON h.maHoaDon=ct.maHoaDon WHERE h.maDatPhong='DP990002'") == 1, "Tao chi tiet tien phong");
            check(count("SELECT COUNT(*) FROM ChiTietHoaDonDichVu ct JOIN HoaDon h ON h.maHoaDon=ct.maHD WHERE h.maDatPhong='DP990002' AND soLuong=2") == 1, "Chuyen dich vu dat truoc sang hoa don");
            check(!dao.nhanPhong("DP990002"), "Khong nhan hai lan");
            check(!dao.huyPhieuDatPhong("DP990002"), "Khong huy khi da nhan");
            check(count("SELECT COUNT(*) FROM Phong WHERE maPhong='P990002' AND maTrangThai='TT002'") == 1, "Dong bo trang thai phong");

            exec("UPDATE ChiTietPhieuDatPhong SET ngayNhanPhong=DATEADD(day,2,GETDATE()), ngayTraPhong=DATEADD(day,3,GETDATE()) WHERE maDatPhong='DP990003'");
            check(!dao.nhanPhong("DP990003"), "Khong nhan truoc khoang da dat");
            check(count("SELECT COUNT(*) FROM PhieuDatPhong WHERE maDatPhong='DP990003' AND maTrangThai='TTP001'") == 1, "Rollback trang thai khi nhan that bai");
            check(count("SELECT COUNT(*) FROM HoaDon WHERE maDatPhong='DP990003'") == 0, "Khong de lai hoa don khi nhan that bai");
            exec("UPDATE Phong SET hoatDong=0 WHERE maPhong='P990004'");
            check(!dao.nhanPhong("DP990004"), "Khong nhan phong ngung hoat dong");
            check(con.getAutoCommit(), "Khoi phuc autoCommit");
            check(!phongDAO.kiemTraPhongRanh("P990001", to, from), "Tu choi khoang ngay nguoc");
            System.out.println("PASS TestDatPhong: " + soCa + " ca");
        } finally {
            donDuLieu();
            ConnectDB.disconnect();
        }
    }

    static void taoDuLieu(int i) throws SQLException {
        String phong = "P99000" + i, phieu = "DP99000" + i;
        exec("INSERT Phong(maPhong,soPhong,maLoaiPhong,maTrangThai,tang,hoatDong) "
                + "SELECT '" + phong + "','9900" + i + "',MIN(maLoaiPhong),'TT001',99,1 FROM LoaiPhong");
        exec("INSERT PhieuDatPhong(maDatPhong,maKH,maNV,ngayXuatPhieu,maTrangThai) "
                + "SELECT '" + phieu + "',(SELECT MIN(maKH) FROM KhachHang),(SELECT MIN(maNV) FROM NhanVien),GETDATE(),'TTP001'");
        exec("INSERT ChiTietPhieuDatPhong(maDatPhong,maPhong,ngayNhanPhong,ngayTraPhong) VALUES ('" + phieu + "','" + phong
                + "',DATEADD(hour,-1,GETDATE()),DATEADD(hour,23,GETDATE()))");
    }

    static void donDuLieu() throws SQLException {
        for (int i = 1; i <= 4; i++) {
            String phieu = "DP99000" + i, phong = "P99000" + i;
            exec("DELETE FROM ChiTietHoaDonDichVu WHERE maHD IN (SELECT maHoaDon FROM HoaDon WHERE maDatPhong='" + phieu + "')");
            exec("DELETE FROM ChiTietHoaDonPhong WHERE maHoaDon IN (SELECT maHoaDon FROM HoaDon WHERE maDatPhong='" + phieu + "')");
            exec("DELETE FROM HoaDon WHERE maDatPhong='" + phieu + "'");
            exec("DELETE FROM ChiTietPhieuDatDichVu WHERE maDatPhong='" + phieu + "'");
            exec("DELETE FROM ChiTietPhieuDatPhong WHERE maDatPhong='" + phieu + "'");
            exec("DELETE FROM PhieuDatPhong WHERE maDatPhong='" + phieu + "'");
            exec("DELETE FROM Phong WHERE maPhong='" + phong + "'");
        }
    }

    static void exec(String sql) throws SQLException {
        try (Statement st = con.createStatement()) { st.executeUpdate(sql); }
    }
    static int count(String sql) throws SQLException {
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) { rs.next(); return rs.getInt(1); }
    }
    private static void check(boolean dung, String message) {
        if (!dung) throw new AssertionError(message);
        soCa++;
    }
}
