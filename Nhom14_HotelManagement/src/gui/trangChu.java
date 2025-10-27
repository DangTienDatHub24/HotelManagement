package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import DAO.Login_DAO;
import DAO.DichVu_DAO;
import connectDB.ConnectDB;

public class trangChu extends JFrame implements ActionListener {

    private JMenuBar menubar;
    private JMenu hethong, danhmuc, timkiem, thongke, xuly, doanhthu;
    private JMenuItem itemtrangchu, itemtaikhoan, itemtrogiup, itemdangxuat, itemthoat;
    private JMenuItem itemqlphong, itemqlkhachhang, itemqlnhanvien, itemqldichvu, itemkhuyenmai;
    private JMenuItem itemphieudatphong, itemdatphong, itemhoadon, itemkhachhang;
    private JMenuItem itemDoanhThuNgay, itemDoanhThuThang, itemDoanhThuNam;
    private JMenuItem itemtimkiemkhachhang, itemtimkiemnhanvien, itemdatdichvu;

    private ImageIcon imghethong, imgdanhmuc, imgtimkiem, imgthongke, imgxuly;
    private ImageIcon imgPhong, imgKhachHang, imgNhanVien, imgDichVu, imgKhuyenMai;
    private ImageIcon imgDatPhong, imgHoaDon, imgDoanhThu, imgThongKeKH, imgPhieuDatPhong;
    private ImageIcon imgTrangChu, imgTaiKhoan, imgTroGiup, imgDangXuat, imgThoat;

    private Login_DAO login_dao;
    private DichVu_DAO dvDAO;

    // ===== Các panel trong card =====
    private CardLayout card;
    private JPanel centerContainer;
    private gui.quanlyDV pnlDichVu;
    private gui.quanlyKhachHang pnlKhachHang;

    public trangChu() {
        setTitle("HỆ THỐNG QUẢN LÝ KHÁCH SẠN MINH TÂM MASSAGE");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1600, 900);
        setLocationRelativeTo(null);

        // ===== Kết nối DB =====
        ConnectDB.getInstance().connect();
        login_dao = new Login_DAO();

        // ===== Khởi tạo vùng trung tâm =====
        card = new CardLayout();
        centerContainer = new JPanel(card);
        add(centerContainer, BorderLayout.CENTER);

        // Trang chủ (hình nền)
        ImageIcon icon = new ImageIcon(getClass().getResource("/image/hotel.png"));
        Image img = icon.getImage().getScaledInstance(1700, 1000, Image.SCALE_SMOOTH);
        JLabel lblTrangChinh = new JLabel(new ImageIcon(img));
        JPanel homePanel = new JPanel(new BorderLayout());
        homePanel.add(lblTrangChinh, BorderLayout.CENTER);
        centerContainer.add(homePanel, "HOME");

        // Quản lý dịch vụ
        dvDAO = new DichVu_DAO();
        pnlDichVu = new quanlyDV(dvDAO);
        centerContainer.add(pnlDichVu, "DICHVU");

        // Quản lý khách hàng
        pnlKhachHang = new quanlyKhachHang();
        centerContainer.add(pnlKhachHang, "KHACHHANG");

        // Hiển thị mặc định
        card.show(centerContainer, "HOME");

        // ===== Menu =====
        buildMenu();

        // ===== Sự kiện =====
        addMenuActions();
    }

    private void buildMenu() {
        // ===== Khai báo hình ảnh =====
        imghethong = new ImageIcon(getClass().getResource("/icon/hethong.png"));
        imgdanhmuc = new ImageIcon(getClass().getResource("/icon/danhmuc.png"));
        imgtimkiem = new ImageIcon(getClass().getResource("/icon/timkiem.png"));
        imgthongke = new ImageIcon(getClass().getResource("/icon/thongke.png"));
        imgxuly = new ImageIcon(getClass().getResource("/icon/xuly.png"));
        imgTrangChu = new ImageIcon(getClass().getResource("/icon/trangchu.png"));
        imgTaiKhoan = new ImageIcon(getClass().getResource("/icon/taikhoan.png"));
        imgTroGiup = new ImageIcon(getClass().getResource("/icon/trogiup.png"));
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
        imgThongKeKH = new ImageIcon(getClass().getResource("/icon/tkkhachhang.png"));

        // ===== Tạo menu =====
        hethong = new JMenu("Hệ thống");
        danhmuc = new JMenu("Danh mục");
        timkiem = new JMenu("Tìm kiếm");
        thongke = new JMenu("Thống kê");
        xuly = new JMenu("Xử lý");

        // Gán icon
        hethong.setIcon(resizeIcon(imghethong, 20, 20));
        danhmuc.setIcon(resizeIcon(imgdanhmuc, 20, 20));
        timkiem.setIcon(resizeIcon(imgtimkiem, 20, 20));
        thongke.setIcon(resizeIcon(imgthongke, 20, 20));
        xuly.setIcon(resizeIcon(imgxuly, 20, 20));

        // ===== MenuItem =====
        itemtrangchu = new JMenuItem("Trang chủ", resizeIcon(imgTrangChu, 20, 20));
        itemtaikhoan = new JMenuItem("Tài khoản", resizeIcon(imgTaiKhoan, 20, 20));
        itemtrogiup = new JMenuItem("Trợ giúp", resizeIcon(imgTroGiup, 20, 20));
        itemdangxuat = new JMenuItem("Đăng xuất", resizeIcon(imgDangXuat, 20, 20));
        itemthoat = new JMenuItem("Thoát", resizeIcon(imgThoat, 16, 16));

        itemqlphong = new JMenuItem("Quản lý phòng", resizeIcon(imgPhong, 20, 20));
        itemqlkhachhang = new JMenuItem("Quản lý khách hàng", resizeIcon(imgKhachHang, 20, 20));
        itemqlnhanvien = new JMenuItem("Quản lý nhân viên", resizeIcon(imgNhanVien, 20, 20));
        itemqldichvu = new JMenuItem("Quản lý dịch vụ", resizeIcon(imgDichVu, 20, 20));
        itemkhuyenmai = new JMenuItem("Khuyến mãi", resizeIcon(imgKhuyenMai, 20, 20));

        itemphieudatphong = new JMenuItem("Phiếu đặt phòng", resizeIcon(imgPhieuDatPhong, 20, 20));
        itemdatphong = new JMenuItem("Đặt phòng", resizeIcon(imgDatPhong, 20, 20));
        itemhoadon = new JMenuItem("Hóa đơn", resizeIcon(imgHoaDon, 20, 20));
        itemdatdichvu = new JMenuItem("Đặt dịch vụ", resizeIcon(imgDichVu, 20, 20));

        doanhthu = new JMenu("Doanh thu");
        doanhthu.setIcon(resizeIcon(imgDoanhThu, 20, 20));
        itemDoanhThuNgay = new JMenuItem("Theo ngày");
        itemDoanhThuThang = new JMenuItem("Theo tháng");
        itemDoanhThuNam = new JMenuItem("Theo năm");
        doanhthu.add(itemDoanhThuNgay);
        doanhthu.add(itemDoanhThuThang);
        doanhthu.add(itemDoanhThuNam);

        itemkhachhang = new JMenuItem("Khách hàng", resizeIcon(imgThongKeKH, 20, 20));

        // ===== Thêm menu con =====
        hethong.add(itemtrangchu);
        hethong.add(itemtaikhoan);
        hethong.add(itemtrogiup);
        hethong.add(itemdangxuat);
        hethong.add(itemthoat);

        danhmuc.add(itemqlphong);
        danhmuc.add(itemqlkhachhang);
        danhmuc.add(itemqlnhanvien);
        danhmuc.add(itemqldichvu);
        danhmuc.add(itemkhuyenmai);

        timkiem.add(itemphieudatphong);
        xuly.add(itemdatphong);
        xuly.add(itemhoadon);
        xuly.add(itemdatdichvu);
        thongke.add(doanhthu);
        thongke.add(itemkhachhang);

        menubar = new JMenuBar();
        menubar.setPreferredSize(new Dimension(0, 35));
        menubar.add(hethong);
        menubar.add(danhmuc);
        menubar.add(timkiem);
        menubar.add(xuly);
        menubar.add(thongke);

        // Nhãn nhân viên góc phải
        JLabel lblNhanVien = new JLabel("Quản lý: Nguyễn Văn A", new ImageIcon(imgNhanVien.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)), JLabel.LEFT);
        lblNhanVien.setFont(new Font("Arial", Font.BOLD, 18));
        menubar.add(Box.createHorizontalGlue());
        menubar.add(lblNhanVien);

        setJMenuBar(menubar);
        itemdatphong.addActionListener(this);
//        itemqldichvu.addActionListener(this);
    }

    private void addMenuActions() {
        itemtrangchu.addActionListener(e -> card.show(centerContainer, "HOME"));
        itemqldichvu.addActionListener(e -> card.show(centerContainer, "DICHVU"));
        itemqlkhachhang.addActionListener(e -> card.show(centerContainer, "KHACHHANG"));

        itemthoat.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(null, "Bạn chắc chắn muốn thoát?", "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                System.exit(0);
        });

        itemdangxuat.addActionListener(e -> {
            dispose();
            new login().setVisible(true);
        });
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

    @Override
    public void actionPerformed(ActionEvent e) {
    	Object o=e.getSource(); 
    	if(o==itemdatphong) 
    	{ new quanLyDatPhong().setVisible(true); 
    	dispose(); 
    	} 
//    	if(o==itemqldichvu) { 
//    		new quanlyDV(dvDAO).setVisible(true); 
//    		dispose(); } 
//    }
    }
    }
