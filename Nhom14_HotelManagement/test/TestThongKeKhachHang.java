package test;

import java.sql.*;
import java.time.*;
import DAO.*;
import connectDB.ConnectDB;
import entity.ThongTinHoaDon;

public class TestThongKeKhachHang {
    private static int soCa;
    public static void main(String[] args) throws Exception {
        Connection con=ConnectDB.getConnection();
        if(!con.getCatalog().toLowerCase().contains("test")) throw new IllegalStateException("Chi dung database Test.");
        TestDatPhong.con=con; HoaDon_DAO dao=new HoaDon_DAO(); int nam=LocalDate.now().getYear();
        try {
            TestDatPhong.exec("INSERT KhachHang(maKH,hoTen,ngaySinh,gioiTinh,soCCCD,soDienThoai,quocTich,email,diaChi,queQuan) "
                    +"SELECT TOP 1 'KH990001',N'Khách kiểm thử',ngaySinh,gioiTinh,'990000000001','0900000000',quocTich,NULL,diaChi,queQuan FROM KhachHang ORDER BY maKH");
            TestDatPhong.taoDuLieu(1); TestDatPhong.exec("UPDATE PhieuDatPhong SET maKH='KH990001' WHERE maDatPhong='DP990001'");
            check(new PhieuDatPhong_DAO().nhanPhong("DP990001"),"Nhan phong");
            check(dao.thongKeKhachHang(nam).stream().noneMatch(row -> "KH990001".equals(row[0])),"Khong tinh hoa don chua thanh toan");
            String maHD;
            try(Statement st=con.createStatement();ResultSet rs=st.executeQuery("SELECT maHoaDon FROM HoaDon WHERE maDatPhong='DP990001'")) { rs.next(); maHD=rs.getString(1); }
            LocalDateTime henTra=LocalDate.now().atTime(12,0);
            try(PreparedStatement ps=con.prepareStatement("UPDATE ChiTietHoaDonPhong SET donGia=100000,thoiGianNhan=?,thoiGianTra=?,phuThu=0 WHERE maHoaDon=?")) {
                ps.setTimestamp(1,Timestamp.valueOf(henTra.minusDays(1).withHour(14))); ps.setTimestamp(2,Timestamp.valueOf(henTra)); ps.setString(3,maHD); ps.executeUpdate();
            }
            ThongTinHoaDon tt=dao.xemTruocThanhToan(maHD,henTra); check(dao.thanhToan(maHD,henTra,tt.getTongTien()),"Thanh toan");
            Object[] kh=dao.thongKeKhachHang(nam).stream().filter(row -> "KH990001".equals(row[0])).findFirst().orElseThrow();
            check((long)kh[2]==1,"Dem dung so hoa don"); check((double)kh[3]==110000,"Tong chi tieu gom thue");
            check(dao.thongKeKhachHang(nam-1).stream().noneMatch(row -> "KH990001".equals(row[0])),"Loc dung nam thanh toan");
            double tongKH=dao.thongKeKhachHang(nam).stream().mapToDouble(row -> (double)row[3]).sum();
            double doanhThu=dao.thongKeTheoThang(nam).values().stream().mapToDouble(Double::doubleValue).sum();
            check(Math.abs(tongKH-doanhThu)<0.01,"Tong chi tieu khop doanh thu");
            check(dao.thongKeKhachHang(null).stream().anyMatch(row -> "KH990001".equals(row[0])),"Thong ke tat ca nam");
            System.out.println("PASS TestThongKeKhachHang: "+soCa+" ca");
        } finally {
            TestDatPhong.donDuLieu(); TestDatPhong.exec("DELETE KhachHang WHERE maKH='KH990001'"); ConnectDB.disconnect();
        }
    }
    private static void check(boolean dung,String message) { if(!dung) throw new AssertionError(message); soCa++; }
}
