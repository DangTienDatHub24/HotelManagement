package gui;

import java.awt.BorderLayout;
import java.awt.CardLayout; // <-- THAY ĐỔI: Import CardLayout
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel; // <-- THAY ĐỔI: Import JPanel

import DAO.DichVu_DAO;
import DAO.Login_DAO;
import DAO.QuanLyDatPhong_DAO;
import connectDB.ConnectDB;

public class trangChu extends JFrame {

	private JMenuBar menubar;
	private JMenu hethong;
	private JMenu danhmuc;
	private JMenu timkiem;
	private JMenu thongke;
	private JMenu xuly;
	private JMenuItem itemtrangchu;
	private JMenuItem itemtaikhoan;
	private JMenuItem itemtrogiup;
	private JMenuItem itemdangxuat;
	private JMenuItem itemthoat;
	private JMenuItem itemqlphong;
	private JMenuItem itemqlkhachhang;
	private JMenuItem itemqlnhanvien;
	private JMenuItem itemqldichvu;
	private JMenuItem itemkhuyenmai;
	private JMenuItem itemphieudatphong;
	private JMenuItem itemdatphong;
	private JMenuItem itemhoadon;
	private JMenuItem itemkhachhang;
	private JMenuItem itemDoanhThu;

	// ... (Các biến ImageIcon của bạn giữ nguyên) ...
	private ImageIcon imghethong;
	private ImageIcon imgdanhmuc;
	private ImageIcon imgtimkiem;
	private ImageIcon imgthongke;
	private ImageIcon imgxuly;
	private ImageIcon imgPhong;
	private ImageIcon imgKhachHang;
	private ImageIcon imgNhanVien;
	private ImageIcon imgDichVu;
	private ImageIcon imgKhuyenMai;
	private ImageIcon imgDatPhong;
	private ImageIcon imgHoaDon;
	private ImageIcon imgDoanhThu;
	private ImageIcon imgThongKeKH;
	private ImageIcon imgPhieuDatPhong;
	private ImageIcon imgTrangChu;
	private ImageIcon imgTaiKhoan;
	private ImageIcon imgTroGiup;
	private ImageIcon imgDangXuat;
	private ImageIcon imgThoat;

	private JMenuItem itemtimkiemkhachhang;
	private JMenuItem itemtimkiemnhanvien;
	private JMenuItem itemdatdichvu;
	private Login_DAO login_dao;
	private DichVu_DAO dv_dao;

	// <-- THAY ĐỔI: Biến cho CardLayout và Panel chính
	private CardLayout cardLayout;
	private JPanel mainPanel;

	// <-- THAY ĐỔI: Biến chứa các panel con
	private JLabel lblTrangChinh; // Panel "Home"
	private quanlyNhanVien pnlQuanLyNhanVien;
	private quanLyPhong pnlQuanLyPhong;
	private quanLyKhachHang pnlQuanLyKhachHang;
	private quanLyDatPhong pnlQuanLyDatPhong;
	private thongKe pnlThongKe;
	private timKiemKhachHang pnlTimKiemKhachHang;
	private timKiemPhieuDatPhong pnlTimKiemPhieuDatPhong;
	private quanlyDV pnlQuanLyDichVu;
	private quanLyHoaDon pnlQuanLyHoaDon;
	private quanLyKhuyenMai pnlQuanLyKhuyenMai;
	private timKiemNhanVien pnlTimKiemNhanVien;
	private thongKeKhachHang pnlThongKeKhachHang;
	// ... (Khai báo các panel khác của bạn ở đây) ...

	public trangChu() {
		setTitle("HỆ THỐNG QUẢN LÝ KHÁCH SẠN MINH TÂM MASSAGE");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1600, 900);
		setLocationRelativeTo(null);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		// Keets noi database
		ConnectDB.getInstance().connect();
		login_dao = new Login_DAO();
		dv_dao = new DichVu_DAO();

		// <-- THAY ĐỔI: Khởi tạo CardLayout và Panel chính
		cardLayout = new CardLayout();
		mainPanel = new JPanel(cardLayout);

		// 1. Tạo Panel "Trang Chủ" (Cái hình nền khách sạn)
		ImageIcon icon = new ImageIcon(getClass().getResource("/image/hotel.png"));
		Image img = icon.getImage().getScaledInstance(2000, 1200, Image.SCALE_SMOOTH);
		lblTrangChinh = new JLabel(new ImageIcon(img));

		// 2. Khởi tạo tất cả các Panel chức năng (phải là JPanel)
		// Giả sử tất cả các lớp này đã được chuyển thành JPanel
		pnlQuanLyNhanVien = new quanlyNhanVien();
		pnlQuanLyPhong = new quanLyPhong();
		pnlQuanLyKhachHang = new quanLyKhachHang();
		pnlQuanLyDatPhong = new quanLyDatPhong();
		pnlThongKe = new thongKe();
		pnlTimKiemKhachHang = new timKiemKhachHang();
		pnlTimKiemPhieuDatPhong = new timKiemPhieuDatPhong();
		pnlQuanLyDichVu = new quanlyDV(dv_dao);
		pnlQuanLyHoaDon = new quanLyHoaDon();
		// ... (Khởi tạo các panel khác) ...

		// 3. Thêm tất cả các panel vào CardLayout
		mainPanel.add(lblTrangChinh, "HOME"); // Panel mặc định
		mainPanel.add(pnlQuanLyPhong, "QL_PHONG");
		mainPanel.add(pnlQuanLyKhachHang, "QL_KHACHHANG");
		mainPanel.add(pnlQuanLyDatPhong, "QL_DATPHONG");
		mainPanel.add(pnlThongKe, "THONGKE_DOANHTHU");
		mainPanel.add(pnlTimKiemKhachHang, "TIMKIEM_KHACHHANG");
		mainPanel.add(pnlTimKiemPhieuDatPhong, "TIMKIEM_PHIEUDATPHONG");
		mainPanel.add(pnlQuanLyNhanVien, "QL_NHANVIEN");
		mainPanel.add(pnlQuanLyDichVu, "QL_DICHVU");
		mainPanel.add(pnlQuanLyHoaDon, "QL_HOADON");
		// ... (Thêm các panel khác vào đây) ...

		// 4. Thêm mainPanel vào vị trí CENTER của JFrame
		add(mainPanel, BorderLayout.CENTER);

		// ===== Khai báo hình ảnh cho menu chính (Giữ nguyên) =====
		imghethong = new ImageIcon(getClass().getResource("/icon/hethong.png"));
		imgdanhmuc = new ImageIcon(getClass().getResource("/icon/danhmuc.png"));
		imgtimkiem = new ImageIcon(getClass().getResource("/icon/timkiem.png"));
		imgthongke = new ImageIcon(getClass().getResource("/icon/thongke.png"));
		imgxuly = new ImageIcon(getClass().getResource("/icon/xuly.png")); // Sửa lỗi ký tự

		// ===== Khai báo hình ảnh cho menu con (Giữ nguyên) =====
		imgTrangChu = new ImageIcon(getClass().getResource("/icon/trangchu.png"));
		imgTaiKhoan = new ImageIcon(getClass().getResource("/icon/taikhoan.png"));
		imgTroGiup = new ImageIcon(getClass().getResource("/icon/trogiup.png")); // Sửa lỗi ký tự
		imgDangXuat = new ImageIcon(getClass().getResource("/icon/dangxuat.png"));
		imgThoat = new ImageIcon(getClass().getResource("/icon/thoat.png")); // Sửa lỗi ký tự
		imgPhong = new ImageIcon(getClass().getResource("/icon/phong.png")); // Sửa lỗi ký tự
		imgKhachHang = new ImageIcon(getClass().getResource("/icon/khachhang.png"));
		imgNhanVien = new ImageIcon(getClass().getResource("/icon/nhanvien.png")); // Sửa lỗi ký tự
		imgDichVu = new ImageIcon(getClass().getResource("/icon/dichvu.png")); // Sửa lỗi ký tự
		imgKhuyenMai = new ImageIcon(getClass().getResource("/icon/khuyenmai.png"));
		imgPhieuDatPhong = new ImageIcon(getClass().getResource("/icon/phieudatphong.png"));
		imgDatPhong = new ImageIcon(getClass().getResource("/icon/datphong.png"));
		imgHoaDon = new ImageIcon(getClass().getResource("/icon/hoadon.png")); // Sửa lỗi ký tự
		imgDoanhThu = new ImageIcon(getClass().getResource("/icon/doanhthu.png")); // Sửa lỗi ký tự
		imgThongKeKH = new ImageIcon(getClass().getResource("/icon/tkkhachhang.png"));

		// ... (Giữ nguyên code tạo JMenu và JMenuItem) ...
		// menu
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
		// menuItem
		// hethong
		itemtrangchu = new JMenuItem("Trang chủ", resizeIcon(imgTrangChu, 20, 20));
		itemtaikhoan = new JMenuItem("Tài khoản", resizeIcon(imgTaiKhoan, 20, 20));
		itemtrogiup = new JMenuItem("Trợ giúp", resizeIcon(imgTroGiup, 20, 20));
		itemdangxuat = new JMenuItem("Đăng xuất", resizeIcon(imgDangXuat, 20, 20));
		itemthoat = new JMenuItem("Thoát", resizeIcon(imgThoat, 16, 16));
		// danhmuc
		itemqlphong = new JMenuItem("Quản lý phòng", resizeIcon(imgPhong, 20, 20));
		itemqlkhachhang = new JMenuItem("Quản lý khách hàng", resizeIcon(imgKhachHang, 20, 20));
		itemqlnhanvien = new JMenuItem("Quản lý nhân viên", resizeIcon(imgNhanVien, 20, 20));
		itemqldichvu = new JMenuItem("Quản lý dịch vụ", resizeIcon(imgDichVu, 20, 20));
		itemkhuyenmai = new JMenuItem("Khuyến mãi", resizeIcon(imgKhuyenMai, 20, 20));
		// timkiem
		itemphieudatphong = new JMenuItem("phiếu đặt phòng", resizeIcon(imgPhieuDatPhong, 20, 20));
		itemtimkiemkhachhang = new JMenuItem("Khách hàng", resizeIcon(imgKhachHang, 20, 20));
		itemtimkiemnhanvien = new JMenuItem("Nhân viên", resizeIcon(imgNhanVien, 20, 20));
		// xuly
		itemdatphong = new JMenuItem("Đặt phòng", resizeIcon(imgDatPhong, 20, 20));
		itemhoadon = new JMenuItem("Hóa đơn", resizeIcon(imgHoaDon, 20, 20));
		itemdatdichvu = new JMenuItem("Đặt dịch vụ", resizeIcon(imgDichVu, 20, 20));
		// thongke
		itemDoanhThu = new JMenuItem("Doanh thu", resizeIcon(imgDatPhong, 20, 20));

		// <-- THAY ĐỔI: Xóa dòng khởi tạo itemkhachhang thừa
		itemkhachhang = new JMenuItem("Khách hàng", resizeIcon(imgThongKeKH, 20, 20));

		// ... (Giữ nguyên code add item vào menu) ...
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
		timkiem.add(itemtimkiemkhachhang);
		timkiem.add(itemtimkiemnhanvien);

		xuly.add(itemdatphong);
		xuly.add(itemhoadon);
		xuly.add(itemdatdichvu);

		thongke.add(itemDoanhThu);
		thongke.add(itemkhachhang);

		// ... (Giữ nguyên code tạo JMenuBar và JLabel nhân viên) ...
		menubar = new JMenuBar();
		menubar.setPreferredSize(new Dimension(0, 35));
		menubar.add(hethong);
		menubar.add(danhmuc);
		menubar.add(timkiem);
		menubar.add(xuly);
		menubar.add(thongke);
		menubar.add(Box.createRigidArea(new Dimension(750, 0)));

		Image imgnhanvien = imgNhanVien.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
		ImageIcon iconNhanVien = new ImageIcon(imgnhanvien);

		String tenNV = login.tenNhanVien;
		String chucVu = login.chucVu;
		if (!"Quản lý".equalsIgnoreCase(chucVu)) {
			itemtimkiemnhanvien.hide();
			itemqlnhanvien.hide();
			itemkhuyenmai.setVisible(false);
		}
		JLabel lblNhanVien = new JLabel(chucVu + ": " + tenNV, iconNhanVien, JLabel.LEFT);
		lblNhanVien.setFont(new Font("Arial", Font.BOLD, 18));

		menubar.add(lblNhanVien);
		setJMenuBar(menubar);

		// ... (Giữ nguyên code set Font) ...
		Font menuFont = new Font("Arial", Font.BOLD, 16);
		Font itemFont = new Font("Arial", Font.PLAIN, 16);
		hethong.setFont(menuFont);
		danhmuc.setFont(menuFont);
		timkiem.setFont(menuFont);
		thongke.setFont(menuFont);
		xuly.setFont(menuFont);
		itemtrangchu.setFont(itemFont);
		itemtaikhoan.setFont(itemFont);
		itemtrogiup.setFont(itemFont);
		itemdangxuat.setFont(itemFont);
		itemthoat.setFont(itemFont);
		itemqlphong.setFont(itemFont);
		itemqlkhachhang.setFont(itemFont);
		itemqlnhanvien.setFont(itemFont);
		itemqldichvu.setFont(itemFont);
		itemkhuyenmai.setFont(itemFont);
		itemphieudatphong.setFont(itemFont);
		itemtimkiemkhachhang.setFont(itemFont);
		itemtimkiemnhanvien.setFont(itemFont);
		itemdatphong.setFont(itemFont);
		itemhoadon.setFont(itemFont);
		itemdatdichvu.setFont(itemFont);
		itemDoanhThu.setFont(itemFont);
		itemkhachhang.setFont(itemFont);

		// <-- THAY ĐỔI: Sửa lại toàn bộ ActionListener

		// Listener cho item Đăng xuất và Thoát (Giữ nguyên, nhưng xóa bản lặp)
		itemdangxuat.addActionListener(e -> {
			login.maNhanVien = null; login.tenNhanVien = null; login.chucVu = null;
			dispose();
			new login().setVisible(true);
		});
		itemtaikhoan.addActionListener(e -> {
			try { new TaiKhoanDialog(this).setVisible(true); }
			catch (IllegalStateException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
		});
		itemtrogiup.addActionListener(e -> JOptionPane.showMessageDialog(this,
				"1. Danh mục: quản lý phòng, khách hàng, dịch vụ và khuyến mãi.\n"
				+ "2. Xử lý → Đặt phòng: chọn khoảng thời gian và phòng.\n"
				+ "3. Tìm kiếm → Phiếu đặt phòng: nhận phòng, hủy phiếu hoặc thêm dịch vụ.\n"
				+ "4. Xử lý → Hóa đơn: xem chi tiết, áp dụng mã, thanh toán và in.\n"
				+ "5. Phòng đã trả chuyển chờ dọn; xác nhận dọn xong trước khi nhận khách mới.\n"
				+ "6. Thống kê: doanh thu đã thanh toán và khách hàng.\n"
				+ "Hệ thống → Tài khoản: xem thông tin và đổi mật khẩu.", "Hướng dẫn sử dụng", JOptionPane.INFORMATION_MESSAGE));

		itemthoat.addActionListener(e -> {
			if (JOptionPane.showConfirmDialog(null, "Bạn chắc chắn muốn thoát?", "ĐÓNG CHƯƠNG TRÌNH",
					JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
				System.exit(0);
			}
		});

		// <-- THAY ĐỔI: Xóa các listener bị lặp lại
		// (Bạn đã thêm 2 lần cho đăng xuất và thoát)

		// Listener cho các item chuyển panel
		itemtrangchu.addActionListener(e -> {
			cardLayout.show(mainPanel, "HOME");
		});

		itemqlphong.addActionListener(e -> {
			cardLayout.show(mainPanel, "QL_PHONG");
		});

		itemqlkhachhang.addActionListener(e -> {
			cardLayout.show(mainPanel, "QL_KHACHHANG");
		});

		itemdatphong.addActionListener(e -> {
			cardLayout.show(mainPanel, "QL_DATPHONG");
		});

		// (Listener itemtrangchu thứ 2 bị lặp, đã xóa)

		itemkhachhang.addActionListener(e -> {
			if (pnlThongKeKhachHang == null) {
				pnlThongKeKhachHang = new thongKeKhachHang(); mainPanel.add(pnlThongKeKhachHang, "THONGKE_KHACHHANG");
			} else pnlThongKeKhachHang.loadData();
			cardLayout.show(mainPanel, "THONGKE_KHACHHANG");
		});

		itemDoanhThu.addActionListener(e -> {
			pnlThongKe.loadData();
			cardLayout.show(mainPanel, "THONGKE_DOANHTHU");
		});

		itemtimkiemkhachhang.addActionListener(e -> {
			pnlTimKiemKhachHang.loadData();
			cardLayout.show(mainPanel, "TIMKIEM_KHACHHANG");
		});
		itemtimkiemnhanvien.addActionListener(e -> {
			if (!"Quản lý".equalsIgnoreCase(login.chucVu)) return;
			if (pnlTimKiemNhanVien == null) {
				pnlTimKiemNhanVien = new timKiemNhanVien(); mainPanel.add(pnlTimKiemNhanVien, "TIMKIEM_NHANVIEN");
			} else pnlTimKiemNhanVien.loadData();
			cardLayout.show(mainPanel, "TIMKIEM_NHANVIEN");
		});

		itemqlnhanvien.addActionListener(e -> {
			cardLayout.show(mainPanel, "QL_NHANVIEN");
		});

		itemqldichvu.addActionListener(e -> {
			cardLayout.show(mainPanel, "QL_DICHVU");
		});

		itemphieudatphong.addActionListener(e -> {
			pnlTimKiemPhieuDatPhong.loadData();
			cardLayout.show(mainPanel, "TIMKIEM_PHIEUDATPHONG");
		});
		itemdatdichvu.addActionListener(e -> {
			pnlTimKiemPhieuDatPhong.loadData();
			cardLayout.show(mainPanel, "TIMKIEM_PHIEUDATPHONG");
		});
		itemhoadon.addActionListener(e -> {
			pnlQuanLyHoaDon.loadData();
			cardLayout.show(mainPanel, "QL_HOADON");
		});
		itemkhuyenmai.addActionListener(e -> {
			if (pnlQuanLyKhuyenMai == null) {
				pnlQuanLyKhuyenMai = new quanLyKhuyenMai(); mainPanel.add(pnlQuanLyKhuyenMai, "QL_KHUYENMAI");
			} else pnlQuanLyKhuyenMai.loadData();
			cardLayout.show(mainPanel, "QL_KHUYENMAI");
		});

		// ... (Thêm listener cho các item còn lại) ...
	}

	public static void main(String[] args) {
		login.main(args);
	}

	private ImageIcon resizeIcon(ImageIcon originalIcon, int width, int height) {
		if (originalIcon == null)
			return null;
		Image img = originalIcon.getImage();
		Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
		return new ImageIcon(newImg);
	}

}
