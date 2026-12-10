package test;

import java.sql.*;
import DAO.Login_DAO;
import connectDB.ConnectDB;

public class TestTaiKhoan {
    private static int soCa;
    public static void main(String[] args) throws Exception {
        Connection con=ConnectDB.getConnection();
        if(!con.getCatalog().toLowerCase().contains("test")) throw new IllegalStateException("Chi dung database Test.");
        Login_DAO dao=new Login_DAO();
        try(Statement st=con.createStatement()) {
            st.executeUpdate("INSERT NhanVien(maNV,hoTen,ngaySinh,gioiTinh,soDienThoai,soCCCD,maChucVu,tenDangNhap,matKhau,diaChi,queQuan,luong,trangThai) "
                    + "SELECT TOP 1 'NV990001',N'Nhân viên kiểm thử',ngaySinh,gioiTinh,'0900000000','990000000001',maChucVu,'test_hotel_990001','Test12345',diaChi,queQuan,0,1 FROM NhanVien ORDER BY maNV");
            check(dao.checkNhanVien("test_hotel_990001","Test12345")!=null,"Dang nhap dung mat khau");
            check(dao.checkNhanVien("test_hotel_990001","sai")==null,"Tu choi sai mat khau");
            check(dao.getTaiKhoan("NV990001")!=null,"Doc thong tin tai khoan");
            check(dao.getTaiKhoan("NV990001").getMatKhau().isEmpty(),"Khong tra mat khau trong thong tin tai khoan");
            check(!dao.doiMatKhau("NV990001","sai","New12345"),"Can dung mat khau cu");
            check(!dao.doiMatKhau("NV990001","Test12345","abc"),"Chan mat khau qua ngan");
            check(!dao.doiMatKhau("NV990001","Test12345","Test12345"),"Mat khau moi phai khac mat khau cu");
            check(!dao.doiMatKhau("NV990001","Test12345"," New12345"),"Chan khoang trang dau");
            check(dao.doiMatKhau("NV990001","Test12345","New12345"),"Doi mat khau thanh cong");
            check(dao.checkNhanVien("test_hotel_990001","Test12345")==null,"Mat khau cu khong dang nhap duoc");
            check(dao.checkNhanVien("test_hotel_990001","New12345")!=null,"Mat khau moi dang nhap duoc");
            st.executeUpdate("UPDATE NhanVien SET trangThai=0 WHERE maNV='NV990001'");
            check(dao.checkNhanVien("test_hotel_990001","New12345")==null,"Tai khoan ngung hoat dong khong dang nhap duoc");
            check(!dao.doiMatKhau("NV990001","New12345","Other12345"),"Khong doi mat khau khi da ngung hoat dong");
            System.out.println("PASS TestTaiKhoan: "+soCa+" ca");
        } finally {
            try(PreparedStatement ps=con.prepareStatement("DELETE NhanVien WHERE maNV='NV990001'")) { ps.executeUpdate(); }
            ConnectDB.disconnect();
        }
    }
    private static void check(boolean dung,String message) { if(!dung) throw new AssertionError(message); soCa++; }
}
