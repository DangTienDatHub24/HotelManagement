package test;

import java.awt.*;
import javax.swing.*;
import DAO.*;
import entity.*;
import gui.*;
import connectDB.ConnectDB;

public class TestTimKiem {
    private static int soCa;
    public static void main(String[] args) throws Exception {
        if(!ConnectDB.getConnection().getCatalog().toLowerCase().contains("test")) throw new IllegalStateException("Chi dung database Test.");
        try {
            QuanLyKhachHang_DAO khDAO=new QuanLyKhachHang_DAO();
            KhachHang k=khDAO.getAll().get(0);
            check(khDAO.search(k.getMaKH()).stream().anyMatch(x -> x.getMaKH().equals(k.getMaKH())),"Tim khach theo ma");
            check(khDAO.search(k.getSoCCCD()).stream().anyMatch(x -> x.getMaKH().equals(k.getMaKH())),"Tim khach theo CCCD");
            check(khDAO.search(k.getSoDienThoai()).stream().anyMatch(x -> x.getMaKH().equals(k.getMaKH())),"Tim khach theo so dien thoai");
            check(khDAO.search("' OR 1=1 --").isEmpty(),"Truyen tu khoa bang PreparedStatement");
            check(!ConnectDB.getConnection().isClosed(),"Tim kiem khong dong connection dung chung");
            QuanLyNhanVien_DAO nvDAO=new QuanLyNhanVien_DAO();
            int tatCa=nvDAO.timKiem("",null).size();
            check(tatCa>0,"Tim tat ca nhan vien");
            check(tatCa==nvDAO.timKiem("",true).size()+nvDAO.timKiem("",false).size(),"Loc trang thai dung so luong");
            check(nvDAO.timKiem("",true).stream().allMatch(NhanVien::isTrangThai),"Chi hien nhan vien dang lam");
            check(nvDAO.timKiem("",false).stream().noneMatch(NhanVien::isTrangThai),"Chi hien nhan vien da nghi");
            check(nvDAO.timKiem("' OR 1=1 --",null).isEmpty(),"Tu khoa nhan vien khong bien thanh SQL");
            check(nvDAO.timKiem("",null).stream().allMatch(n -> n.getMatKhau().isEmpty()),"Khong nap mat khau trong ket qua tim kiem");
            SwingUtilities.invokeAndWait(() -> {
                timKiemKhachHang kh=new timKiemKhachHang(); JTable t=timBang(kh);
                check(t!=null && t.getRowCount()>0,"Panel khach hang hien du lieu");
                check(!t.getModel().isCellEditable(0,0),"Ket qua chi doc");
                JTextField txt=timOText(kh); txt.setText(k.getMaKH()); txt.postActionEvent();
                check(t.getRowCount()>0 && t.getValueAt(0,0).toString().contains(k.getMaKH()),"Enter goi tim kiem tren giao dien");
                timKiemNhanVien nv=new timKiemNhanVien(); check(timBang(nv).getRowCount()==tatCa,"Panel nhan vien hien du du lieu");
            });
            System.out.println("PASS TestTimKiem: "+soCa+" ca");
        } finally { ConnectDB.disconnect(); }
    }
    private static JTable timBang(Container root) {
        for(Component c:root.getComponents()) { if(c instanceof JTable) return (JTable)c; if(c instanceof Container) { JTable t=timBang((Container)c); if(t!=null) return t; } } return null;
    }
    private static JTextField timOText(Container root) {
        for(Component c:root.getComponents()) { if(c instanceof JTextField) return (JTextField)c; if(c instanceof Container) { JTextField t=timOText((Container)c); if(t!=null) return t; } } return null;
    }
    private static void check(boolean dung,String message) { if(!dung) throw new AssertionError(message); soCa++; }
}
