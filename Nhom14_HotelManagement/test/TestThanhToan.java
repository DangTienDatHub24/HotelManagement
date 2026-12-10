package test;

import java.sql.*;
import java.time.LocalDateTime;
import DAO.*;
import connectDB.ConnectDB;
import entity.ThongTinHoaDon;

public class TestThanhToan {
    private static int soCa;
    public static void main(String[] args) throws Exception {
        Connection con=ConnectDB.getConnection();
        if(!con.getCatalog().toLowerCase().contains("test")) throw new IllegalStateException("Chi dung database Test.");
        TestDatPhong.con=con;
        HoaDon_DAO dao=new HoaDon_DAO();
        try {
            TestDatPhong.taoDuLieu(1); TestDatPhong.taoDuLieu(2);
            check(new PhieuDatPhong_DAO().nhanPhong("DP990001"),"Nhan phong de tao hoa don");
            String maHD;
            try(Statement st=con.createStatement();ResultSet rs=st.executeQuery("SELECT maHoaDon FROM HoaDon WHERE maDatPhong='DP990001'")) { rs.next(); maHD=rs.getString(1); }
            String id="'"+maHD+"'";
            TestDatPhong.exec("UPDATE ChiTietHoaDonPhong SET donGia=100000,thoiGianNhan='20261210 14:00',thoiGianTra='20261212 12:00',phuThu=0 WHERE maHoaDon="+id);
            TestDatPhong.exec("INSERT ChiTietHoaDonPhong(maHoaDon,maPhong,soLuong,thoiGianNhan,thoiGianTra,donGia,phuThu) VALUES("+id+",'P990002',1,'20261210 14:00','20261212 12:00',200000,0)");
            TestDatPhong.exec("DELETE FROM ChiTietPhieuDatPhong WHERE maDatPhong='DP990002'");
            TestDatPhong.exec("INSERT ChiTietPhieuDatPhong(maDatPhong,maPhong,ngayNhanPhong,ngayTraPhong) VALUES('DP990001','P990002','20261210 14:00','20261212 12:00')");
            TestDatPhong.exec("INSERT ChiTietHoaDonDichVu(maHD,maPhong,maDV,soLuong,gia,ngayDat) SELECT "+id+",'P990001',MIN(maDV),2,30000,GETDATE() FROM DichVu");
            TestDatPhong.exec("INSERT ChiTietHoaDonDichVu(maHD,maPhong,maDV,soLuong,gia,ngayDat) SELECT "+id+",'P990002',MAX(maDV),3,20000,GETDATE() FROM DichVu");
            ThongTinHoaDon tt=dao.getThongTinHoaDon(maHD);
            check(tt.getTienPhong()==600000,"Tinh 2 dem cho 2 phong");
            check(tt.getTienDichVu()==120000,"Tinh so luong nhan don gia dich vu");
            check(tt.getTongTien()==792000,"Tong tien va thue khong nhan dong do JOIN");
            double truoc=dao.thongKeTheoNgay(12,2026).get(12);
            LocalDateTime henTra=LocalDateTime.of(2026,12,12,12,0);
            check(HoaDon_DAO.tinhPhuThu(henTra,henTra,100000,1)==0,"Dung 12h khong phu thu");
            check(HoaDon_DAO.tinhPhuThu(henTra,henTra.plusHours(3),100000,1)==30000,"Dung 15h phu thu 30%");
            check(HoaDon_DAO.tinhPhuThu(henTra,henTra.plusHours(3).plusMinutes(1),100000,1)==50000,"Sau 15h phu thu 50%");
            check(HoaDon_DAO.tinhPhuThu(henTra,henTra.plusHours(6),100000,1)==50000,"Dung 18h phu thu 50%");
            check(HoaDon_DAO.tinhPhuThu(henTra,henTra.plusHours(6).plusMinutes(1),100000,1)==100000,"Sau 18h phu thu 100%");
            check(HoaDon_DAO.tinhPhuThu(henTra,henTra.plusDays(2).plusHours(3),100000,1)==230000,"Tra tre nhieu ngay");
            LocalDateTime gioTra=henTra.plusHours(3);
            tt=dao.xemTruocThanhToan(maHD,gioTra);
            check(tt.getPhuThu()==90000 && tt.getTongTien()==891000,"Xem truoc co phu thu va thue");
            check(!dao.thanhToan(maHD,gioTra,1),"Chan so tien xac nhan cu");
            check(TestDatPhong.count("SELECT COUNT(*) FROM PhieuDatPhong WHERE maDatPhong='DP990001' AND maTrangThai='TTP002'")==1,"Rollback trang thai khi sai so tien");
            check(dao.getThongTinHoaDon(maHD).getPhuThu()==0,"Rollback phu thu khi that bai");
            check(!dao.thanhToan(maHD,LocalDateTime.of(2026,12,9,12,0),tt.getTongTien()),"Chan tra truoc gio nhan");
            check(dao.thanhToan(maHD,gioTra,tt.getTongTien()),"Thanh toan thanh cong: "+dao.getThongBaoLoi());
            check(TestDatPhong.count("SELECT COUNT(*) FROM PhieuDatPhong WHERE maDatPhong='DP990001' AND maTrangThai='TTP004'")==1,"Phi eu da thanh toan");
            check(TestDatPhong.count("SELECT COUNT(*) FROM Phong WHERE maPhong IN ('P990001','P990002') AND maTrangThai='TT003'")==2,"Cac phong cho don dep");
            check(!dao.thanhToan(maHD,gioTra,tt.getTongTien()),"Khong thanh toan hai lan");
            check(dao.getChiTietPhong(maHD).get(0)[6]!=null,"Luu gio tra thuc te");
            check(Math.abs(dao.thongKeTheoNgay(12,2026).get(12)-truoc-891000)<0.01,"Doanh thu ghi nhan dung ngay thanh toan");
            check(dao.thongKeTheoNgay(2,2024).size()==29,"Thang 2 nam nhuan co 29 ngay");
            check(dao.thongKeTheoNgay(2,2025).size()==28,"Thang 2 thuong co 28 ngay");
            check(dao.timHoaDon(maHD,"Đã thanh toán").size()==1,"Tim hoa don da thanh toan");
            check("Chờ dọn dẹp".equals(new QuanLyDatPhong_DAO().getTrangThaiPhongTheoKhoang(gioTra,gioTra.plusHours(1),"P990001")),"Hien thi phong cho don dep");
            check(new QuanLyPhong_DAO().donPhongXong("P990001"),"Xac nhan don phong xong");
            check(!new QuanLyPhong_DAO().donPhongXong("P990001"),"Khong don lai phong da san sang");
            check("Sẵn sàng".equals(new QuanLyDatPhong_DAO().getTrangThaiPhongTheoKhoang(gioTra,gioTra.plusHours(1),"P990001")),"Phong san sang sau khi don");
            check(con.getAutoCommit(),"Khoi phuc autoCommit");
            System.out.println("PASS TestThanhToan: "+soCa+" ca");
        } finally { TestDatPhong.donDuLieu(); ConnectDB.disconnect(); }
    }
    private static void check(boolean dung,String message) { if(!dung) throw new AssertionError(message); soCa++; }
}
