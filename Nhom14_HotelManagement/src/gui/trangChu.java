package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

import javax.swing.*;

import DAO.DichVu_DAO;
import DAO.Login_DAO;
import connectDB.ConnectDB;

public class trangChu extends JFrame {

    private JMenuBar menubar;
    private JMenu hethong, danhmuc, timkiem, thongke, xuly;

    private JMenuItem itemtrangchu, itemtaikhoan, itemtrogiup, itemdangxuat, itemthoat;
    private JMenuItem itemqlphong, itemqlkhachhang, itemqlnhanvien, itemqldichvu, itemkhuyenmai;
    private JMenuItem itemphieudatphong, itemtimkiemkhachhang, itemtimkiemnhanvien;
    private JMenuItem itemdatphong, itemhoadon;
    private JMenuItem itemDoanhThu, itemkhachhang;

    // Các icon
    private ImageIcon imghethong, imgdanhmuc, imgtimkiem, imgthongke, imgxuly;
    private ImageIcon imgPhong, imgKhachHang, imgNhanVien, imgDichVu, imgKhuyenMai;
    private ImageIcon imgDatPhong, imgHoaDon, imgDoanhThu, imgThongKeKH;
    private ImageIcon imgPhieuDatPhong, imgTrangChu, imgTaiKhoan, imgTroGiup;
    private ImageIcon imgDangXuat, imgThoat;

    private Login_DAO login_dao;
    private DichVu_DAO dv_dao;

    // CardLayout
    private CardLayout cardLayout;
    private JPanel mainPanel;

    // Các panel con
    private JLabel lblTrangChinh;
    private quanlyNhanVien pnlQuanLyNhanVien;
    private quanLyPhong pnlQuanLyPhong;
    private quanLyKhachHang pnlQuanLyKhachHang;
    private quanLyDatPhong pnlQuanLyDatPhong;
    private thongKe pnlThongKe;
    private timKiemKhachHang pnlTimKiemKhachHang;
    private timKiemPhieuDatPhong pnlTimKiemPhieuDatPhong;
    private quanlyDV pnlQuanLyDichVu;
    private timKiemNhanVien pnlTiemKiemNhanVien;
    private quanlyhoadon pnlquanlyhoadon;
 
    

    public trangChu() {
        setTitle("HỆ THỐNG QUẢN LÝ KHÁCH SẠN MINH TÂM MASSAGE");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1600, 900);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Kết nối database
        ConnectDB.getInstance().connect();
        login_dao = new Login_DAO();
        dv_dao = new DichVu_DAO();

        // CardLayout
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // 1. Trang chủ (hình nền)
        ImageIcon icon = new ImageIcon(getClass().getResource("/image/hotel.png"));
        Image img = icon.getImage().getScaledInstance(2000, 1200, Image.SCALE_SMOOTH);
        lblTrangChinh = new JLabel(new ImageIcon(img));

        // 2. Khởi tạo các panel
        pnlQuanLyNhanVien = new quanlyNhanVien();
        pnlQuanLyPhong = new quanLyPhong();
        pnlQuanLyKhachHang = new quanLyKhachHang();
        pnlQuanLyDatPhong = new quanLyDatPhong();
        pnlThongKe = new thongKe();
        pnlTimKiemPhieuDatPhong = new timKiemPhieuDatPhong();
        pnlQuanLyDichVu = new quanlyDV(dv_dao);
        pnlTimKiemKhachHang = new timKiemKhachHang();
        pnlTiemKiemNhanVien = new timKiemNhanVien();
        pnlquanlyhoadon = new quanlyhoadon();

        // 3. Thêm vào CardLayout (không thêm tài khoản nhân viên nữa)
        mainPanel.add(lblTrangChinh, "HOME");
        mainPanel.add(pnlQuanLyPhong, "QL_PHONG");
        mainPanel.add(pnlQuanLyKhachHang, "QL_KHACHHANG");
        mainPanel.add(pnlQuanLyDatPhong, "QL_DATPHONG");
        mainPanel.add(pnlThongKe, "THONGKE_DOANHTHU");
        mainPanel.add(pnlTimKiemKhachHang, "TIMKIEM_KHACHHANG");
        mainPanel.add(pnlTiemKiemNhanVien, "TIMKIEM_NHANVIEN");
        mainPanel.add(pnlTimKiemPhieuDatPhong, "TIMKIEM_PHIEUDATPHONG");
        mainPanel.add(pnlQuanLyNhanVien, "QL_NHANVIEN");
        mainPanel.add(pnlQuanLyDichVu, "QL_DICHVU");
        mainPanel.add(pnlquanlyhoadon, "QL_HOADON");
        

        add(mainPanel, BorderLayout.CENTER);

        // ================ ICONS ================
        imghethong = new ImageIcon(getClass().getResource("/icon/hethong.png"));
        imgdanhmuc = new ImageIcon(getClass().getResource("/icon/danhmuc.png"));
        imgtimkiem = new ImageIcon(getClass().getResource("/icon/timkiem.png"));
        imgthongke = new ImageIcon(getClass().getResource("/icon/thongke.png"));
        imgxuly = new ImageIcon(getClass().getResource("/icon/xuly.png"));

        imgTrangChu = new ImageIcon(getClass().getResource("/icon/trangchu.png"));
        imgTaiKhoan = new ImageIcon(getClass().getResource("/icon/taikhoan.png"));
        imgDangXuat = new ImageIcon(getClass().getResource("/icon/dangxuat.png"));
        imgThoat = new ImageIcon(getClass().getResource("/icon/thoat.png"));

        imgPhong = new ImageIcon(getClass().getResource("/icon/phong.png"));
        imgKhachHang = new ImageIcon(getClass().getResource("/icon/khachhang.png"));
        imgNhanVien = new ImageIcon(getClass().getResource("/icon/nhanvien.png"));
        imgDichVu = new ImageIcon(getClass().getResource("/icon/dichvu.png"));
        imgKhuyenMai = new ImageIcon(getClass().getResource("/icon/khuyenmai.png"));
        imgPhieuDatPhong = new ImageIcon(getClass().getResource("/icon/phieudatphong.png"));
        imgDatPhong = new ImageIcon(getClass().getResource("/icon/datphong.png"));
        imgHoaDon = new ImageIcon(getClass().getResource("/icon/hoadon.png"));
        imgDoanhThu = new ImageIcon(getClass().getResource("/icon/doanhthu.png"));

        // ================ MENU ================
        hethong = new JMenu("Hệ thống");
        hethong.setIcon(resizeIcon(imghethong, 20, 20));

        danhmuc = new JMenu("Danh mục");
        danhmuc.setIcon(resizeIcon(imgdanhmuc, 20, 20));

        timkiem = new JMenu("Tìm kiếm");
        timkiem.setIcon(resizeIcon(imgtimkiem, 20, 20));

        thongke = new JMenu("Thống kê");
        thongke.setIcon(resizeIcon(imgthongke, 20, 20));

        xuly = new JMenu("Xử lý");
        xuly.setIcon(resizeIcon(imgxuly, 20, 20));

        // Menu items
        itemtrangchu = new JMenuItem("Trang chủ", resizeIcon(imgTrangChu, 20, 20));
        itemtaikhoan = new JMenuItem("Tài khoản", resizeIcon(imgTaiKhoan, 20, 20));
        itemdangxuat = new JMenuItem("Đăng xuất", resizeIcon(imgDangXuat, 20, 20));
        itemthoat = new JMenuItem("Thoát", resizeIcon(imgThoat, 16, 16));

        itemqlphong = new JMenuItem("Quản lý phòng", resizeIcon(imgPhong, 20, 20));
        itemqlkhachhang = new JMenuItem("Quản lý khách hàng", resizeIcon(imgKhachHang, 20, 20));
        itemqlnhanvien = new JMenuItem("Quản lý nhân viên", resizeIcon(imgNhanVien, 20, 20));
        itemqldichvu = new JMenuItem("Quản lý dịch vụ", resizeIcon(imgDichVu, 20, 20));
        itemkhuyenmai = new JMenuItem("Khuyến mãi", resizeIcon(imgKhuyenMai, 20, 20));

        itemphieudatphong = new JMenuItem("Phiếu đặt phòng", resizeIcon(imgPhieuDatPhong, 20, 20));
        itemtimkiemkhachhang = new JMenuItem("Khách hàng", resizeIcon(imgKhachHang, 20, 20));
        itemtimkiemnhanvien = new JMenuItem("Nhân viên", resizeIcon(imgNhanVien, 20, 20));

        itemdatphong = new JMenuItem("Đặt phòng", resizeIcon(imgDatPhong, 20, 20));
        itemhoadon = new JMenuItem("Hóa đơn", resizeIcon(imgHoaDon, 20, 20));

        itemDoanhThu = new JMenuItem("Doanh thu", resizeIcon(imgDoanhThu, 20, 20));
        itemkhachhang = new JMenuItem("Khách hàng", resizeIcon(imgThongKeKH, 20, 20));

        // Thêm item vào menu
        hethong.add(itemtrangchu);
        hethong.add(itemtaikhoan);
        hethong.add(itemdangxuat);
        hethong.add(itemthoat);

        danhmuc.add(itemqlphong);
        danhmuc.add(itemqlkhachhang);
        danhmuc.add(itemqlnhanvien);
        danhmuc.add(itemqldichvu);
        danhmuc.add(itemkhuyenmai);

        timkiem.add(itemtimkiemkhachhang);
        timkiem.add(itemtimkiemnhanvien);

        xuly.add(itemdatphong);
        xuly.add(itemphieudatphong);
        xuly.add(itemhoadon);
        

        thongke.add(itemDoanhThu);

        // MenuBar
        menubar = new JMenuBar();
        menubar.setPreferredSize(new Dimension(0, 35));
        menubar.add(hethong);
        menubar.add(danhmuc);
        menubar.add(timkiem);
        menubar.add(xuly);
        menubar.add(thongke);
        menubar.add(Box.createRigidArea(new Dimension(750, 0)));

        // Hiển thị tên nhân viên + chức vụ ở góc phải
        Image imgnhanvien = imgNhanVien.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        ImageIcon iconNhanVien = new ImageIcon(imgnhanvien);

        String tenNV = login.tenNhanVien;
        String chucVu = login.chucVu;

        if (!chucVu.equalsIgnoreCase("Quản lý")) {
            itemtimkiemnhanvien.setVisible(false);
            itemqlnhanvien.setVisible(false);
        }

        JLabel lblNhanVien = new JLabel(chucVu + ": " + tenNV, iconNhanVien, JLabel.LEFT);
        lblNhanVien.setFont(new Font("Arial", Font.BOLD, 18));
        menubar.add(lblNhanVien);

        setJMenuBar(menubar);

        // Font menu
        Font menuFont = new Font("Arial", Font.BOLD, 16);
        Font itemFont = new Font("Arial", Font.PLAIN, 16);

        hethong.setFont(menuFont);
        danhmuc.setFont(menuFont);
        timkiem.setFont(menuFont);
        thongke.setFont(menuFont);
        xuly.setFont(menuFont);

        JMenuItem[] items = {itemtrangchu, itemtaikhoan, itemdangxuat, itemthoat,
                itemqlphong, itemqlkhachhang, itemqlnhanvien, itemqldichvu, itemkhuyenmai,
                itemphieudatphong, itemtimkiemkhachhang, itemtimkiemnhanvien,
                itemdatphong, itemhoadon, itemDoanhThu, itemkhachhang};
        for (JMenuItem item : items) {
            item.setFont(itemFont);
        }

        // =================== ACTION LISTENER ===================
        itemdangxuat.addActionListener(e -> {
            dispose();
            new login().setVisible(true);
        });

        itemthoat.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(null, "Bạn chắc chắn muốn thoát?",
                    "ĐÓNG CHƯƠNG TRÌNH", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        itemtaikhoan.addActionListener(e -> {
            ThongTinTaiKhoanDialog dialog = new ThongTinTaiKhoanDialog(
                    this,
                    login.tenNhanVien,
                    login.chucVu,
                    login.maNhanVien,
                    login.ngaySinh,
                    login.gioiTinh,
                    login.soDienThoai,
                    login.soCCCD,
                    login.tenDangNhap,
                    login.diaChi,
                    login.queQuan,
                    imgNhanVien
            );
            dialog.setVisible(true);
        });



        // Chuyển panel
        itemtrangchu.addActionListener(e -> cardLayout.show(mainPanel, "HOME"));
        itemqlphong.addActionListener(e -> cardLayout.show(mainPanel, "QL_PHONG"));
        itemqlkhachhang.addActionListener(e -> cardLayout.show(mainPanel, "QL_KHACHHANG"));
        itemdatphong.addActionListener(e -> cardLayout.show(mainPanel, "QL_DATPHONG"));
        itemDoanhThu.addActionListener(e -> cardLayout.show(mainPanel, "THONGKE_DOANHTHU"));
        itemtimkiemkhachhang.addActionListener(e -> cardLayout.show(mainPanel, "TIMKIEM_KHACHHANG"));
        itemtimkiemnhanvien.addActionListener(e -> cardLayout.show(mainPanel, "TIMKIEM_NHANVIEN"));
        itemqlnhanvien.addActionListener(e -> cardLayout.show(mainPanel, "QL_NHANVIEN"));
        itemqldichvu.addActionListener(e -> cardLayout.show(mainPanel, "QL_DICHVU"));
        itemphieudatphong.addActionListener(e -> cardLayout.show(mainPanel, "TIMKIEM_PHIEUDATPHONG"));
        itemtimkiemkhachhang.addActionListener(e->cardLayout.show(mainPanel, "TIMKIEM_KHACHHANG"));
        itemhoadon.addActionListener(e->cardLayout.show(mainPanel, "QL_HOADON"));
    }

    private ImageIcon resizeIcon(ImageIcon originalIcon, int width, int height) {
        if (originalIcon == null) return null;
        Image img = originalIcon.getImage();
        Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(newImg);
    }
    

    public static void main(String[] args) {
        new trangChu().setVisible(true);
    }
}