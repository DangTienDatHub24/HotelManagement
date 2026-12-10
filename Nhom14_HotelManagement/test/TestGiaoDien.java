package test;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.sql.*;
import javax.imageio.ImageIO;
import javax.swing.*;
import DAO.*;
import connectDB.ConnectDB;
import gui.*;

/** Tao cac cua so an, kiem tra menu va ve anh; khong dieu khien cua so cua nguoi dung. */
public class TestGiaoDien {
    private static int soCa;
    private static File output;
    public static void main(String[] args) {
        int ketQua=0;
        try {
            output=new File(args.length>0?args[0]:"test-output"); output.mkdirs();
            Connection con=ConnectDB.getConnection();
            if(!con.getCatalog().toLowerCase().contains("test")) throw new IllegalStateException("Chi dung database Test.");
            TestDatPhong.con=con; TestDatPhong.taoDuLieu(1);
            check(new PhieuDatPhong_DAO().nhanPhong("DP990001"),"Tao hoa don cho giao dien");
            String maHD;
            try(Statement st=con.createStatement();ResultSet rs=st.executeQuery("SELECT maHoaDon FROM HoaDon WHERE maDatPhong='DP990001'")) { rs.next(); maHD=rs.getString(1); }
            try(Statement st=con.createStatement();ResultSet rs=st.executeQuery("SELECT MIN(maDV) FROM DichVu")) {
                rs.next(); if(!new DatDichVu_DAO().themDichVu("DP990001","P990001",rs.getString(1),1)) throw new IllegalStateException("Khong tao duoc dich vu thu.");
            }
            try(Statement st=con.createStatement();ResultSet rs=st.executeQuery("SELECT TOP 1 n.maNV,n.hoTen,c.tenChucVu FROM NhanVien n JOIN ChucVu c ON c.maChucVu=n.maChucVu WHERE c.tenChucVu=N'Quản lý' AND n.trangThai=1 ORDER BY n.maNV")) {
                if(!rs.next()) throw new IllegalStateException("Database mau can mot quan ly dang hoat dong.");
                login.maNhanVien=rs.getString(1); login.tenNhanVien=rs.getString(2); login.chucVu=rs.getString(3);
            }
            SwingUtilities.invokeAndWait(() -> {
                trangChu frame=new trangChu();
                try {
                    frame.setExtendedState(JFrame.NORMAL); frame.setSize(1500,900); frame.addNotify(); frame.validate();
                    Class<?>[][] manHinh={null,
                        {quanLyPhong.class,quanLyKhachHang.class,quanlyNhanVien.class,quanlyDV.class,quanLyKhuyenMai.class},
                        {timKiemPhieuDatPhong.class,timKiemKhachHang.class,timKiemNhanVien.class},
                        {quanLyDatPhong.class,quanLyHoaDon.class,timKiemPhieuDatPhong.class},
                        {thongKe.class,thongKeKhachHang.class}};
                    for(int i=0;i<frame.getJMenuBar().getMenuCount();i++) {
                        JMenu menu=frame.getJMenuBar().getMenu(i); if(menu==null) continue;
                        for(int j=0;j<menu.getItemCount();j++) {
                            JMenuItem item=menu.getItem(j); if(item==null) continue;
                            check(item.getActionListeners().length>0,"Menu chua noi su kien: "+menu.getText()+" / "+item.getText());
                            if(i>0) { item.doClick(0); frame.validate(); check(manHinh[i][j].isInstance(panelDangHienThi(frame)),"Menu phai mo dung man hinh: "+menu.getText()+" / "+item.getText()); }
                        }
                    }
                    chup(frame,"trang-chu.png");
                    chup(new quanLyHoaDon(),"hoa-don.png"); chup(new quanLyKhuyenMai(),"khuyen-mai.png");
                    chup(new thongKeKhachHang(),"thong-ke-khach-hang.png"); chup(new thongKe(),"doanh-thu.png");
                    HoaDonDialog hd=new HoaDonDialog(frame,maHD); try { chup(hd,"chi-tiet-hoa-don.png"); } finally { hd.dispose(); }
                    DatDichVuDialog dv=new DatDichVuDialog(frame,"DP990001"); try { chup(dv,"dat-dich-vu.png"); } finally { dv.dispose(); }
                    TaiKhoanDialog tk=new TaiKhoanDialog(frame); tk.dispose(); check(true,"Mo tai khoan khong loi");
                    JDialog phieuPhong=new JDialog(frame);
                    timKiemPhieuDatPhong panelPhieu=new timKiemPhieuDatPhong(); panelPhieu.hienThiPhieu("DP990001"); phieuPhong.add(panelPhieu);
                    entity.PhieuDatPhong phieu=new PhieuDatPhong_DAO().getAllPhieuDatPhong().stream().filter(p -> "DP990001".equals(p.getMaDatPhong())).findFirst().orElseThrow();
                    JDialog chiTiet=panelPhieu.taoDialogChiTiet(phieu);
                    try { check(chiTiet.getOwner()==phieuPhong && timBang(chiTiet).getRowCount()==1,"Mo chi tiet co dich vu tu dialog cua so do phong"); }
                    finally { chiTiet.dispose(); phieuPhong.dispose(); }
                } finally { frame.dispose(); }
                login.chucVu="Nhân viên";
                trangChu nhanVien=new trangChu();
                try {
                    check(!nhanVien.getJMenuBar().getMenu(1).getItem(2).isVisible(),"Nhan vien khong co menu quan ly nhan vien");
                    check(!nhanVien.getJMenuBar().getMenu(1).getItem(4).isVisible(),"Nhan vien khong co menu quan ly khuyen mai");
                    check(!nhanVien.getJMenuBar().getMenu(2).getItem(2).isVisible(),"Nhan vien khong co menu tim nhan vien");
                } finally { nhanVien.dispose(); }
            });
            System.out.println("PASS TestGiaoDien: "+soCa+" ca; 7 anh tai "+output.getAbsolutePath());
        } catch(Exception | AssertionError e) { ketQua=1; e.printStackTrace(); }
        finally {
            try { TestDatPhong.donDuLieu(); } catch(Exception e) { ketQua=1; e.printStackTrace(); }
            ConnectDB.disconnect();
        }
        // Ket thuc tien trinh test sau khi dong cac doi tuong AWT.
        System.exit(ketQua);
    }
    private static Component panelDangHienThi(trangChu frame) {
        for(Component c:frame.getContentPane().getComponents()) if(c instanceof JPanel) {
            for(Component child:((JPanel)c).getComponents()) if(child.isVisible()) return child;
        }
        return null;
    }
    private static void chup(Component c,String file) {
        try {
            boolean laCuaSo=c instanceof Window;
            if(c instanceof Window) { ((Window)c).addNotify(); ((Window)c).validate(); }
            if(c instanceof RootPaneContainer) c=((RootPaneContainer)c).getContentPane();
            if(!laCuaSo && c instanceof JPanel) c.setSize(1400,750);
            if(c instanceof Container) sapXep((Container)c);
            BufferedImage image=new BufferedImage(c.getWidth(),c.getHeight(),BufferedImage.TYPE_INT_RGB);
            Graphics2D g=image.createGraphics(); g.setColor(Color.WHITE); g.fillRect(0,0,image.getWidth(),image.getHeight()); c.printAll(g); g.dispose();
            ImageIO.write(image,"png",new File(output,file)); check(image.getWidth()>0,"Ve anh "+file);
            java.util.Set<Integer> mau=new java.util.HashSet<>();
            for(int y=0;y<image.getHeight();y+=7) for(int x=0;x<image.getWidth();x+=7) mau.add(image.getRGB(x,y));
            check(mau.size()>3,"Anh khong duoc trang: "+file);
        } catch(Exception e) { throw new IllegalStateException("Khong ve duoc "+file,e); }
    }
    private static void sapXep(Container c) { c.doLayout(); for(Component child:c.getComponents()) if(child instanceof Container) sapXep((Container)child); }
    private static JTable timBang(Container root) {
        for(Component c:root.getComponents()) { if(c instanceof JTable) return (JTable)c; if(c instanceof Container) { JTable t=timBang((Container)c); if(t!=null) return t; } } return null;
    }
    private static void check(boolean dung,String message) { if(!dung) throw new AssertionError(message); soCa++; }
}
