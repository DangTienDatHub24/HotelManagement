package test;

import java.sql.*;
import java.time.*;
import java.util.*;
import DAO.*;
import entity.*;
import connectDB.ConnectDB;

public class TestTaoDatPhong {
    private static int soCa;
    private static List<String> phieuMoi=new ArrayList<>();
    public static void main(String[] args) throws Exception {
        Connection con=ConnectDB.getConnection();
        if(!con.getCatalog().toLowerCase().contains("test")) throw new IllegalStateException("Chi dung database Test.");
        TestDatPhong.con=con; DatPhong_DAO dao=new DatPhong_DAO(); PhieuDatPhong_DAO phieuDAO=new PhieuDatPhong_DAO();
        try {
            TestDatPhong.exec("INSERT LoaiPhong VALUES('LP990001',N'Loại kiểm thử',N'Dữ liệu thử',100000)");
            for(int i=1;i<=4;i++) { TestDatPhong.taoDuLieu(i); phieuDAO.huyPhieuDatPhong("DP99000"+i); }
            TestDatPhong.exec("UPDATE Phong SET maLoaiPhong='LP990001' WHERE maPhong IN('P990001','P990002','P990003','P990004')");
            KhachHang kh=new QuanLyKhachHang_DAO().getAll().get(0); String maNV;
            try(Statement st=con.createStatement();ResultSet rs=st.executeQuery("SELECT MIN(maNV) FROM NhanVien WHERE trangThai=1")) { rs.next(); maNV=rs.getString(1); }
            LocalDateTime from=LocalDate.now().plusDays(2).atTime(14,0),to=from.plusDays(1).withHour(12);
            List<ChiTietPhieuDatPhong> ds=phong("P990001",from,to);
            check(dao.taoPhieu(kh,maNV,Collections.emptyList(),null,false,0)==null,"Chan phieu khong co phong");
            check(dao.getTienCocDuKien(ds)==70000,"Bao gia coc 70% tien phong");
            check(dao.taoPhieu(kh,maNV,ds,null,false,1)==null,"Chan so tien coc khong khop bao gia");
            String ma=dao.taoPhieu(kh,maNV,ds,null,false,70000); themMa(ma); check(ma!=null,"Luu dat truoc: "+dao.getThongBaoLoi());
            check(TestDatPhong.count("SELECT COUNT(*) FROM HoaDon WHERE maDatPhong='"+ma+"'")==0,"Dat truoc chua lap hoa don");
            check(phieuDAO.getAllPhieuDatPhong().stream().anyMatch(p -> ma.equals(p.getMaDatPhong()) && p.getTienCoc()==70000),"Luu va doc tien coc");
            check(dao.taoPhieu(kh,maNV,ds,null,false,70000)==null,"Chan hai phieu trung lich");
            check(!phieuDAO.huyPhieuDatPhong(ma),"Can xac nhan hoan coc khi huy");
            check(phieuDAO.huyPhieuDatPhong(ma,true),"Huy sau khi xac nhan da hoan coc");
            check(TestDatPhong.count("SELECT COUNT(*) FROM PhieuDatPhong WHERE maDatPhong='"+ma+"' AND daHoanCoc=1")==1,"Ghi nhan da hoan coc");
            String ma2=dao.taoPhieu(kh,maNV,ds,null,false,70000); themMa(ma2); check(ma2!=null,"Dat lai lich vua huy");
            TestDatPhong.exec("UPDATE LoaiPhong SET giaPhong=200000 WHERE maLoaiPhong='LP990001'");
            try(PreparedStatement ps=con.prepareStatement("UPDATE ChiTietPhieuDatPhong SET ngayNhanPhong=?,ngayTraPhong=? WHERE maDatPhong=?")) {
                ps.setTimestamp(1,Timestamp.valueOf(LocalDate.now().atStartOfDay())); ps.setTimestamp(2,Timestamp.valueOf(LocalDate.now().plusDays(1).atStartOfDay())); ps.setString(3,ma2); ps.executeUpdate();
            }
            check(phieuDAO.nhanPhong(ma2),"Nhan phong sau khi doi gia niem yet");
            HoaDon_DAO hdDAO=new HoaDon_DAO(); ThongTinHoaDon tt=hdDAO.timHoaDon(ma2,"").get(0);
            check(tt.getTienPhong()==100000,"Giu gia phong tai luc dat"); check(tt.getTienCoc()==70000 && tt.getConLai()==40000,"Tru coc khoi tien can thu, khong tru doanh thu");
            KhuyenMai_DAO kmDAO=new KhuyenMai_DAO(); LoaiKhuyenMai loai=new LoaiKhuyenMai(); loai.setMaLoaiKM("LKM001");
            check(kmDAO.luu(new KhuyenMai("KM990001","Ma kiem thu",loai,100,LocalDate.now().minusDays(1),LocalDate.now().plusDays(1)),true),"Tao ma de kiem tra tien coc du");
            check(kmDAO.apDung(tt.getHoaDon().getMaHoaDon(),"KM990001"),"Ap dung ma giam 100%");
            tt=hdDAO.getThongTinHoaDon(tt.getHoaDon().getMaHoaDon()); check(tt.getConLai()==-70000,"Hien thi dung tien can hoan lai");
            LocalDateTime now=LocalDateTime.now(); ThongTinHoaDon duKien=hdDAO.xemTruocThanhToan(tt.getHoaDon().getMaHoaDon(),now);
            check(hdDAO.thanhToan(tt.getHoaDon().getMaHoaDon(),now,duKien.getTongTien()),"Hoan tat hoa don sau khi xac nhan hoan tien du");

            List<ChiTietPhieuDatPhong> ngay=phong("P990003",LocalDateTime.now().minusMinutes(1),LocalDateTime.now().plusDays(1));
            String maDV; try(Statement st=con.createStatement();ResultSet rs=st.executeQuery("SELECT MIN(maDV) FROM DichVu")) { rs.next(); maDV=rs.getString(1); }
            DichVu dv=new DichVu(); dv.setMaDV(maDV); Phong p=new Phong(); p.setMaPhong("P990003");
            String ma3=dao.taoPhieu(kh,maNV,ngay,Arrays.asList(new ChitietPhieuDatDichVu(null,dv,p,2,0,now)),true,0); themMa(ma3);
            check(ma3!=null,"Dat va nhan ngay trong mot transaction: "+dao.getThongBaoLoi());
            check(new DatDichVu_DAO().getDichVuCuaPhieu(ma3).get(0).getSoLuong()==2,"Luu du dich vu khi nhan ngay");

            KhachHang moi=new KhachHang("", "Khach rollback",LocalDate.of(1990,1,1),"Nam","990000000099","0900000099","Viet Nam",null,"Dia chi thu","Que quan thu");
            DichVu sai=new DichVu(); sai.setMaDV("DV999999"); p=new Phong(); p.setMaPhong("P990004");
            int soPhieu=TestDatPhong.count("SELECT COUNT(*) FROM PhieuDatPhong");
            check(dao.taoPhieu(moi,maNV,phong("P990004",now.minusMinutes(1),now.plusDays(1)),Arrays.asList(new ChitietPhieuDatDichVu(null,sai,p,1,0,now)),true,0)==null,"Loi dich vu phai rollback");
            check(TestDatPhong.count("SELECT COUNT(*) FROM KhachHang WHERE soCCCD='990000000099'")==0,"Khong de lai khach moi khi loi");
            check(TestDatPhong.count("SELECT COUNT(*) FROM PhieuDatPhong")==soPhieu,"Khong de lai phieu va chi tiet mot phan");
            check(con.getAutoCommit(),"Khoi phuc autoCommit");
            System.out.println("PASS TestTaoDatPhong: "+soCa+" ca");
        } finally {
            for(String ma:phieuMoi) {
                TestDatPhong.exec("DELETE HoaDon_KhuyenMai WHERE maHoaDon IN(SELECT maHoaDon FROM HoaDon WHERE maDatPhong='"+ma+"')");
                TestDatPhong.exec("DELETE ChiTietHoaDonDichVu WHERE maHD IN(SELECT maHoaDon FROM HoaDon WHERE maDatPhong='"+ma+"')");
                TestDatPhong.exec("DELETE ChiTietHoaDonPhong WHERE maHoaDon IN(SELECT maHoaDon FROM HoaDon WHERE maDatPhong='"+ma+"')");
                TestDatPhong.exec("DELETE HoaDon WHERE maDatPhong='"+ma+"'");
                TestDatPhong.exec("DELETE ChiTietPhieuDatDichVu WHERE maDatPhong='"+ma+"'");
                TestDatPhong.exec("DELETE ChiTietPhieuDatPhong WHERE maDatPhong='"+ma+"'"); TestDatPhong.exec("DELETE PhieuDatPhong WHERE maDatPhong='"+ma+"'");
            }
            TestDatPhong.donDuLieu(); TestDatPhong.exec("DELETE KhuyenMai WHERE maKM='KM990001'"); TestDatPhong.exec("DELETE LoaiPhong WHERE maLoaiPhong='LP990001'"); ConnectDB.disconnect();
        }
    }
    private static List<ChiTietPhieuDatPhong> phong(String ma,LocalDateTime from,LocalDateTime to) {
        Phong p=new Phong(); p.setMaPhong(ma); return Arrays.asList(new ChiTietPhieuDatPhong(null,p,from,to));
    }
    private static void themMa(String ma) { if(ma!=null) phieuMoi.add(ma); }
    private static void check(boolean dung,String message) { if(!dung) throw new AssertionError(message); soCa++; }
}
