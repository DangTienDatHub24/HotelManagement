package test;

import java.sql.*;
import DAO.DatDichVu_DAO;
import DAO.PhieuDatPhong_DAO;
import connectDB.ConnectDB;

public class TestDatDichVu {
    private static int soCa;
    public static void main(String[] args) throws Exception {
        Connection con = ConnectDB.getConnection();
        if (!con.getCatalog().toLowerCase().contains("test")) throw new IllegalStateException("Chi dung database Test.");
        TestDatPhong.con = con;
        DatDichVu_DAO dao = new DatDichVu_DAO();
        try {
            TestDatPhong.taoDuLieu(1); TestDatPhong.taoDuLieu(2);
            String maDV;
            try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery("SELECT MIN(maDV) FROM DichVu")) { rs.next(); maDV=rs.getString(1); }
            check(!dao.themDichVu("DP990001", "P990001", maDV, 0), "Chan so luong 0");
            check(!dao.themDichVu("DP990001", "P990001", maDV, 1001), "Chan so luong vuot gioi han");
            check(!dao.themDichVu("DP990001", "P990002", maDV, 1), "Chan phong thuoc phieu khac");
            check(dao.themDichVu("DP990001", "P990001", maDV, 2), "Them dich vu dat truoc");
            check(dao.themDichVu("DP990001", "P990001", maDV, 3), "Cong so luong khi chon lai");
            check(dao.getDichVuCuaPhieu("DP990001").size()==1 && dao.getDichVuCuaPhieu("DP990001").get(0).getSoLuong()==5, "Khong tao dong trung");
            check(dao.xoaDichVu("DP990001", "P990001", maDV), "Xoa dich vu vua dat");
            check(dao.themDichVu("DP990001", "P990001", maDV, 1), "Them lai dich vu");
            TestDatPhong.exec("UPDATE ChiTietPhieuDatDichVu SET ngayDat=DATEADD(minute,-3,GETDATE()) WHERE maDatPhong='DP990001'");
            check(!dao.xoaDichVu("DP990001", "P990001", maDV), "Chan xoa sau 2 phut");
            check(new PhieuDatPhong_DAO().nhanPhong("DP990001"), "Nhan phong co dich vu");
            check(dao.getDichVuCuaPhieu("DP990001").size()==1, "Chi hien mot nguon dich vu sau khi nhan");
            check(dao.themDichVu("DP990001", "P990001", maDV, 2), "Them vao hoa don dang o");
            check(dao.getDichVuCuaPhieu("DP990001").get(0).getSoLuong()==3, "Cong dung so luong tren hoa don");
            check(!dao.themDichVu("DP990001", "P990001", maDV, 1000), "Tong so luong khong qua 1000");
            check(dao.getDichVuCuaPhieu("DP990001").get(0).getSoLuong()==3, "Rollback khi tong so luong vuot gioi han");
            new PhieuDatPhong_DAO().huyPhieuDatPhong("DP990002");
            check(!dao.themDichVu("DP990002", "P990002", maDV, 1), "Khong them vao phieu da huy");
            TestDatPhong.exec("UPDATE HoaDon SET trangThai=N'Đã thanh toán' WHERE maDatPhong='DP990001'");
            check(!dao.themDichVu("DP990001", "P990001", maDV, 1), "Khong sua hoa don da thanh toan");
            check(con.getAutoCommit(), "Khoi phuc autoCommit");
            System.out.println("PASS TestDatDichVu: " + soCa + " ca");
        } finally { TestDatPhong.donDuLieu(); ConnectDB.disconnect(); }
    }
    private static void check(boolean dung, String message) { if (!dung) throw new AssertionError(message); soCa++; }
}
