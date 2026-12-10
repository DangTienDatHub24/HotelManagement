package test;

import java.sql.*;
import java.time.*;
import DAO.*;
import connectDB.ConnectDB;
import entity.*;

public class TestKhuyenMai {
    private static int soCa;
    public static void main(String[] args) throws Exception {
        Connection con=ConnectDB.getConnection();
        if(!con.getCatalog().toLowerCase().contains("test")) throw new IllegalStateException("Chi dung database Test.");
        TestDatPhong.con=con;
        KhuyenMai_DAO dao=new KhuyenMai_DAO(); HoaDon_DAO hdDAO=new HoaDon_DAO();
        try {
            KhuyenMai k=taoKM("KM990001","LKM001");
            k.setTenKM(" "); check(!dao.luu(k,true),"Chan ten trong"); k.setTenKM("Ma kiem thu");
            k.setGiaTri(101); check(!dao.luu(k,true),"Chan giam qua 100%"); k.setGiaTri(10);
            k.setNgayKetThuc(k.getNgayBatDau().minusDays(1)); check(!dao.luu(k,true),"Chan khoang ngay nguoc"); k.setNgayKetThuc(LocalDate.now().plusDays(20));
            check(dao.luu(k,true),"Them ma hop le"); check(!dao.luu(k,true),"Chan trung ma");
            check(dao.luu(k,false),"Sua ma chua su dung");
            check(dao.luu(taoKM("KM990002","LKM002"),true),"Them ma giam tien phong");
            check(dao.luu(taoKM("KM990003","LKM003"),true),"Them ma giam dich vu");
            KhuyenMai hetHan=taoKM("KM990004","LKM001"); hetHan.setNgayBatDau(LocalDate.now().minusDays(20)); hetHan.setNgayKetThuc(LocalDate.now().minusDays(1));
            check(dao.luu(hetHan,true),"Luu ma het han de tra cuu");
            TestDatPhong.taoDuLieu(1); check(new PhieuDatPhong_DAO().nhanPhong("DP990001"),"Nhan phong");
            String maHD;
            try(Statement st=con.createStatement();ResultSet rs=st.executeQuery("SELECT maHoaDon FROM HoaDon WHERE maDatPhong='DP990001'")) { rs.next(); maHD=rs.getString(1); }
            TestDatPhong.exec("UPDATE ChiTietHoaDonPhong SET donGia=100000,thoiGianNhan=DATEADD(day,-1,GETDATE()),thoiGianTra=GETDATE(),phuThu=0 WHERE maHoaDon='"+maHD+"'");
            TestDatPhong.exec("INSERT ChiTietHoaDonDichVu(maHD,maPhong,maDV,soLuong,gia,ngayDat) SELECT '"+maHD+"','P990001',MIN(maDV),2,30000,GETDATE() FROM DichVu");
            check(dao.apDung(maHD,"KM990001"),"Ap dung ma con han");
            check(hdDAO.getThongTinHoaDon(maHD).getTongTien()==158400,"Giam hoa don truoc thue");
            check(!dao.luu(k,false),"Khong sua ma da gan hoa don"); check(!dao.xoa(k.getMaKM()),"Khong xoa ma da su dung");
            check(!dao.apDung(maHD,"KM990004"),"Chan ma het han"); check("KM990001".equals(dao.getMaCuaHoaDon(maHD)),"Rollback khi ap dung ma loi");
            check(dao.apDung(maHD,"KM990002"),"Doi sang ma giam phong"); check(hdDAO.getThongTinHoaDon(maHD).getGiamGia()==10000,"Giam dung pham vi tien phong");
            check(dao.apDung(maHD,"KM990003"),"Doi sang ma giam dich vu"); check(hdDAO.getThongTinHoaDon(maHD).getGiamGia()==6000,"Giam dung pham vi dich vu");
            KhuyenMai coDinh=taoKM("KM990005","LKM001"); coDinh.setKieuGiam("SO_TIEN"); coDinh.setGiaTri(20000);
            check(dao.luu(coDinh,true),"Them ma giam so tien co dinh"); check(dao.apDung(maHD,"KM990005"),"Ap dung so tien co dinh");
            check(hdDAO.getThongTinHoaDon(maHD).getTongTien()==154000,"Giam 20000 VNĐ truoc thue");
            coDinh=taoKM("KM990006","LKM002"); coDinh.setKieuGiam("SO_TIEN"); coDinh.setGiaTri(200000);
            check(dao.luu(coDinh,true) && dao.apDung(maHD,"KM990006"),"Ma co dinh rieng tien phong");
            check(hdDAO.getThongTinHoaDon(maHD).getTongTien()==66000,"Khong giam vuot tien phong sang tien dich vu");
            coDinh=taoKM("KM990007","LKM003"); coDinh.setKieuGiam("SO_TIEN"); coDinh.setGiaTri(100000);
            check(dao.luu(coDinh,true) && dao.apDung(maHD,"KM990007"),"Ma co dinh rieng dich vu");
            check(hdDAO.getThongTinHoaDon(maHD).getTongTien()==110000,"Gioi han giam toi da tien dich vu");
            check("SO_TIEN".equals(dao.getDanhSach("KM05").get(0).getKieuGiam()),"Nhan dien ma 200000 dong trong script cu");
            check(dao.apDung(maHD,""),"Bo ma khuyen mai"); check(hdDAO.getThongTinHoaDon(maHD).getGiamGia()==0,"Bo ma tinh lai tien");
            check(dao.apDung(maHD,"KM990001"),"Ap dung lai ma");
            LocalDateTime now=LocalDateTime.now(); ThongTinHoaDon tt=hdDAO.xemTruocThanhToan(maHD,now);
            check(hdDAO.thanhToan(maHD,now,tt.getTongTien()),"Thanh toan hoa don co khuyen mai: "+hdDAO.getThongBaoLoi());
            check(!dao.apDung(maHD,""),"Khong doi ma sau thanh toan"); check(!dao.luu(k,false),"Khong sua lai tien hoa don cu");
            check(con.getAutoCommit(),"Khoi phuc autoCommit");
            System.out.println("PASS TestKhuyenMai: "+soCa+" ca");
        } finally {
            TestDatPhong.exec("DELETE HoaDon_KhuyenMai WHERE maHoaDon IN(SELECT maHoaDon FROM HoaDon WHERE maDatPhong='DP990001')");
            TestDatPhong.donDuLieu();
            for(int i=1;i<=7;i++) dao.xoa("KM99000"+i);
            ConnectDB.disconnect();
        }
    }
    private static KhuyenMai taoKM(String ma,String loai) {
        LoaiKhuyenMai l=new LoaiKhuyenMai(); l.setMaLoaiKM(loai);
        return new KhuyenMai(ma,"Ma kiem thu",l,10,LocalDate.now().minusDays(10),LocalDate.now().plusDays(20));
    }
    private static void check(boolean dung,String message) { if(!dung) throw new AssertionError(message); soCa++; }
}
