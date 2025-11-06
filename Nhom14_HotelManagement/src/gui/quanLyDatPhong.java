package gui;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.ScrollPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Timer;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;

import DAO.DichVu_DAO;
import DAO.Login_DAO;
import DAO.QuanLyDatPhong_DAO;
import DAO.QuanLyKhachHang_DAO;
import DAO.QuanLyNhanVien_DAO;
import DAO.QuanLyPhong_DAO;
import connectDB.ConnectDB;
import entity.ChiTietHoaDonDichVu;
import entity.ChiTietHoaDonPhong;
import entity.ChiTietPhieuDatPhong;
import entity.ChitietPhieuDatDichVu;
import entity.ChitietPhieuDatDichVu;
import entity.DichVu;
import entity.HoaDon;
import entity.KhachHang;
import entity.NhanVien;
import entity.PhieuDatPhong;
import entity.Phong;

import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.TimePicker;


public class quanLyDatPhong extends JFrame implements ActionListener, MouseListener{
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
	private QuanLyDatPhong_DAO qlDatPhong_dao;
	private QuanLyKhachHang_DAO qlKhachHang_dao;
	private QuanLyNhanVien_DAO qlNhanVien_dao;
	private QuanLyPhong_DAO qlPhong_dao;
	private DichVu_DAO dv_dao;
	private ArrayList<Phong> dsPhong;
	private ArrayList<Integer> dsTang;
	private final ImageIcon ICON_SAN_SANG;
	private final ImageIcon ICON_DANG_SU_DUNG;
	private final ImageIcon ICON_CHO_DON_DEP;

	private final ImageIcon ICON_DAT_TRUOC;

	private JLabel lblNgayHienTai;
	private JLabel lblThoiGianHienTai;
	private DefaultTableModel mdlPhongThem;
	private DefaultTableModel mdlPhongChon;
	private DefaultTableModel mdlDichVu;
	private JTable tblPhongChon;
	private JTable tblPhongThem;
	private JTable tblDichVu;
	private JTextField txtTen,txtSoCCCD,txtDiaChi,txtEmail, txtSoDienThoai,txtMess;
	private JComboBox cmbGioiTinh, cmbQuocTich, cmbQueQuan;
	private DatePicker datePickerNgaySinh, datePickerCheckIn, datePickerCheckOut;
	private TimePicker timePickerCheckIn, timePickerCheckOut; 

	
	private JDialog thongTinDatPhong;

	
	public quanLyDatPhong() {
		setTitle("HỆ THỐNG QUẢN LÝ KHÁCH SẠN MINH TÂM MASSAGE");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1600,900);
		setLocationRelativeTo(null);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		
		dsPhong = new ArrayList<Phong>();
		dsTang = new ArrayList<Integer>();
		 ICON_SAN_SANG = loadIcon("/icon/PhongTrong.png");
		    ICON_DANG_SU_DUNG = loadIcon("/icon/PhongDat.png");
		    ICON_CHO_DON_DEP = loadIcon("/icon/PhongChuaDon.png");
		    ICON_DAT_TRUOC = loadIcon("/icon/PhongDatTruoc.png");
		//Ket noi DB
		
		ConnectDB.getInstance().connect(); // mở kết nối
		qlDatPhong_dao = new QuanLyDatPhong_DAO();
		qlKhachHang_dao = new QuanLyKhachHang_DAO();
		qlNhanVien_dao = new QuanLyNhanVien_DAO();
		qlPhong_dao = new QuanLyPhong_DAO();
		dv_dao = new DichVu_DAO();

		
		
		//Trang chính
		JPanel pNor = new JPanel();
		JLabel lblTitle = new JLabel("QUẢN LÝ ĐẶT PHÒNG KHÁCH SẠN MINH TÂM MASSAGE");
		lblTitle.setFont(new Font("Arial", Font.BOLD, 25));
		pNor.setBackground(new Color(82, 181, 235));
		pNor.add(lblTitle);
		
		JPanel pMain = new JPanel(new BorderLayout());
		//BÊN TRÊN TRÁI
		// Panel top chứa cả 2 bên
		JPanel pMainTop = new JPanel(new BorderLayout());
		pMainTop.setOpaque(false);

		// ===== BÊN TRÁI =====
		JPanel pMainTopLeft = new JPanel(new FlowLayout(FlowLayout.LEFT));
		 dsTang = qlDatPhong_dao.getAllTangFromDb();
		JLabel lblTang = new JLabel("Danh sách các tầng: ");
		JComboBox<String> cmbTang = new JComboBox<>();
		
		cmbTang.addItem("Tất cả");
		for (Integer tang : dsTang) {
			cmbTang.addItem("Tầng "+tang);
		}
		cmbTang.setBackground(Color.WHITE);
		cmbTang.setFont(new Font("Arial", Font.PLAIN, 20));
		lblTang.setFont(new Font("Arial", Font.PLAIN, 20));
		cmbTang.setPreferredSize(new Dimension(200, 35));

		pMainTopLeft.add(lblTang);
		pMainTopLeft.add(cmbTang);
		pMainTopLeft.setOpaque(false);

		// ===== BÊN GIỮA =====
		JPanel pMainTopMid = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
		pMainTopMid.setOpaque(false);

		// Label tiêu đề
		JLabel lblLoaiPhong = new JLabel("Loại phòng:");
		lblLoaiPhong.setFont(new Font("Arial", Font.BOLD, 20));
		pMainTopMid.add(lblLoaiPhong);

		// Tạo các checkbox
		Font fontCheck = new Font("Arial", Font.BOLD, 16);
		JCheckBox cbStandard = new JCheckBox("Standard");
		JCheckBox cbDeluxe = new JCheckBox("Deluxe");
		JCheckBox cbSuite = new JCheckBox("Suite");
		cbStandard.setOpaque(false);
		cbDeluxe.setOpaque(false);
		cbSuite.setOpaque(false);
		cbStandard.setFont(fontCheck);
		cbDeluxe.setFont(fontCheck);
		cbSuite.setFont(fontCheck);

		// Thêm vào panel chính
		pMainTopMid.add(cbStandard);
		pMainTopMid.add(cbDeluxe);
		pMainTopMid.add(cbSuite);

		
		
		// ===== BÊN PHẢI =====
		JPanel pMainTopRight = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		JTextField txtSearch = new JTextField(15); // ô nhập
		txtSearch.setPreferredSize(new Dimension(120,30));
	
		ImageIcon iconTimKiem = new ImageIcon(getClass().getResource("/icon/timkiem.png"));

		// Resize ảnh 
		Image img = iconTimKiem.getImage();
		Image newImg = img.getScaledInstance(20, 20, Image.SCALE_SMOOTH);
		ImageIcon scaledIcon = new ImageIcon(newImg);

		JLabel lblIcon = new JLabel(scaledIcon);
		
		
		pMainTopRight.add(txtSearch);
		pMainTopRight.add(lblIcon);   // thêm icon thay vì button
		pMainTopRight.setOpaque(false);


		// Add vào pMainTop
		pMainTop.add(pMainTopLeft, BorderLayout.WEST);
		pMainTop.add(pMainTopMid,BorderLayout.CENTER);
		pMainTop.add(pMainTopRight, BorderLayout.EAST);

		// Add vào pMain (CENTER)
		pMain.add(pMainTop, BorderLayout.NORTH);
		
		// ===== PANEL CHÚ THÍCH =====
		JPanel pLegend = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
		pLegend.setOpaque(false);

		// Ô màu đỏ + chữ "Đã đặt"
		JLabel redBox = new JLabel();
		redBox.setPreferredSize(new Dimension(20, 20));
		redBox.setOpaque(true);
		redBox.setBackground(Color.RED);
		JLabel lblRed = new JLabel("Đã đặt");
		pLegend.add(redBox);
		pLegend.add(lblRed);

		// Ô màu vàng + chữ "Đang chờ dọn dẹp"
		JLabel yellowBox = new JLabel();
		yellowBox.setPreferredSize(new Dimension(20, 20));
		yellowBox.setOpaque(true);
		yellowBox.setBackground(Color.YELLOW);
		JLabel lblYellow = new JLabel("Đang chờ dọn dẹp");
		pLegend.add(yellowBox);
		pLegend.add(lblYellow);

		// Ô màu xanh lá + chữ "Sẵn sàng nhận khách"
		JLabel greenBox = new JLabel();
		greenBox.setPreferredSize(new Dimension(20, 20));
		greenBox.setOpaque(true);
		greenBox.setBackground(Color.GREEN);
		JLabel lblGreen = new JLabel("Sẵn sàng nhận khách");
		pLegend.add(greenBox);
		pLegend.add(lblGreen);

	
		
		// Ô màu xanh + chữ "Đang đặt trước"
		JLabel blueBox = new JLabel();
		blueBox.setPreferredSize(new Dimension(20, 20));
		blueBox.setOpaque(true);
		blueBox.setBackground(new Color(20, 69, 97));
		JLabel lblBlue = new JLabel("Đang đặt trước");
		pLegend.add(blueBox);
		pLegend.add(lblBlue);

		// Add vào dưới cùng
		pMain.add(pLegend, BorderLayout.SOUTH);

		
		// Panel chứa danh sách phòngs
		JPanel pMainMid = new JPanel(new BorderLayout());
		
		JPanel pMainLeft = new JPanel();
		pMainMid.setOpaque(false);

		JButton btnPhongTrong = new JButton("Hiển thị phòng trống");
		JButton btnPhongDat = new JButton("Hiển thị phòng đang sử dụng");
		btnPhongDat.setFont(new Font("Arial", Font.BOLD, 16));
		btnPhongTrong.setFont(new Font("Arial", Font.BOLD, 16));
		Dimension btnSize = new Dimension(270, 40); 
		btnPhongDat.setBackground(new Color(99, 58, 76)); 
		btnPhongDat.setForeground(Color.WHITE); 
		btnPhongTrong.setBackground(new Color(99, 58, 76)); 
		btnPhongTrong.setForeground(Color.WHITE); 



		btnPhongDat.setPreferredSize(btnSize);
		btnPhongTrong.setPreferredSize(btnSize);
		
		pMainLeft.setPreferredSize(new Dimension(300, 150));
		pMainLeft.setBackground(new Color(255, 255, 204)); 

		pMainLeft.add(btnPhongDat);
		pMainLeft.add(btnPhongTrong);
		
		JLabel lblThoiGian; 
		 lblThoiGian = new JLabel("Ngày giờ hiện tại: ");
		 lblThoiGian.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));
		lblThoiGian.setFont(new Font("Arial", Font.BOLD, 16));
		lblThoiGian.setForeground(Color.BLACK);
		
		pMainLeft.add(lblThoiGian);
		
		lblNgayHienTai = new JLabel();
		lblNgayHienTai.setFont(new Font("Arial",Font.BOLD, 25));
		lblNgayHienTai.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));
		lblThoiGianHienTai = new JLabel();
		lblThoiGianHienTai.setFont(new Font("Arial",Font.BOLD, 50));
		clock();
		
		pMainLeft.add(lblNgayHienTai);
		pMainLeft.add(lblThoiGianHienTai);
		
		
		// PMain
		
		
		 dsPhong = qlDatPhong_dao.getAllPhongFromDb();
		JPanel pMainCenter = new JPanel(new GridLayout(0,5,30,30));
		pMainCenter.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
		
		// Hiển thị tất cả các phòng lên

		loadTatCaPhong(pMainCenter);
			JScrollPane scp = new JScrollPane(pMainCenter);	
			cmbTang.addActionListener(e->{
				String selectedItem = (String) cmbTang.getSelectedItem();
				if (selectedItem.equalsIgnoreCase("Tất cả")) {
					loadTatCaPhong(pMainCenter);
				}else {
					int soTang = Integer.parseInt(selectedItem.replace("Tầng ",""));
					loadPhongTheoTang(soTang, pMainCenter);
				}
			});

		pMainMid.add(scp,BorderLayout.CENTER);
		pMainMid.add(pMainLeft,BorderLayout.WEST);
		
		pMain.add(pMainMid);

		pMain.setBackground(new Color(240, 240, 194));
		
		add(pNor, BorderLayout.NORTH);
		add(pMain,BorderLayout.CENTER);

		// ===== Khai báo hình ảnh cho menu chính =====
				imghethong = new ImageIcon(getClass().getResource("/icon/hethong.png"));
				imgdanhmuc = new ImageIcon(getClass().getResource("/icon/danhmuc.png"));
				imgtimkiem = new ImageIcon(getClass().getResource("/icon/timkiem.png"));
				imgthongke = new ImageIcon(getClass().getResource("/icon/thongke.png"));
				imgxuly    = new ImageIcon(getClass().getResource("/icon/xuly.png"));

				// ===== Khai báo hình ảnh cho menu con =====
				// Hệ thống
				imgTrangChu = new ImageIcon(getClass().getResource("/icon/trangchu.png"));
				imgTaiKhoan = new ImageIcon(getClass().getResource("/icon/taikhoan.png"));
				imgTroGiup  = new ImageIcon(getClass().getResource("/icon/trogiup.png"));
				imgDangXuat = new ImageIcon(getClass().getResource("/icon/dangxuat.png"));
				imgThoat    = new ImageIcon(getClass().getResource("/icon/thoat.png"));

				// Danh mục
				imgPhong     = new ImageIcon(getClass().getResource("/icon/phong.png"));
				imgKhachHang = new ImageIcon(getClass().getResource("/icon/khachhang.png"));
				imgNhanVien  = new ImageIcon(getClass().getResource("/icon/nhanvien.png"));
				imgDichVu    = new ImageIcon(getClass().getResource("/icon/dichvu.png"));
				imgKhuyenMai = new ImageIcon(getClass().getResource("/icon/khuyenmai.png"));

				// Tìm kiếm
				imgPhieuDatPhong = new ImageIcon(getClass().getResource("/icon/phieudatphong.png"));

				// Xử lý
				imgDatPhong = new ImageIcon(getClass().getResource("/icon/datphong.png"));
				imgHoaDon   = new ImageIcon(getClass().getResource("/icon/hoadon.png"));

				// Thống kê
				imgDoanhThu  = new ImageIcon(getClass().getResource("/icon/doanhthu.png"));
				imgThongKeKH = new ImageIcon(getClass().getResource("/icon/tkkhachhang.png"));

				
				

				//menu
				hethong = new JMenu("Hệ thống");
				hethong.setIcon(resizeIcon(imghethong, 20, 20));
				danhmuc = new JMenu("Danh mục");
				danhmuc.setIcon(resizeIcon(imgdanhmuc,20, 20));
				timkiem = new JMenu("Tìm kiếm");
				timkiem.setIcon(resizeIcon(imgtimkiem,20, 20));
				thongke = new JMenu("Thống kê");
				thongke.setIcon(resizeIcon(imgthongke,20, 20));
				xuly = new JMenu("Xử lý");
				xuly.setIcon(resizeIcon(imgxuly,20, 20));
				//menuItem
				//hethong
				itemtrangchu = new JMenuItem("Trang chủ", resizeIcon(imgTrangChu, 20, 20));
				itemtaikhoan = new JMenuItem("Tài khoản", resizeIcon(imgTaiKhoan, 20, 20));
				itemtrogiup = new JMenuItem("Trợ giúp", resizeIcon(imgTroGiup, 20, 20));
				itemdangxuat = new JMenuItem("Đăng xuất", resizeIcon(imgDangXuat, 20, 20));
				itemthoat = new JMenuItem("Thoát", resizeIcon(imgThoat, 16, 16));
				//danhmuc
				itemqlphong = new JMenuItem("Quản lý phòng", resizeIcon(imgPhong, 20, 20));
				itemqlkhachhang = new JMenuItem("Quản lý khách hàng", resizeIcon(imgKhachHang, 20, 20));
				itemqlnhanvien = new JMenuItem("Quản lý nhân viên", resizeIcon(imgNhanVien, 20, 20));
				itemqldichvu = new JMenuItem("Quản lý dịch vụ", resizeIcon(imgDichVu, 20, 20));
				itemkhuyenmai = new JMenuItem("Khuyến mãi", resizeIcon(imgKhuyenMai, 20, 20));
				//timkiem
				itemphieudatphong = new JMenuItem("phiếu đặt phòng", resizeIcon(imgPhieuDatPhong, 20, 20));
				itemtimkiemkhachhang = new JMenuItem("Khách hàng",resizeIcon(imgKhachHang, 20, 20));		
				itemtimkiemnhanvien = new JMenuItem("Nhân viên",resizeIcon(imgNhanVien, 20, 20));
				//xuly
				itemdatphong = new JMenuItem("Đặt phòng", resizeIcon(imgDatPhong, 20, 20));
				itemhoadon = new JMenuItem("Hóa đơn", resizeIcon(imgHoaDon, 20, 20));
				itemdatdichvu = new JMenuItem("Đặt dịch vụ",resizeIcon(imgDichVu, 20, 20));
				//thongke
				itemDoanhThu = new JMenuItem("Doanh thu",resizeIcon(imgDatPhong, 20, 20));
				
			
				itemkhachhang = new JMenuItem("Khách hàng");
				itemkhachhang = new JMenuItem("Khách hàng",resizeIcon(imgThongKeKH , 20, 20));
			
				
				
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
				
				//menubar
				menubar = new JMenuBar();
				menubar.setPreferredSize(new Dimension(0, 35));
				menubar.add(hethong);
				menubar.add(danhmuc);
				menubar.add(timkiem);
				menubar.add(xuly);
				menubar.add(thongke);
				menubar.add(Box.createRigidArea(new Dimension(1100, 0)));

				Image imgnhanvien = imgNhanVien.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
				ImageIcon iconNhanVien = new ImageIcon(imgnhanvien);
				
				
				String tenNV = login.tenNhanVien;
				String chucVu = login.chucVu;
				if (!chucVu.equalsIgnoreCase("Quản lý")) {
					itemtimkiemnhanvien.hide();
					itemqlnhanvien.hide();
				}
				JLabel lblNhanVien = new JLabel(chucVu+": "+ tenNV, iconNhanVien, JLabel.LEFT);
				lblNhanVien.setFont(new Font("Arial", Font.BOLD, 18));

				menubar.add(lblNhanVien);
				setJMenuBar(menubar);

				
				
				
				// Tạo font chữ to hơn
				Font menuFont = new Font("Arial", Font.BOLD, 16);
				Font itemFont = new Font("Arial", Font.PLAIN, 16);

				// Áp dụng cho menu chính
				hethong.setFont(menuFont);
				danhmuc.setFont(menuFont);
				timkiem.setFont(menuFont);
				thongke.setFont(menuFont);
				xuly.setFont(menuFont);

				// Áp dụng cho menu item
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
		
		
				itemdangxuat.addActionListener(e->{
					dispose();
					new login().setVisible(true);
					
				});
				
				itemthoat.addActionListener(e->{
					if (JOptionPane.showConfirmDialog(null, "Bạn chắc chắn muốn thoát?", "ĐÓNG CHƯƠNG TRÌNH",
					        JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
						System.exit(0);
					}
				});

				itemtrangchu.addActionListener(e->{
					dispose();
					new trangChu().setVisible(true);
				});
				itemqlphong.addActionListener(e->{
					dispose();
					new quanLyPhong().setVisible(true);
				});
				itemqlkhachhang.addActionListener(e->{
					dispose();
					new quanLyKhachHang().setVisible(true);
				});
				itemdatphong.addActionListener(e->{
					dispose();
			        new quanLyDatPhong().setVisible(true);
				});
				itemtrangchu.addActionListener(e->{
					dispose();
					new trangChu().setVisible(true);
				});
				
				itemkhachhang.addActionListener(e->{
					dispose();
					new quanLyKhachHang().setVisible(true);
				});
				itemDoanhThu.addActionListener(e->{
					dispose();
					new thongKe().setVisible(true);
				});
				itemtimkiemkhachhang.addActionListener(e->{
					dispose();
					new timKiemKhachHang().setVisible(true);
				});
				itemqldichvu.addActionListener(e->{
					dispose();
					new quanlyDV(dv_dao).setVisible(true);
				});
		
		
	}
				

	private ImageIcon loadIcon(String path) {
    ImageIcon icon = new ImageIcon(getClass().getResource(path));
    Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
    return new ImageIcon(img);
	}
	
	private void clock() {
		Thread clock = new Thread() {
			public void run() {
				try {
					for(;;) {
						Calendar calendar = new GregorianCalendar();
						int day = calendar.get(calendar.DAY_OF_MONTH);
						int month = calendar.get(calendar.MONTH) + 1;
						int year = calendar.get(calendar.YEAR);
						
						int hour = calendar.get(calendar.HOUR_OF_DAY);
						int minute= calendar.get(calendar.MINUTE);
						int second = calendar.get(calendar.SECOND);
						
						String gio = String.format("%02d:%02d:%02d", hour, minute, second);

						
						lblNgayHienTai.setText(day+"/"+month+"/"+year+"");
						lblThoiGianHienTai.setText(gio);
						sleep(1000);
					}					
				}catch (InterruptedException e) {
					e.printStackTrace();
				}
				
			}
		};
		
		clock.start();
	}


	public static void main(String[] args) {
		new quanLyDatPhong().setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
	}
	private ImageIcon resizeIcon(ImageIcon originalIcon, int width, int height) {
	    if (originalIcon == null) return null; 
	    Image img = originalIcon.getImage();
	    Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
	    return new ImageIcon(newImg);
	}
	

	
	
	
//---------------------------------- HÀM LOAD PHÒNG THEO TẦNG ------------------------------- //
	
	private void loadPhongTheoTang (int tang, JPanel pMainCenter) {
		pMainCenter.removeAll();

		ArrayList<Phong> dsPhongTheoTang = qlDatPhong_dao.getPhongTheoTang(tang);
		for (Phong ph : dsPhongTheoTang) {
//			if (ph.getTang()!= tang) continue;
			String tenPhong = "Phòng " + ph.getSoPhong();
			String trangThai = ph.getTrangThai().getTenTrangThai();
			JPanel roomPanel = new JPanel(new BorderLayout());
			roomPanel.setPreferredSize(new Dimension(200,220));
			
			JButton btnRoom = new JButton();
			btnRoom.setPreferredSize(new Dimension(200,200));
			btnRoom.setOpaque(false);
			btnRoom.setContentAreaFilled(false);
			btnRoom.setBorderPainted(false);
			btnRoom.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		
			
	
			if (trangThai.equalsIgnoreCase("Sẵn sàng")) {
				btnRoom.setIcon(ICON_SAN_SANG);
				btnRoom.addActionListener(e -> {
				    JDialog datPhong = new JDialog(this, "Đặt phòng", true); 
				    datPhong.getContentPane().setBackground(new Color(224, 224, 224)); 
				    datPhong.setSize(1400, 950);
				    datPhong.setLocationRelativeTo(this); 
				   
				    datPhong.setLayout(new BorderLayout());
				     datePickerCheckIn = new DatePicker();
				     timePickerCheckIn = new TimePicker();

				     datePickerCheckOut = new DatePicker();
				     timePickerCheckOut = new TimePicker();
				     
				  // Cố định giờ check-out là 12:00 trưa
				     
				     timePickerCheckOut.setTime(LocalTime.of(12, 0));
				     timePickerCheckOut.setEnabled(false);

				    JLabel lblngayCheckIn, lblNgayCheckOut;
				    Dimension pickerSize = new Dimension(150, 30);
				    datePickerCheckIn.setPreferredSize(pickerSize);
				    timePickerCheckIn.setPreferredSize(pickerSize);
				    datePickerCheckIn.setMaximumSize(pickerSize);
				    timePickerCheckIn.setMaximumSize(pickerSize);

				    datePickerCheckOut.setPreferredSize(pickerSize);
				    timePickerCheckOut.setPreferredSize(pickerSize);
				    datePickerCheckOut.setMaximumSize(pickerSize);
				    timePickerCheckOut.setMaximumSize(pickerSize);
				    
				    timePickerCheckIn.getComponentTimeTextField().setEditable(true);
				    timePickerCheckOut.getComponentTimeTextField().setEditable(true);
				    timePickerCheckIn.getSettings().setAllowKeyboardEditing(true);
				    timePickerCheckOut.getSettings().setAllowKeyboardEditing(true);


				    JPanel pTTDat = new JPanel(new BorderLayout());
				    pTTDat.setOpaque(false);
				    
				    Box boxThongTinKH = Box.createVerticalBox();
				 
				    Border vien = BorderFactory.createLineBorder(Color.BLACK);
				    boxThongTinKH.setBorder(BorderFactory.createTitledBorder(vien,"Chi tiết thông tin khách hàng"));
				    
				    pTTDat.add(boxThongTinKH,BorderLayout.CENTER);
				 
				
				    // Tiêu đề
				    
				    JLabel lblTitle = new JLabel("TẠO THÔNG TIN ĐẶT PHÒNG - "+tenPhong, SwingConstants.LEFT);
				    lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
				    lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
				    lblTitle.setForeground(Color.RED);
				    pTTDat.add(lblTitle,BorderLayout.NORTH);
				    
				    Box b1,b2,b3,b4,b5, bMess;
				    boxThongTinKH.add(Box.createVerticalStrut(10));
				    
				    boxThongTinKH.add(b1 = Box.createHorizontalBox());
			
				    b1.add(lblngayCheckIn = new JLabel("Ngày check in:"));
				    b1.add(Box.createHorizontalStrut(10));
				    b1.add(datePickerCheckIn);
				    b1.add(Box.createHorizontalStrut(15));
				    b1.add(new JLabel("Giờ:"));
				    b1.add(Box.createHorizontalStrut(10));
				    b1.add(timePickerCheckIn);
				    b1.add(Box.createHorizontalStrut(20));
				    b1.add(lblNgayCheckOut = new JLabel("Ngày check out:"));
				    b1.add(Box.createHorizontalStrut(10));
				    b1.add(datePickerCheckOut);
				    b1.add(Box.createHorizontalStrut(15));
				    b1.add(new JLabel("Giờ:"));
				    b1.add(Box.createHorizontalStrut(10));
				    b1.add(timePickerCheckOut);
				    
				    b1.setAlignmentX(Component.LEFT_ALIGNMENT);
				    b1.setAlignmentY(Component.TOP_ALIGNMENT);
				    
				    boxThongTinKH.add(Box.createVerticalStrut(10));
				    
				    JLabel lblTen, lblGioiTinh;		
				   
			
				    String[] gt = {"Nam","Nữ"};
				    Dimension textField = new Dimension(300,30);
				    Dimension cmb = new Dimension(200,30);
				    boxThongTinKH.add(b2 = Box.createHorizontalBox());
				    b2.add(lblTen = new JLabel("Tên khách hàng:"));
				    b2.add(Box.createHorizontalStrut(10));
				    b2.add(txtTen = new JTextField());
				    txtTen.setPreferredSize(textField);
				    txtTen.setMaximumSize(textField);
				    txtTen.setMinimumSize(textField);
				    b2.add(Box.createHorizontalStrut(40));
				    b2.add(lblGioiTinh = new JLabel("Giới tính:"));
				    b2.add(Box.createHorizontalStrut(10));
				    b2.add(cmbGioiTinh = new JComboBox<String>(gt));
				    cmbGioiTinh.setPreferredSize(cmb);
				    cmbGioiTinh.setMaximumSize(cmb);
				    cmbGioiTinh.setMinimumSize(cmb);
				    b2.setAlignmentX(Component.LEFT_ALIGNMENT);
				    b2.setAlignmentY(Component.TOP_ALIGNMENT);

				    boxThongTinKH.add(Box.createVerticalStrut(10));
				    
				    JLabel lblSoCCCD, lblQueQuan;
				  
			
				    boxThongTinKH.add(b3 = Box.createHorizontalBox());
				    b3.add(lblSoCCCD = new JLabel("Số CCCD: "));
				    b3.add(Box.createHorizontalStrut(10));
				    b3.add(txtSoCCCD = new JTextField());
				    txtSoCCCD.setPreferredSize(textField);
				    txtSoCCCD.setMaximumSize(textField);
				    txtSoCCCD.setMinimumSize(textField);
				    txtSoCCCD.requestFocus();
				    b3.add(Box.createHorizontalStrut(40));
				    b3.add(lblQueQuan = new JLabel("Quê quán:"));
				    b3.add(Box.createHorizontalStrut(10));
				    String[] tinhThanh = {
				    	    "An Giang", "Bà Rịa - Vũng Tàu", "Bắc Giang", "Bắc Kạn", "Bạc Liêu", "Bắc Ninh",
				    	    "Bến Tre", "Bình Định", "Bình Dương", "Bình Phước", "Bình Thuận", "Cà Mau",
				    	    "Cần Thơ", "Cao Bằng", "Đà Nẵng", "Đắk Lắk", "Đắk Nông", "Điện Biên", "Đồng Nai",
				    	    "Đồng Tháp", "Gia Lai", "Hà Giang", "Hà Nam", "Hà Nội", "Hà Tĩnh", "Hải Dương",
				    	    "Hải Phòng", "Hậu Giang", "Hòa Bình", "Hưng Yên", "Khánh Hòa", "Kiên Giang",
				    	    "Kon Tum", "Lai Châu", "Lâm Đồng", "Lạng Sơn", "Lào Cai", "Long An", "Nam Định",
				    	    "Nghệ An", "Ninh Bình", "Ninh Thuận", "Phú Thọ", "Phú Yên", "Quảng Bình",
				    	    "Quảng Nam", "Quảng Ngãi", "Quảng Ninh", "Quảng Trị", "Sóc Trăng", "Sơn La",
				    	    "Tây Ninh", "Thái Bình", "Thái Nguyên", "Thanh Hóa", "Thừa Thiên Huế", "Tiền Giang",
				    	    "Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", "Vĩnh Long", "Vĩnh Phúc", "Yên Bái","Khác"
				    	};
				    b3.add(cmbQueQuan = new JComboBox<String>(tinhThanh));
				    cmbQueQuan.setPreferredSize(cmb);
				    cmbQueQuan.setMaximumSize(cmb);
				    cmbQueQuan.setMinimumSize(cmb);
				    b3.setAlignmentX(Component.LEFT_ALIGNMENT);
				    b3.setAlignmentY(Component.TOP_ALIGNMENT);
				    
				    boxThongTinKH.add(Box.createVerticalStrut(10));
				    
				    JLabel lblNgaySinh, lblQuocTich;
				
				     datePickerNgaySinh  = new DatePicker();
				    datePickerNgaySinh.setPreferredSize(pickerSize);
				    datePickerNgaySinh.setMaximumSize(pickerSize);
				    datePickerCheckIn.setMinimumSize(pickerSize);
				    
				    boxThongTinKH.add(b4 = Box.createHorizontalBox());
				    b4.add(lblNgaySinh = new JLabel("Ngày sinh:"));
				    b4.add(Box.createHorizontalStrut(10));
				    b4.add(datePickerNgaySinh);					 
				    b4.add(Box.createHorizontalStrut(190));
				    b4.add(lblQuocTich = new JLabel("Quốc tịch:"));
				    b4.add(Box.createHorizontalStrut(10));
				    String[] quocTich = { "Việt Nam",
				    	    "Trung Quốc",
				    	    "Hàn Quốc",
				    	    "Nhật Bản",
				    	    "Hoa Kỳ",
				    	    "Anh",
				    	    "Pháp",
				    	    "Đức",
				    	    "Úc",
				    	    "Canada",
				    	    "Singapore",
				    	    "Thái Lan",
				    	    "Malaysia",
				    	    "Nga",
				    	    "Khác"};
				    b4.add(cmbQuocTich = new JComboBox<String>(quocTich));
				    cmbQuocTich.setPreferredSize(cmb);
				    cmbQuocTich.setMaximumSize(cmb);
				    cmbQuocTich.setMinimumSize(cmb);
				    b4.setAlignmentX(Component.LEFT_ALIGNMENT);
				    b4.setAlignmentY(Component.TOP_ALIGNMENT);					    
				  
				    boxThongTinKH.add(Box.createVerticalStrut(10));
				    
				    JLabel lblDiaChi, lblEmail;
			
				    
				    boxThongTinKH.add(b5 = Box.createHorizontalBox());
				    b5.add(lblDiaChi = new JLabel("Địa chỉ:"));
				    b5.add(Box.createHorizontalStrut(10));
				    b5.add(txtDiaChi = new JTextField());
				    txtDiaChi.setPreferredSize(textField);
				    txtDiaChi.setMaximumSize(textField);
				    txtDiaChi.setMinimumSize(textField);
				    b5.add(Box.createHorizontalStrut(40));
				    b5.add(lblEmail = new JLabel("Email:"));
				    b5.add(Box.createHorizontalStrut(10));
				    b5.add(txtEmail = new JTextField());
				    txtEmail.setPreferredSize(textField);
				    txtEmail.setMaximumSize(textField);
				    txtEmail.setMinimumSize(textField);
				    b5.setAlignmentX(Component.LEFT_ALIGNMENT);
				    b5.setAlignmentY(Component.TOP_ALIGNMENT);			
				    
				    //Chỉnh label đều bên trái
				    Dimension labelLeftSize = lblTen.getPreferredSize();
				    lblngayCheckIn.setPreferredSize(labelLeftSize);
				    
				    lblSoCCCD.setPreferredSize(labelLeftSize);
				    lblSoCCCD.setMaximumSize(labelLeftSize);
				    lblSoCCCD.setMinimumSize(labelLeftSize);
				    
				    lblNgaySinh.setPreferredSize(labelLeftSize);
				    lblNgaySinh.setMaximumSize(labelLeftSize);
				    lblNgaySinh.setMinimumSize(labelLeftSize);
				    
				    lblDiaChi.setPreferredSize(labelLeftSize);
				    lblDiaChi.setMaximumSize(labelLeftSize);
				    lblDiaChi.setMinimumSize(labelLeftSize);
				    
				    lblTen.setPreferredSize(labelLeftSize);
				    lblTen.setMaximumSize(labelLeftSize);
				    lblTen.setMinimumSize(labelLeftSize);
				    
				    //Chỉnh label đều bên phải
				    Dimension labelRightSize = lblQuocTich.getPreferredSize();
				    lblGioiTinh.setPreferredSize(labelRightSize);
				    lblGioiTinh.setMaximumSize(labelRightSize);
				    lblGioiTinh.setMinimumSize(labelRightSize);
				   
				    lblQueQuan.setPreferredSize(labelRightSize);
				    lblQueQuan.setMaximumSize(labelRightSize);
				    lblQueQuan.setMinimumSize(labelRightSize);
				    
				  
				    
				    lblEmail.setPreferredSize(labelRightSize);
				    lblEmail.setMaximumSize(labelRightSize);
				    lblEmail.setMinimumSize(labelRightSize);
				    
				    
				    boxThongTinKH.add(Box.createVerticalStrut(10));
				    Box bSdt;
				    boxThongTinKH.add(bSdt = Box.createHorizontalBox());
				    JLabel lblSdt = new JLabel("Số điện thoại:");
				    bSdt.add(lblSdt);
				    bSdt.add(Box.createHorizontalStrut(10));
				    bSdt.add(txtSoDienThoai = new JTextField());
				    txtSoDienThoai.setPreferredSize(textField);
				    txtSoDienThoai.setMaximumSize(textField);
				    txtSoDienThoai.setMinimumSize(textField);
				    bSdt.setAlignmentX(LEFT_ALIGNMENT);
				    bSdt.setAlignmentY(TOP_ALIGNMENT);
				    
				    lblSdt.setPreferredSize(lblTen.getPreferredSize());
				    lblSdt.setMaximumSize(lblTen.getPreferredSize());
				    lblSdt.setMinimumSize(lblTen.getPreferredSize());
				    
				    boxThongTinKH.add(bMess = Box.createHorizontalBox());
		
				    bMess.add(txtMess = new JTextField());
				    txtMess.setBorder(null);
				    txtMess.setEditable(false);
				    txtMess.setOpaque(false);
				    txtMess.setFocusable(false);
				    txtMess.setPreferredSize(textField);
				    txtMess.setMaximumSize(textField);
				    txtMess.setMinimumSize(textField);
				    Font fontMess = txtMess.getFont();
				    txtMess.setFont(new Font(fontMess.toString(), Font.ITALIC, 14));
				    txtMess.setForeground(Color.RED);
				    JButton btnKiemTra = new JButton("Kiểm tra khách hàng");
				    bMess.add(Box.createHorizontalStrut(40));
				    bMess.add(btnKiemTra);
				    btnKiemTra.setBackground(new Color(186, 196, 47));
				    txtTen.setEditable(false);
				    cmbGioiTinh.setEnabled(false);
				   
				    cmbQueQuan.setEnabled(false);
				    datePickerNgaySinh.setEnabled(false);
				    cmbQuocTich.setEnabled(false);
				    txtDiaChi.setEditable(false);
				    txtEmail.setEditable(false);
				    txtSoDienThoai.setEditable(false);
				    txtSoCCCD.setFocusable(true);
				    
				    bMess.setAlignmentX(Component.LEFT_ALIGNMENT);
				    bMess.setAlignmentY(Component.TOP_ALIGNMENT);		
				    
				    
				   
				    Box thongTinPhongThem = Box.createVerticalBox();
				    thongTinPhongThem.setPreferredSize(new Dimension(500, 300)); 
				    thongTinPhongThem.setMaximumSize(new Dimension(500, 300));

				    Box b6,b7,b8;
				   
				    thongTinPhongThem.setBorder(BorderFactory.createTitledBorder(vien,"Thêm phòng thuê khác"));
				    thongTinPhongThem.add(Box.createVerticalStrut(40));
				    
				    
				    thongTinPhongThem.add(b6 = Box.createHorizontalBox());
				    JLabel lblTang;
				 
				    JComboBox cmbTang = new JComboBox<>();
				    
				   
				    
				   
				    
				   

				    b6.add(lblTang = new JLabel("Tầng: "));
				    b6.add(Box.createHorizontalStrut(10));
				    b6.add(cmbTang);
				    cmbTang.setPreferredSize(cmb);
				    cmbTang.setMaximumSize(cmb);
				    cmbTang.setMinimumSize(cmb);
				    b6.setAlignmentX(Component.LEFT_ALIGNMENT);
				    b6.setAlignmentY(Component.TOP_ALIGNMENT);
				    
				    thongTinPhongThem.add(Box.createVerticalStrut(30));
				    thongTinPhongThem.add(b7 = Box.createHorizontalBox());
				    String[] col = {"Mã phòng","Số phòng","Loại phòng","Giá"};
				    DefaultTableModel mdlPhongThem = new DefaultTableModel(col,0);
				     tblPhongThem = new JTable();
				    JScrollPane scrPhongThem = new JScrollPane(tblPhongThem);
				    scrPhongThem.setViewportView(tblPhongThem = new JTable(mdlPhongThem));
				    tblPhongThem.setPreferredScrollableViewportSize(new Dimension(200,300));
				    tblPhongThem.setDefaultEditor(Object.class, null);
				  
				    b7.add(scrPhongThem);
				 
				    pTTDat.add(thongTinPhongThem,BorderLayout.EAST);
				    
				   
				    b7.setAlignmentX(Component.CENTER_ALIGNMENT);
				    b7.setAlignmentY(Component.CENTER_ALIGNMENT);
				    
				    thongTinPhongThem.add(Box.createVerticalStrut(30));
				    thongTinPhongThem.add(b8 = Box.createHorizontalBox());
				    JButton btnThem = new JButton("Thêm phòng");
				
				    b8.add(btnThem);
				    btnThem.setBackground(new Color(235, 214, 157));
				    b8.setAlignmentX(Component.RIGHT_ALIGNMENT);
				    b8.setAlignmentY(Component.BOTTOM_ALIGNMENT);
				    
				    
				    // Chi tiet phong them
				  
					   JComboBox  cmbPhongChonDichVu ;  
					
					   cmbPhongChonDichVu = new JComboBox<String>();
					   cmbPhongChonDichVu.addItem("");
					
				    
				    Box chiTietPhong;
				    Box b9, b10;
				    chiTietPhong = Box.createVerticalBox();
				    chiTietPhong.setPreferredSize(new Dimension(300,400));
				    chiTietPhong.setMaximumSize(new Dimension(300,400));
				    chiTietPhong.setMinimumSize(new Dimension(300,400));
				
				    chiTietPhong.setBorder(BorderFactory.createTitledBorder(vien, "Thông tin các phòng được chọn"));
				     			  
				    String[] column = {"Mã phòng", "Tên phòng","Loại Phòng","Tầng","Giá","Ngày check in","Ngày check out"};
				    mdlPhongChon = new DefaultTableModel(column,0);
				 

				    JScrollPane scrPhongChon = new JScrollPane(tblPhongChon);
				  
				    scrPhongChon.setViewportView(tblPhongChon = new JTable(mdlPhongChon));
				    tblPhongChon.setPreferredScrollableViewportSize(new Dimension(300, 500));
				    tblPhongChon.setFillsViewportHeight(true);
				    tblPhongChon.setDefaultEditor(Object.class, null);

				    chiTietPhong.add(b9 = Box.createHorizontalBox());
				    b9.add(scrPhongChon);
				    
				    DecimalFormat df = new DecimalFormat("#,###" + " VNĐ");
				    String giaFormatted = df.format(ph.getLoaiPhong().getGiaPhong());
				    
				 

				    // Tạo dòng dữ liệu
				    Object[] row = {
				        ph.getMaPhong(),
				        "Phòng " + ph.getSoPhong(),
				        ph.getLoaiPhong().getTenLoaiPhong(),
				        ph.getTang(),
				        giaFormatted,
				        "",""
				    };
				    
				    cmbPhongChonDichVu.addItem("Phòng " + ph.getSoPhong());

					  
				    
				    // Thêm vào bảng
				    mdlPhongChon.addRow(row);
				    tblPhongChon.setFont(new Font("Segoe UI", Font.PLAIN, 14));
				    JLabel lblSoLuongPhong, lblSo;					   					    
				   chiTietPhong.add(b10 = Box.createHorizontalBox());
				   b10.add(lblSoLuongPhong = new JLabel("Số lượng phòng đặt: "));
				   int soLuongPhong = mdlPhongChon.getRowCount();
				   b10.add(lblSo = new JLabel(String.valueOf(soLuongPhong)));
				   b10.add(Box.createHorizontalStrut(50));
				   JButton btnXoaPhong = new JButton("Xóa phòng");
				   b10.add(btnXoaPhong);
				   btnXoaPhong.setBackground(new Color(99, 23, 29));
				  btnXoaPhong.setForeground(Color.WHITE);
				   b10.setAlignmentX(Component.RIGHT_ALIGNMENT);
				   
				  
				    
				
				   
				 
				   
				   // Các dịch vụ
				   JPanel pFooter = new JPanel(new BorderLayout());
				   
				   Box bangDichVu = Box.createVerticalBox();
				   Box b11;
				   bangDichVu.add(b11 = Box.createHorizontalBox());
				   bangDichVu.setBorder(BorderFactory.createTitledBorder(vien,"Thông tin dịch vụ của phòng"));
				   bangDichVu.add(b11 = Box.createHorizontalBox());
				   String[] colDichVu = {"Số phòng","Tầng","Tên dịch vụ","Loại dịch vụ","Số lượng","Đơn vị tính","Giá","Thời gian đặt"};
				   mdlDichVu = new DefaultTableModel(colDichVu,0 );
				   JScrollPane scrDichVu = new JScrollPane(tblDichVu);
				   scrDichVu.setViewportView(tblDichVu = new JTable(mdlDichVu));
				   tblDichVu.setPreferredScrollableViewportSize(new Dimension(300,300));
				   tblDichVu.setDefaultEditor(Object.class, null);
				   b11.add(scrDichVu);
				   pFooter.add(bangDichVu,BorderLayout.CENTER);
				  
				   Box chonDichVu = Box.createVerticalBox();
				   JLabel lblChonDichVu, lblPhongChonDichVu, lblLoaiDichVu;
				   JComboBox cmbChonDichVu,cmbLoaiDichVu;
				  
				   chonDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Chọn dịch vụ"));
				   chonDichVu.setPreferredSize(new Dimension(600,100));
				   chonDichVu.setMaximumSize(new Dimension(600,100));
				   chonDichVu.setMinimumSize(new Dimension(600,100));
				   Box b12,b13,b14,b15,b16;
				 
				   chonDichVu.add(b12 = Box.createHorizontalBox());
				   b12.add(lblPhongChonDichVu = new JLabel("Chọn phòng cần thêm dịch vụ:"));	
				   b12.add(Box.createHorizontalStrut(10));
				   b12.add(cmbPhongChonDichVu);
				   cmbPhongChonDichVu.setSelectedIndex(0);
				 
				   cmbPhongChonDichVu.setPreferredSize(cmb);
				   cmbPhongChonDichVu.setMaximumSize(cmb);
				   cmbPhongChonDichVu.setMinimumSize(cmb);
				   b12.setAlignmentX(Component.LEFT_ALIGNMENT);
				   b12.setAlignmentY(Component.TOP_ALIGNMENT);
				   
				   
				
				   chonDichVu.add(b13 = Box.createHorizontalBox());
				   b13.add(lblLoaiDichVu = new JLabel("Loại dịch vụ:"));
				   b13.add(Box.createHorizontalStrut(5));
				   b13.add(cmbLoaiDichVu = new JComboBox<String>());
				   cmbLoaiDichVu.setPreferredSize(cmb);
				   cmbLoaiDichVu.setMaximumSize(cmb);
				   cmbLoaiDichVu.setMinimumSize(cmb);
				   ArrayList<String> dsDV = qlDatPhong_dao.getDsLoaiDichVu();
				   cmbLoaiDichVu.addItem("Tất cả");
				   for (String dsdv : dsDV) {
					   cmbLoaiDichVu.addItem(dsdv);
				   }
				  
				   b13.setAlignmentX(Component.LEFT_ALIGNMENT);
				   b13.setAlignmentY(Component.TOP_ALIGNMENT);
				   
				   
				   chonDichVu.add(b14 = Box.createHorizontalBox());
				
				   b14.add(lblChonDichVu = new JLabel("Chọn dịch vụ:"));
				   b14.add(Box.createHorizontalStrut(5));
				   b14.add(cmbChonDichVu = new JComboBox<String>());
				   cmbChonDichVu.setPreferredSize(new Dimension(300,40));
				   cmbChonDichVu.setMaximumSize(new Dimension(300,40));
				   cmbChonDichVu.setMinimumSize(new Dimension(300,40));
				   b14.setAlignmentX(Component.LEFT_ALIGNMENT);
				   b14.setAlignmentX(Component.TOP_ALIGNMENT);
				   
				   
				   lblLoaiDichVu.setPreferredSize(lblPhongChonDichVu.getPreferredSize());
				   lblLoaiDichVu.setMaximumSize(lblPhongChonDichVu.getPreferredSize());
				   lblLoaiDichVu.setMinimumSize(lblPhongChonDichVu.getPreferredSize());
				   lblChonDichVu.setPreferredSize(lblPhongChonDichVu.getPreferredSize());
				   lblChonDichVu.setMaximumSize(lblPhongChonDichVu.getPreferredSize());
				   lblChonDichVu.setMinimumSize(lblPhongChonDichVu.getPreferredSize());
				   b14.setAlignmentX(Component.LEFT_ALIGNMENT);
				   b14.setAlignmentY(Component.TOP_ALIGNMENT);
				   
				   JPanel nutHoanThanh = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 30));
				   JButton btnDatPhong = new JButton("NHẬN PHÒNG");
				   btnDatPhong.setBackground(new Color(42, 98, 120));
				   btnDatPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
				   btnDatPhong.setForeground(Color.white);
				   JButton btnDatTruoc = new JButton("ĐẶT TRƯỚC");
				   btnDatTruoc.setBackground(new Color(255, 5, 5));
				   btnDatTruoc.setFont(new Font("Segoe UI", Font.BOLD, 20));
				   btnDatTruoc.setForeground(Color.white);
				   JButton btnHuy = new JButton("HỦY");
				   btnHuy.setBackground(new Color(64, 16, 48));
				   btnHuy.setFont(new Font("Segoe UI", Font.BOLD, 20));
				   btnHuy.setForeground(Color.white);
				  

				   nutHoanThanh.add(btnDatPhong);
				   nutHoanThanh.add(btnDatTruoc);
				   nutHoanThanh.add(btnHuy);

				   pFooter.add(nutHoanThanh, BorderLayout.SOUTH);

				   
				   ArrayList<DichVu> dsDv = qlDatPhong_dao.getAllDichVu();
				   for (DichVu dsdv : dsDv) {
					   cmbChonDichVu.addItem(dsdv.getTenDV());
				   }
				   
				   
				   chonDichVu.add(b15 = Box.createHorizontalBox());
				   JLabel lblsoLuongDV = new JLabel("Số lượng:");
				   SpinnerModel spinnerModel = new SpinnerNumberModel(0,0,100,1);
				   JSpinner soLuongDVSpinner = new JSpinner(spinnerModel);
				   soLuongDVSpinner.setFont(new Font("Segoe UI",Font.BOLD,15));
				   JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) soLuongDVSpinner.getEditor();
				   editor.getTextField().setEditable(false);

				   b15.add(lblsoLuongDV);
				   b15.add(Box.createHorizontalStrut(10));
				   b15.add(soLuongDVSpinner);
				   soLuongDVSpinner.setPreferredSize(new Dimension(50,50));
				   soLuongDVSpinner.setMaximumSize(new Dimension(50	,50));
				   soLuongDVSpinner.setMinimumSize(new Dimension(50,50));
				   lblsoLuongDV.setPreferredSize(lblPhongChonDichVu.getPreferredSize());
				   lblsoLuongDV.setMaximumSize(lblPhongChonDichVu.getPreferredSize());
				   lblsoLuongDV.setMinimumSize(lblPhongChonDichVu.getPreferredSize());
				   
				   b15.setAlignmentX(Component.LEFT_ALIGNMENT);
				   b15.setAlignmentY(Component.TOP_ALIGNMENT);
				  
				   chonDichVu.add(b16 = Box.createHorizontalBox());
				   JButton btnThemDichVu = new JButton("Thêm dịch vụ");
				   JButton btnXoaDichVu = new JButton("Xóa dịch vụ");
				   btnThemDichVu.setForeground(Color.WHITE);
				   btnThemDichVu.setBackground(new Color(82, 52, 102));
				   
				   btnXoaDichVu.setForeground(Color.WHITE);
				   btnXoaDichVu.setBackground(new Color(148, 42, 34));
				   b16.add(btnThemDichVu);
				   b16.add(Box.createHorizontalStrut(20));
				   b16.add(btnXoaDichVu);
				   
				   b16.setAlignmentX(Component.LEFT_ALIGNMENT);
				   b16.setAlignmentY(Component.TOP_ALIGNMENT);
				   
				   pFooter.add(chonDichVu, BorderLayout.EAST);					   
				    datPhong.add(pTTDat, BorderLayout.NORTH);
				    datPhong.add(chiTietPhong,BorderLayout.CENTER);
				    datPhong.add(pFooter,BorderLayout.SOUTH);
				   
				    cmbLoaiDichVu.addActionListener(a->{
				    	String loaidv = cmbLoaiDichVu.getSelectedItem().toString();
				    	if (loaidv.equalsIgnoreCase("Tất cả")) {
				    		 cmbChonDichVu.removeAllItems();
				    		 for (DichVu dsdv : dsDv) {					    		
								   cmbChonDichVu.addItem(dsdv.getTenDV());
							   }
				    	}else {
				    		ArrayList<DichVu> dsDvTheoLoai = qlDatPhong_dao.getDichVuTheoLoai(loaidv);
				    		 cmbChonDichVu.removeAllItems();
				    		for (DichVu dsdvtheoloai : dsDvTheoLoai) {
				    			cmbChonDichVu.addItem(dsdvtheoloai.getTenDV());
				    		}
				    	}
				    });
				    
				    
				    cmbTang.addItem("");
				    for (Integer t : dsTang) {
				    	cmbTang.addItem("Tầng "+t);
				    }
				    
				    cmbTang.addActionListener(a->{
				    	String selectedItem = (String) cmbTang.getSelectedItem();
				    	if (selectedItem.equals("")) {
				    		mdlPhongThem.setRowCount(0);
				    	}else {
				    		int tangChon = Integer.parseInt(selectedItem.replace("Tầng ", ""));
				    		ArrayList<Phong> dsPhongTrong = qlDatPhong_dao.getPhongTrongTheoTang(tangChon,ph.getMaPhong());
				    		mdlPhongThem.setRowCount(0);
				    		for (Phong phh : dsPhongTrong) {					    								    		
				    			Object[] dong = {phh.getMaPhong(),phh.getSoPhong(),phh.getLoaiPhong().getTenLoaiPhong(),giaFormatted};
				    			mdlPhongThem.addRow(dong);
				    		}
				    		
				    		
				    	}
				    });
				    
				    
				  
				    
				    btnKiemTra.addActionListener(a->{
				    	String soCCCD = txtSoCCCD.getText().trim();					 
				    		if (!(soCCCD.length()>0)) {
				    			JOptionPane.showMessageDialog(this,"Vui lòng nhập số CCCD của khách hàng để kiểm tra");
				    			txtSoCCCD.requestFocus();
				    			return ;
				    		}else if (!(soCCCD.matches("0\\d{11}"))){					    							    			
				    			JOptionPane.showMessageDialog(this,"Số CCCD phải đủ 12 số");
				    			txtSoCCCD.requestFocus();
				    			return ;
				    		}
				    	if (qlKhachHang_dao.kiemTraKhachHangTrongDB(soCCCD)) {
				    		txtSoCCCD.setEditable(false);
				    		JOptionPane.showMessageDialog(this,"Khách hàng đã có trong hệ thống");
				    		btnKiemTra.hide();
				    		showMessage("", txtMess);
				    		KhachHang kh = qlKhachHang_dao.getKHTheoCCCD(soCCCD);
				    		txtTen.setText(kh.getHoTen());
				    		txtSoCCCD.setText(kh.getSoCCCD());					    	
				    		datePickerNgaySinh.setDate(kh.getNgaySinh());
				    		cmbGioiTinh.setSelectedItem(kh.getGioiTinh());
				    		cmbQueQuan.setSelectedItem(kh.getQueQuan());
				    		cmbQuocTich.setSelectedItem(kh.getQuocTich());
				    		txtDiaChi.setText(kh.getDiaChi());
				    		txtEmail.setText(kh.getEmail());
				    		txtSoDienThoai.setText(kh.getSoDienThoai());
				    						    							   
				    	}else {
				    		JOptionPane.showMessageDialog(this,"Khách hàng chưa có trong hệ thống! Vui lòng nhập thông tin khách hàng");
				    		showMessage("", txtMess);
				    		txtTen.setEditable(true);
						    cmbGioiTinh.setEnabled(true);							   
						    cmbQueQuan.setEnabled(true);
						    datePickerNgaySinh.setEnabled(true);
						    cmbQuocTich.setEnabled(true);
						    txtDiaChi.setEditable(true);
						    txtEmail.setEditable(true);
						    txtSoDienThoai.setEditable(true);
						    txtSoCCCD.setFocusable(true);
						    txtTen.requestFocus();
						    btnKiemTra.hide();
				    		
				    	}
				    });
				    
				    
				    
					   btnThem.addActionListener(a->{
					    	int dongChon = tblPhongThem.getSelectedRow();
					    	if (dongChon != -1) {
					    		String maphong = (String) tblPhongThem.getValueAt(dongChon, 0);
					    		String tenphong = (String) tblPhongThem.getValueAt(dongChon, 1);
					    		String loaiphong = (String) tblPhongThem.getValueAt(dongChon, 2);
					    		String tangg = (String)cmbTang.getSelectedItem();					   					    		
					    	    String gia       = (String) tblPhongThem.getValueAt(dongChon, 3);
					    	    
					    	        LocalDate ngayCheckIn = datePickerCheckIn.getDate();  
					                LocalTime gioCheckIn  = timePickerCheckIn.getTime();  	
					                LocalDate ngayCheckOut = datePickerCheckOut.getDate();
					                LocalTime  gioCheckOut = timePickerCheckOut.getTime();	
					                
					                if (ngayCheckIn == null || gioCheckIn == null || ngayCheckOut == null || gioCheckOut == null) {
					                    JOptionPane.showMessageDialog(this, "Vui lòng chọn đầy đủ ngày giờ check-in và check-out");
					                    return;
					                }

					                LocalDateTime ngayGioCheckIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);
					              
					                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
					                String thoiGianCheckIn = ngayGioCheckIn.format(formatter);					                
					              				                
					                LocalDateTime ngayGioCheckOut = LocalDateTime.of(ngayCheckOut, gioCheckOut);
					                
					              
					                
					                
					                String thoiGianCheckOut = ngayGioCheckOut.format(formatter);

					    	Object[] thongTinChon = {maphong,"Phòng "+tenphong,loaiphong,tangg.replaceAll("Tầng ", "")
					    			,gia,thoiGianCheckIn,thoiGianCheckOut,};
					    	mdlPhongChon.addRow(thongTinChon);
					    	mdlPhongThem.removeRow(dongChon);
					    	cmbPhongChonDichVu.addItem("Phòng "+ tenphong);
					    	int soluongphongdat = mdlPhongChon.getRowCount();
					    	lblSo.setText(String.valueOf(soluongphongdat));
					    	
					    	}else {
					    		JOptionPane.showMessageDialog(null,"Vui lòng chọn phòng cần thêm");
					    	}
				    });
					   						
					   
					   btnXoaPhong.addActionListener(a -> {
						    int dongChon = tblPhongChon.getSelectedRow(); 
						    if (dongChon == -1 || dongChon == 0) {
						        return; 
						    } else {
						    	   String soPhongXoa = tblPhongChon.getValueAt(dongChon,1).toString();
						        mdlPhongChon.removeRow(dongChon); 
						        int soLuongPhongDat = mdlPhongChon.getRowCount();							     
						        cmbPhongChonDichVu.removeItem(soPhongXoa);
						        lblSo.setText(String.valueOf(soLuongPhongDat));
						        
						    }
						});
				    
				    btnThemDichVu.addActionListener(a -> {
				        String itemChonPhong = cmbPhongChonDichVu.getSelectedItem().toString();
				        		if (itemChonPhong.equalsIgnoreCase("")) {
				            JOptionPane.showMessageDialog(null, "Vui lòng chọn phòng cần thêm dịch vụ");
				            return;
				        }
				        if (datePickerCheckIn.getDate() == null || timePickerCheckIn.getTime() == null) {
		                	JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày giờ check-in");
		                	return;
		                }

				        String loaiChon = cmbLoaiDichVu.getSelectedItem().toString();
				        String tenDVChon = cmbChonDichVu.getSelectedItem().toString();

				        ArrayList<DichVu> danhsachDichVu = loaiChon.equalsIgnoreCase("Tất cả")
				                ? qlDatPhong_dao.getAllDichVu()
				                : qlDatPhong_dao.getDichVuTheoLoai(loaiChon);

				        for (DichVu dsdv : danhsachDichVu) {
				            if (dsdv.getTenDV().equalsIgnoreCase(tenDVChon)) {
				                String soPhong = itemChonPhong.toString().replace("Phòng ", "");
				                int tangg = qlDatPhong_dao.getTangTheoPhong(soPhong);
				               
				                
				                
				                int soLuongDV = Integer.parseInt(soLuongDVSpinner.getValue().toString());
				                if (soLuongDV == 0) {
				                	JOptionPane.showMessageDialog(this, "Vui lòng chọn số lượng phù hợp");
				                	return;
				                }
				                
				                String thoiGianCheckIn = "";
				             
				             for (int i = 0; i<mdlPhongChon.getRowCount();i++) {
				            	 String tenPhongTrongBang = mdlPhongChon.getValueAt(i, 1).toString();
				            	 if (tenPhongTrongBang.equalsIgnoreCase(itemChonPhong)) {
				                     thoiGianCheckIn = mdlPhongChon.getValueAt(i, 5).toString();
				                     break;
				                 }

				             }

				                Object[] rowDichVu = {
				                		itemChonPhong.toString(),
				                		tangg,
				                    dsdv.getTenDV(),
				                    dsdv.getLoaiDichVu().getTenLoaiDV(),
				                    soLuongDV,dsdv.getDonViTinh().getTenDVT(),
				                    df.format(dsdv.getGiaDV()),
				                    thoiGianCheckIn
				                };

				                mdlDichVu.addRow(rowDichVu);
				                break;
				            }
				        }
				    });
				    
				    btnHuy.addActionListener(a->{
						 datPhong.dispose();
					   });
				    
				    
				    
				    btnDatPhong.addActionListener(a->{
				    	if (!(txtSoCCCD.getText().trim().length()>0)) {
				    		JOptionPane.showMessageDialog(this,"Vui lòng nhập số CCCD của khách hàng để kiểm tra");
				    		txtSoCCCD.requestFocus();
				    		return;
				    	}
				    	if (txtSoCCCD.getText().trim().length()>0 && !txtTen.isEditable() && !(txtTen.getText().trim().length()>0)) {
				    		JOptionPane.showMessageDialog(this,"Vui lòng kiểm tra khách hàng");
				    		txtSoCCCD.requestFocus();
				    		return;
				    	}
				 
				    	if (validData(true)) {					    		
				    		try {
				    		
				    			if (!qlDatPhong_dao.kiemTraKhachHangTrongDB(txtSoCCCD.getText())) {
					    			KhachHang kh = revertFromField(true);
					    			PhieuDatPhong pd = taoPhieuDat(kh);
					    			NhanVien nv = new NhanVien();
					    			nv.setMaNV(login.maNhanVien);
					    			HoaDon hd = new HoaDon(qlDatPhong_dao.taoMaHoaDon(),nv,kh,pd,LocalDateTime.now(),0.10,"Chưa thanh toán");
					    			
					    			
					    			
					    			
					    			if (qlKhachHang_dao.taoKhachHang(kh) && qlDatPhong_dao.taoPhieuDatPhong(pd,"Đã nhận phòng") && qlDatPhong_dao.taoHoaDon(hd)) {		
					    				themCacChiTiet(pd, hd);
					    				loadPhongTheoTang(tang, pMainCenter);
					    				JOptionPane.showMessageDialog(this,"Đặt phòng thành công!");
					    				datPhong.dispose();
					    				
					    				
					    				}
					    			}else {
					    				KhachHang kh = revertFromField(false);
					    				PhieuDatPhong pd = taoPhieuDat(kh);
					    				NhanVien nv = new NhanVien();
						    			nv.setMaNV(login.maNhanVien);
					    				HoaDon hd = new HoaDon(qlDatPhong_dao.taoMaHoaDon(),nv,kh,pd,LocalDateTime.now(),0.10,"Chưa thanh toán");
					    			
					    				if (qlDatPhong_dao.taoPhieuDatPhong(pd,"Đã nhận phòng") && qlDatPhong_dao.taoHoaDon(hd)) {
					    					themCacChiTiet(pd, hd);
					    					loadPhongTheoTang(tang, pMainCenter);
					    					JOptionPane.showMessageDialog(this,"Đặt phòng thành công!");
						    				datPhong.dispose();
					    				}
					    			}
					    		}catch (Exception ex) {
									ex.printStackTrace();
//									JOptionPane.showMessageDialog(this,"Đã có lỗi xảy ra trong lúc đặt phòng");
								}
				    		}
				    		
				    });
				    btnDatTruoc.addActionListener(a->{
				    	if (validData(false)) {
				    		try {
				    			if (!qlDatPhong_dao.kiemTraKhachHangTrongDB(txtSoCCCD.getText())) {
					    			KhachHang kh = revertFromField(true);
					    			PhieuDatPhong pd = taoPhieuDat(kh);
					    			
					    			
					    			if (qlKhachHang_dao.taoKhachHang(kh) && qlDatPhong_dao.taoPhieuDatPhong(pd,"Chưa nhân phòng")) {
					    				themcacchitietdattruoc(pd);
					    				loadPhongTheoTang(tang, pMainCenter);
					    				JOptionPane.showMessageDialog(this,"Đặt trước phòng thành công!");
					    				datPhong.dispose();
					    				
					    				}
					    			}else {
					    				KhachHang kh = revertFromField(false);
					    				PhieuDatPhong pd = taoPhieuDat(kh);
					    				if (qlDatPhong_dao.taoPhieuDatPhong(pd,"Chưa nhận phòng")) {
					    					themcacchitietdattruoc(pd);
					    					loadPhongTheoTang(tang, pMainCenter);
					    					JOptionPane.showMessageDialog(this,"Đặt trước phòng thành công!");
						    				datPhong.dispose();
					    				}
					    			}
					    		}catch (Exception ex) {
									ex.printStackTrace();
									JOptionPane.showMessageDialog(this,"Đã có lỗi xảy ra trong lúc đặt phòng");
								}
				    		}
				    });
				    
				    btnXoaDichVu.addActionListener(a->{
				     int dongChon = tblDichVu.getSelectedRow();
				     if (dongChon ==-1) {
				    	 JOptionPane.showMessageDialog(this,"Vui lòng chọn dịch vụ cần xóa!");
				    	 return;
				     }else {
				    	 mdlDichVu.removeRow(dongChon);
				     }
				    });
				
				    
			
				    datePickerCheckIn.addDateChangeListener(a -> {
				    	int phongChon = tblPhongChon.getSelectedRow();					    	
						if (phongChon == -1) phongChon = 0;							        					    
				    	
				     
				        LocalDate ngayCheckIn = datePickerCheckIn.getDate();
				        LocalDate ngayCheckOut = datePickerCheckOut.getDate();

				        if (ngayCheckIn == null) return;

				        if (ngayCheckIn.isBefore(LocalDate.now())) {
				            JOptionPane.showMessageDialog(this,"Ngày check-in phải sau ngày hiện tại");
				            datePickerCheckIn.clear();
				            return;
				        }

				        if (ngayCheckOut != null && ngayCheckIn.isAfter(ngayCheckOut)) {
				            JOptionPane.showMessageDialog(this,"Ngày check-in phải trước ngày check-out");
				            datePickerCheckIn.clear();
				            return;
				        }
				        
				        if (tblPhongThem.getSelectedRow() == -1) {
				            capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut, timePickerCheckOut,
				                    mdlPhongChon, mdlDichVu, mdlPhongChon.getValueAt(phongChon, 1).toString(),phongChon);
				        }
				        doiGioNhanPhongTrongBang(mdlPhongChon, tblPhongChon);
				    });

				  
				    timePickerCheckIn.addTimeChangeListener(a -> {
				    	int phongChon = tblPhongChon.getSelectedRow();					    	
						if (phongChon == -1) phongChon = 0;							        					    
				    	

				        LocalDate ngayCheckIn = datePickerCheckIn.getDate();
				        LocalDate ngayCheckOut = datePickerCheckOut.getDate();
				        LocalTime gioCheckIn = timePickerCheckIn.getTime();
				        LocalTime gioCheckOut = timePickerCheckOut.getTime();

				        if (ngayCheckIn == null || gioCheckIn == null) return;

				        
//				        if (ngayCheckIn.isEqual(LocalDate.now()) && !(gioCheckIn.isAfter(LocalTime.now()))) {
//				        	 JOptionPane.showMessageDialog(this,"Giờ check-in phải sau giờ hiện tại");
//					            timePickerCheckIn.clear();
//					            return;
//				        }
				      
				        if (ngayCheckOut != null && ngayCheckIn.isEqual(ngayCheckOut)
				                && gioCheckOut != null && !gioCheckIn.isBefore(gioCheckOut)) {
				            JOptionPane.showMessageDialog(this,"Giờ check-in phải trước giờ check-out");
				            timePickerCheckIn.clear();
				            return;
				        }

				        if (tblPhongThem.getSelectedRow() == -1) {
				            capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut, timePickerCheckOut,
				                    mdlPhongChon, mdlDichVu, mdlPhongChon.getValueAt(phongChon, 1).toString(),phongChon);
				        }
				        doiGioNhanPhongTrongBang(mdlPhongChon, tblPhongChon);
				    });

				 
				    datePickerCheckOut.addDateChangeListener(a -> {
				    	int phongChon = tblPhongChon.getSelectedRow();					    	
						if (phongChon == -1) phongChon = 0;							        					    
				    	
				    	
				        LocalDate ngayCheckOut = datePickerCheckOut.getDate();
				        LocalDate ngayCheckIn = datePickerCheckIn.getDate();

				        if (ngayCheckOut == null) return;

				        if (ngayCheckOut.isBefore(LocalDate.now())) {
				            JOptionPane.showMessageDialog(this,"Ngày check-out phải sau ngày hiện tại");
				            datePickerCheckOut.clear();
				            return;
				        }

				        if (ngayCheckIn != null && ngayCheckOut.isBefore(ngayCheckIn)) {
				            JOptionPane.showMessageDialog(this,"Ngày check-out phải sau ngày check-in");
				            datePickerCheckOut.clear();
				            return;
				        }

				        if (tblPhongThem.getSelectedRow() == -1) {
				            capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut, timePickerCheckOut,
				                    mdlPhongChon, mdlDichVu, mdlPhongChon.getValueAt(phongChon, 1).toString(),phongChon);
				        }
				        doiGioNhanPhongTrongBang(mdlPhongChon, tblPhongChon);
				    });

			
				    timePickerCheckOut.addTimeChangeListener(a -> {
				    	int phongChon = tblPhongChon.getSelectedRow();					    	
						if (phongChon == -1) phongChon = 0;							        					    
				    	

				        LocalDate ngayCheckIn = datePickerCheckIn.getDate();
				        LocalDate ngayCheckOut = datePickerCheckOut.getDate();
				        LocalTime gioCheckIn = timePickerCheckIn.getTime();
				        LocalTime gioCheckOut = timePickerCheckOut.getTime();

				        if (ngayCheckOut == null || gioCheckOut == null) return;

				 
				        if (ngayCheckIn != null && ngayCheckIn.isEqual(ngayCheckOut)
				                && gioCheckIn != null && !gioCheckOut.isAfter(gioCheckIn)) {
				            JOptionPane.showMessageDialog(this,"Giờ check-out phải sau giờ check-in");
				            timePickerCheckOut.clear();
				            return;
				        }

				        if (tblPhongThem.getSelectedRow() == -1) {
				            capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut, timePickerCheckOut,
				                    mdlPhongChon, mdlDichVu, mdlPhongChon.getValueAt(phongChon, 1).toString(), phongChon);
				        }
				        
				        doiGioNhanPhongTrongBang(mdlPhongChon, tblPhongChon);
				    });

				    
					
				    
				datPhong.setVisible(true);
				    
				});
				
				

				
				
				
				 
				
				btnRoom.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseEntered(MouseEvent e) {
						btnRoom.setIcon(null);
						btnRoom.setBackground(new Color(105, 187, 115));
						btnRoom.setOpaque(true);
						btnRoom.setText("Sẵn sàng đón khách");
						btnRoom.setFont(new Font("Arial",Font.BOLD,16));
					}
					@Override
					public void mouseExited(MouseEvent e) {
						btnRoom.setIcon(ICON_SAN_SANG);
						btnRoom.setText("");
						btnRoom.setOpaque(false);
					}
				});
				
				
		//--------------------- Xử lí cho các phòng đang được sử dụng ----------------------------------//
				
				
			}else if (trangThai.equalsIgnoreCase("Đang sử dụng")) {
				btnRoom.setIcon(ICON_DANG_SU_DUNG);
				btnRoom.addActionListener(a->{
					 thongTinDatPhong = new JDialog(this,"Thông tin đặt phòng",true);
					thongTinDatPhong.getContentPane().setBackground(new Color(224, 224, 224)); 
					thongTinDatPhong.setSize(1100, 800);
					thongTinDatPhong.setLocationRelativeTo(this);
		
					 
					   
					thongTinDatPhong.setLayout(new BorderLayout());
					     datePickerCheckIn = new DatePicker();
					     timePickerCheckIn = new TimePicker();

					     datePickerCheckOut = new DatePicker();
					     timePickerCheckOut = new TimePicker();

					    

					    JLabel lblngayCheckIn, lblNgayCheckOut;
					    Dimension pickerSize = new Dimension(150, 30);
					    datePickerCheckIn.setPreferredSize(pickerSize);
					    timePickerCheckIn.setPreferredSize(pickerSize);
					    datePickerCheckIn.setMaximumSize(pickerSize);
					    timePickerCheckIn.setMaximumSize(pickerSize);

					    datePickerCheckOut.setPreferredSize(pickerSize);
					    timePickerCheckOut.setPreferredSize(pickerSize);
					    datePickerCheckOut.setMaximumSize(pickerSize);
					    timePickerCheckOut.setMaximumSize(pickerSize);
					    
					    timePickerCheckIn.getComponentTimeTextField().setEditable(true);
					    timePickerCheckOut.getComponentTimeTextField().setEditable(true);
					    timePickerCheckIn.getSettings().setAllowKeyboardEditing(true);
					    timePickerCheckOut.getSettings().setAllowKeyboardEditing(true);




					    JPanel pTTDat = new JPanel(new BorderLayout());
					    pTTDat.setOpaque(false);
					    
					    Box boxThongTinKH = Box.createVerticalBox();
					 
					    Border vien = BorderFactory.createLineBorder(Color.BLACK);
					    boxThongTinKH.setBorder(BorderFactory.createTitledBorder(vien,"Chi tiết thông tin khách hàng"));
					    
					    pTTDat.add(boxThongTinKH,BorderLayout.CENTER);
					 
					
					    // Tiêu đề
					    JLabel lblTitle = new JLabel("THÔNG TIN PHÒNG ĐẶT - "+tenPhong, SwingConstants.LEFT);
					    lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
					    lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
					    lblTitle.setForeground(Color.RED);
					    pTTDat.add(lblTitle,BorderLayout.NORTH);
					    
					    Box b1,b2,b3,b4,b5, bMess;
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    boxThongTinKH.add(b1 = Box.createHorizontalBox());
				
					    b1.add(lblngayCheckIn = new JLabel("Ngày check in:"));
					    b1.add(Box.createHorizontalStrut(10));
					    b1.add(datePickerCheckIn);
					    b1.add(Box.createHorizontalStrut(15));
					    b1.add(new JLabel("Giờ:"));
					    b1.add(Box.createHorizontalStrut(10));
					    b1.add(timePickerCheckIn);
					    b1.add(Box.createHorizontalStrut(20));
					    b1.add(lblNgayCheckOut = new JLabel("Ngày check out:"));
					    b1.add(Box.createHorizontalStrut(10));
					    b1.add(datePickerCheckOut);
					    b1.add(Box.createHorizontalStrut(15));
					    b1.add(new JLabel("Giờ:"));
					    b1.add(Box.createHorizontalStrut(10));
					    b1.add(timePickerCheckOut);
					    
					    b1.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b1.setAlignmentY(Component.TOP_ALIGNMENT);
					    
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblTen, lblGioiTinh;		
					   
				
					    String[] gt = {"Nam","Nữ"};
					    Dimension textField = new Dimension(300,30);
					    Dimension cmb = new Dimension(200,30);
					    boxThongTinKH.add(b2 = Box.createHorizontalBox());
					    b2.add(lblTen = new JLabel("Tên khách hàng:"));
					    b2.add(Box.createHorizontalStrut(10));
					    b2.add(txtTen = new JTextField());
					    txtTen.setPreferredSize(textField);
					    txtTen.setMaximumSize(textField);
					    txtTen.setMinimumSize(textField);
					    b2.add(Box.createHorizontalStrut(40));
					    b2.add(lblGioiTinh = new JLabel("Giới tính:"));
					    b2.add(Box.createHorizontalStrut(10));
					    b2.add(cmbGioiTinh = new JComboBox<String>(gt));
					    cmbGioiTinh.setPreferredSize(cmb);
					    cmbGioiTinh.setMaximumSize(cmb);
					    cmbGioiTinh.setMinimumSize(cmb);
					    b2.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b2.setAlignmentY(Component.TOP_ALIGNMENT);

					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblSoCCCD, lblQueQuan;
					  
				
					    boxThongTinKH.add(b3 = Box.createHorizontalBox());
					    b3.add(lblSoCCCD = new JLabel("Số CCCD: "));
					    b3.add(Box.createHorizontalStrut(10));
					    b3.add(txtSoCCCD = new JTextField());
					    txtSoCCCD.setPreferredSize(textField);
					    txtSoCCCD.setMaximumSize(textField);
					    txtSoCCCD.setMinimumSize(textField);
					    txtSoCCCD.requestFocus();
					    b3.add(Box.createHorizontalStrut(40));
					    b3.add(lblQueQuan = new JLabel("Quê quán:"));
					    b3.add(Box.createHorizontalStrut(10));
					    String[] tinhThanh = {
					    	    "An Giang", "Bà Rịa - Vũng Tàu", "Bắc Giang", "Bắc Kạn", "Bạc Liêu", "Bắc Ninh",
					    	    "Bến Tre", "Bình Định", "Bình Dương", "Bình Phước", "Bình Thuận", "Cà Mau",
					    	    "Cần Thơ", "Cao Bằng", "Đà Nẵng", "Đắk Lắk", "Đắk Nông", "Điện Biên", "Đồng Nai",
					    	    "Đồng Tháp", "Gia Lai", "Hà Giang", "Hà Nam", "Hà Nội", "Hà Tĩnh", "Hải Dương",
					    	    "Hải Phòng", "Hậu Giang", "Hòa Bình", "Hưng Yên", "Khánh Hòa", "Kiên Giang",
					    	    "Kon Tum", "Lai Châu", "Lâm Đồng", "Lạng Sơn", "Lào Cai", "Long An", "Nam Định",
					    	    "Nghệ An", "Ninh Bình", "Ninh Thuận", "Phú Thọ", "Phú Yên", "Quảng Bình",
					    	    "Quảng Nam", "Quảng Ngãi", "Quảng Ninh", "Quảng Trị", "Sóc Trăng", "Sơn La",
					    	    "Tây Ninh", "Thái Bình", "Thái Nguyên", "Thanh Hóa", "Thừa Thiên Huế", "Tiền Giang",
					    	    "TP Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", "Vĩnh Long", "Vĩnh Phúc", "Yên Bái","Khác"
					    	};
					    b3.add(cmbQueQuan = new JComboBox<String>(tinhThanh));
					    cmbQueQuan.setPreferredSize(cmb);
					    cmbQueQuan.setMaximumSize(cmb);
					    cmbQueQuan.setMinimumSize(cmb);
					    b3.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b3.setAlignmentY(Component.TOP_ALIGNMENT);
					    
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblNgaySinh, lblQuocTich;
					
					     datePickerNgaySinh  = new DatePicker();
					    datePickerNgaySinh.setPreferredSize(pickerSize);
					    datePickerNgaySinh.setMaximumSize(pickerSize);
					    datePickerCheckIn.setMinimumSize(pickerSize);
					    
					    boxThongTinKH.add(b4 = Box.createHorizontalBox());
					    b4.add(lblNgaySinh = new JLabel("Ngày sinh:"));
					    b4.add(Box.createHorizontalStrut(10));
					    b4.add(datePickerNgaySinh);					 
					    b4.add(Box.createHorizontalStrut(190));
					    b4.add(lblQuocTich = new JLabel("Quốc tịch:"));
					    b4.add(Box.createHorizontalStrut(10));
					    String[] quocTich = { "Việt Nam",
					    	    "Trung Quốc",
					    	    "Hàn Quốc",
					    	    "Nhật Bản",
					    	    "Hoa Kỳ",
					    	    "Anh",
					    	    "Pháp",
					    	    "Đức",
					    	    "Úc",
					    	    "Canada",
					    	    "Singapore",
					    	    "Thái Lan",
					    	    "Malaysia",
					    	    "Nga",
					    	    "Khác"};
					    b4.add(cmbQuocTich = new JComboBox<String>(quocTich));
					    cmbQuocTich.setPreferredSize(cmb);
					    cmbQuocTich.setMaximumSize(cmb);
					    cmbQuocTich.setMinimumSize(cmb);
					    b4.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b4.setAlignmentY(Component.TOP_ALIGNMENT);					    
					  
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblDiaChi, lblEmail;
				
					    
					    boxThongTinKH.add(b5 = Box.createHorizontalBox());
					    b5.add(lblDiaChi = new JLabel("Địa chỉ:"));
					    b5.add(Box.createHorizontalStrut(10));
					    b5.add(txtDiaChi = new JTextField());
					    txtDiaChi.setPreferredSize(textField);
					    txtDiaChi.setMaximumSize(textField);
					    txtDiaChi.setMinimumSize(textField);
					    b5.add(Box.createHorizontalStrut(40));
					    b5.add(lblEmail = new JLabel("Email:"));
					    b5.add(Box.createHorizontalStrut(10));
					    b5.add(txtEmail = new JTextField());
					    txtEmail.setPreferredSize(textField);
					    txtEmail.setMaximumSize(textField);
					    txtEmail.setMinimumSize(textField);
					    b5.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b5.setAlignmentY(Component.TOP_ALIGNMENT);			
					    
					    //Chỉnh label đều bên trái
					    Dimension labelLeftSize = lblTen.getPreferredSize();
					    lblngayCheckIn.setPreferredSize(labelLeftSize);
					    
					    lblSoCCCD.setPreferredSize(labelLeftSize);
					    lblSoCCCD.setMaximumSize(labelLeftSize);
					    lblSoCCCD.setMinimumSize(labelLeftSize);
					    
					    lblNgaySinh.setPreferredSize(labelLeftSize);
					    lblNgaySinh.setMaximumSize(labelLeftSize);
					    lblNgaySinh.setMinimumSize(labelLeftSize);
					    
					    lblDiaChi.setPreferredSize(labelLeftSize);
					    lblDiaChi.setMaximumSize(labelLeftSize);
					    lblDiaChi.setMinimumSize(labelLeftSize);
					    
					    lblTen.setPreferredSize(labelLeftSize);
					    lblTen.setMaximumSize(labelLeftSize);
					    lblTen.setMinimumSize(labelLeftSize);
					    
					    //Chỉnh label đều bên phải
					    Dimension labelRightSize = lblQuocTich.getPreferredSize();
					    lblGioiTinh.setPreferredSize(labelRightSize);
					    lblGioiTinh.setMaximumSize(labelRightSize);
					    lblGioiTinh.setMinimumSize(labelRightSize);
					   
					    lblQueQuan.setPreferredSize(labelRightSize);
					    lblQueQuan.setMaximumSize(labelRightSize);
					    lblQueQuan.setMinimumSize(labelRightSize);
					    
					  
					    
					    lblEmail.setPreferredSize(labelRightSize);
					    lblEmail.setMaximumSize(labelRightSize);
					    lblEmail.setMinimumSize(labelRightSize);
					    
					    
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    Box bSdt;
					    boxThongTinKH.add(bSdt = Box.createHorizontalBox());
					    JLabel lblSdt = new JLabel("Số điện thoại:");
					    bSdt.add(lblSdt);
					    bSdt.add(Box.createHorizontalStrut(10));
					    bSdt.add(txtSoDienThoai = new JTextField());
					    txtSoDienThoai.setPreferredSize(textField);
					    txtSoDienThoai.setMaximumSize(textField);
					    txtSoDienThoai.setMinimumSize(textField);
					    bSdt.setAlignmentX(LEFT_ALIGNMENT);
					    bSdt.setAlignmentY(TOP_ALIGNMENT);
					    
					    lblSdt.setPreferredSize(lblTen.getPreferredSize());
					    lblSdt.setMaximumSize(lblTen.getPreferredSize());
					    lblSdt.setMinimumSize(lblTen.getPreferredSize());
					  						    						    											   
					   // Các dịch vụ
					   JPanel pFooter = new JPanel(new BorderLayout());
					   
					   Box bangDichVu = Box.createVerticalBox();
					   Box b11;
					   bangDichVu.add(b11 = Box.createHorizontalBox());
					   bangDichVu.setBorder(BorderFactory.createTitledBorder(vien,"Thông tin dịch vụ của phòng"));
					   bangDichVu.add(b11 = Box.createHorizontalBox());
					   String[] colDichVu = {"Tên dịch vụ","Loại dịch vụ","Số lượng","Đơn vị tính","Giá","Thời gian đặt"};
					   mdlDichVu = new DefaultTableModel(colDichVu,0 );
					   JScrollPane scrDichVu = new JScrollPane(tblDichVu);
					   scrDichVu.setViewportView(tblDichVu = new JTable(mdlDichVu));
					   tblDichVu.setPreferredScrollableViewportSize(new Dimension(300,300));
					   tblDichVu.setDefaultEditor(Object.class, null);
					   b11.add(scrDichVu);
					   pFooter.add(bangDichVu,BorderLayout.CENTER);
					  
					   Box chonDichVu = Box.createVerticalBox();
					   JLabel lblChonDichVu, lblPhongChonDichVu, lblLoaiDichVu;
					   JComboBox cmbChonDichVu,cmbLoaiDichVu;
					  
					   chonDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Chọn dịch vụ"));
				
					   Box b12,b13,b14,b15,b16;
					 
					
					   chonDichVu.add(b13 = Box.createHorizontalBox());
					   b13.add(lblLoaiDichVu = new JLabel("Loại dịch vụ:"));
					   b13.add(Box.createHorizontalStrut(5));
					   b13.add(cmbLoaiDichVu = new JComboBox<String>());
					   cmbLoaiDichVu.setPreferredSize(cmb);
					   cmbLoaiDichVu.setMaximumSize(cmb);
					   cmbLoaiDichVu.setMinimumSize(cmb);
					   ArrayList<String> dsDV = qlDatPhong_dao.getDsLoaiDichVu();
					   cmbLoaiDichVu.addItem("Tất cả");
					   for (String dsdv : dsDV) {
						   cmbLoaiDichVu.addItem(dsdv);
					   }
					  
					   b13.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b13.setAlignmentY(Component.TOP_ALIGNMENT);
					   
					   
					   chonDichVu.add(b14 = Box.createHorizontalBox());
					
					   b14.add(lblChonDichVu = new JLabel("Chọn dịch vụ:"));
					   b14.add(Box.createHorizontalStrut(5));
					   b14.add(cmbChonDichVu = new JComboBox<String>());
					   cmbChonDichVu.setPreferredSize(new Dimension(300,40));
					   cmbChonDichVu.setMaximumSize(new Dimension(300,40));
					   cmbChonDichVu.setMinimumSize(new Dimension(300,40));
					   b14.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b14.setAlignmentX(Component.TOP_ALIGNMENT);
					   
					   
					
					   b14.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b14.setAlignmentY(Component.TOP_ALIGNMENT);
					   
					   JPanel nutHoanThanh = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 30));
					   JButton btnTraPhong = new JButton("TRẢ PHÒNG");
					   btnTraPhong.setBackground(new Color(42, 98, 120));
					   btnTraPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
					   btnTraPhong.setForeground(Color.white);
					  
					   JButton btnHuy = new JButton("HỦY");
					   btnHuy.setBackground(new Color(64, 16, 48));
					   btnHuy.setFont(new Font("Segoe UI", Font.BOLD, 20));
					   btnHuy.setForeground(Color.white);
					  

					   nutHoanThanh.add(btnTraPhong);
					   nutHoanThanh.add(btnHuy);

					   pFooter.add(nutHoanThanh, BorderLayout.SOUTH);
					   
					   
					   ArrayList<DichVu> dsDv = qlDatPhong_dao.getAllDichVu();
					   for (DichVu dsdv : dsDv) {
						   cmbChonDichVu.addItem(dsdv.getTenDV());
					   }
					   
					   
					   chonDichVu.add(b15 = Box.createHorizontalBox());
					   JLabel lblsoLuongDV = new JLabel("Số lượng:");
					   SpinnerModel spinnerModel = new SpinnerNumberModel(0,0,100,1);
					   JSpinner soLuongDVSpinner = new JSpinner(spinnerModel);
					   soLuongDVSpinner.setFont(new Font("Segoe UI",Font.BOLD,15));
					   JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) soLuongDVSpinner.getEditor();
					   editor.getTextField().setEditable(false);

					   b15.add(lblsoLuongDV);
					   b15.add(Box.createHorizontalStrut(10));
					   b15.add(soLuongDVSpinner);
					   soLuongDVSpinner.setPreferredSize(new Dimension(50,50));
					   soLuongDVSpinner.setMaximumSize(new Dimension(50	,50));
					   soLuongDVSpinner.setMinimumSize(new Dimension(50,50));
				
					   
					   b15.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b15.setAlignmentY(Component.TOP_ALIGNMENT);
					  
					   chonDichVu.add(b16 = Box.createHorizontalBox());
					   JButton btnThemDichVu = new JButton("Thêm dịch vụ");
					   JButton btnXoaDichVu = new JButton("Xóa dịch vụ");
					   btnThemDichVu.setForeground(Color.WHITE);
					   btnThemDichVu.setBackground(new Color(82, 52, 102));
					   
					   btnXoaDichVu.setForeground(Color.WHITE);
					   btnXoaDichVu.setBackground(new Color(148, 42, 34));
					   b16.add(btnThemDichVu);
					   b16.add(Box.createHorizontalStrut(20));
					   b16.add(btnXoaDichVu);
					   
					   b16.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b16.setAlignmentY(Component.TOP_ALIGNMENT);
					   
					   pFooter.add(chonDichVu, BorderLayout.EAST);					   
					   thongTinDatPhong.add(pTTDat, BorderLayout.CENTER);
				
					   thongTinDatPhong.add(pFooter,BorderLayout.SOUTH);
					   
					    cmbLoaiDichVu.addActionListener(b->{
					    	String loaidv = cmbLoaiDichVu.getSelectedItem().toString();
					    	if (loaidv.equalsIgnoreCase("Tất cả")) {
					    		 cmbChonDichVu.removeAllItems();
					    		 for (DichVu dsdv : dsDv) {					    		
									   cmbChonDichVu.addItem(dsdv.getTenDV());
								   }
					    	}else {
					    		ArrayList<DichVu> dsDvTheoLoai = qlDatPhong_dao.getDichVuTheoLoai(loaidv);
					    		 cmbChonDichVu.removeAllItems();
					    		for (DichVu dsdvtheoloai : dsDvTheoLoai) {
					    			cmbChonDichVu.addItem(dsdvtheoloai.getTenDV());
					    		}
					    	}
					    });
					    
					    //thong tin khach hang da dat phong
					    
					    datePickerCheckIn.setEnabled(false);
					    datePickerCheckOut.setEnabled(false);
					    timePickerCheckIn.setEnabled(false);
					    timePickerCheckOut.setEnabled(false);
					    
					    //ngay gio checkin
					    ArrayList<LocalDateTime> checkincheckout = qlDatPhong_dao.getCheckInCheckOut(ph.getMaPhong());

					 // Nếu có check-in
					     LocalDateTime checkIn = checkincheckout.get(0);
					     // LGoodDatePicker: DatePicker nhận LocalDate, TimePicker nhận LocalTime
					     datePickerCheckIn.setDate(checkIn.toLocalDate());
					     timePickerCheckIn.setTime(checkIn.toLocalTime());
		

					 // Nếu có check-ou
					     LocalDateTime checkOut = checkincheckout.get(1);
					         datePickerCheckOut.setDate(checkOut.toLocalDate());
					         timePickerCheckOut.setTime(checkOut.toLocalTime());

					 // Không cho sửa các TextField
					    txtTen.setEditable(false);
					    txtSoCCCD.setEditable(false);
					    txtDiaChi.setEditable(false);
					    txtEmail.setEditable(false);
					    txtSoDienThoai.setEditable(false);

					    // Không cho sửa DatePicker
					    datePickerNgaySinh.setEnabled(false);

					    // Không cho sửa ComboBox
					    cmbQuocTich.setEnabled(false);
					    cmbGioiTinh.setEnabled(false);
					    cmbQueQuan.setEnabled(false);

					   
					    KhachHang kh = qlDatPhong_dao.getallthongtindatphong(ph.getMaPhong());
					    txtTen.setText(kh.getHoTen());
					    txtSoCCCD.setText(kh.getSoCCCD());
					    datePickerNgaySinh.setDate(kh.getNgaySinh());
					    cmbQuocTich.setSelectedItem(kh.getQuocTich().toString());
					    cmbGioiTinh.setSelectedItem(kh.getGioiTinh().toString());
					    cmbQueQuan.setSelectedItem(kh.getQueQuan().toString());
					    txtDiaChi.setText(kh.getDiaChi());
					    txtEmail.setText(kh.getEmail());
					    txtSoDienThoai.setText(kh.getSoDienThoai());
					    
					   //thong tin dich vu cua khach hang
	
					    // Lấy danh sách dịch vụ của phòng
					    ArrayList<ChiTietHoaDonDichVu> listhdv = qlDatPhong_dao.getAllThongTinDichVu(ph.getMaPhong(),qlDatPhong_dao.getHoaDonMoiNhatTheoMaPhong(ph.getMaPhong()));

					    // Đổ dữ liệu vào bảng
					    DecimalFormat df = new DecimalFormat("#,###" + " VNĐ");
					    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
					    double giaDichVu;
					    for (ChiTietHoaDonDichVu ct : listhdv) {
					    
					        mdlDichVu.addRow(new Object[]{
					            ct.getDichVu().getTenDV(),                                        // Tên dịch vụ
					            ct.getDichVu().getLoaiDichVu().getTenLoaiDV(), // Loại dịch vụ
					            ct.getSoLuong(),                                                  // Số lượng
					            ct.getDichVu().getDonViTinh().getTenDVT(),     // Đơn vị tính
					            df.format(ct.getGia()),                                                      // Giá
					            ct.getNgayDat().format(dtf)                                                   // Thời gian đặt
					        });
					    }
					    
					    btnHuy.addActionListener(e->{
					    	thongTinDatPhong.dispose();
					    });
					    
					    
					    btnThemDichVu.addActionListener(e -> {
					    

					        String loaiChon = cmbLoaiDichVu.getSelectedItem().toString();
					        String tenDVChon = cmbChonDichVu.getSelectedItem().toString();
					        int soLuongDV = 0;
					        double giaDV = 0.0;

					        ArrayList<DichVu> danhsachDichVu = loaiChon.equalsIgnoreCase("Tất cả")
					            ? qlDatPhong_dao.getAllDichVu()
					            : qlDatPhong_dao.getDichVuTheoLoai(loaiChon);

					        for (DichVu dsdv : danhsachDichVu) {
					            if (dsdv.getTenDV().equalsIgnoreCase(tenDVChon)) {
					                 soLuongDV = Integer.parseInt(soLuongDVSpinner.getValue().toString());
					                if (soLuongDV == 0) {
					                    JOptionPane.showMessageDialog(this, "Vui lòng chọn số lượng phù hợp");
					                    return;
					                }
					                giaDV =  dsdv.getGiaDV();

					                Object[] rowDichVu = {
					                    dsdv.getTenDV(),
					                    dsdv.getLoaiDichVu().getTenLoaiDV(),
					                    soLuongDV,
					                    dsdv.getDonViTinh().getTenDVT(),
					                    df.format(dsdv.getGiaDV() ),
					                    LocalDateTime.now().format(dtf)
					                };

					                mdlDichVu.addRow(rowDichVu);
					                break; 
					            }
					        }
					        
					        String maHoaDon = qlDatPhong_dao.getMaHoaDonTheoMaPhong(ph.getMaPhong());
					        HoaDon hd = new HoaDon();
					        hd.setMaHoaDon(maHoaDon);
					        DichVu dv = new DichVu();
					       
					        String maDichVu = qlDatPhong_dao.getMaDichVuTheoTen(tenDVChon);
					        
					        dv.setMaDV(maDichVu);
					        ChiTietHoaDonDichVu cthddv = new ChiTietHoaDonDichVu(hd,ph,dv,soLuongDV,giaDV,LocalDateTime.now());
					        qlDatPhong_dao.themDichVuVaoChiTietHoaDon(cthddv);
					        
					    });
					    
					    btnXoaDichVu.addActionListener(e->{
					    	 int dongChon = tblDichVu.getSelectedRow();
						     if (dongChon ==-1) {
						    	 JOptionPane.showMessageDialog(this,"Vui lòng chọn dịch vụ cần xóa!");
						    	 return;
						     }
						     String thoiGianDatStr = mdlDichVu.getValueAt(dongChon, 5).toString();
						     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
						     LocalDateTime thoiGianDat = LocalDateTime.parse(thoiGianDatStr, formatter);
						     
						     LocalDateTime now = LocalDateTime.now();
						     Duration duration = Duration.between(thoiGianDat,now);
						     if (duration.toMinutes() > 10) {
						    	 JOptionPane.showMessageDialog(this, "Dịch vụ đã được đặt quá 10 phút, không thể xóa!");
						         return;
						     }
						     String tenDV = mdlDichVu.getValueAt(dongChon, 0).toString();
						     String maDV = qlDatPhong_dao.getMaDichVuTheoTen(tenDV);
						     String maHD = qlDatPhong_dao.getMaHoaDonTheoMaPhong(ph.getMaPhong());
						     boolean daXoa = qlDatPhong_dao.xoaDichVuTrongChiTietHoaDonDichVu(maDV, maHD);

						     if (daXoa) {
						         mdlDichVu.removeRow(dongChon);
						         JOptionPane.showMessageDialog(this, "Xóa dịch vụ thành công!");
						     } else {
						         JOptionPane.showMessageDialog(this, "Không thể xóa dịch vụ khỏi hóa đơn!");
						     }						
					    });
					    
					    btnTraPhong.addActionListener(e -> {
					        JDialog jdlhoadon = new JDialog((Frame) null, "Hóa đơn trả phòng", true);
					        jdlhoadon.setSize(900, 750);
					        jdlhoadon.setLocationRelativeTo(null);
					        jdlhoadon.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

					        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
					        mainPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

					        // ====== Thông tin khách hàng ======
					        JPanel pKhachHang = new JPanel(new GridLayout(3,2,5,5));
					        pKhachHang.setBorder(BorderFactory.createTitledBorder("Thông tin khách hàng"));
					        pKhachHang.add(new JLabel("Họ tên:"));
					        JTextField txtTenKH = new JTextField();
					        txtTenKH.setText(txtTen.getText());
					        txtTenKH.setEditable(false);
					        pKhachHang.add(txtTenKH);

					        pKhachHang.add(new JLabel("Số CCCD:"));
					        JTextField txtCCCD = new JTextField();
					        txtCCCD.setText(txtSoCCCD.getText());
					        txtCCCD.setEditable(false);
					        pKhachHang.add(txtCCCD);

					        pKhachHang.add(new JLabel("Số điện thoại:"));
					        JTextField txtSDT = new JTextField();
					        txtSDT.setText(txtSoDienThoai.getText());
					        txtSDT.setEditable(false);
					        pKhachHang.add(txtSDT);

					        // ====== Thông tin phòng ======
					        Phong pnew = qlDatPhong_dao.getallthongtinphongdadat(ph.getMaPhong());
					    
					      
					        JPanel pPhong = new JPanel(new GridLayout(3,2,5,5));
					        pPhong.setBorder(BorderFactory.createTitledBorder("Thông tin phòng"));
					        pPhong.add(new JLabel("Phòng:"));
					        JTextField txtPhong = new JTextField();
					        txtPhong.setText(pnew.getSoPhong());
					        txtPhong.setEditable(false);
					        pPhong.add(txtPhong);

					        pPhong.add(new JLabel("Loại phòng:"));
					        JTextField txtLoaiPhong = new JTextField();
					        txtLoaiPhong.setText(pnew.getLoaiPhong().getTenLoaiPhong());
					        txtLoaiPhong.setEditable(false);
					        pPhong.add(txtLoaiPhong);

					        pPhong.add(new JLabel("Giá phòng/đêm:"));
					        JTextField txtGiaPhong = new JTextField();
					        Double giaphong = pnew.getLoaiPhong().getGiaPhong();
					        txtGiaPhong.setText(giaphong.toString());
					        txtGiaPhong.setEditable(false);
					        pPhong.add(txtGiaPhong);

					        // ====== Thông tin hóa đơn ======
					        JPanel pHoaDon = new JPanel(new GridLayout(2,2,5,5));
					        pHoaDon.setBorder(BorderFactory.createTitledBorder("Thông tin hóa đơn"));
					        pHoaDon.add(new JLabel("Mã nhân viên:"));
					        JTextField txtMaNV = new JTextField();
					        txtMaNV.setText(login.maNhanVien);
					        txtMaNV.setEditable(false);
					        pHoaDon.add(txtMaNV);
					        pHoaDon.add(new JLabel("Mã đặt phòng:"));
					        JTextField txtMaDatPhong = new JTextField();
					        txtMaDatPhong.setText(qlDatPhong_dao.getmadatphongtheomaphong(ph.getMaPhong()));
					        txtMaDatPhong.setEditable(false);
					        pHoaDon.add(txtMaDatPhong);

					        // ====== Bảng dịch vụ ======
					        String[] colddDichVu = {"Tên dịch vụ","Loại","Số lượng","Đơn vị","Giá","Thời gian đặt"};
					        DefaultTableModel mdlDV = new DefaultTableModel(colddDichVu,0);
					        JTable tblDV = new JTable(mdlDV);
					        JScrollPane scrDV = new JScrollPane(tblDV);
					        scrDV.setBorder(BorderFactory.createTitledBorder("Dịch vụ đã sử dụng"));

					        for(int i=0;i<mdlDichVu.getRowCount();i++) {
					        	mdlDV.addRow(new Object [] {mdlDichVu.getValueAt(i, 0),mdlDichVu.getValueAt(i, 1),
					        			mdlDichVu.getValueAt(i, 2),mdlDichVu.getValueAt(i, 3),
					        			mdlDichVu.getValueAt(i, 4),mdlDichVu.getValueAt(i, 5)});
					        }
					        
					        // ====== Tổng tiền + khuyến mãi + thuế + nút thanh toán ======
					        JPanel pThanhToan = new JPanel(new GridLayout(5,2,5,5));
					        pThanhToan.setBorder(BorderFactory.createTitledBorder("Thanh toán"));

					        pThanhToan.add(new JLabel("Tổng tiền phòng:"));
					        JTextField txtTienPhong = new JTextField();
					       
					        double tienPhong = Double.parseDouble(txtGiaPhong.getText());
					        txtTienPhong.setText(df.format(tienPhong));

					        txtTienPhong.setEditable(false);
					      
					        pThanhToan.add(txtTienPhong);

					        pThanhToan.add(new JLabel("Tổng tiền dịch vụ:"));
					        JTextField txtTienDV = new JTextField();
					        double tongtiendv= 0.0;
					       
					        for(int i = 0;i<mdlDichVu.getRowCount();i++) {
					        	int sldv = Integer.parseInt(mdlDichVu.getValueAt(i, 2).toString());
					        	 String giaDv = mdlDichVu.getValueAt(i, 4).toString().replace(" VNĐ", "").replace(",", "");
					        	double giadv = Double.parseDouble(giaDv);
					        	tongtiendv += sldv*giadv;
					        }
					        txtTienDV.setText(df.format(tongtiendv) );
					        txtTienDV.setEditable(false);
					        pThanhToan.add(txtTienDV);

					        
					        pThanhToan.add(new JLabel("Phụ thu"));
					        JTextField txtPhuThu = new JTextField();
					        
					        LocalDateTime ngaytraphong = LocalDateTime.now();
					        LocalDate ngaykhachhangdachontruocdo = datePickerCheckOut.getDate();
					        Double phuthucheckout = kiemtracheckout(ngaykhachhangdachontruocdo, ngaytraphong);
					        
					        LocalDateTime ngaynhanphong = LocalDateTime.of(datePickerCheckIn.getDate(),
					        		timePickerCheckIn.getTime());
					        Double phuthucheckin = kiemtracheckin(ngaynhanphong);
					        Double tongphuthu = Double.parseDouble(txtGiaPhong.getText())*(phuthucheckout+phuthucheckin);
					       
					        txtPhuThu.setEditable(false);
					        txtPhuThu.setText(df.format(tongphuthu));
					        pThanhToan.add(txtPhuThu);

					        
					        pThanhToan.add(txtPhuThu);

					        // Thuế
					        pThanhToan.add(new JLabel("Thuế (10%):"));
					        JTextField txtThue = new JTextField();
					        Double giaph = Double.parseDouble( txtGiaPhong.getText());
					        Double thue = (giaph+tongtiendv)*0.01;
					        txtThue.setText(df.format(thue));
					        txtThue.setEditable(false);
					        pThanhToan.add(txtThue);


					        pThanhToan.add(new JLabel("Thành tiền:"));
					        JTextField txtTongTien = new JTextField();
					        Double thanhtien = thue+tongphuthu+tongtiendv+giaph;
					        txtTongTien.setText(df.format(thanhtien));
					        txtTongTien.setFont(txtTongTien.getFont().deriveFont(Font.BOLD, 16f));
					        txtTongTien.setForeground(Color.RED);
					        txtTongTien.setEditable(false);
					        pThanhToan.add(txtTongTien);


					        // Nút xác nhận
					        JButton btnXacNhan = new JButton("Xác nhận thanh toán");
					        btnXacNhan.setBackground(new Color(0,153,51));
					        btnXacNhan.setForeground(Color.WHITE);
					        btnXacNhan.setFont(btnXacNhan.getFont().deriveFont(Font.BOLD));

					        btnXacNhan.addActionListener(ev -> {
					            try {
					            	
					                JOptionPane.showMessageDialog(jdlhoadon,
					                    "Thanh toán thành công!\nSố tiền phải trả: " + txtTongTien.getText());
					                String maHoaDon = qlDatPhong_dao.getHoaDonMoiNhatTheoMaPhong(ph.getMaPhong());
					                qlDatPhong_dao.capNhatTrangThaiHoaDon(maHoaDon, "Đã thanh toán");
					                qlDatPhong_dao.capNhatPhuThuTheoMaHoaDon(tongphuthu, maHoaDon);
					                qlDatPhong_dao.capNhatTrangThaiPhong("TT001",ph.getMaPhong());
					                loadPhongTheoTang(tang, pMainCenter);
					                jdlhoadon.dispose();
					                thongTinDatPhong.dispose();
					            } catch (Exception ex) {
					                JOptionPane.showMessageDialog(jdlhoadon, "Có lỗi khi tính toán!");
					            }
					        });

					        // ====== Ghép layout ======
					        JPanel topPanel = new JPanel(new GridLayout(1,3,10,10));
					        topPanel.add(pKhachHang);
					        topPanel.add(pPhong);
					        topPanel.add(pHoaDon);

					        mainPanel.add(topPanel, BorderLayout.NORTH);
					        mainPanel.add(scrDV, BorderLayout.CENTER);

					        JPanel bottomPanel = new JPanel(new BorderLayout());
					        bottomPanel.add(pThanhToan, BorderLayout.CENTER);
					        bottomPanel.add(btnXacNhan, BorderLayout.SOUTH);

					        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

					        jdlhoadon.setContentPane(mainPanel);
					        jdlhoadon.setVisible(true);
					    });
						thongTinDatPhong.setVisible(true);
				});
				
				
			
			
				
	//------------------------------ XỬ LÍ CÁC PHÒNG ĐANG ĐƯỢC ĐẶT TRƯỚC (THEO TẦNG) ---------------------------------------//		
				
			}else if (trangThai.equalsIgnoreCase("Đặt trước")) {
				btnRoom.setIcon(ICON_DAT_TRUOC);
				btnRoom.addActionListener(e->{
					JDialog thongTinDatPhongTruoc = new JDialog(this,"Thông tin đặt phòng",true);
					thongTinDatPhongTruoc.getContentPane().setBackground(new Color(224, 224, 224)); 
					thongTinDatPhongTruoc.setSize(1100, 800);
					thongTinDatPhongTruoc.setLocationRelativeTo(this);
		
					 
					   
					thongTinDatPhongTruoc.setLayout(new BorderLayout());
					     datePickerCheckIn = new DatePicker();
					     timePickerCheckIn = new TimePicker();

					     datePickerCheckOut = new DatePicker();
					     timePickerCheckOut = new TimePicker();

					    

					    JLabel lblngayCheckIn, lblNgayCheckOut;
					    Dimension pickerSize = new Dimension(150, 30);
					    datePickerCheckIn.setPreferredSize(pickerSize);
					    timePickerCheckIn.setPreferredSize(pickerSize);
					    datePickerCheckIn.setMaximumSize(pickerSize);
					    timePickerCheckIn.setMaximumSize(pickerSize);

					    datePickerCheckOut.setPreferredSize(pickerSize);
					    timePickerCheckOut.setPreferredSize(pickerSize);
					    datePickerCheckOut.setMaximumSize(pickerSize);
					    timePickerCheckOut.setMaximumSize(pickerSize);
					    
					    timePickerCheckIn.getComponentTimeTextField().setEditable(true);
					    timePickerCheckOut.getComponentTimeTextField().setEditable(true);
					    timePickerCheckIn.getSettings().setAllowKeyboardEditing(true);
					    timePickerCheckOut.getSettings().setAllowKeyboardEditing(true);




					    JPanel pTTDat = new JPanel(new BorderLayout());
					    pTTDat.setOpaque(false);
					    
					    Box boxThongTinKH = Box.createVerticalBox();
					 
					    Border vien = BorderFactory.createLineBorder(Color.BLACK);
					    boxThongTinKH.setBorder(BorderFactory.createTitledBorder(vien,"Chi tiết thông tin khách hàng"));
					    
					    pTTDat.add(boxThongTinKH,BorderLayout.CENTER);
					 
					
					    // Tiêu đề
					    JLabel lblTitle = new JLabel("THÔNG TIN PHÒNG ĐẶT - "+tenPhong, SwingConstants.LEFT);
					    lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
					    lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
					    lblTitle.setForeground(Color.RED);
					    pTTDat.add(lblTitle,BorderLayout.NORTH);
					    
					    Box b1,b2,b3,b4,b5, bMess;
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    boxThongTinKH.add(b1 = Box.createHorizontalBox());
				
					    b1.add(lblngayCheckIn = new JLabel("Ngày check in:"));
					    b1.add(Box.createHorizontalStrut(10));
					    b1.add(datePickerCheckIn);
					    b1.add(Box.createHorizontalStrut(15));
					    b1.add(new JLabel("Giờ:"));
					    b1.add(Box.createHorizontalStrut(10));
					    b1.add(timePickerCheckIn);
					    b1.add(Box.createHorizontalStrut(20));
					    b1.add(lblNgayCheckOut = new JLabel("Ngày check out:"));
					    b1.add(Box.createHorizontalStrut(10));
					    b1.add(datePickerCheckOut);
					    b1.add(Box.createHorizontalStrut(15));
					    b1.add(new JLabel("Giờ:"));
					    b1.add(Box.createHorizontalStrut(10));
					    b1.add(timePickerCheckOut);
					    
					    b1.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b1.setAlignmentY(Component.TOP_ALIGNMENT);
					    
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblTen, lblGioiTinh;		
					   
				
					    String[] gt = {"Nam","Nữ"};
					    Dimension textField = new Dimension(300,30);
					    Dimension cmb = new Dimension(200,30);
					    boxThongTinKH.add(b2 = Box.createHorizontalBox());
					    b2.add(lblTen = new JLabel("Tên khách hàng:"));
					    b2.add(Box.createHorizontalStrut(10));
					    b2.add(txtTen = new JTextField());
					    txtTen.setPreferredSize(textField);
					    txtTen.setMaximumSize(textField);
					    txtTen.setMinimumSize(textField);
					    b2.add(Box.createHorizontalStrut(40));
					    b2.add(lblGioiTinh = new JLabel("Giới tính:"));
					    b2.add(Box.createHorizontalStrut(10));
					    b2.add(cmbGioiTinh = new JComboBox<String>(gt));
					    cmbGioiTinh.setPreferredSize(cmb);
					    cmbGioiTinh.setMaximumSize(cmb);
					    cmbGioiTinh.setMinimumSize(cmb);
					    b2.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b2.setAlignmentY(Component.TOP_ALIGNMENT);

					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblSoCCCD, lblQueQuan;
					  
				
					    boxThongTinKH.add(b3 = Box.createHorizontalBox());
					    b3.add(lblSoCCCD = new JLabel("Số CCCD: "));
					    b3.add(Box.createHorizontalStrut(10));
					    b3.add(txtSoCCCD = new JTextField());
					    txtSoCCCD.setPreferredSize(textField);
					    txtSoCCCD.setMaximumSize(textField);
					    txtSoCCCD.setMinimumSize(textField);
					    txtSoCCCD.requestFocus();
					    b3.add(Box.createHorizontalStrut(40));
					    b3.add(lblQueQuan = new JLabel("Quê quán:"));
					    b3.add(Box.createHorizontalStrut(10));
					    String[] tinhThanh = {
					    	    "An Giang", "Bà Rịa - Vũng Tàu", "Bắc Giang", "Bắc Kạn", "Bạc Liêu", "Bắc Ninh",
					    	    "Bến Tre", "Bình Định", "Bình Dương", "Bình Phước", "Bình Thuận", "Cà Mau",
					    	    "Cần Thơ", "Cao Bằng", "Đà Nẵng", "Đắk Lắk", "Đắk Nông", "Điện Biên", "Đồng Nai",
					    	    "Đồng Tháp", "Gia Lai", "Hà Giang", "Hà Nam", "Hà Nội", "Hà Tĩnh", "Hải Dương",
					    	    "Hải Phòng", "Hậu Giang", "Hòa Bình", "Hưng Yên", "Khánh Hòa", "Kiên Giang",
					    	    "Kon Tum", "Lai Châu", "Lâm Đồng", "Lạng Sơn", "Lào Cai", "Long An", "Nam Định",
					    	    "Nghệ An", "Ninh Bình", "Ninh Thuận", "Phú Thọ", "Phú Yên", "Quảng Bình",
					    	    "Quảng Nam", "Quảng Ngãi", "Quảng Ninh", "Quảng Trị", "Sóc Trăng", "Sơn La",
					    	    "Tây Ninh", "Thái Bình", "Thái Nguyên", "Thanh Hóa", "Thừa Thiên Huế", "Tiền Giang",
					    	    "TP Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", "Vĩnh Long", "Vĩnh Phúc", "Yên Bái","Khác"
					    	};
					    b3.add(cmbQueQuan = new JComboBox<String>(tinhThanh));
					    cmbQueQuan.setPreferredSize(cmb);
					    cmbQueQuan.setMaximumSize(cmb);
					    cmbQueQuan.setMinimumSize(cmb);
					    b3.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b3.setAlignmentY(Component.TOP_ALIGNMENT);
					    
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblNgaySinh, lblQuocTich;
					
					     datePickerNgaySinh  = new DatePicker();
					    datePickerNgaySinh.setPreferredSize(pickerSize);
					    datePickerNgaySinh.setMaximumSize(pickerSize);
					    datePickerCheckIn.setMinimumSize(pickerSize);
					    
					    boxThongTinKH.add(b4 = Box.createHorizontalBox());
					    b4.add(lblNgaySinh = new JLabel("Ngày sinh:"));
					    b4.add(Box.createHorizontalStrut(10));
					    b4.add(datePickerNgaySinh);					 
					    b4.add(Box.createHorizontalStrut(190));
					    b4.add(lblQuocTich = new JLabel("Quốc tịch:"));
					    b4.add(Box.createHorizontalStrut(10));
					    String[] quocTich = { "Việt Nam",
					    	    "Trung Quốc",
					    	    "Hàn Quốc",
					    	    "Nhật Bản",
					    	    "Hoa Kỳ",
					    	    "Anh",
					    	    "Pháp",
					    	    "Đức",
					    	    "Úc",
					    	    "Canada",
					    	    "Singapore",
					    	    "Thái Lan",
					    	    "Malaysia",
					    	    "Nga",
					    	    "Khác"};
					    b4.add(cmbQuocTich = new JComboBox<String>(quocTich));
					    cmbQuocTich.setPreferredSize(cmb);
					    cmbQuocTich.setMaximumSize(cmb);
					    cmbQuocTich.setMinimumSize(cmb);
					    b4.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b4.setAlignmentY(Component.TOP_ALIGNMENT);					    
					  
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblDiaChi, lblEmail;
				
					    
					    boxThongTinKH.add(b5 = Box.createHorizontalBox());
					    b5.add(lblDiaChi = new JLabel("Địa chỉ:"));
					    b5.add(Box.createHorizontalStrut(10));
					    b5.add(txtDiaChi = new JTextField());
					    txtDiaChi.setPreferredSize(textField);
					    txtDiaChi.setMaximumSize(textField);
					    txtDiaChi.setMinimumSize(textField);
					    b5.add(Box.createHorizontalStrut(40));
					    b5.add(lblEmail = new JLabel("Email:"));
					    b5.add(Box.createHorizontalStrut(10));
					    b5.add(txtEmail = new JTextField());
					    txtEmail.setPreferredSize(textField);
					    txtEmail.setMaximumSize(textField);
					    txtEmail.setMinimumSize(textField);
					    b5.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b5.setAlignmentY(Component.TOP_ALIGNMENT);			
					    
					    //Chỉnh label đều bên trái
					    Dimension labelLeftSize = lblTen.getPreferredSize();
					    lblngayCheckIn.setPreferredSize(labelLeftSize);
					    
					    lblSoCCCD.setPreferredSize(labelLeftSize);
					    lblSoCCCD.setMaximumSize(labelLeftSize);
					    lblSoCCCD.setMinimumSize(labelLeftSize);
					    
					    lblNgaySinh.setPreferredSize(labelLeftSize);
					    lblNgaySinh.setMaximumSize(labelLeftSize);
					    lblNgaySinh.setMinimumSize(labelLeftSize);
					    
					    lblDiaChi.setPreferredSize(labelLeftSize);
					    lblDiaChi.setMaximumSize(labelLeftSize);
					    lblDiaChi.setMinimumSize(labelLeftSize);
					    
					    lblTen.setPreferredSize(labelLeftSize);
					    lblTen.setMaximumSize(labelLeftSize);
					    lblTen.setMinimumSize(labelLeftSize);
					    
					    //Chỉnh label đều bên phải
					    Dimension labelRightSize = lblQuocTich.getPreferredSize();
					    lblGioiTinh.setPreferredSize(labelRightSize);
					    lblGioiTinh.setMaximumSize(labelRightSize);
					    lblGioiTinh.setMinimumSize(labelRightSize);
					   
					    lblQueQuan.setPreferredSize(labelRightSize);
					    lblQueQuan.setMaximumSize(labelRightSize);
					    lblQueQuan.setMinimumSize(labelRightSize);
					    
					  
					    
					    lblEmail.setPreferredSize(labelRightSize);
					    lblEmail.setMaximumSize(labelRightSize);
					    lblEmail.setMinimumSize(labelRightSize);
					    
					    
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    Box bSdt;
					    boxThongTinKH.add(bSdt = Box.createHorizontalBox());
					    JLabel lblSdt = new JLabel("Số điện thoại:");
					    bSdt.add(lblSdt);
					    bSdt.add(Box.createHorizontalStrut(10));
					    bSdt.add(txtSoDienThoai = new JTextField());
					    txtSoDienThoai.setPreferredSize(textField);
					    txtSoDienThoai.setMaximumSize(textField);
					    txtSoDienThoai.setMinimumSize(textField);
					    bSdt.setAlignmentX(LEFT_ALIGNMENT);
					    bSdt.setAlignmentY(TOP_ALIGNMENT);
					    
					    lblSdt.setPreferredSize(lblTen.getPreferredSize());
					    lblSdt.setMaximumSize(lblTen.getPreferredSize());
					    lblSdt.setMinimumSize(lblTen.getPreferredSize());
					  						    						    											   
					   // Các dịch vụ
					   JPanel pFooter = new JPanel(new BorderLayout());
					   
					   Box bangDichVu = Box.createVerticalBox();
					   Box b11;
					   bangDichVu.add(b11 = Box.createHorizontalBox());
					   bangDichVu.setBorder(BorderFactory.createTitledBorder(vien,"Thông tin dịch vụ của phòng"));
					   bangDichVu.add(b11 = Box.createHorizontalBox());
					   String[] colDichVu = {"Tên dịch vụ","Loại dịch vụ","Số lượng","Đơn vị tính","Giá","Thời gian đặt"};
					   JTable tblDichVuDatTruoc = new JTable();
					  DefaultTableModel mdlDichVuDatTruoc = new DefaultTableModel(colDichVu,0 );
					   JScrollPane scrDichVu = new JScrollPane(tblDichVuDatTruoc);
					   scrDichVu.setViewportView(tblDichVuDatTruoc = new JTable(mdlDichVuDatTruoc));
					   tblDichVuDatTruoc.setPreferredScrollableViewportSize(new Dimension(300,300));
					   tblDichVuDatTruoc.setDefaultEditor(Object.class, null);
					   b11.add(scrDichVu);
					   pFooter.add(bangDichVu,BorderLayout.CENTER);
					  
					   Box chonDichVu = Box.createVerticalBox();
					   JLabel lblChonDichVu, lblPhongChonDichVu, lblLoaiDichVu;
					   JComboBox cmbChonDichVu,cmbLoaiDichVu;
					  
					   chonDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Chọn dịch vụ"));
				
					   Box b12,b13,b14,b15,b16;
					 
					
					   
					   
					   JPanel nutHoanThanh = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 30));
					   JButton btnNhanPhong = new JButton("CHECK-IN");
					   btnNhanPhong.setBackground(new Color(42, 98, 120));
					   btnNhanPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
					   btnNhanPhong.setForeground(Color.white);
					   JButton btnHuyPhong = new JButton("HỦY PHÒNG");
					   btnHuyPhong.setBackground(new Color(255, 5, 5));
					   btnHuyPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
					   btnHuyPhong.setForeground(Color.white);
					   JButton btnDoiPhong = new JButton("ĐỔI PHÒNG");
					   btnDoiPhong.setBackground(new Color(99, 234, 21));
					   btnDoiPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
					   btnDoiPhong.setForeground(Color.white);			

					   nutHoanThanh.add(btnNhanPhong);
					   nutHoanThanh.add(btnHuyPhong);
					   nutHoanThanh.add(btnDoiPhong);

					   pFooter.add(nutHoanThanh, BorderLayout.SOUTH);
					   
					   
					  
					   
					   pFooter.add(chonDichVu, BorderLayout.EAST);					   
					   thongTinDatPhongTruoc.add(pTTDat, BorderLayout.CENTER);
				
					   thongTinDatPhongTruoc.add(pFooter,BorderLayout.SOUTH);
					   
					   btnDoiPhong.addActionListener(a -> {
						    // Tạo JDialog
						    JDialog jdgbangphong = new JDialog();
						    jdgbangphong.setTitle("Danh sách phòng");
						    jdgbangphong.setSize(600, 400);
						    jdgbangphong.setLocationRelativeTo(null);
						    jdgbangphong.setModal(true);
						    jdgbangphong.setLayout(new BorderLayout());

						    // Panel trên cùng: chọn tầng
						    JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
						    JLabel lblTang = new JLabel("Tầng:");

						    JComboBox<String> cmbTang = new JComboBox<>();
						    cmbTang.addItem(""); // item rỗng
						    for (Integer t : dsTang) {
						        cmbTang.addItem("Tầng " + t);
						    }

						    topPanel.add(lblTang);
						    topPanel.add(cmbTang);

						    // Bảng phòng với DefaultTableModel
						    String[] columnNames = {"Mã phòng", "Số phòng", "Loại phòng", "Giá"};
						    DefaultTableModel mdlPhongThem = new DefaultTableModel(columnNames, 0);
						    JTable table = new JTable(mdlPhongThem);
						    JScrollPane scrollPane = new JScrollPane(table);

						    // Panel dưới cùng: nút xác nhận
						    JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
						    JButton btnXacNhan = new JButton("Xác nhận");
						    bottomPanel.add(btnXacNhan);

						    // Thêm vào dialog
						    jdgbangphong.add(topPanel, BorderLayout.NORTH);
						    jdgbangphong.add(scrollPane, BorderLayout.CENTER);
						    jdgbangphong.add(bottomPanel, BorderLayout.SOUTH);

						    // Xử lý sự kiện chọn tầng
						    cmbTang.addActionListener(b -> {
						        String selectedItem = (String) cmbTang.getSelectedItem();
						        if (selectedItem.equals("")) {
						            mdlPhongThem.setRowCount(0);
						        } else {
						            int tangChon = Integer.parseInt(selectedItem.replace("Tầng ", ""));
						            ArrayList<Phong> dsPhongTrong = qlDatPhong_dao.getPhongTrongTheoTang(tangChon, ph.getMaPhong());
						            mdlPhongThem.setRowCount(0);
						            for (Phong phh : dsPhongTrong) {
						                String giaFormatted = String.format("%,.0f", phh.getLoaiPhong().getGiaPhong());
						                Object[] dong = {
						                    phh.getMaPhong(),
						                    phh.getSoPhong(),
						                    phh.getLoaiPhong().getTenLoaiPhong(),
						                    giaFormatted
						                };
						                mdlPhongThem.addRow(dong);
						            }
						        }
						    });

						    // Xử lý khi bấm nút Xác nhận
						    btnXacNhan.addActionListener(ev -> {
						        int selectedRow = table.getSelectedRow();
						        if (selectedRow != -1) {
						            String maPhong = (String) mdlPhongThem.getValueAt(selectedRow, 0);
						            String soPhong = (String) mdlPhongThem.getValueAt(selectedRow, 1);
						            // TODO: xử lý logic đổi phòng ở đây
						            JOptionPane.showMessageDialog(jdgbangphong,
						                    "Bạn đã chọn phòng: " + soPhong);
						            qlDatPhong_dao.capNhatChiTietPhieuDatPhong(ph.getMaPhong(), mdlPhongThem.getValueAt(selectedRow, 0).toString());
						            qlDatPhong_dao.capNhatTrangThaiPhong("TT001",ph.getMaPhong());
						            qlDatPhong_dao.capNhatTrangThaiPhong("TT004",mdlPhongThem.getValueAt(selectedRow, 0).toString());
						            loadPhongTheoTang(tang, pMainCenter);
						            thongTinDatPhongTruoc.dispose();
						            jdgbangphong.dispose(); // đóng dialog sau khi xác nhận
						        } else {
						            JOptionPane.showMessageDialog(jdgbangphong,
						                    "Vui lòng chọn một phòng trước khi xác nhận!");
						        }
						    });

						    // Hiển thị dialog
						    jdgbangphong.setVisible(true);
						});
					  
					    
					    //thong tin khach hang da dat phong
					    
					    datePickerCheckIn.setEnabled(false);
					    datePickerCheckOut.setEnabled(false);
					    timePickerCheckIn.setEnabled(false);
					    timePickerCheckOut.setEnabled(false);
					    
					    //ngay gio checkin
					    ArrayList<LocalDateTime> checkincheckout = qlDatPhong_dao.getCheckInCheckOut(ph.getMaPhong());

					 // Nếu có check-in
					     LocalDateTime checkIn = checkincheckout.get(0);
					     // LGoodDatePicker: DatePicker nhận LocalDate, TimePicker nhận LocalTime
					     datePickerCheckIn.setDate(checkIn.toLocalDate());
					     timePickerCheckIn.setTime(checkIn.toLocalTime());
		

					 // Nếu có check-ou
					     LocalDateTime checkOut = checkincheckout.get(1);
					         datePickerCheckOut.setDate(checkOut.toLocalDate());
					         timePickerCheckOut.setTime(checkOut.toLocalTime());

					 // Không cho sửa các TextField
					    txtTen.setEditable(false);
					    txtSoCCCD.setEditable(false);
					    txtDiaChi.setEditable(false);
					    txtEmail.setEditable(false);
					    txtSoDienThoai.setEditable(false);

					    // Không cho sửa DatePicker
					    datePickerNgaySinh.setEnabled(false);

					    // Không cho sửa ComboBox
					    cmbQuocTich.setEnabled(false);
					    cmbGioiTinh.setEnabled(false);
					    cmbQueQuan.setEnabled(false);

					   
					    KhachHang kh = qlDatPhong_dao.getallthongtindatphong(ph.getMaPhong());
					    txtTen.setText(kh.getHoTen());
					    txtSoCCCD.setText(kh.getSoCCCD());
					    datePickerNgaySinh.setDate(kh.getNgaySinh());
					    cmbQuocTich.setSelectedItem(kh.getQuocTich().toString());
					    cmbGioiTinh.setSelectedItem(kh.getGioiTinh().toString());
					    cmbQueQuan.setSelectedItem(kh.getQueQuan().toString());
					    txtDiaChi.setText(kh.getDiaChi());
					    txtEmail.setText(kh.getEmail());
					    txtSoDienThoai.setText(kh.getSoDienThoai());
					    
					   //thong tin dich vu cua khach hang
	
					    // Lấy danh sách dịch vụ của phòng
					    String maDatPhongTheoMaPhong = qlDatPhong_dao.getmadatphongtheomaphong(ph.getMaPhong());
					    ArrayList<ChitietPhieuDatDichVu> listctpddv = qlDatPhong_dao.getAllThongTinDichVuDatTruoc(maDatPhongTheoMaPhong, ph.getMaPhong());

					    // Đổ dữ liệu vào bảng
					    for (ChitietPhieuDatDichVu ct : listctpddv) {
					        mdlDichVuDatTruoc.addRow(new Object[]{
					            ct.getDichVu().getTenDV(),                                        
					            ct.getDichVu().getLoaiDichVu().getTenLoaiDV(), 
					            ct.getSoLuong(),                                                  
					            ct.getDichVu().getDonViTinh().getTenDVT(),    
					            ct.getGia(),                                                      
					            ct.getNgayDat()                                                 
					        });
					       
					    }
					    
					    thongTinDatPhongTruoc.setVisible(true);
				});
				
				
//--------------------------------------------------- xỬ LÍ CÁC PHÒNG ĐANG CHỜ DỌN DẸP (THEO TẦNG) -------------------------------------- //
				
			}else if (trangThai.equalsIgnoreCase("Chờ dọn dẹp")) {
				btnRoom.setIcon(ICON_CHO_DON_DEP);
				btnRoom.setIcon(ICON_CHO_DON_DEP);
				btnRoom.addActionListener(e->{
					int hoiNhac = JOptionPane.showConfirmDialog(this, "Xác nhận phòng đã dọn dẹp xong","Đổi trạng thái phòng",JOptionPane.YES_NO_OPTION);
					if (hoiNhac == JOptionPane.YES_OPTION) {
						qlDatPhong_dao.capNhatTrangThaiPhong("TT001", ph.getMaPhong());
						JOptionPane.showMessageDialog(this,"Đã cập nhật trạng thái phòng thành công");
						loadPhongTheoTang(tang, pMainCenter);
						return;
					}
				});
			}
			
			
			btnRoom.setVerticalAlignment(SwingConstants.CENTER);
			btnRoom.setHorizontalAlignment(SwingConstants.CENTER);
			
			JLabel lblPhong = new JLabel(tenPhong);
			lblPhong.setHorizontalAlignment(SwingConstants.CENTER);
			lblPhong.setFont(new Font("Arial", Font.BOLD, 14));
			//add vào panel
			roomPanel.add(btnRoom,BorderLayout.CENTER);
			roomPanel.add(lblPhong,BorderLayout.SOUTH);
			
			pMainCenter.add(roomPanel);
		}
		 pMainCenter.revalidate();
		 pMainCenter.repaint();

	}
	
	
	
	//----------------------------- HÀM LOAD TẤT CẢ CÁC PHÒNG RA pMainCenter ----------------------------------------- // 
	
	private void loadTatCaPhong(JPanel pMainCenter) {
	    pMainCenter.removeAll();
	    dsPhong.clear();
	    dsPhong = qlDatPhong_dao.getAllPhongFromDb();
	    for (Integer t : dsTang) {
			for (Phong p : dsPhong) {
				if (p.getTang() != t) continue;
				String tenPhong = "Phòng " + p.getSoPhong();
				String trangThai = p.getTrangThai().getTenTrangThai();
				
				JPanel roomPanel = new JPanel(new BorderLayout());
				roomPanel.setPreferredSize(new Dimension(200,220));
				JLabel lblPhong = new JLabel(tenPhong);
				JButton btnRoom = new JButton();
				btnRoom.setPreferredSize(new Dimension(200,200));
				btnRoom.setOpaque(false);
				btnRoom.setContentAreaFilled(false);
				btnRoom.setBorderPainted(false);
				btnRoom.setBorder(BorderFactory.createLineBorder(Color.BLACK));
				
				
//--------------------------------------------------- Xử lí cho các phòng đang sẵn sàng đón khách -----------------------------------//
				if (trangThai.equalsIgnoreCase("Sẵn sàng")) {
					btnRoom.setIcon(ICON_SAN_SANG);
					btnRoom.addActionListener(e -> {
					    JDialog datPhong = new JDialog(this, "Đặt phòng", true); 
					    datPhong.getContentPane().setBackground(new Color(224, 224, 224)); 
					    datPhong.setSize(1400, 950);
					    datPhong.setLocationRelativeTo(this); 
					   
					    datPhong.setLayout(new BorderLayout());
					     datePickerCheckIn = new DatePicker();
					     timePickerCheckIn = new TimePicker();

					     datePickerCheckOut = new DatePicker();
					     timePickerCheckOut = new TimePicker();
					  // Cố định giờ check-out là 12:00 trưa
					     timePickerCheckOut.setTime(LocalTime.of(12, 0));
					     timePickerCheckOut.setEnabled(false);

					    JLabel lblngayCheckIn, lblNgayCheckOut;
					    Dimension pickerSize = new Dimension(150, 30);
					    datePickerCheckIn.setPreferredSize(pickerSize);
					    timePickerCheckIn.setPreferredSize(pickerSize);
					    datePickerCheckIn.setMaximumSize(pickerSize);
					    timePickerCheckIn.setMaximumSize(pickerSize);

					    datePickerCheckOut.setPreferredSize(pickerSize);
					    timePickerCheckOut.setPreferredSize(pickerSize);
					    datePickerCheckOut.setMaximumSize(pickerSize);
					    timePickerCheckOut.setMaximumSize(pickerSize);
					    
					    timePickerCheckIn.getComponentTimeTextField().setEditable(true);
					    timePickerCheckOut.getComponentTimeTextField().setEditable(true);
					    timePickerCheckIn.getSettings().setAllowKeyboardEditing(true);
					    timePickerCheckOut.getSettings().setAllowKeyboardEditing(true);


					    JPanel pTTDat = new JPanel(new BorderLayout());
					    pTTDat.setOpaque(false);
					    
					    Box boxThongTinKH = Box.createVerticalBox();
					 
					    Border vien = BorderFactory.createLineBorder(Color.BLACK);
					    boxThongTinKH.setBorder(BorderFactory.createTitledBorder(vien,"Chi tiết thông tin khách hàng"));
					    
					    pTTDat.add(boxThongTinKH,BorderLayout.CENTER);
					 
					
					    // Tiêu đề
					    JLabel lblTitle = new JLabel("TẠO THÔNG TIN ĐẶT PHÒNG - "+tenPhong, SwingConstants.LEFT);
					    lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
					    lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
					    lblTitle.setForeground(Color.RED);
					    pTTDat.add(lblTitle,BorderLayout.NORTH);
					    
					    Box b1,b2,b3,b4,b5, bMess;
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    boxThongTinKH.add(b1 = Box.createHorizontalBox());
				
					    b1.add(lblngayCheckIn = new JLabel("Ngày check in:"));
					    b1.add(Box.createHorizontalStrut(10));
					    b1.add(datePickerCheckIn);
					    b1.add(Box.createHorizontalStrut(15));
					    b1.add(new JLabel("Giờ:"));
					    b1.add(Box.createHorizontalStrut(10));
					    b1.add(timePickerCheckIn);
					    b1.add(Box.createHorizontalStrut(20));
					    b1.add(lblNgayCheckOut = new JLabel("Ngày check out:"));
					    b1.add(Box.createHorizontalStrut(10));
					    b1.add(datePickerCheckOut);
					    b1.add(Box.createHorizontalStrut(15));
					    b1.add(new JLabel("Giờ:"));
					    b1.add(Box.createHorizontalStrut(10));
					    b1.add(timePickerCheckOut);
					    
					    b1.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b1.setAlignmentY(Component.TOP_ALIGNMENT);
					    
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblTen, lblGioiTinh;		
					   
				
					    String[] gt = {"Nam","Nữ"};
					    Dimension textField = new Dimension(300,30);
					    Dimension cmb = new Dimension(200,30);
					    boxThongTinKH.add(b2 = Box.createHorizontalBox());
					    b2.add(lblTen = new JLabel("Tên khách hàng:"));
					    b2.add(Box.createHorizontalStrut(10));
					    b2.add(txtTen = new JTextField());
					    txtTen.setPreferredSize(textField);
					    txtTen.setMaximumSize(textField);
					    txtTen.setMinimumSize(textField);
					    b2.add(Box.createHorizontalStrut(40));
					    b2.add(lblGioiTinh = new JLabel("Giới tính:"));
					    b2.add(Box.createHorizontalStrut(10));
					    b2.add(cmbGioiTinh = new JComboBox<String>(gt));
					    cmbGioiTinh.setPreferredSize(cmb);
					    cmbGioiTinh.setMaximumSize(cmb);
					    cmbGioiTinh.setMinimumSize(cmb);
					    b2.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b2.setAlignmentY(Component.TOP_ALIGNMENT);

					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblSoCCCD, lblQueQuan;
					  
				
					    boxThongTinKH.add(b3 = Box.createHorizontalBox());
					    b3.add(lblSoCCCD = new JLabel("Số CCCD: "));
					    b3.add(Box.createHorizontalStrut(10));
					    b3.add(txtSoCCCD = new JTextField());
					    txtSoCCCD.setPreferredSize(textField);
					    txtSoCCCD.setMaximumSize(textField);
					    txtSoCCCD.setMinimumSize(textField);
					    txtSoCCCD.requestFocus();
					    b3.add(Box.createHorizontalStrut(40));
					    b3.add(lblQueQuan = new JLabel("Quê quán:"));
					    b3.add(Box.createHorizontalStrut(10));
					    String[] tinhThanh = {
					    	    "An Giang", "Bà Rịa - Vũng Tàu", "Bắc Giang", "Bắc Kạn", "Bạc Liêu", "Bắc Ninh",
					    	    "Bến Tre", "Bình Định", "Bình Dương", "Bình Phước", "Bình Thuận", "Cà Mau",
					    	    "Cần Thơ", "Cao Bằng", "Đà Nẵng", "Đắk Lắk", "Đắk Nông", "Điện Biên", "Đồng Nai",
					    	    "Đồng Tháp", "Gia Lai", "Hà Giang", "Hà Nam", "Hà Nội", "Hà Tĩnh", "Hải Dương",
					    	    "Hải Phòng", "Hậu Giang", "Hòa Bình", "Hưng Yên", "Khánh Hòa", "Kiên Giang",
					    	    "Kon Tum", "Lai Châu", "Lâm Đồng", "Lạng Sơn", "Lào Cai", "Long An", "Nam Định",
					    	    "Nghệ An", "Ninh Bình", "Ninh Thuận", "Phú Thọ", "Phú Yên", "Quảng Bình",
					    	    "Quảng Nam", "Quảng Ngãi", "Quảng Ninh", "Quảng Trị", "Sóc Trăng", "Sơn La",
					    	    "Tây Ninh", "Thái Bình", "Thái Nguyên", "Thanh Hóa", "Thừa Thiên Huế", "Tiền Giang",
					    	    "Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", "Vĩnh Long", "Vĩnh Phúc", "Yên Bái","Khác"
					    	};
					    b3.add(cmbQueQuan = new JComboBox<String>(tinhThanh));
					    cmbQueQuan.setPreferredSize(cmb);
					    cmbQueQuan.setMaximumSize(cmb);
					    cmbQueQuan.setMinimumSize(cmb);
					    b3.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b3.setAlignmentY(Component.TOP_ALIGNMENT);
					    
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblNgaySinh, lblQuocTich;
					
					     datePickerNgaySinh  = new DatePicker();
					    datePickerNgaySinh.setPreferredSize(pickerSize);
					    datePickerNgaySinh.setMaximumSize(pickerSize);
					    datePickerCheckIn.setMinimumSize(pickerSize);
					    
					    boxThongTinKH.add(b4 = Box.createHorizontalBox());
					    b4.add(lblNgaySinh = new JLabel("Ngày sinh:"));
					    b4.add(Box.createHorizontalStrut(10));
					    b4.add(datePickerNgaySinh);					 
					    b4.add(Box.createHorizontalStrut(190));
					    b4.add(lblQuocTich = new JLabel("Quốc tịch:"));
					    b4.add(Box.createHorizontalStrut(10));
					    String[] quocTich = { "Việt Nam",
					    	    "Trung Quốc",
					    	    "Hàn Quốc",
					    	    "Nhật Bản",
					    	    "Hoa Kỳ",
					    	    "Anh",
					    	    "Pháp",
					    	    "Đức",
					    	    "Úc",
					    	    "Canada",
					    	    "Singapore",
					    	    "Thái Lan",
					    	    "Malaysia",
					    	    "Nga",
					    	    "Khác"};
					    b4.add(cmbQuocTich = new JComboBox<String>(quocTich));
					    cmbQuocTich.setPreferredSize(cmb);
					    cmbQuocTich.setMaximumSize(cmb);
					    cmbQuocTich.setMinimumSize(cmb);
					    b4.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b4.setAlignmentY(Component.TOP_ALIGNMENT);					    
					  
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblDiaChi, lblEmail;
				
					    
					    boxThongTinKH.add(b5 = Box.createHorizontalBox());
					    b5.add(lblDiaChi = new JLabel("Địa chỉ:"));
					    b5.add(Box.createHorizontalStrut(10));
					    b5.add(txtDiaChi = new JTextField());
					    txtDiaChi.setPreferredSize(textField);
					    txtDiaChi.setMaximumSize(textField);
					    txtDiaChi.setMinimumSize(textField);
					    b5.add(Box.createHorizontalStrut(40));
					    b5.add(lblEmail = new JLabel("Email:"));
					    b5.add(Box.createHorizontalStrut(10));
					    b5.add(txtEmail = new JTextField());
					    txtEmail.setPreferredSize(textField);
					    txtEmail.setMaximumSize(textField);
					    txtEmail.setMinimumSize(textField);
					    b5.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b5.setAlignmentY(Component.TOP_ALIGNMENT);			
					    
					    //Chỉnh label đều bên trái
					    Dimension labelLeftSize = lblTen.getPreferredSize();
					    lblngayCheckIn.setPreferredSize(labelLeftSize);
					    
					    lblSoCCCD.setPreferredSize(labelLeftSize);
					    lblSoCCCD.setMaximumSize(labelLeftSize);
					    lblSoCCCD.setMinimumSize(labelLeftSize);
					    
					    lblNgaySinh.setPreferredSize(labelLeftSize);
					    lblNgaySinh.setMaximumSize(labelLeftSize);
					    lblNgaySinh.setMinimumSize(labelLeftSize);
					    
					    lblDiaChi.setPreferredSize(labelLeftSize);
					    lblDiaChi.setMaximumSize(labelLeftSize);
					    lblDiaChi.setMinimumSize(labelLeftSize);
					    
					    lblTen.setPreferredSize(labelLeftSize);
					    lblTen.setMaximumSize(labelLeftSize);
					    lblTen.setMinimumSize(labelLeftSize);
					    
					    //Chỉnh label đều bên phải
					    Dimension labelRightSize = lblQuocTich.getPreferredSize();
					    lblGioiTinh.setPreferredSize(labelRightSize);
					    lblGioiTinh.setMaximumSize(labelRightSize);
					    lblGioiTinh.setMinimumSize(labelRightSize);
					   
					    lblQueQuan.setPreferredSize(labelRightSize);
					    lblQueQuan.setMaximumSize(labelRightSize);
					    lblQueQuan.setMinimumSize(labelRightSize);
					    
					  
					    
					    lblEmail.setPreferredSize(labelRightSize);
					    lblEmail.setMaximumSize(labelRightSize);
					    lblEmail.setMinimumSize(labelRightSize);
					    
					    
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    Box bSdt;
					    boxThongTinKH.add(bSdt = Box.createHorizontalBox());
					    JLabel lblSdt = new JLabel("Số điện thoại:");
					    bSdt.add(lblSdt);
					    bSdt.add(Box.createHorizontalStrut(10));
					    bSdt.add(txtSoDienThoai = new JTextField());
					    txtSoDienThoai.setPreferredSize(textField);
					    txtSoDienThoai.setMaximumSize(textField);
					    txtSoDienThoai.setMinimumSize(textField);
					    bSdt.setAlignmentX(LEFT_ALIGNMENT);
					    bSdt.setAlignmentY(TOP_ALIGNMENT);
					    
					    lblSdt.setPreferredSize(lblTen.getPreferredSize());
					    lblSdt.setMaximumSize(lblTen.getPreferredSize());
					    lblSdt.setMinimumSize(lblTen.getPreferredSize());
					    
					    boxThongTinKH.add(bMess = Box.createHorizontalBox());
			
					    bMess.add(txtMess = new JTextField());
					    txtMess.setBorder(null);
					    txtMess.setEditable(false);
					    txtMess.setOpaque(false);
					    txtMess.setFocusable(false);
					    txtMess.setPreferredSize(textField);
					    txtMess.setMaximumSize(textField);
					    txtMess.setMinimumSize(textField);
					    Font fontMess = txtMess.getFont();
					    txtMess.setFont(new Font(fontMess.toString(), Font.ITALIC, 14));
					    txtMess.setForeground(Color.RED);
					    JButton btnKiemTra = new JButton("Kiểm tra khách hàng");
					    bMess.add(Box.createHorizontalStrut(40));
					    bMess.add(btnKiemTra);
					    btnKiemTra.setBackground(new Color(186, 196, 47));
					    txtTen.setEditable(false);
					    cmbGioiTinh.setEnabled(false);
					   
					    cmbQueQuan.setEnabled(false);
					    datePickerNgaySinh.setEnabled(false);
					    cmbQuocTich.setEnabled(false);
					    txtDiaChi.setEditable(false);
					    txtEmail.setEditable(false);
					    txtSoDienThoai.setEditable(false);
					    txtSoCCCD.setFocusable(true);
					    
					    bMess.setAlignmentX(Component.LEFT_ALIGNMENT);
					    bMess.setAlignmentY(Component.TOP_ALIGNMENT);		
					    
					    
					   
					    Box thongTinPhongThem = Box.createVerticalBox();
					    thongTinPhongThem.setPreferredSize(new Dimension(500, 300)); 
					    thongTinPhongThem.setMaximumSize(new Dimension(500, 300));

					    Box b6,b7,b8;
					   
					    thongTinPhongThem.setBorder(BorderFactory.createTitledBorder(vien,"Thêm phòng thuê khác"));
					    thongTinPhongThem.add(Box.createVerticalStrut(40));
					    
					    
					    thongTinPhongThem.add(b6 = Box.createHorizontalBox());
					    JLabel lblTang;
					 
					    JComboBox cmbTang = new JComboBox<>();
					    
					   
					    
					   
					    
					   

					    b6.add(lblTang = new JLabel("Tầng: "));
					    b6.add(Box.createHorizontalStrut(10));
					    b6.add(cmbTang);
					    cmbTang.setPreferredSize(cmb);
					    cmbTang.setMaximumSize(cmb);
					    cmbTang.setMinimumSize(cmb);
					    b6.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b6.setAlignmentY(Component.TOP_ALIGNMENT);
					    
					    thongTinPhongThem.add(Box.createVerticalStrut(30));
					    thongTinPhongThem.add(b7 = Box.createHorizontalBox());
					    String[] col = {"Mã phòng","Số phòng","Loại phòng","Giá"};
					    DefaultTableModel mdlPhongThem = new DefaultTableModel(col,0);
					     tblPhongThem = new JTable();
					    JScrollPane scrPhongThem = new JScrollPane(tblPhongThem);
					    scrPhongThem.setViewportView(tblPhongThem = new JTable(mdlPhongThem));
					    tblPhongThem.setPreferredScrollableViewportSize(new Dimension(200,300));
					    tblPhongThem.setDefaultEditor(Object.class, null);
					  
					    b7.add(scrPhongThem);
					 
					    pTTDat.add(thongTinPhongThem,BorderLayout.EAST);
					    
					   
					    b7.setAlignmentX(Component.CENTER_ALIGNMENT);
					    b7.setAlignmentY(Component.CENTER_ALIGNMENT);
					    
					    thongTinPhongThem.add(Box.createVerticalStrut(30));
					    thongTinPhongThem.add(b8 = Box.createHorizontalBox());
					    JButton btnThem = new JButton("Thêm phòng");
					
					    b8.add(btnThem);
//					    btnThem.setOpaque(false);
//					    btnThem.setContentAreaFilled(false);
//					    btnThem.setBorderPainted(false);
					    btnThem.setBackground(new Color(235, 214, 157));
					    b8.setAlignmentX(Component.RIGHT_ALIGNMENT);
					    b8.setAlignmentY(Component.BOTTOM_ALIGNMENT);
					    
					    
					    // Chi tiet phong them
					  
						   JComboBox  cmbPhongChonDichVu ;  
						
						   cmbPhongChonDichVu = new JComboBox<String>();
						   cmbPhongChonDichVu.addItem("");
						
					    
					    Box chiTietPhong;
					    Box b9, b10;
					    chiTietPhong = Box.createVerticalBox();
					    chiTietPhong.setPreferredSize(new Dimension(300,400));
					    chiTietPhong.setMaximumSize(new Dimension(300,400));
					    chiTietPhong.setMinimumSize(new Dimension(300,400));
					
					    chiTietPhong.setBorder(BorderFactory.createTitledBorder(vien, "Thông tin các phòng được chọn"));
					     			  
					    String[] column = {"Mã phòng", "Tên phòng","Loại Phòng","Tầng","Giá","Ngày check in","Ngày check out"};
					    mdlPhongChon = new DefaultTableModel(column,0);
					 

					    JScrollPane scrPhongChon = new JScrollPane(tblPhongChon);
					  
					    scrPhongChon.setViewportView(tblPhongChon = new JTable(mdlPhongChon));
					    tblPhongChon.setPreferredScrollableViewportSize(new Dimension(300, 500));
					    tblPhongChon.setFillsViewportHeight(true);
					    tblPhongChon.setDefaultEditor(Object.class, null);

					    chiTietPhong.add(b9 = Box.createHorizontalBox());
					    b9.add(scrPhongChon);
					    
					    DecimalFormat df = new DecimalFormat("#,###");
					    String giaFormatted = df.format(p.getLoaiPhong().getGiaPhong()) + " VNĐ";
					    
					 

					    // Tạo dòng dữ liệu
					    Object[] row = {
					        p.getMaPhong(),
					        "Phòng " + p.getSoPhong(),
					        p.getLoaiPhong().getTenLoaiPhong(),
					        p.getTang(),
					        giaFormatted,
					        "",""
					    };
					    
					    cmbPhongChonDichVu.addItem("Phòng " + p.getSoPhong());
	
						  
					    
					    // Thêm vào bảng
					    mdlPhongChon.addRow(row);
					    tblPhongChon.setFont(new Font("Segoe UI", Font.PLAIN, 14));
					    JLabel lblSoLuongPhong, lblSo;					   					    
					   chiTietPhong.add(b10 = Box.createHorizontalBox());
					   b10.add(lblSoLuongPhong = new JLabel("Số lượng phòng đặt: "));
					   int soLuongPhong = mdlPhongChon.getRowCount();
					   b10.add(lblSo = new JLabel(String.valueOf(soLuongPhong)));
					   b10.add(Box.createHorizontalStrut(50));
					   JButton btnXoaPhong = new JButton("Xóa phòng");
					   b10.add(btnXoaPhong);
					   btnXoaPhong.setBackground(new Color(99, 23, 29));
					  btnXoaPhong.setForeground(Color.WHITE);
					   b10.setAlignmentX(Component.RIGHT_ALIGNMENT);
					   
					  
					    
					
					   
					 
					   
					   // Các dịch vụ
					   JPanel pFooter = new JPanel(new BorderLayout());
					   
					   Box bangDichVu = Box.createVerticalBox();
					   Box b11;
					   bangDichVu.add(b11 = Box.createHorizontalBox());
					   bangDichVu.setBorder(BorderFactory.createTitledBorder(vien,"Thông tin dịch vụ của phòng"));
					   bangDichVu.add(b11 = Box.createHorizontalBox());
					   String[] colDichVu = {"Số phòng","Tầng","Tên dịch vụ","Loại dịch vụ","Số lượng","Đơn vị tính","Giá","Thời gian đặt"};
					   mdlDichVu = new DefaultTableModel(colDichVu,0 );
					   JScrollPane scrDichVu = new JScrollPane(tblDichVu);
					   scrDichVu.setViewportView(tblDichVu = new JTable(mdlDichVu));
					   tblDichVu.setPreferredScrollableViewportSize(new Dimension(300,300));
					   tblDichVu.setDefaultEditor(Object.class, null);
					   b11.add(scrDichVu);
					   pFooter.add(bangDichVu,BorderLayout.CENTER);
					  
					   Box chonDichVu = Box.createVerticalBox();
					   JLabel lblChonDichVu, lblPhongChonDichVu, lblLoaiDichVu;
					   JComboBox cmbChonDichVu,cmbLoaiDichVu;
					  
					   chonDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Chọn dịch vụ"));
					   chonDichVu.setPreferredSize(new Dimension(600,100));
					   chonDichVu.setMaximumSize(new Dimension(600,100));
					   chonDichVu.setMinimumSize(new Dimension(600,100));
					   Box b12,b13,b14,b15,b16;
					 
					   chonDichVu.add(b12 = Box.createHorizontalBox());
					   b12.add(lblPhongChonDichVu = new JLabel("Chọn phòng cần thêm dịch vụ:"));	
					   b12.add(Box.createHorizontalStrut(10));
					   b12.add(cmbPhongChonDichVu);
					   cmbPhongChonDichVu.setSelectedIndex(0);
					 
					   cmbPhongChonDichVu.setPreferredSize(cmb);
					   cmbPhongChonDichVu.setMaximumSize(cmb);
					   cmbPhongChonDichVu.setMinimumSize(cmb);
					   b12.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b12.setAlignmentY(Component.TOP_ALIGNMENT);
					   
					   
					
					   chonDichVu.add(b13 = Box.createHorizontalBox());
					   b13.add(lblLoaiDichVu = new JLabel("Loại dịch vụ:"));
					   b13.add(Box.createHorizontalStrut(5));
					   b13.add(cmbLoaiDichVu = new JComboBox<String>());
					   cmbLoaiDichVu.setPreferredSize(cmb);
					   cmbLoaiDichVu.setMaximumSize(cmb);
					   cmbLoaiDichVu.setMinimumSize(cmb);
					   ArrayList<String> dsDV = qlDatPhong_dao.getDsLoaiDichVu();
					   cmbLoaiDichVu.addItem("Tất cả");
					   for (String dsdv : dsDV) {
						   cmbLoaiDichVu.addItem(dsdv);
					   }
					  
					   b13.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b13.setAlignmentY(Component.TOP_ALIGNMENT);
					   
					   
					   chonDichVu.add(b14 = Box.createHorizontalBox());
					
					   b14.add(lblChonDichVu = new JLabel("Chọn dịch vụ:"));
					   b14.add(Box.createHorizontalStrut(5));
					   b14.add(cmbChonDichVu = new JComboBox<String>());
					   cmbChonDichVu.setPreferredSize(new Dimension(300,40));
					   cmbChonDichVu.setMaximumSize(new Dimension(300,40));
					   cmbChonDichVu.setMinimumSize(new Dimension(300,40));
					   b14.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b14.setAlignmentX(Component.TOP_ALIGNMENT);
					   
					   
					   lblLoaiDichVu.setPreferredSize(lblPhongChonDichVu.getPreferredSize());
					   lblLoaiDichVu.setMaximumSize(lblPhongChonDichVu.getPreferredSize());
					   lblLoaiDichVu.setMinimumSize(lblPhongChonDichVu.getPreferredSize());
					   lblChonDichVu.setPreferredSize(lblPhongChonDichVu.getPreferredSize());
					   lblChonDichVu.setMaximumSize(lblPhongChonDichVu.getPreferredSize());
					   lblChonDichVu.setMinimumSize(lblPhongChonDichVu.getPreferredSize());
					   b14.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b14.setAlignmentY(Component.TOP_ALIGNMENT);
					   
					   JPanel nutHoanThanh = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 30));
					   JButton btnDatPhong = new JButton("NHẬN PHÒNG");
					   btnDatPhong.setBackground(new Color(42, 98, 120));
					   btnDatPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
					   btnDatPhong.setForeground(Color.white);
					   JButton btnDatTruoc = new JButton("ĐẶT TRƯỚC");
					   btnDatTruoc.setBackground(new Color(255, 5, 5));
					   btnDatTruoc.setFont(new Font("Segoe UI", Font.BOLD, 20));
					   btnDatTruoc.setForeground(Color.white);
					   JButton btnHuy = new JButton("HỦY");
					   btnHuy.setBackground(new Color(64, 16, 48));
					   btnHuy.setFont(new Font("Segoe UI", Font.BOLD, 20));
					   btnHuy.setForeground(Color.white);
					  

					   nutHoanThanh.add(btnDatPhong);
					   nutHoanThanh.add(btnDatTruoc);
					   nutHoanThanh.add(btnHuy);

					   pFooter.add(nutHoanThanh, BorderLayout.SOUTH);

					   
					   ArrayList<DichVu> dsDv = qlDatPhong_dao.getAllDichVu();
					   for (DichVu dsdv : dsDv) {
						   cmbChonDichVu.addItem(dsdv.getTenDV());
					   }
					   
					   
					   chonDichVu.add(b15 = Box.createHorizontalBox());
					   JLabel lblsoLuongDV = new JLabel("Số lượng:");
					   SpinnerModel spinnerModel = new SpinnerNumberModel(0,0,100,1);
					   JSpinner soLuongDVSpinner = new JSpinner(spinnerModel);
					   soLuongDVSpinner.setFont(new Font("Segoe UI",Font.BOLD,15));
					   JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) soLuongDVSpinner.getEditor();
					   editor.getTextField().setEditable(false);

					   b15.add(lblsoLuongDV);
					   b15.add(Box.createHorizontalStrut(10));
					   b15.add(soLuongDVSpinner);
					   soLuongDVSpinner.setPreferredSize(new Dimension(50,50));
					   soLuongDVSpinner.setMaximumSize(new Dimension(50	,50));
					   soLuongDVSpinner.setMinimumSize(new Dimension(50,50));
					   lblsoLuongDV.setPreferredSize(lblPhongChonDichVu.getPreferredSize());
					   lblsoLuongDV.setMaximumSize(lblPhongChonDichVu.getPreferredSize());
					   lblsoLuongDV.setMinimumSize(lblPhongChonDichVu.getPreferredSize());
					   
					   b15.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b15.setAlignmentY(Component.TOP_ALIGNMENT);
					  
					   chonDichVu.add(b16 = Box.createHorizontalBox());
					   JButton btnThemDichVu = new JButton("Thêm dịch vụ");
					   JButton btnXoaDichVu = new JButton("Xóa dịch vụ");
					   btnThemDichVu.setForeground(Color.WHITE);
					   btnThemDichVu.setBackground(new Color(82, 52, 102));
					   
					   btnXoaDichVu.setForeground(Color.WHITE);
					   btnXoaDichVu.setBackground(new Color(148, 42, 34));
					   b16.add(btnThemDichVu);
					   b16.add(Box.createHorizontalStrut(20));
					   b16.add(btnXoaDichVu);
					   
					   b16.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b16.setAlignmentY(Component.TOP_ALIGNMENT);
					   
					   pFooter.add(chonDichVu, BorderLayout.EAST);					   
					    datPhong.add(pTTDat, BorderLayout.NORTH);
					    datPhong.add(chiTietPhong,BorderLayout.CENTER);
					    datPhong.add(pFooter,BorderLayout.SOUTH);
					   
					    cmbLoaiDichVu.addActionListener(a->{
					    	String loaidv = cmbLoaiDichVu.getSelectedItem().toString();
					    	if (loaidv.equalsIgnoreCase("Tất cả")) {
					    		 cmbChonDichVu.removeAllItems();
					    		 for (DichVu dsdv : dsDv) {					    		
									   cmbChonDichVu.addItem(dsdv.getTenDV());
								   }
					    	}else {
					    		ArrayList<DichVu> dsDvTheoLoai = qlDatPhong_dao.getDichVuTheoLoai(loaidv);
					    		 cmbChonDichVu.removeAllItems();
					    		for (DichVu dsdvtheoloai : dsDvTheoLoai) {
					    			cmbChonDichVu.addItem(dsdvtheoloai.getTenDV());
					    		}
					    	}
					    });
					    
					    
					    cmbTang.addItem("");
					    for (Integer tang : dsTang) {
					    	cmbTang.addItem("Tầng "+tang);
					    }
					    
					    cmbTang.addActionListener(a->{
					    	String selectedItem = (String) cmbTang.getSelectedItem();
					    	if (selectedItem.equals("")) {
					    		mdlPhongThem.setRowCount(0);
					    	}else {
					    		int tangChon = Integer.parseInt(selectedItem.replace("Tầng ", ""));
					    		ArrayList<Phong> dsPhongTrong = qlDatPhong_dao.getPhongTrongTheoTang(tangChon,p.getMaPhong());
					    		mdlPhongThem.setRowCount(0);
					    		for (Phong ph : dsPhongTrong) {					    								    		
					    			Object[] dong = {ph.getMaPhong(),ph.getSoPhong(),ph.getLoaiPhong().getTenLoaiPhong(),giaFormatted};
					    			mdlPhongThem.addRow(dong);
					    		}
					    		
					    		
					    	}
					    });
					    
					    
					  
					    
					    btnKiemTra.addActionListener(a->{
					    	String soCCCD = txtSoCCCD.getText().trim();					 
					    		if (!(soCCCD.length()>0)) {
					    			JOptionPane.showMessageDialog(this,"Vui lòng nhập số CCCD của khách hàng để kiểm tra");
					    			txtSoCCCD.requestFocus();
					    			return ;
					    		}else if (!(soCCCD.matches("0\\d{11}"))){					    							    			
					    			JOptionPane.showMessageDialog(this,"Số CCCD phải đủ 12 số");
					    			txtSoCCCD.requestFocus();
					    			return ;
					    		}
					    	if (qlKhachHang_dao.kiemTraKhachHangTrongDB(soCCCD)) {
					    		txtSoCCCD.setEditable(false);
					    		JOptionPane.showMessageDialog(this,"Khách hàng đã có trong hệ thống");
					    		btnKiemTra.hide();
					    		showMessage("", txtMess);
					    		KhachHang kh = qlKhachHang_dao.getKHTheoCCCD(soCCCD);
					    		txtTen.setText(kh.getHoTen());
					    		txtSoCCCD.setText(kh.getSoCCCD());					    	
					    		datePickerNgaySinh.setDate(kh.getNgaySinh());
					    		cmbGioiTinh.setSelectedItem(kh.getGioiTinh());
					    		cmbQueQuan.setSelectedItem(kh.getQueQuan());
					    		cmbQuocTich.setSelectedItem(kh.getQuocTich());
					    		txtDiaChi.setText(kh.getDiaChi());
					    		txtEmail.setText(kh.getEmail());
					    		txtSoDienThoai.setText(kh.getSoDienThoai());
					    						    							   
					    	}else {
					    		JOptionPane.showMessageDialog(this,"Khách hàng chưa có trong hệ thống! Vui lòng nhập thông tin khách hàng");
					    		showMessage("", txtMess);
					    		txtTen.setEditable(true);
							    cmbGioiTinh.setEnabled(true);							   
							    cmbQueQuan.setEnabled(true);
							    datePickerNgaySinh.setEnabled(true);
							    cmbQuocTich.setEnabled(true);
							    txtDiaChi.setEditable(true);
							    txtEmail.setEditable(true);
							    txtSoDienThoai.setEditable(true);
							    txtSoCCCD.setFocusable(true);
							    txtTen.requestFocus();
							    btnKiemTra.hide();
					    		
					    	}
					    });
					    
					    
					    
						   btnThem.addActionListener(a->{
						    	int dongChon = tblPhongThem.getSelectedRow();
						    	if (dongChon != -1) {
						    		String maphong = (String) tblPhongThem.getValueAt(dongChon, 0);
						    		String tenphong = (String) tblPhongThem.getValueAt(dongChon, 1);
						    		String loaiphong = (String) tblPhongThem.getValueAt(dongChon, 2);
						    		String tang = (String)cmbTang.getSelectedItem();					   					    		
						    	    String gia       = (String) tblPhongThem.getValueAt(dongChon, 3);
						    	    
						    	        LocalDate ngayCheckIn = datePickerCheckIn.getDate();  
						                LocalTime gioCheckIn  = timePickerCheckIn.getTime();  	
						                LocalDate ngayCheckOut = datePickerCheckOut.getDate();
						                LocalTime  gioCheckOut = timePickerCheckOut.getTime();	
						                
						                if (ngayCheckIn == null || gioCheckIn == null || ngayCheckOut == null || gioCheckOut == null) {
						                    JOptionPane.showMessageDialog(this, "Vui lòng chọn đầy đủ ngày giờ check-in và check-out");
						                    return;
						                }

						                LocalDateTime ngayGioCheckIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);
						              
						                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
						                String thoiGianCheckIn = ngayGioCheckIn.format(formatter);					                
						              				                
						                LocalDateTime ngayGioCheckOut = LocalDateTime.of(ngayCheckOut, gioCheckOut);
						                
						              
						                
						                
						                String thoiGianCheckOut = ngayGioCheckOut.format(formatter);

						    	Object[] thongTinChon = {maphong,"Phòng "+tenphong,loaiphong,tang.replaceAll("Tầng ", "")
						    			,gia,thoiGianCheckIn,thoiGianCheckOut,};
						    	mdlPhongChon.addRow(thongTinChon);
						    	mdlPhongThem.removeRow(dongChon);
						    	cmbPhongChonDichVu.addItem("Phòng "+ tenphong);
						    	int soluongphongdat = mdlPhongChon.getRowCount();
						    	lblSo.setText(String.valueOf(soluongphongdat));
						    	
						    	}else {
						    		JOptionPane.showMessageDialog(null,"Vui lòng chọn phòng cần thêm");
						    	}
					    });
						   						
						   
						   btnXoaPhong.addActionListener(a -> {
							    int dongChon = tblPhongChon.getSelectedRow(); 
							    if (dongChon == -1 || dongChon == 0) {
							        return; 
							    } else {
							    	   String soPhongXoa = tblPhongChon.getValueAt(dongChon,1).toString();
							        mdlPhongChon.removeRow(dongChon); 
							        int soLuongPhongDat = mdlPhongChon.getRowCount();							     
							        cmbPhongChonDichVu.removeItem(soPhongXoa);
							        lblSo.setText(String.valueOf(soLuongPhongDat));
							        
							    }
							});
					    
					    btnThemDichVu.addActionListener(a -> {
					        String itemChonPhong = cmbPhongChonDichVu.getSelectedItem().toString();
					        		if (itemChonPhong.equalsIgnoreCase("")) {
					            JOptionPane.showMessageDialog(null, "Vui lòng chọn phòng cần thêm dịch vụ");
					            return;
					        }
					        if (datePickerCheckIn.getDate() == null || timePickerCheckIn.getTime() == null) {
			                	JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày giờ check-in");
			                	return;
			                }

					        String loaiChon = cmbLoaiDichVu.getSelectedItem().toString();
					        String tenDVChon = cmbChonDichVu.getSelectedItem().toString();

					        ArrayList<DichVu> danhsachDichVu = loaiChon.equalsIgnoreCase("Tất cả")
					                ? qlDatPhong_dao.getAllDichVu()
					                : qlDatPhong_dao.getDichVuTheoLoai(loaiChon);

					        for (DichVu dsdv : danhsachDichVu) {
					            if (dsdv.getTenDV().equalsIgnoreCase(tenDVChon)) {
					                String soPhong = itemChonPhong.toString().replace("Phòng ", "");
					                int tang = qlDatPhong_dao.getTangTheoPhong(soPhong);
					               
					                
					                
					                int soLuongDV = Integer.parseInt(soLuongDVSpinner.getValue().toString());
					                if (soLuongDV == 0) {
					                	JOptionPane.showMessageDialog(this, "Vui lòng chọn số lượng phù hợp");
					                	return;
					                }
					                
					                String thoiGianCheckIn = "";
					             
					             for (int i = 0; i<mdlPhongChon.getRowCount();i++) {
					            	 String tenPhongTrongBang = mdlPhongChon.getValueAt(i, 1).toString();
					            	 if (tenPhongTrongBang.equalsIgnoreCase(itemChonPhong)) {
					                     thoiGianCheckIn = mdlPhongChon.getValueAt(i, 5).toString();
					                     break;
					                 }

					             }

					                Object[] rowDichVu = {
					                		itemChonPhong.toString(),
					                    tang,
					                    dsdv.getTenDV(),
					                    dsdv.getLoaiDichVu().getTenLoaiDV(),
					                    soLuongDV,dsdv.getDonViTinh().getTenDVT(),
					                    df.format(dsdv.getGiaDV()),
					                    thoiGianCheckIn
					                };

					                mdlDichVu.addRow(rowDichVu);
					                break;
					            }
					        }
					    });
					    
					    btnHuy.addActionListener(a->{
							 datPhong.dispose();
						   });
					    
					    
					    
					    btnDatPhong.addActionListener(a->{
					    	if (!(txtSoCCCD.getText().trim().length()>0)) {
					    		JOptionPane.showMessageDialog(this,"Vui lòng nhập số CCCD của khách hàng để kiểm tra");
					    		txtSoCCCD.requestFocus();
					    		return;
					    	}
					    	if (txtSoCCCD.getText().trim().length()>0 && !txtTen.isEditable() && !(txtTen.getText().trim().length()>0)) {
					    		JOptionPane.showMessageDialog(this,"Vui lòng kiểm tra khách hàng");
					    		txtSoCCCD.requestFocus();
					    		return;
					    	}
					 
					    	if (validData(true)) {					    		
					    		try {
					    		
					    			if (!qlDatPhong_dao.kiemTraKhachHangTrongDB(txtSoCCCD.getText())) {
						    			KhachHang kh = revertFromField(true);
						    			PhieuDatPhong pd = taoPhieuDat(kh);
						    			NhanVien nv = new NhanVien();
						    			nv.setMaNV(login.maNhanVien);
						    			HoaDon hd = new HoaDon(qlDatPhong_dao.taoMaHoaDon(),nv,kh,pd,LocalDateTime.now(),0.10,"Chưa thanh toán");
						    			
						    			
						    			
						    			
						    			if (qlKhachHang_dao.taoKhachHang(kh) && qlDatPhong_dao.taoPhieuDatPhong(pd,"Đã nhận phòng") && qlDatPhong_dao.taoHoaDon(hd)) {		
						    				themCacChiTiet(pd, hd);
						    				loadTatCaPhong(pMainCenter);
						    				JOptionPane.showMessageDialog(this,"Đặt phòng thành công!");
						    				datPhong.dispose();
						    				
						    				
						    				}
						    			}else {
						    				KhachHang kh = revertFromField(false);
						    				PhieuDatPhong pd = taoPhieuDat(kh);
						    				NhanVien nv = new NhanVien();
							    			nv.setMaNV(login.maNhanVien);
						    				HoaDon hd = new HoaDon(qlDatPhong_dao.taoMaHoaDon(),nv,kh,pd,LocalDateTime.now(),0.10,"Chưa thanh toán");
						    			
						    				if (qlDatPhong_dao.taoPhieuDatPhong(pd,"Đã nhận phòng") && qlDatPhong_dao.taoHoaDon(hd)) {
						    					themCacChiTiet(pd, hd);
						    					loadTatCaPhong(pMainCenter);
						    					JOptionPane.showMessageDialog(this,"Đặt phòng thành công!");
							    				datPhong.dispose();
						    				}
						    			}
						    		}catch (Exception ex) {
										ex.printStackTrace();
//										JOptionPane.showMessageDialog(this,"Đã có lỗi xảy ra trong lúc đặt phòng");
									}
					    		}
					    		
					    });
					    btnDatTruoc.addActionListener(a->{
					    	if (validData(false)) {
					    		try {
					    			if (!qlDatPhong_dao.kiemTraKhachHangTrongDB(txtSoCCCD.getText())) {
						    			KhachHang kh = revertFromField(true);
						    			PhieuDatPhong pd = taoPhieuDat(kh);
						    			
						    			
						    			if (qlKhachHang_dao.taoKhachHang(kh) && qlDatPhong_dao.taoPhieuDatPhong(pd,"Chưa nhân phòng")) {
						    				themcacchitietdattruoc(pd);
						    				loadTatCaPhong(pMainCenter);
						    				JOptionPane.showMessageDialog(this,"Đặt trước phòng thành công!");
						    				datPhong.dispose();
						    				
						    				}
						    			}else {
						    				KhachHang kh = revertFromField(false);
						    				PhieuDatPhong pd = taoPhieuDat(kh);
						    				if (qlDatPhong_dao.taoPhieuDatPhong(pd,"Chưa nhận phòng")) {
						    					themcacchitietdattruoc(pd);
						    					loadTatCaPhong(pMainCenter);
						    					JOptionPane.showMessageDialog(this,"Đặt trước phòng thành công!");
							    				datPhong.dispose();
						    				}
						    			}
						    		}catch (Exception ex) {
										ex.printStackTrace();
										JOptionPane.showMessageDialog(this,"Đã có lỗi xảy ra trong lúc đặt phòng");
									}
					    		}
					    });
					    
					    btnXoaDichVu.addActionListener(a->{
					     int dongChon = tblDichVu.getSelectedRow();
					     if (dongChon ==-1) {
					    	 JOptionPane.showMessageDialog(this,"Vui lòng chọn dịch vụ cần xóa!");
					    	 return;
					     }else {
					    	 mdlDichVu.removeRow(dongChon);
					     }
					    });
					
					    
				
					    datePickerCheckIn.addDateChangeListener(a -> {
					    	int phongChon = tblPhongChon.getSelectedRow();					    	
							if (phongChon == -1) phongChon = 0;							        					    
					    	
					     
					        LocalDate ngayCheckIn = datePickerCheckIn.getDate();
					        LocalDate ngayCheckOut = datePickerCheckOut.getDate();

					        if (ngayCheckIn == null) return;

					        if (ngayCheckIn.isBefore(LocalDate.now())) {
					            JOptionPane.showMessageDialog(this,"Ngày check-in phải sau ngày hiện tại");
					            datePickerCheckIn.clear();
					            return;
					        }

					        if (ngayCheckOut != null && ngayCheckIn.isAfter(ngayCheckOut)) {
					            JOptionPane.showMessageDialog(this,"Ngày check-in phải trước ngày check-out");
					            datePickerCheckIn.clear();
					            return;
					        }
					        
					        if (tblPhongThem.getSelectedRow() == -1) {
					            capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut, timePickerCheckOut,
					                    mdlPhongChon, mdlDichVu, mdlPhongChon.getValueAt(phongChon, 1).toString(),phongChon);
					        }
					        doiGioNhanPhongTrongBang(mdlPhongChon, tblPhongChon);
					    });

					  
					    timePickerCheckIn.addTimeChangeListener(a -> {
					    	int phongChon = tblPhongChon.getSelectedRow();					    	
							if (phongChon == -1) phongChon = 0;							        					    
					    	

					        LocalDate ngayCheckIn = datePickerCheckIn.getDate();
					        LocalDate ngayCheckOut = datePickerCheckOut.getDate();
					        LocalTime gioCheckIn = timePickerCheckIn.getTime();
					        LocalTime gioCheckOut = timePickerCheckOut.getTime();

					        if (ngayCheckIn == null || gioCheckIn == null) return;

					        
//					        if (ngayCheckIn.isEqual(LocalDate.now()) && !(gioCheckIn.isAfter(LocalTime.now()))) {
//					        	 JOptionPane.showMessageDialog(this,"Giờ check-in phải sau giờ hiện tại");
//						            timePickerCheckIn.clear();
//						            return;
//					        }
					      
					        if (ngayCheckOut != null && ngayCheckIn.isEqual(ngayCheckOut)
					                && gioCheckOut != null && !gioCheckIn.isBefore(gioCheckOut)) {
					            JOptionPane.showMessageDialog(this,"Giờ check-in phải trước giờ check-out");
					            timePickerCheckIn.clear();
					            return;
					        }

					        if (tblPhongThem.getSelectedRow() == -1) {
					            capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut, timePickerCheckOut,
					                    mdlPhongChon, mdlDichVu, mdlPhongChon.getValueAt(phongChon, 1).toString(),phongChon);
					        }
					        doiGioNhanPhongTrongBang(mdlPhongChon, tblPhongChon);
					    });

					 
					    datePickerCheckOut.addDateChangeListener(a -> {
					    	int phongChon = tblPhongChon.getSelectedRow();					    	
							if (phongChon == -1) phongChon = 0;							        					    
					    	
					    	
					        LocalDate ngayCheckOut = datePickerCheckOut.getDate();
					        LocalDate ngayCheckIn = datePickerCheckIn.getDate();

					        if (ngayCheckOut == null) return;

					        if (ngayCheckOut.isBefore(LocalDate.now())) {
					            JOptionPane.showMessageDialog(this,"Ngày check-out phải sau ngày hiện tại");
					            datePickerCheckOut.clear();
					            return;
					        }

					        if (ngayCheckIn != null && ngayCheckOut.isBefore(ngayCheckIn)) {
					            JOptionPane.showMessageDialog(this,"Ngày check-out phải sau ngày check-in");
					            datePickerCheckOut.clear();
					            return;
					        }

					        if (tblPhongThem.getSelectedRow() == -1) {
					            capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut, timePickerCheckOut,
					                    mdlPhongChon, mdlDichVu, mdlPhongChon.getValueAt(phongChon, 1).toString(),phongChon);
					        }
					        doiGioNhanPhongTrongBang(mdlPhongChon, tblPhongChon);
					    });

				
					    timePickerCheckOut.addTimeChangeListener(a -> {
					    	int phongChon = tblPhongChon.getSelectedRow();					    	
							if (phongChon == -1) phongChon = 0;							        					    
					    	

					        LocalDate ngayCheckIn = datePickerCheckIn.getDate();
					        LocalDate ngayCheckOut = datePickerCheckOut.getDate();
					        LocalTime gioCheckIn = timePickerCheckIn.getTime();
					        LocalTime gioCheckOut = timePickerCheckOut.getTime();

					        if (ngayCheckOut == null || gioCheckOut == null) return;

					 
					        if (ngayCheckIn != null && ngayCheckIn.isEqual(ngayCheckOut)
					                && gioCheckIn != null && !gioCheckOut.isAfter(gioCheckIn)) {
					            JOptionPane.showMessageDialog(this,"Giờ check-out phải sau giờ check-in");
					            timePickerCheckOut.clear();
					            return;
					        }

					        if (tblPhongThem.getSelectedRow() == -1) {
					            capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut, timePickerCheckOut,
					                    mdlPhongChon, mdlDichVu, mdlPhongChon.getValueAt(phongChon, 1).toString(), phongChon);
					        }
					        
					        doiGioNhanPhongTrongBang(mdlPhongChon, tblPhongChon);
					    });

					    
						
					    
					datPhong.setVisible(true);
					    
					});
					
					

					
					
					
					 
					
					btnRoom.addMouseListener(new MouseAdapter() {
						@Override
						public void mouseEntered(MouseEvent e) {
							btnRoom.setIcon(null);
							btnRoom.setBackground(new Color(105, 187, 115));
							btnRoom.setOpaque(true);
							btnRoom.setText("Sẵn sàng đón khách");
							btnRoom.setFont(new Font("Arial",Font.BOLD,16));
						}
						@Override
						public void mouseExited(MouseEvent e) {
							btnRoom.setIcon(ICON_SAN_SANG);
							btnRoom.setText("");
							btnRoom.setOpaque(false);
						}
					});
					
					
			//--------------------- Xử lí cho các phòng đang được sử dụng ----------------------------------//
					
					
				}else if (trangThai.equalsIgnoreCase("Đang sử dụng")) {
					btnRoom.setIcon(ICON_DANG_SU_DUNG);
					btnRoom.addActionListener(a->{
						 thongTinDatPhong = new JDialog(this,"Thông tin đặt phòng",true);
						thongTinDatPhong.getContentPane().setBackground(new Color(224, 224, 224)); 
						thongTinDatPhong.setSize(1100, 800);
						thongTinDatPhong.setLocationRelativeTo(this);
			
						 
						   
						thongTinDatPhong.setLayout(new BorderLayout());
						     datePickerCheckIn = new DatePicker();
						     timePickerCheckIn = new TimePicker();

						     datePickerCheckOut = new DatePicker();
						     timePickerCheckOut = new TimePicker();

						    

						    JLabel lblngayCheckIn, lblNgayCheckOut;
						    Dimension pickerSize = new Dimension(150, 30);
						    datePickerCheckIn.setPreferredSize(pickerSize);
						    timePickerCheckIn.setPreferredSize(pickerSize);
						    datePickerCheckIn.setMaximumSize(pickerSize);
						    timePickerCheckIn.setMaximumSize(pickerSize);

						    datePickerCheckOut.setPreferredSize(pickerSize);
						    timePickerCheckOut.setPreferredSize(pickerSize);
						    datePickerCheckOut.setMaximumSize(pickerSize);
						    timePickerCheckOut.setMaximumSize(pickerSize);
						    
						    timePickerCheckIn.getComponentTimeTextField().setEditable(true);
						    timePickerCheckOut.getComponentTimeTextField().setEditable(true);
						    timePickerCheckIn.getSettings().setAllowKeyboardEditing(true);
						    timePickerCheckOut.getSettings().setAllowKeyboardEditing(true);




						    JPanel pTTDat = new JPanel(new BorderLayout());
						    pTTDat.setOpaque(false);
						    
						    Box boxThongTinKH = Box.createVerticalBox();
						 
						    Border vien = BorderFactory.createLineBorder(Color.BLACK);
						    boxThongTinKH.setBorder(BorderFactory.createTitledBorder(vien,"Chi tiết thông tin khách hàng"));
						    
						    pTTDat.add(boxThongTinKH,BorderLayout.CENTER);
						 
						
						    // Tiêu đề
						    JLabel lblTitle = new JLabel("THÔNG TIN PHÒNG ĐẶT - "+tenPhong, SwingConstants.LEFT);
						    lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
						    lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
						    lblTitle.setForeground(Color.RED);
						    pTTDat.add(lblTitle,BorderLayout.NORTH);
						    
						    Box b1,b2,b3,b4,b5, bMess;
						    boxThongTinKH.add(Box.createVerticalStrut(10));
						    
						    boxThongTinKH.add(b1 = Box.createHorizontalBox());
					
						    b1.add(lblngayCheckIn = new JLabel("Ngày check in:"));
						    b1.add(Box.createHorizontalStrut(10));
						    b1.add(datePickerCheckIn);
						    b1.add(Box.createHorizontalStrut(15));
						    b1.add(new JLabel("Giờ:"));
						    b1.add(Box.createHorizontalStrut(10));
						    b1.add(timePickerCheckIn);
						    b1.add(Box.createHorizontalStrut(20));
						    b1.add(lblNgayCheckOut = new JLabel("Ngày check out:"));
						    b1.add(Box.createHorizontalStrut(10));
						    b1.add(datePickerCheckOut);
						    b1.add(Box.createHorizontalStrut(15));
						    b1.add(new JLabel("Giờ:"));
						    b1.add(Box.createHorizontalStrut(10));
						    b1.add(timePickerCheckOut);
						    
						    b1.setAlignmentX(Component.LEFT_ALIGNMENT);
						    b1.setAlignmentY(Component.TOP_ALIGNMENT);
						    
						    boxThongTinKH.add(Box.createVerticalStrut(10));
						    
						    JLabel lblTen, lblGioiTinh;		
						   
					
						    String[] gt = {"Nam","Nữ"};
						    Dimension textField = new Dimension(300,30);
						    Dimension cmb = new Dimension(200,30);
						    boxThongTinKH.add(b2 = Box.createHorizontalBox());
						    b2.add(lblTen = new JLabel("Tên khách hàng:"));
						    b2.add(Box.createHorizontalStrut(10));
						    b2.add(txtTen = new JTextField());
						    txtTen.setPreferredSize(textField);
						    txtTen.setMaximumSize(textField);
						    txtTen.setMinimumSize(textField);
						    b2.add(Box.createHorizontalStrut(40));
						    b2.add(lblGioiTinh = new JLabel("Giới tính:"));
						    b2.add(Box.createHorizontalStrut(10));
						    b2.add(cmbGioiTinh = new JComboBox<String>(gt));
						    cmbGioiTinh.setPreferredSize(cmb);
						    cmbGioiTinh.setMaximumSize(cmb);
						    cmbGioiTinh.setMinimumSize(cmb);
						    b2.setAlignmentX(Component.LEFT_ALIGNMENT);
						    b2.setAlignmentY(Component.TOP_ALIGNMENT);

						    boxThongTinKH.add(Box.createVerticalStrut(10));
						    
						    JLabel lblSoCCCD, lblQueQuan;
						  
					
						    boxThongTinKH.add(b3 = Box.createHorizontalBox());
						    b3.add(lblSoCCCD = new JLabel("Số CCCD: "));
						    b3.add(Box.createHorizontalStrut(10));
						    b3.add(txtSoCCCD = new JTextField());
						    txtSoCCCD.setPreferredSize(textField);
						    txtSoCCCD.setMaximumSize(textField);
						    txtSoCCCD.setMinimumSize(textField);
						    txtSoCCCD.requestFocus();
						    b3.add(Box.createHorizontalStrut(40));
						    b3.add(lblQueQuan = new JLabel("Quê quán:"));
						    b3.add(Box.createHorizontalStrut(10));
						    String[] tinhThanh = {
						    	    "An Giang", "Bà Rịa - Vũng Tàu", "Bắc Giang", "Bắc Kạn", "Bạc Liêu", "Bắc Ninh",
						    	    "Bến Tre", "Bình Định", "Bình Dương", "Bình Phước", "Bình Thuận", "Cà Mau",
						    	    "Cần Thơ", "Cao Bằng", "Đà Nẵng", "Đắk Lắk", "Đắk Nông", "Điện Biên", "Đồng Nai",
						    	    "Đồng Tháp", "Gia Lai", "Hà Giang", "Hà Nam", "Hà Nội", "Hà Tĩnh", "Hải Dương",
						    	    "Hải Phòng", "Hậu Giang", "Hòa Bình", "Hưng Yên", "Khánh Hòa", "Kiên Giang",
						    	    "Kon Tum", "Lai Châu", "Lâm Đồng", "Lạng Sơn", "Lào Cai", "Long An", "Nam Định",
						    	    "Nghệ An", "Ninh Bình", "Ninh Thuận", "Phú Thọ", "Phú Yên", "Quảng Bình",
						    	    "Quảng Nam", "Quảng Ngãi", "Quảng Ninh", "Quảng Trị", "Sóc Trăng", "Sơn La",
						    	    "Tây Ninh", "Thái Bình", "Thái Nguyên", "Thanh Hóa", "Thừa Thiên Huế", "Tiền Giang",
						    	    "TP Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", "Vĩnh Long", "Vĩnh Phúc", "Yên Bái","Khác"
						    	};
						    b3.add(cmbQueQuan = new JComboBox<String>(tinhThanh));
						    cmbQueQuan.setPreferredSize(cmb);
						    cmbQueQuan.setMaximumSize(cmb);
						    cmbQueQuan.setMinimumSize(cmb);
						    b3.setAlignmentX(Component.LEFT_ALIGNMENT);
						    b3.setAlignmentY(Component.TOP_ALIGNMENT);
						    
						    boxThongTinKH.add(Box.createVerticalStrut(10));
						    
						    JLabel lblNgaySinh, lblQuocTich;
						
						     datePickerNgaySinh  = new DatePicker();
						    datePickerNgaySinh.setPreferredSize(pickerSize);
						    datePickerNgaySinh.setMaximumSize(pickerSize);
						    datePickerCheckIn.setMinimumSize(pickerSize);
						    
						    boxThongTinKH.add(b4 = Box.createHorizontalBox());
						    b4.add(lblNgaySinh = new JLabel("Ngày sinh:"));
						    b4.add(Box.createHorizontalStrut(10));
						    b4.add(datePickerNgaySinh);					 
						    b4.add(Box.createHorizontalStrut(190));
						    b4.add(lblQuocTich = new JLabel("Quốc tịch:"));
						    b4.add(Box.createHorizontalStrut(10));
						    String[] quocTich = { "Việt Nam",
						    	    "Trung Quốc",
						    	    "Hàn Quốc",
						    	    "Nhật Bản",
						    	    "Hoa Kỳ",
						    	    "Anh",
						    	    "Pháp",
						    	    "Đức",
						    	    "Úc",
						    	    "Canada",
						    	    "Singapore",
						    	    "Thái Lan",
						    	    "Malaysia",
						    	    "Nga",
						    	    "Khác"};
						    b4.add(cmbQuocTich = new JComboBox<String>(quocTich));
						    cmbQuocTich.setPreferredSize(cmb);
						    cmbQuocTich.setMaximumSize(cmb);
						    cmbQuocTich.setMinimumSize(cmb);
						    b4.setAlignmentX(Component.LEFT_ALIGNMENT);
						    b4.setAlignmentY(Component.TOP_ALIGNMENT);					    
						  
						    boxThongTinKH.add(Box.createVerticalStrut(10));
						    
						    JLabel lblDiaChi, lblEmail;
					
						    
						    boxThongTinKH.add(b5 = Box.createHorizontalBox());
						    b5.add(lblDiaChi = new JLabel("Địa chỉ:"));
						    b5.add(Box.createHorizontalStrut(10));
						    b5.add(txtDiaChi = new JTextField());
						    txtDiaChi.setPreferredSize(textField);
						    txtDiaChi.setMaximumSize(textField);
						    txtDiaChi.setMinimumSize(textField);
						    b5.add(Box.createHorizontalStrut(40));
						    b5.add(lblEmail = new JLabel("Email:"));
						    b5.add(Box.createHorizontalStrut(10));
						    b5.add(txtEmail = new JTextField());
						    txtEmail.setPreferredSize(textField);
						    txtEmail.setMaximumSize(textField);
						    txtEmail.setMinimumSize(textField);
						    b5.setAlignmentX(Component.LEFT_ALIGNMENT);
						    b5.setAlignmentY(Component.TOP_ALIGNMENT);			
						    
						    //Chỉnh label đều bên trái
						    Dimension labelLeftSize = lblTen.getPreferredSize();
						    lblngayCheckIn.setPreferredSize(labelLeftSize);
						    
						    lblSoCCCD.setPreferredSize(labelLeftSize);
						    lblSoCCCD.setMaximumSize(labelLeftSize);
						    lblSoCCCD.setMinimumSize(labelLeftSize);
						    
						    lblNgaySinh.setPreferredSize(labelLeftSize);
						    lblNgaySinh.setMaximumSize(labelLeftSize);
						    lblNgaySinh.setMinimumSize(labelLeftSize);
						    
						    lblDiaChi.setPreferredSize(labelLeftSize);
						    lblDiaChi.setMaximumSize(labelLeftSize);
						    lblDiaChi.setMinimumSize(labelLeftSize);
						    
						    lblTen.setPreferredSize(labelLeftSize);
						    lblTen.setMaximumSize(labelLeftSize);
						    lblTen.setMinimumSize(labelLeftSize);
						    
						    //Chỉnh label đều bên phải
						    Dimension labelRightSize = lblQuocTich.getPreferredSize();
						    lblGioiTinh.setPreferredSize(labelRightSize);
						    lblGioiTinh.setMaximumSize(labelRightSize);
						    lblGioiTinh.setMinimumSize(labelRightSize);
						   
						    lblQueQuan.setPreferredSize(labelRightSize);
						    lblQueQuan.setMaximumSize(labelRightSize);
						    lblQueQuan.setMinimumSize(labelRightSize);
						    
						  
						    
						    lblEmail.setPreferredSize(labelRightSize);
						    lblEmail.setMaximumSize(labelRightSize);
						    lblEmail.setMinimumSize(labelRightSize);
						    
						    
						    boxThongTinKH.add(Box.createVerticalStrut(10));
						    Box bSdt;
						    boxThongTinKH.add(bSdt = Box.createHorizontalBox());
						    JLabel lblSdt = new JLabel("Số điện thoại:");
						    bSdt.add(lblSdt);
						    bSdt.add(Box.createHorizontalStrut(10));
						    bSdt.add(txtSoDienThoai = new JTextField());
						    txtSoDienThoai.setPreferredSize(textField);
						    txtSoDienThoai.setMaximumSize(textField);
						    txtSoDienThoai.setMinimumSize(textField);
						    bSdt.setAlignmentX(LEFT_ALIGNMENT);
						    bSdt.setAlignmentY(TOP_ALIGNMENT);
						    
						    lblSdt.setPreferredSize(lblTen.getPreferredSize());
						    lblSdt.setMaximumSize(lblTen.getPreferredSize());
						    lblSdt.setMinimumSize(lblTen.getPreferredSize());
						  						    						    											   
						   // Các dịch vụ
						   JPanel pFooter = new JPanel(new BorderLayout());
						   
						   Box bangDichVu = Box.createVerticalBox();
						   Box b11;
						   bangDichVu.add(b11 = Box.createHorizontalBox());
						   bangDichVu.setBorder(BorderFactory.createTitledBorder(vien,"Thông tin dịch vụ của phòng"));
						   bangDichVu.add(b11 = Box.createHorizontalBox());
						   String[] colDichVu = {"Tên dịch vụ","Loại dịch vụ","Số lượng","Đơn vị tính","Giá","Thời gian đặt"};
						   mdlDichVu = new DefaultTableModel(colDichVu,0 );
						   JScrollPane scrDichVu = new JScrollPane(tblDichVu);
						   scrDichVu.setViewportView(tblDichVu = new JTable(mdlDichVu));
						   tblDichVu.setPreferredScrollableViewportSize(new Dimension(300,300));
						   tblDichVu.setDefaultEditor(Object.class, null);
						   b11.add(scrDichVu);
						   pFooter.add(bangDichVu,BorderLayout.CENTER);
						  
						   Box chonDichVu = Box.createVerticalBox();
						   JLabel lblChonDichVu, lblPhongChonDichVu, lblLoaiDichVu;
						   JComboBox cmbChonDichVu,cmbLoaiDichVu;
						  
						   chonDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Chọn dịch vụ"));
					
						   Box b12,b13,b14,b15,b16;
						 
						
						   chonDichVu.add(b13 = Box.createHorizontalBox());
						   b13.add(lblLoaiDichVu = new JLabel("Loại dịch vụ:"));
						   b13.add(Box.createHorizontalStrut(5));
						   b13.add(cmbLoaiDichVu = new JComboBox<String>());
						   cmbLoaiDichVu.setPreferredSize(cmb);
						   cmbLoaiDichVu.setMaximumSize(cmb);
						   cmbLoaiDichVu.setMinimumSize(cmb);
						   ArrayList<String> dsDV = qlDatPhong_dao.getDsLoaiDichVu();
						   cmbLoaiDichVu.addItem("Tất cả");
						   for (String dsdv : dsDV) {
							   cmbLoaiDichVu.addItem(dsdv);
						   }
						  
						   b13.setAlignmentX(Component.LEFT_ALIGNMENT);
						   b13.setAlignmentY(Component.TOP_ALIGNMENT);
						   
						   
						   chonDichVu.add(b14 = Box.createHorizontalBox());
						
						   b14.add(lblChonDichVu = new JLabel("Chọn dịch vụ:"));
						   b14.add(Box.createHorizontalStrut(5));
						   b14.add(cmbChonDichVu = new JComboBox<String>());
						   cmbChonDichVu.setPreferredSize(new Dimension(300,40));
						   cmbChonDichVu.setMaximumSize(new Dimension(300,40));
						   cmbChonDichVu.setMinimumSize(new Dimension(300,40));
						   b14.setAlignmentX(Component.LEFT_ALIGNMENT);
						   b14.setAlignmentX(Component.TOP_ALIGNMENT);
						   
						   
						
						   b14.setAlignmentX(Component.LEFT_ALIGNMENT);
						   b14.setAlignmentY(Component.TOP_ALIGNMENT);
						   
						   JPanel nutHoanThanh = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 30));
						   JButton btnTraPhong = new JButton("TRẢ PHÒNG");
						   btnTraPhong.setBackground(new Color(42, 98, 120));
						   btnTraPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
						   btnTraPhong.setForeground(Color.white);
						  
						   JButton btnHuy = new JButton("HỦY");
						   btnHuy.setBackground(new Color(64, 16, 48));
						   btnHuy.setFont(new Font("Segoe UI", Font.BOLD, 20));
						   btnHuy.setForeground(Color.white);
						  

						   nutHoanThanh.add(btnTraPhong);
						   nutHoanThanh.add(btnHuy);

						   pFooter.add(nutHoanThanh, BorderLayout.SOUTH);
						   
						   
						   ArrayList<DichVu> dsDv = qlDatPhong_dao.getAllDichVu();
						   for (DichVu dsdv : dsDv) {
							   cmbChonDichVu.addItem(dsdv.getTenDV());
						   }
						   
						   
						   chonDichVu.add(b15 = Box.createHorizontalBox());
						   JLabel lblsoLuongDV = new JLabel("Số lượng:");
						   SpinnerModel spinnerModel = new SpinnerNumberModel(0,0,100,1);
						   JSpinner soLuongDVSpinner = new JSpinner(spinnerModel);
						   soLuongDVSpinner.setFont(new Font("Segoe UI",Font.BOLD,15));
						   JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) soLuongDVSpinner.getEditor();
						   editor.getTextField().setEditable(false);

						   b15.add(lblsoLuongDV);
						   b15.add(Box.createHorizontalStrut(10));
						   b15.add(soLuongDVSpinner);
						   soLuongDVSpinner.setPreferredSize(new Dimension(50,50));
						   soLuongDVSpinner.setMaximumSize(new Dimension(50	,50));
						   soLuongDVSpinner.setMinimumSize(new Dimension(50,50));
					
						   
						   b15.setAlignmentX(Component.LEFT_ALIGNMENT);
						   b15.setAlignmentY(Component.TOP_ALIGNMENT);
						  
						   chonDichVu.add(b16 = Box.createHorizontalBox());
						   JButton btnThemDichVu = new JButton("Thêm dịch vụ");
						   JButton btnXoaDichVu = new JButton("Xóa dịch vụ");
						   btnThemDichVu.setForeground(Color.WHITE);
						   btnThemDichVu.setBackground(new Color(82, 52, 102));
						   
						   btnXoaDichVu.setForeground(Color.WHITE);
						   btnXoaDichVu.setBackground(new Color(148, 42, 34));
						   b16.add(btnThemDichVu);
						   b16.add(Box.createHorizontalStrut(20));
						   b16.add(btnXoaDichVu);
						   
						   b16.setAlignmentX(Component.LEFT_ALIGNMENT);
						   b16.setAlignmentY(Component.TOP_ALIGNMENT);
						   
						   pFooter.add(chonDichVu, BorderLayout.EAST);					   
						   thongTinDatPhong.add(pTTDat, BorderLayout.CENTER);
					
						   thongTinDatPhong.add(pFooter,BorderLayout.SOUTH);
						   
						    cmbLoaiDichVu.addActionListener(b->{
						    	String loaidv = cmbLoaiDichVu.getSelectedItem().toString();
						    	if (loaidv.equalsIgnoreCase("Tất cả")) {
						    		 cmbChonDichVu.removeAllItems();
						    		 for (DichVu dsdv : dsDv) {					    		
										   cmbChonDichVu.addItem(dsdv.getTenDV());
									   }
						    	}else {
						    		ArrayList<DichVu> dsDvTheoLoai = qlDatPhong_dao.getDichVuTheoLoai(loaidv);
						    		 cmbChonDichVu.removeAllItems();
						    		for (DichVu dsdvtheoloai : dsDvTheoLoai) {
						    			cmbChonDichVu.addItem(dsdvtheoloai.getTenDV());
						    		}
						    	}
						    });
						    
						    //thong tin khach hang da dat phong
						    
						    datePickerCheckIn.setEnabled(false);
						    datePickerCheckOut.setEnabled(false);
						    timePickerCheckIn.setEnabled(false);
						    timePickerCheckOut.setEnabled(false);
						    
						    //ngay gio checkin
						    ArrayList<LocalDateTime> checkincheckout = qlDatPhong_dao.getCheckInCheckOut(p.getMaPhong());

						 // Nếu có check-in
						     LocalDateTime checkIn = checkincheckout.get(0);
						     // LGoodDatePicker: DatePicker nhận LocalDate, TimePicker nhận LocalTime
						     datePickerCheckIn.setDate(checkIn.toLocalDate());
						     timePickerCheckIn.setTime(checkIn.toLocalTime());
			

						 // Nếu có check-ou
						     LocalDateTime checkOut = checkincheckout.get(1);
						         datePickerCheckOut.setDate(checkOut.toLocalDate());
						         timePickerCheckOut.setTime(checkOut.toLocalTime());

						 // Không cho sửa các TextField
						    txtTen.setEditable(false);
						    txtSoCCCD.setEditable(false);
						    txtDiaChi.setEditable(false);
						    txtEmail.setEditable(false);
						    txtSoDienThoai.setEditable(false);

						    // Không cho sửa DatePicker
						    datePickerNgaySinh.setEnabled(false);

						    // Không cho sửa ComboBox
						    cmbQuocTich.setEnabled(false);
						    cmbGioiTinh.setEnabled(false);
						    cmbQueQuan.setEnabled(false);

						   
						    KhachHang kh = qlDatPhong_dao.getallthongtindatphong(p.getMaPhong());
						    txtTen.setText(kh.getHoTen());
						    txtSoCCCD.setText(kh.getSoCCCD());
						    datePickerNgaySinh.setDate(kh.getNgaySinh());
						    cmbQuocTich.setSelectedItem(kh.getQuocTich().toString());
						    cmbGioiTinh.setSelectedItem(kh.getGioiTinh().toString());
						    cmbQueQuan.setSelectedItem(kh.getQueQuan().toString());
						    txtDiaChi.setText(kh.getDiaChi());
						    txtEmail.setText(kh.getEmail());
						    txtSoDienThoai.setText(kh.getSoDienThoai());
						    
						   //thong tin dich vu cua khach hang
		
						    // Lấy danh sách dịch vụ của phòng
						    ArrayList<ChiTietHoaDonDichVu> listhdv = qlDatPhong_dao.getAllThongTinDichVu(p.getMaPhong(),qlDatPhong_dao.getHoaDonMoiNhatTheoMaPhong(p.getMaPhong()));

						    // Đổ dữ liệu vào bảng
						    DecimalFormat df = new DecimalFormat("#,###" + " VNĐ");
						    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
						    double giaDichVu;
						    for (ChiTietHoaDonDichVu ct : listhdv) {
						    
						        mdlDichVu.addRow(new Object[]{
						            ct.getDichVu().getTenDV(),                                        // Tên dịch vụ
						            ct.getDichVu().getLoaiDichVu().getTenLoaiDV(), // Loại dịch vụ
						            ct.getSoLuong(),                                                  // Số lượng
						            ct.getDichVu().getDonViTinh().getTenDVT(),     // Đơn vị tính
						            df.format(ct.getGia()),                                                      // Giá
						            ct.getNgayDat().format(dtf)                                                   // Thời gian đặt
						        });
						    }
						    
						    btnHuy.addActionListener(e->{
						    	thongTinDatPhong.dispose();
						    });
						    
						    
						    btnThemDichVu.addActionListener(e -> {
						    

						        String loaiChon = cmbLoaiDichVu.getSelectedItem().toString();
						        String tenDVChon = cmbChonDichVu.getSelectedItem().toString();
						        int soLuongDV = 0;
						        double giaDV = 0.0;

						        ArrayList<DichVu> danhsachDichVu = loaiChon.equalsIgnoreCase("Tất cả")
						            ? qlDatPhong_dao.getAllDichVu()
						            : qlDatPhong_dao.getDichVuTheoLoai(loaiChon);

						        for (DichVu dsdv : danhsachDichVu) {
						            if (dsdv.getTenDV().equalsIgnoreCase(tenDVChon)) {
						                 soLuongDV = Integer.parseInt(soLuongDVSpinner.getValue().toString());
						                if (soLuongDV == 0) {
						                    JOptionPane.showMessageDialog(this, "Vui lòng chọn số lượng phù hợp");
						                    return;
						                }
						                giaDV =  dsdv.getGiaDV();

						                Object[] rowDichVu = {
						                    dsdv.getTenDV(),
						                    dsdv.getLoaiDichVu().getTenLoaiDV(),
						                    soLuongDV,
						                    dsdv.getDonViTinh().getTenDVT(),
						                    df.format(dsdv.getGiaDV()),
						                    LocalDateTime.now().format(dtf)
						                };

						                mdlDichVu.addRow(rowDichVu);
						                break; 
						            }
						        }
						        
						        String maHoaDon = qlDatPhong_dao.getMaHoaDonTheoMaPhong(p.getMaPhong());
						        HoaDon hd = new HoaDon();
						        hd.setMaHoaDon(maHoaDon);
						        DichVu dv = new DichVu();
						       
						        String maDichVu = qlDatPhong_dao.getMaDichVuTheoTen(tenDVChon);
						        
						        dv.setMaDV(maDichVu);
						        ChiTietHoaDonDichVu cthddv = new ChiTietHoaDonDichVu(hd,p,dv,soLuongDV,giaDV,LocalDateTime.now());
						        qlDatPhong_dao.themDichVuVaoChiTietHoaDon(cthddv);
						        
						    });
						    
						    btnXoaDichVu.addActionListener(e->{
						    	 int dongChon = tblDichVu.getSelectedRow();
							     if (dongChon ==-1) {
							    	 JOptionPane.showMessageDialog(this,"Vui lòng chọn dịch vụ cần xóa!");
							    	 return;
							     }
							     String thoiGianDatStr = mdlDichVu.getValueAt(dongChon, 5).toString();
							     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
							     LocalDateTime thoiGianDat = LocalDateTime.parse(thoiGianDatStr, formatter);
							     
							     LocalDateTime now = LocalDateTime.now();
							     Duration duration = Duration.between(thoiGianDat,now);
							     if (duration.toMinutes() > 10) {
							    	 JOptionPane.showMessageDialog(this, "Dịch vụ đã được đặt quá 10 phút, không thể xóa!");
							         return;
							     }
							     String tenDV = mdlDichVu.getValueAt(dongChon, 0).toString();
							     String maDV = qlDatPhong_dao.getMaDichVuTheoTen(tenDV);
							     String maHD = qlDatPhong_dao.getMaHoaDonTheoMaPhong(p.getMaPhong());
							     boolean daXoa = qlDatPhong_dao.xoaDichVuTrongChiTietHoaDonDichVu(maDV, maHD);

							     if (daXoa) {
							         mdlDichVu.removeRow(dongChon);
							         JOptionPane.showMessageDialog(this, "Xóa dịch vụ thành công!");
							     } else {
							         JOptionPane.showMessageDialog(this, "Không thể xóa dịch vụ khỏi hóa đơn!");
							     }						
						    });
						    
						    btnTraPhong.addActionListener(e -> {
						        JDialog jdlhoadon = new JDialog((Frame) null, "Hóa đơn trả phòng", true);
						        jdlhoadon.setSize(900, 750);
						        jdlhoadon.setLocationRelativeTo(null);
						        jdlhoadon.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

						        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
						        mainPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

						        // ====== Thông tin khách hàng ======
						        JPanel pKhachHang = new JPanel(new GridLayout(3,2,5,5));
						        pKhachHang.setBorder(BorderFactory.createTitledBorder("Thông tin khách hàng"));
						        pKhachHang.add(new JLabel("Họ tên:"));
						        JTextField txtTenKH = new JTextField();
						        txtTenKH.setText(txtTen.getText());
						        txtTenKH.setEditable(false);
						        pKhachHang.add(txtTenKH);

						        pKhachHang.add(new JLabel("Số CCCD:"));
						        JTextField txtCCCD = new JTextField();
						        txtCCCD.setText(txtSoCCCD.getText());
						        txtCCCD.setEditable(false);
						        pKhachHang.add(txtCCCD);

						        pKhachHang.add(new JLabel("Số điện thoại:"));
						        JTextField txtSDT = new JTextField();
						        txtSDT.setText(txtSoDienThoai.getText());
						        txtSDT.setEditable(false);
						        pKhachHang.add(txtSDT);

						        // ====== Thông tin phòng ======
						        Phong pnew = qlDatPhong_dao.getallthongtinphongdadat(p.getMaPhong());
						    
						      
						        JPanel pPhong = new JPanel(new GridLayout(3,2,5,5));
						        pPhong.setBorder(BorderFactory.createTitledBorder("Thông tin phòng"));
						        pPhong.add(new JLabel("Phòng:"));
						        JTextField txtPhong = new JTextField();
						        txtPhong.setText(pnew.getSoPhong());
						        txtPhong.setEditable(false);
						        pPhong.add(txtPhong);

						        pPhong.add(new JLabel("Loại phòng:"));
						        JTextField txtLoaiPhong = new JTextField();
						        txtLoaiPhong.setText(pnew.getLoaiPhong().getTenLoaiPhong());
						        txtLoaiPhong.setEditable(false);
						        pPhong.add(txtLoaiPhong);

						        pPhong.add(new JLabel("Giá phòng/đêm:"));
						        JTextField txtGiaPhong = new JTextField();
						        Double giaphong = pnew.getLoaiPhong().getGiaPhong();
						        txtGiaPhong.setText(giaphong.toString());
						        txtGiaPhong.setEditable(false);
						        pPhong.add(txtGiaPhong);

						        // ====== Thông tin hóa đơn ======
						        JPanel pHoaDon = new JPanel(new GridLayout(2,2,5,5));
						        pHoaDon.setBorder(BorderFactory.createTitledBorder("Thông tin hóa đơn"));
						        pHoaDon.add(new JLabel("Mã nhân viên:"));
						        JTextField txtMaNV = new JTextField();
						        txtMaNV.setText(login.maNhanVien);
						        txtMaNV.setEditable(false);
						        pHoaDon.add(txtMaNV);
						        pHoaDon.add(new JLabel("Mã đặt phòng:"));
						        JTextField txtMaDatPhong = new JTextField();
						        txtMaDatPhong.setText(qlDatPhong_dao.getmadatphongtheomaphong(p.getMaPhong()));
						        txtMaDatPhong.setEditable(false);
						        pHoaDon.add(txtMaDatPhong);

						        // ====== Bảng dịch vụ ======
						        String[] colddDichVu = {"Tên dịch vụ","Loại","Số lượng","Đơn vị","Giá","Thời gian đặt"};
						        DefaultTableModel mdlDV = new DefaultTableModel(colddDichVu,0);
						        JTable tblDV = new JTable(mdlDV);
						        JScrollPane scrDV = new JScrollPane(tblDV);
						        scrDV.setBorder(BorderFactory.createTitledBorder("Dịch vụ đã sử dụng"));

						        for(int i=0;i<mdlDichVu.getRowCount();i++) {
						        	mdlDV.addRow(new Object [] {mdlDichVu.getValueAt(i, 0),mdlDichVu.getValueAt(i, 1),
						        			mdlDichVu.getValueAt(i, 2),mdlDichVu.getValueAt(i, 3),
						        			mdlDichVu.getValueAt(i, 4),mdlDichVu.getValueAt(i, 5)});
						        }
						        
						        // ====== Tổng tiền + khuyến mãi + thuế + nút thanh toán ======
						        JPanel pThanhToan = new JPanel(new GridLayout(5,2,5,5));
						        pThanhToan.setBorder(BorderFactory.createTitledBorder("Thanh toán"));

						        pThanhToan.add(new JLabel("Tổng tiền phòng:"));
						        JTextField txtTienPhong = new JTextField();
						       
						        double tienPhong = Double.parseDouble(txtGiaPhong.getText());
						        txtTienPhong.setText(df.format(tienPhong));

						        txtTienPhong.setEditable(false);
						      
						        pThanhToan.add(txtTienPhong);

						        pThanhToan.add(new JLabel("Tổng tiền dịch vụ:"));
						        JTextField txtTienDV = new JTextField();
						        double tongtiendv= 0.0;
						       
						        for(int i = 0;i<mdlDichVu.getRowCount();i++) {
						        	int sldv = Integer.parseInt(mdlDichVu.getValueAt(i, 2).toString());
						        	 String giaDv = mdlDichVu.getValueAt(i, 4).toString().replace(" VNĐ", "").replace(",", "");
						        	double giadv = Double.parseDouble(giaDv);
						        	tongtiendv += sldv*giadv;
						        }
						        txtTienDV.setText(df.format(tongtiendv) + " VNĐ");
						        txtTienDV.setEditable(false);
						        pThanhToan.add(txtTienDV);

						        
						        pThanhToan.add(new JLabel("Phụ thu"));
						        JTextField txtPhuThu = new JTextField();
						        
						        LocalDateTime ngaytraphong = LocalDateTime.now();
						        LocalDate ngaykhachhangdachontruocdo = datePickerCheckOut.getDate();
						        Double phuthucheckout = kiemtracheckout(ngaykhachhangdachontruocdo, ngaytraphong);
						        
						        LocalDateTime ngaynhanphong = LocalDateTime.of(datePickerCheckIn.getDate(),
						        		timePickerCheckIn.getTime());
						        Double phuthucheckin = kiemtracheckin(ngaynhanphong);
						        Double tongphuthu = Double.parseDouble(txtGiaPhong.getText())*(phuthucheckout+phuthucheckin);
						       
						        txtPhuThu.setEditable(false);
						        txtPhuThu.setText(df.format(tongphuthu));
						        pThanhToan.add(txtPhuThu);

						        
						        pThanhToan.add(txtPhuThu);

						        // Thuế
						        pThanhToan.add(new JLabel("Thuế (10%):"));
						        JTextField txtThue = new JTextField();
						        Double giaph = Double.parseDouble( txtGiaPhong.getText());
						        Double thue = (giaph+tongtiendv)*0.01;
						        txtThue.setText(df.format(thue));
						        txtThue.setEditable(false);
						        pThanhToan.add(txtThue);


						        pThanhToan.add(new JLabel("Thành tiền:"));
						        JTextField txtTongTien = new JTextField();
						        Double thanhtien = thue+tongphuthu+tongtiendv+giaph;
						        txtTongTien.setText(df.format(thanhtien));
						        txtTongTien.setFont(txtTongTien.getFont().deriveFont(Font.BOLD, 16f));
						        txtTongTien.setForeground(Color.RED);
						        txtTongTien.setEditable(false);
						        pThanhToan.add(txtTongTien);


						        // Nút xác nhận
						        JButton btnXacNhan = new JButton("Xác nhận thanh toán");
						        btnXacNhan.setBackground(new Color(0,153,51));
						        btnXacNhan.setForeground(Color.WHITE);
						        btnXacNhan.setFont(btnXacNhan.getFont().deriveFont(Font.BOLD));

						        btnXacNhan.addActionListener(ev -> {
						            try {
						            	
						                JOptionPane.showMessageDialog(jdlhoadon,
						                    "Thanh toán thành công!\nSố tiền phải trả: " + txtTongTien.getText());
						                String maHoaDon = qlDatPhong_dao.getHoaDonMoiNhatTheoMaPhong(p.getMaPhong());
						                qlDatPhong_dao.capNhatTrangThaiHoaDon(maHoaDon, "Đã thanh toán");
						                qlDatPhong_dao.capNhatPhuThuTheoMaHoaDon(tongphuthu, maHoaDon);
						                qlDatPhong_dao.capNhatTrangThaiPhong("TT001",p.getMaPhong());
						                loadTatCaPhong(pMainCenter);
						                jdlhoadon.dispose();
						                thongTinDatPhong.dispose();
						            } catch (Exception ex) {
						                JOptionPane.showMessageDialog(jdlhoadon, "Có lỗi khi tính toán!");
						            }
						        });

						        // ====== Ghép layout ======
						        JPanel topPanel = new JPanel(new GridLayout(1,3,10,10));
						        topPanel.add(pKhachHang);
						        topPanel.add(pPhong);
						        topPanel.add(pHoaDon);

						        mainPanel.add(topPanel, BorderLayout.NORTH);
						        mainPanel.add(scrDV, BorderLayout.CENTER);

						        JPanel bottomPanel = new JPanel(new BorderLayout());
						        bottomPanel.add(pThanhToan, BorderLayout.CENTER);
						        bottomPanel.add(btnXacNhan, BorderLayout.SOUTH);

						        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

						        jdlhoadon.setContentPane(mainPanel);
						        jdlhoadon.setVisible(true);
						    });
							thongTinDatPhong.setVisible(true);
					});
					
//----------------------------- Xử lí cho các phòng đang được đặt trước -------------------------------------------//
				
				}else if (trangThai.equalsIgnoreCase("Đặt trước")) {
					btnRoom.setIcon(ICON_DAT_TRUOC);
					btnRoom.addActionListener(e->{
						JDialog thongTinDatPhongTruoc = new JDialog(this,"Thông tin đặt phòng",true);
						thongTinDatPhongTruoc.getContentPane().setBackground(new Color(224, 224, 224)); 
						thongTinDatPhongTruoc.setSize(1100, 800);
						thongTinDatPhongTruoc.setLocationRelativeTo(this);
			
						 
						   
						thongTinDatPhongTruoc.setLayout(new BorderLayout());
						     datePickerCheckIn = new DatePicker();
						     timePickerCheckIn = new TimePicker();

						     datePickerCheckOut = new DatePicker();
						     timePickerCheckOut = new TimePicker();

						    

						    JLabel lblngayCheckIn, lblNgayCheckOut;
						    Dimension pickerSize = new Dimension(150, 30);
						    datePickerCheckIn.setPreferredSize(pickerSize);
						    timePickerCheckIn.setPreferredSize(pickerSize);
						    datePickerCheckIn.setMaximumSize(pickerSize);
						    timePickerCheckIn.setMaximumSize(pickerSize);

						    datePickerCheckOut.setPreferredSize(pickerSize);
						    timePickerCheckOut.setPreferredSize(pickerSize);
						    datePickerCheckOut.setMaximumSize(pickerSize);
						    timePickerCheckOut.setMaximumSize(pickerSize);
						    
						    timePickerCheckIn.getComponentTimeTextField().setEditable(true);
						    timePickerCheckOut.getComponentTimeTextField().setEditable(true);
						    timePickerCheckIn.getSettings().setAllowKeyboardEditing(true);
						    timePickerCheckOut.getSettings().setAllowKeyboardEditing(true);




						    JPanel pTTDat = new JPanel(new BorderLayout());
						    pTTDat.setOpaque(false);
						    
						    Box boxThongTinKH = Box.createVerticalBox();
						 
						    Border vien = BorderFactory.createLineBorder(Color.BLACK);
						    boxThongTinKH.setBorder(BorderFactory.createTitledBorder(vien,"Chi tiết thông tin khách hàng"));
						    
						    pTTDat.add(boxThongTinKH,BorderLayout.CENTER);
						 
						
						    // Tiêu đề
						    JLabel lblTitle = new JLabel("THÔNG TIN PHÒNG ĐẶT - "+tenPhong, SwingConstants.LEFT);
						    lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
						    lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
						    lblTitle.setForeground(Color.RED);
						    pTTDat.add(lblTitle,BorderLayout.NORTH);
						    
						    Box b1,b2,b3,b4,b5, bMess;
						    boxThongTinKH.add(Box.createVerticalStrut(10));
						    
						    boxThongTinKH.add(b1 = Box.createHorizontalBox());
					
						    b1.add(lblngayCheckIn = new JLabel("Ngày check in:"));
						    b1.add(Box.createHorizontalStrut(10));
						    b1.add(datePickerCheckIn);
						    b1.add(Box.createHorizontalStrut(15));
						    b1.add(new JLabel("Giờ:"));
						    b1.add(Box.createHorizontalStrut(10));
						    b1.add(timePickerCheckIn);
						    b1.add(Box.createHorizontalStrut(20));
						    b1.add(lblNgayCheckOut = new JLabel("Ngày check out:"));
						    b1.add(Box.createHorizontalStrut(10));
						    b1.add(datePickerCheckOut);
						    b1.add(Box.createHorizontalStrut(15));
						    b1.add(new JLabel("Giờ:"));
						    b1.add(Box.createHorizontalStrut(10));
						    b1.add(timePickerCheckOut);
						    
						    b1.setAlignmentX(Component.LEFT_ALIGNMENT);
						    b1.setAlignmentY(Component.TOP_ALIGNMENT);
						    
						    boxThongTinKH.add(Box.createVerticalStrut(10));
						    
						    JLabel lblTen, lblGioiTinh;		
						   
					
						    String[] gt = {"Nam","Nữ"};
						    Dimension textField = new Dimension(300,30);
						    Dimension cmb = new Dimension(200,30);
						    boxThongTinKH.add(b2 = Box.createHorizontalBox());
						    b2.add(lblTen = new JLabel("Tên khách hàng:"));
						    b2.add(Box.createHorizontalStrut(10));
						    b2.add(txtTen = new JTextField());
						    txtTen.setPreferredSize(textField);
						    txtTen.setMaximumSize(textField);
						    txtTen.setMinimumSize(textField);
						    b2.add(Box.createHorizontalStrut(40));
						    b2.add(lblGioiTinh = new JLabel("Giới tính:"));
						    b2.add(Box.createHorizontalStrut(10));
						    b2.add(cmbGioiTinh = new JComboBox<String>(gt));
						    cmbGioiTinh.setPreferredSize(cmb);
						    cmbGioiTinh.setMaximumSize(cmb);
						    cmbGioiTinh.setMinimumSize(cmb);
						    b2.setAlignmentX(Component.LEFT_ALIGNMENT);
						    b2.setAlignmentY(Component.TOP_ALIGNMENT);

						    boxThongTinKH.add(Box.createVerticalStrut(10));
						    
						    JLabel lblSoCCCD, lblQueQuan;
						  
					
						    boxThongTinKH.add(b3 = Box.createHorizontalBox());
						    b3.add(lblSoCCCD = new JLabel("Số CCCD: "));
						    b3.add(Box.createHorizontalStrut(10));
						    b3.add(txtSoCCCD = new JTextField());
						    txtSoCCCD.setPreferredSize(textField);
						    txtSoCCCD.setMaximumSize(textField);
						    txtSoCCCD.setMinimumSize(textField);
						    txtSoCCCD.requestFocus();
						    b3.add(Box.createHorizontalStrut(40));
						    b3.add(lblQueQuan = new JLabel("Quê quán:"));
						    b3.add(Box.createHorizontalStrut(10));
						    String[] tinhThanh = {
						    	    "An Giang", "Bà Rịa - Vũng Tàu", "Bắc Giang", "Bắc Kạn", "Bạc Liêu", "Bắc Ninh",
						    	    "Bến Tre", "Bình Định", "Bình Dương", "Bình Phước", "Bình Thuận", "Cà Mau",
						    	    "Cần Thơ", "Cao Bằng", "Đà Nẵng", "Đắk Lắk", "Đắk Nông", "Điện Biên", "Đồng Nai",
						    	    "Đồng Tháp", "Gia Lai", "Hà Giang", "Hà Nam", "Hà Nội", "Hà Tĩnh", "Hải Dương",
						    	    "Hải Phòng", "Hậu Giang", "Hòa Bình", "Hưng Yên", "Khánh Hòa", "Kiên Giang",
						    	    "Kon Tum", "Lai Châu", "Lâm Đồng", "Lạng Sơn", "Lào Cai", "Long An", "Nam Định",
						    	    "Nghệ An", "Ninh Bình", "Ninh Thuận", "Phú Thọ", "Phú Yên", "Quảng Bình",
						    	    "Quảng Nam", "Quảng Ngãi", "Quảng Ninh", "Quảng Trị", "Sóc Trăng", "Sơn La",
						    	    "Tây Ninh", "Thái Bình", "Thái Nguyên", "Thanh Hóa", "Thừa Thiên Huế", "Tiền Giang",
						    	    "TP Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", "Vĩnh Long", "Vĩnh Phúc", "Yên Bái","Khác"
						    	};
						    b3.add(cmbQueQuan = new JComboBox<String>(tinhThanh));
						    cmbQueQuan.setPreferredSize(cmb);
						    cmbQueQuan.setMaximumSize(cmb);
						    cmbQueQuan.setMinimumSize(cmb);
						    b3.setAlignmentX(Component.LEFT_ALIGNMENT);
						    b3.setAlignmentY(Component.TOP_ALIGNMENT);
						    
						    boxThongTinKH.add(Box.createVerticalStrut(10));
						    
						    JLabel lblNgaySinh, lblQuocTich;
						
						     datePickerNgaySinh  = new DatePicker();
						    datePickerNgaySinh.setPreferredSize(pickerSize);
						    datePickerNgaySinh.setMaximumSize(pickerSize);
						    datePickerCheckIn.setMinimumSize(pickerSize);
						    
						    boxThongTinKH.add(b4 = Box.createHorizontalBox());
						    b4.add(lblNgaySinh = new JLabel("Ngày sinh:"));
						    b4.add(Box.createHorizontalStrut(10));
						    b4.add(datePickerNgaySinh);					 
						    b4.add(Box.createHorizontalStrut(190));
						    b4.add(lblQuocTich = new JLabel("Quốc tịch:"));
						    b4.add(Box.createHorizontalStrut(10));
						    String[] quocTich = { "Việt Nam",
						    	    "Trung Quốc",
						    	    "Hàn Quốc",
						    	    "Nhật Bản",
						    	    "Hoa Kỳ",
						    	    "Anh",
						    	    "Pháp",
						    	    "Đức",
						    	    "Úc",
						    	    "Canada",
						    	    "Singapore",
						    	    "Thái Lan",
						    	    "Malaysia",
						    	    "Nga",
						    	    "Khác"};
						    b4.add(cmbQuocTich = new JComboBox<String>(quocTich));
						    cmbQuocTich.setPreferredSize(cmb);
						    cmbQuocTich.setMaximumSize(cmb);
						    cmbQuocTich.setMinimumSize(cmb);
						    b4.setAlignmentX(Component.LEFT_ALIGNMENT);
						    b4.setAlignmentY(Component.TOP_ALIGNMENT);					    
						  
						    boxThongTinKH.add(Box.createVerticalStrut(10));
						    
						    JLabel lblDiaChi, lblEmail;
					
						    
						    boxThongTinKH.add(b5 = Box.createHorizontalBox());
						    b5.add(lblDiaChi = new JLabel("Địa chỉ:"));
						    b5.add(Box.createHorizontalStrut(10));
						    b5.add(txtDiaChi = new JTextField());
						    txtDiaChi.setPreferredSize(textField);
						    txtDiaChi.setMaximumSize(textField);
						    txtDiaChi.setMinimumSize(textField);
						    b5.add(Box.createHorizontalStrut(40));
						    b5.add(lblEmail = new JLabel("Email:"));
						    b5.add(Box.createHorizontalStrut(10));
						    b5.add(txtEmail = new JTextField());
						    txtEmail.setPreferredSize(textField);
						    txtEmail.setMaximumSize(textField);
						    txtEmail.setMinimumSize(textField);
						    b5.setAlignmentX(Component.LEFT_ALIGNMENT);
						    b5.setAlignmentY(Component.TOP_ALIGNMENT);			
						    
						    //Chỉnh label đều bên trái
						    Dimension labelLeftSize = lblTen.getPreferredSize();
						    lblngayCheckIn.setPreferredSize(labelLeftSize);
						    
						    lblSoCCCD.setPreferredSize(labelLeftSize);
						    lblSoCCCD.setMaximumSize(labelLeftSize);
						    lblSoCCCD.setMinimumSize(labelLeftSize);
						    
						    lblNgaySinh.setPreferredSize(labelLeftSize);
						    lblNgaySinh.setMaximumSize(labelLeftSize);
						    lblNgaySinh.setMinimumSize(labelLeftSize);
						    
						    lblDiaChi.setPreferredSize(labelLeftSize);
						    lblDiaChi.setMaximumSize(labelLeftSize);
						    lblDiaChi.setMinimumSize(labelLeftSize);
						    
						    lblTen.setPreferredSize(labelLeftSize);
						    lblTen.setMaximumSize(labelLeftSize);
						    lblTen.setMinimumSize(labelLeftSize);
						    
						    //Chỉnh label đều bên phải
						    Dimension labelRightSize = lblQuocTich.getPreferredSize();
						    lblGioiTinh.setPreferredSize(labelRightSize);
						    lblGioiTinh.setMaximumSize(labelRightSize);
						    lblGioiTinh.setMinimumSize(labelRightSize);
						   
						    lblQueQuan.setPreferredSize(labelRightSize);
						    lblQueQuan.setMaximumSize(labelRightSize);
						    lblQueQuan.setMinimumSize(labelRightSize);
						    
						  
						    
						    lblEmail.setPreferredSize(labelRightSize);
						    lblEmail.setMaximumSize(labelRightSize);
						    lblEmail.setMinimumSize(labelRightSize);
						    
						    
						    boxThongTinKH.add(Box.createVerticalStrut(10));
						    Box bSdt;
						    boxThongTinKH.add(bSdt = Box.createHorizontalBox());
						    JLabel lblSdt = new JLabel("Số điện thoại:");
						    bSdt.add(lblSdt);
						    bSdt.add(Box.createHorizontalStrut(10));
						    bSdt.add(txtSoDienThoai = new JTextField());
						    txtSoDienThoai.setPreferredSize(textField);
						    txtSoDienThoai.setMaximumSize(textField);
						    txtSoDienThoai.setMinimumSize(textField);
						    bSdt.setAlignmentX(LEFT_ALIGNMENT);
						    bSdt.setAlignmentY(TOP_ALIGNMENT);
						    
						    lblSdt.setPreferredSize(lblTen.getPreferredSize());
						    lblSdt.setMaximumSize(lblTen.getPreferredSize());
						    lblSdt.setMinimumSize(lblTen.getPreferredSize());
						  						    						    											   
						   // Các dịch vụ
						   JPanel pFooter = new JPanel(new BorderLayout());
						   
						   Box bangDichVu = Box.createVerticalBox();
						   Box b11;
						   bangDichVu.add(b11 = Box.createHorizontalBox());
						   bangDichVu.setBorder(BorderFactory.createTitledBorder(vien,"Thông tin dịch vụ của phòng"));
						   bangDichVu.add(b11 = Box.createHorizontalBox());
						   String[] colDichVu = {"Tên dịch vụ","Loại dịch vụ","Số lượng","Đơn vị tính","Giá","Thời gian đặt"};
						   JTable tblDichVuDatTruoc = new JTable();
						  DefaultTableModel mdlDichVuDatTruoc = new DefaultTableModel(colDichVu,0 );
						   JScrollPane scrDichVu = new JScrollPane(tblDichVuDatTruoc);
						   scrDichVu.setViewportView(tblDichVuDatTruoc = new JTable(mdlDichVuDatTruoc));
						   tblDichVuDatTruoc.setPreferredScrollableViewportSize(new Dimension(300,300));
						   tblDichVuDatTruoc.setDefaultEditor(Object.class, null);
						   b11.add(scrDichVu);
						   pFooter.add(bangDichVu,BorderLayout.CENTER);
						  
						   Box chonDichVu = Box.createVerticalBox();
						   JLabel lblChonDichVu, lblPhongChonDichVu, lblLoaiDichVu;
						   JComboBox cmbChonDichVu,cmbLoaiDichVu;
						  
						   chonDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Chọn dịch vụ"));
					
						   Box b12,b13,b14,b15,b16;
						 
						
						   
						   
						   JPanel nutHoanThanh = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 30));
						   JButton btnNhanPhong = new JButton("CHECK-IN");
						   btnNhanPhong.setBackground(new Color(42, 98, 120));
						   btnNhanPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
						   btnNhanPhong.setForeground(Color.white);
						   JButton btnHuyPhong = new JButton("HỦY PHÒNG");
						   btnHuyPhong.setBackground(new Color(255, 5, 5));
						   btnHuyPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
						   btnHuyPhong.setForeground(Color.white);
						   JButton btnDoiPhong = new JButton("ĐỔI PHÒNG");
						   btnDoiPhong.setBackground(new Color(99, 234, 21));
						   btnDoiPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
						   btnDoiPhong.setForeground(Color.white);			

						   nutHoanThanh.add(btnNhanPhong);
						   nutHoanThanh.add(btnHuyPhong);
						   nutHoanThanh.add(btnDoiPhong);

						   pFooter.add(nutHoanThanh, BorderLayout.SOUTH);
						   
						   
						  
						   
						   pFooter.add(chonDichVu, BorderLayout.EAST);					   
						   thongTinDatPhongTruoc.add(pTTDat, BorderLayout.CENTER);
					
						   thongTinDatPhongTruoc.add(pFooter,BorderLayout.SOUTH);
						   
						   btnDoiPhong.addActionListener(a -> {
							    // Tạo JDialog
							    JDialog jdgbangphong = new JDialog();
							    jdgbangphong.setTitle("Danh sách phòng");
							    jdgbangphong.setSize(600, 400);
							    jdgbangphong.setLocationRelativeTo(null);
							    jdgbangphong.setModal(true);
							    jdgbangphong.setLayout(new BorderLayout());

							    // Panel trên cùng: chọn tầng
							    JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
							    JLabel lblTang = new JLabel("Tầng:");

							    JComboBox<String> cmbTang = new JComboBox<>();
							    cmbTang.addItem(""); // item rỗng
							    for (Integer tang : dsTang) {
							        cmbTang.addItem("Tầng " + tang);
							    }

							    topPanel.add(lblTang);
							    topPanel.add(cmbTang);

							    // Bảng phòng với DefaultTableModel
							    String[] columnNames = {"Mã phòng", "Số phòng", "Loại phòng", "Giá"};
							    DefaultTableModel mdlPhongThem = new DefaultTableModel(columnNames, 0);
							    JTable table = new JTable(mdlPhongThem);
							    JScrollPane scrollPane = new JScrollPane(table);

							    // Panel dưới cùng: nút xác nhận
							    JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
							    JButton btnXacNhan = new JButton("Xác nhận");
							    bottomPanel.add(btnXacNhan);

							    // Thêm vào dialog
							    jdgbangphong.add(topPanel, BorderLayout.NORTH);
							    jdgbangphong.add(scrollPane, BorderLayout.CENTER);
							    jdgbangphong.add(bottomPanel, BorderLayout.SOUTH);

							    // Xử lý sự kiện chọn tầng
							    cmbTang.addActionListener(b -> {
							        String selectedItem = (String) cmbTang.getSelectedItem();
							        if (selectedItem.equals("")) {
							            mdlPhongThem.setRowCount(0);
							        } else {
							            int tangChon = Integer.parseInt(selectedItem.replace("Tầng ", ""));
							            ArrayList<Phong> dsPhongTrong = qlDatPhong_dao.getPhongTrongTheoTang(tangChon, p.getMaPhong());
							            mdlPhongThem.setRowCount(0);
							            for (Phong ph : dsPhongTrong) {
							                String giaFormatted = String.format("%,.0f", ph.getLoaiPhong().getGiaPhong());
							                Object[] dong = {
							                    ph.getMaPhong(),
							                    ph.getSoPhong(),
							                    ph.getLoaiPhong().getTenLoaiPhong(),
							                    giaFormatted
							                };
							                mdlPhongThem.addRow(dong);
							            }
							        }
							    });
							    
							    
							    // Xử lý khi bấm nút Hủy đặt trước
							    btnHuyPhong.addActionListener(ev -> {
							        int chon = JOptionPane.showConfirmDialog(jdgbangphong,
							            "Bạn có chắc chắn muốn hủy phiếu đặt phòng này?\nChính sách: Hủy trước 48h được hoàn cọc, sau 48h sẽ giữ cọc.",
							            "Xác nhận hủy phòng", JOptionPane.YES_NO_OPTION);

							        if (chon != JOptionPane.YES_OPTION) return;

							        LocalDate ngayCheckIn = datePickerCheckIn.getDate();
							        LocalTime gioCheckIn = timePickerCheckIn.getTime();

							        if (ngayCheckIn == null || gioCheckIn == null) {
							            JOptionPane.showMessageDialog(null, "Vui lòng chọn đầy đủ ngày và giờ nhận phòng.");
							            return;
							        }

							        LocalDateTime ngayGioCheckIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);
							        LocalDateTime ngayGioHuyPhong = LocalDateTime.now();

							        Duration duration = Duration.between(ngayGioHuyPhong, ngayGioCheckIn);
							        long gioConLai = duration.toHours();

							        if (p == null || p.getMaPhong() == null) {
							            JOptionPane.showMessageDialog(null, "Không tìm thấy thông tin phiếu đặt phòng.");
							            return;
							        }

							        if (gioConLai >= 48) {
							            JOptionPane.showMessageDialog(null, "Đã hủy đặt trước phòng. Khách sẽ được hoàn cọc.");
							            qlDatPhong_dao.capNhatTrangThaiPhieuDaHuy("Đã hủy phòng", "Khách hàng được hoàn lại cọc", p.getMaPhong());
							        } else {
							            JOptionPane.showMessageDialog(null, "Đã hủy đặt trước phòng. Khách không được hoàn cọc do đã quá thời gian quy định.");
							            qlDatPhong_dao.capNhatTrangThaiPhieuDaHuy("Đã hủy phòng", "Khách hàng không được hoàn lại cọc", p.getMaPhong());
							        }

							        qlDatPhong_dao.capNhatTrangThaiPhong("TT001", p.getMaPhong());
							        loadTatCaPhong(pMainCenter);
							    });

							    // Xử lý khi bấm nút Xác nhận
							    btnXacNhan.addActionListener(ev -> {
							        int selectedRow = table.getSelectedRow();
							        if (selectedRow != -1) {
							            String maPhong = (String) mdlPhongThem.getValueAt(selectedRow, 0);
							            String soPhong = (String) mdlPhongThem.getValueAt(selectedRow, 1);
		
							            JOptionPane.showMessageDialog(jdgbangphong,
							                    "Bạn đã chọn phòng: " + soPhong);
							            qlDatPhong_dao.capNhatChiTietPhieuDatPhong(p.getMaPhong(), mdlPhongThem.getValueAt(selectedRow, 0).toString());
							            qlDatPhong_dao.capNhatTrangThaiPhong("TT001",p.getMaPhong());
							            qlDatPhong_dao.capNhatTrangThaiPhong("TT004",mdlPhongThem.getValueAt(selectedRow, 0).toString());
							            loadTatCaPhong(pMainCenter);
							            thongTinDatPhongTruoc.dispose();
							            jdgbangphong.dispose();
							        } else {
							            JOptionPane.showMessageDialog(jdgbangphong,
							                    "Vui lòng chọn một phòng trước khi xác nhận!");
							        }
							    });

		
							    jdgbangphong.setVisible(true);
							});
						  
						    
						    //thong tin khach hang da dat phong
						    
						    datePickerCheckIn.setEnabled(false);
						    datePickerCheckOut.setEnabled(false);
						    timePickerCheckIn.setEnabled(false);
						    timePickerCheckOut.setEnabled(false);
						    
						    //ngay gio checkin
						    ArrayList<LocalDateTime> checkincheckout = qlDatPhong_dao.getCheckInCheckOut(p.getMaPhong());

						 // Nếu có check-in
						     LocalDateTime checkIn = checkincheckout.get(0);
						     // LGoodDatePicker: DatePicker nhận LocalDate, TimePicker nhận LocalTime
						     datePickerCheckIn.setDate(checkIn.toLocalDate());
						     timePickerCheckIn.setTime(checkIn.toLocalTime());
			

						 // Nếu có check-ou
						     LocalDateTime checkOut = checkincheckout.get(1);
						         datePickerCheckOut.setDate(checkOut.toLocalDate());
						         timePickerCheckOut.setTime(checkOut.toLocalTime());

						 // Không cho sửa các TextField
						    txtTen.setEditable(false);
						    txtSoCCCD.setEditable(false);
						    txtDiaChi.setEditable(false);
						    txtEmail.setEditable(false);
						    txtSoDienThoai.setEditable(false);

						    // Không cho sửa DatePicker
						    datePickerNgaySinh.setEnabled(false);

						    // Không cho sửa ComboBox
						    cmbQuocTich.setEnabled(false);
						    cmbGioiTinh.setEnabled(false);
						    cmbQueQuan.setEnabled(false);

						   
						    KhachHang kh = qlDatPhong_dao.getallthongtindatphong(p.getMaPhong());
						    txtTen.setText(kh.getHoTen());
						    txtSoCCCD.setText(kh.getSoCCCD());
						    datePickerNgaySinh.setDate(kh.getNgaySinh());
						    cmbQuocTich.setSelectedItem(kh.getQuocTich().toString());
						    cmbGioiTinh.setSelectedItem(kh.getGioiTinh().toString());
						    cmbQueQuan.setSelectedItem(kh.getQueQuan().toString());
						    txtDiaChi.setText(kh.getDiaChi());
						    txtEmail.setText(kh.getEmail());
						    txtSoDienThoai.setText(kh.getSoDienThoai());
						    
						   //thong tin dich vu cua khach hang
		
						    // Lấy danh sách dịch vụ của phòng
						    String maDatPhongTheoMaPhong = qlDatPhong_dao.getmadatphongtheomaphong(p.getMaPhong());
						    ArrayList<ChitietPhieuDatDichVu> listctpddv = qlDatPhong_dao.getAllThongTinDichVuDatTruoc(maDatPhongTheoMaPhong, p.getMaPhong());

						    // Đổ dữ liệu vào bảng
						    for (ChitietPhieuDatDichVu ct : listctpddv) {
						        mdlDichVuDatTruoc.addRow(new Object[]{
						            ct.getDichVu().getTenDV(),                                        
						            ct.getDichVu().getLoaiDichVu().getTenLoaiDV(), 
						            ct.getSoLuong(),                                                  
						            ct.getDichVu().getDonViTinh().getTenDVT(),    
						            ct.getGia(),                                                      
						            ct.getNgayDat()                                                 
						        });
						       
						    }
						    
						    thongTinDatPhongTruoc.setVisible(true);
					});
				}
				
	//-------------------------------- XỬ LÍ CÁC PHÒNG CHỞ DỌN DẸP --------------------------------- //
				else if (trangThai.equalsIgnoreCase("Chờ dọn dẹp")) {
					btnRoom.setIcon(ICON_CHO_DON_DEP);
					btnRoom.addActionListener(e->{
						int hoiNhac = JOptionPane.showConfirmDialog(this, "Xác nhận phòng đã dọn dẹp xong","Đổi trạng thái phòng",JOptionPane.YES_NO_OPTION);
						if (hoiNhac == JOptionPane.YES_OPTION) {
							qlDatPhong_dao.capNhatTrangThaiPhong("TT001", p.getMaPhong());
							JOptionPane.showMessageDialog(this,"Đã cập nhật trạng thái phòng thành công");
							loadTatCaPhong(pMainCenter);
							return;
						}
					});
					
				}
				
				
			
				btnRoom.setVerticalAlignment(SwingConstants.CENTER);
				btnRoom.setHorizontalAlignment(SwingConstants.CENTER);
				
				
				lblPhong.setHorizontalAlignment(SwingConstants.CENTER);
				lblPhong.setFont(new Font("Arial", Font.BOLD, 14));
				//add vào panel
				roomPanel.add(btnRoom,BorderLayout.CENTER);
				roomPanel.add(lblPhong,BorderLayout.SOUTH);
				
				pMainCenter.add(roomPanel);
			}
	    }

	    pMainCenter.revalidate();
	    pMainCenter.repaint();
	}
	
	
	
		//------------------------ Hàm kiểm tra dữ liệu để cập nhật thời gian khi chọn datetimepicker ------------------------//
	
	private void capNhatThoiGianPhong(DatePicker datePickerCheckIn, TimePicker timePickerCheckIn,
	        DatePicker datePickerCheckOut, TimePicker timePickerCheckOut,
	        DefaultTableModel mdlPhongChon, DefaultTableModel mdlDichVu, String soPhong, int phongChon) {

	    LocalDate ngayCheckIn = datePickerCheckIn.getDate();
	    LocalTime gioCheckIn  = timePickerCheckIn.getTime();
	    LocalDate ngayCheckOut = datePickerCheckOut.getDate();
	    LocalTime gioCheckOut  = timePickerCheckOut.getTime();

	    if (ngayCheckIn == null || gioCheckIn == null || ngayCheckOut == null || gioCheckOut == null) {
	        return; 
	    }

	    LocalDateTime checkIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);
	    LocalDateTime checkOut = LocalDateTime.of(ngayCheckOut, gioCheckOut);
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
	    String thoiGianCheckIn = checkIn.format(formatter);
	    String thoiGianCheckOut = checkOut.format(formatter);


	   
	    mdlPhongChon.setValueAt(thoiGianCheckIn, phongChon, 5); 
	    mdlPhongChon.setValueAt(thoiGianCheckOut, phongChon, 6); 

	    for (int i = 0; i < mdlDichVu.getRowCount(); i++) {
	            mdlDichVu.setValueAt(thoiGianCheckIn, i, 7);
	    }
	}
			
	
		
	
	
	// ---------------------- Hàm để text field show ra lỗi  --------------------------- //
	
	private void showMessage(String message, JTextField tf) {
		tf.requestFocus();
		txtMess.setText(message);
	}
	
	private void themCacChiTiet(PhieuDatPhong pd, HoaDon hd) {
	    DateTimeFormatter hienThiFmt = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
	    for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {	      
	            String maPhong = mdlPhongChon.getValueAt(i, 0).toString();
	            Phong ph = new Phong();
	            ph.setMaPhong(maPhong);
	            String strNgayCheckIn = mdlPhongChon.getValueAt(i, 5).toString();
	            String strNgayCheckOut = mdlPhongChon.getValueAt(i, 6).toString();

	            LocalDateTime ngayNhanPhong = LocalDateTime.parse(strNgayCheckIn, hienThiFmt);
	            LocalDateTime ngayTraPhong = LocalDateTime.parse(strNgayCheckOut, hienThiFmt);
	         
	            
	            String giaphong = mdlPhongChon.getValueAt(i, 4).toString();
	            String giaphongbovnd = giaphong.replaceAll(" VNĐ","");
	            String giaphongfinal = giaphongbovnd.replaceAll(",","" );
	            Double giaphongfinal2  = Double.parseDouble(giaphongfinal) ;
	            qlDatPhong_dao.capNhatTrangThaiPhong("TT002", ph.getMaPhong());	     
	            ChiTietPhieuDatPhong ctpd = new ChiTietPhieuDatPhong(pd, ph, ngayNhanPhong, ngayTraPhong);
	            
	            ChiTietHoaDonPhong cthdp = new ChiTietHoaDonPhong(hd,ph,1,ngayNhanPhong,ngayTraPhong,giaphongfinal2);
	            qlDatPhong_dao.taoChiTietDatPhong(ctpd);
	            qlDatPhong_dao.taoChiTietHoaDonPhong(cthdp);
	    }
	    for (int i = 0; i < mdlDichVu.getRowCount(); i++) {
	        String soPhong = mdlDichVu.getValueAt(i, 0).toString();
	        String sophong = soPhong.replaceAll("Phòng ", "");
	        String maphong = qlDatPhong_dao.getMaPhongTheoSoPhong(sophong);
	        Phong ph = new Phong();
	        ph.setMaPhong(maphong);

	        String tenDichVu = mdlDichVu.getValueAt(i, 2).toString();
	        String maDichVu = qlDatPhong_dao.getMaDichVuTheoTen(tenDichVu);

	        DichVu dv = new DichVu();
	        dv.setMaDV(maDichVu);
	        dv.setTenDV(tenDichVu);

	        int soLuong = Integer.parseInt(mdlDichVu.getValueAt(i, 4).toString());

	        // Lấy giá từ cột 6
	        String giaStr = mdlDichVu.getValueAt(i, 6).toString();
	        String giaBoVND = giaStr.replaceAll(" VNĐ", "").replaceAll(",", "");
	        double gia = Double.parseDouble(giaBoVND);

	        // Lấy ngày đặt từ cột 7
	        String ngayDatDV = mdlDichVu.getValueAt(i, 7).toString();
	        LocalDateTime ngayDatDichVu = LocalDateTime.parse(ngayDatDV, hienThiFmt);

	        ChiTietHoaDonDichVu cthddv = new ChiTietHoaDonDichVu(hd, ph, dv, soLuong, gia, ngayDatDichVu);
	        qlDatPhong_dao.taoChiTietHoaDonDichVu(cthddv);
	    }
	}
	public void themcacchitietdattruoc(PhieuDatPhong pd) {
	    DateTimeFormatter hienThiFmt = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
	    for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {	      
	            String maPhong = mdlPhongChon.getValueAt(i, 0).toString();
	            Phong ph = new Phong();
	            ph.setMaPhong(maPhong);
	            String strNgayCheckIn = mdlPhongChon.getValueAt(i, 5).toString();
	            String strNgayCheckOut = mdlPhongChon.getValueAt(i, 6).toString();

	            LocalDateTime ngayNhanPhong = LocalDateTime.parse(strNgayCheckIn, hienThiFmt);
	            LocalDateTime ngayTraPhong = LocalDateTime.parse(strNgayCheckOut, hienThiFmt);
	         
	            
	            String giaphong = mdlPhongChon.getValueAt(i, 4).toString();
	            String giaphongbovnd = giaphong.replaceAll(" VNĐ","");
	            String giaphongfinal = giaphongbovnd.replaceAll(",","" );
	            Double giaphongfinal2  = Double.parseDouble(giaphongfinal) ;
	            qlDatPhong_dao.capNhatTrangThaiPhong("TT004", ph.getMaPhong());	     
	            ChiTietPhieuDatPhong ctpd = new ChiTietPhieuDatPhong(pd, ph, ngayNhanPhong, ngayTraPhong);
	            
	            qlDatPhong_dao.taoChiTietDatPhong(ctpd);
	    }
	    for (int i = 0; i < mdlDichVu.getRowCount(); i++) {
	        String soPhong = mdlDichVu.getValueAt(i, 0).toString();
	        String sophong = soPhong.replaceAll("Phòng ", "");
	        String maphong = qlDatPhong_dao.getMaPhongTheoSoPhong(sophong);
	        Phong ph = new Phong();
	        ph.setMaPhong(maphong);

	        String tenDichVu = mdlDichVu.getValueAt(i, 2).toString();
	        String maDichVu = qlDatPhong_dao.getMaDichVuTheoTen(tenDichVu);

	        DichVu dv = new DichVu();
	        dv.setMaDV(maDichVu);
	        dv.setTenDV(tenDichVu);

	        int soLuong = Integer.parseInt(mdlDichVu.getValueAt(i, 4).toString());

	        // Lấy giá từ cột 6
	        String giaStr = mdlDichVu.getValueAt(i, 6).toString();
	        String giaBoVND = giaStr.replaceAll(" VNĐ", "").replaceAll(",", "");
	        double gia = Double.parseDouble(giaBoVND);

	        // Lấy ngày đặt từ cột 7
	        String ngayDatDV = mdlDichVu.getValueAt(i, 7).toString();
	        LocalDateTime ngayDatDichVu = LocalDateTime.parse(ngayDatDV, hienThiFmt);
	        ChitietPhieuDatDichVu ctpddv = new ChitietPhieuDatDichVu(pd,dv,ph,soLuong,gia,ngayDatDichVu);
	        qlDatPhong_dao.taochitietphieudatdichvu(ctpddv);
	    }
	}
	
	//--------------------------------------------- Hàm khởi tạo khách hàng mới chia ra 2 trường hợp 
	//--------------------nếu chưa có khách hàng trong DB thì tạo mã khách hàng mới còn có rồi thì lấy mã khách hàng theo số CCCD ----------------//
	
	private KhachHang revertFromField(boolean khMoi) {
		String maKh;
		if (khMoi) {
			maKh = qlDatPhong_dao.taoMaKhachHang();
		}else {
			maKh = qlKhachHang_dao.getMaKhTheoCCCD(txtSoCCCD.getText().trim());
		}
		String hoTen = txtTen.getText().trim();
		LocalDate ngaySinh = datePickerNgaySinh.getDate();
		String gioiTinh = cmbGioiTinh.getSelectedItem().toString();
		String soCCCD = txtSoCCCD.getText().trim();
		String soDienThoai = txtSoDienThoai.getText().trim();
		String quocTich = cmbQuocTich.getSelectedItem().toString();
		String email = txtEmail.getText().trim();
		String diaChi = txtDiaChi.getText().trim();
		String queQuan = cmbQueQuan.getSelectedItem().toString();
		KhachHang kh = new KhachHang(maKh,hoTen,ngaySinh,gioiTinh,soCCCD,soDienThoai,quocTich,email,diaChi,queQuan);
		return kh;
	}
	
	//---------------------- Hàm khởi tạo phiếu đặt phòng ----------------------------//
	
	private PhieuDatPhong taoPhieuDat(KhachHang kh) {
		String maPhieu = qlDatPhong_dao.taoMaPhieuDat();
		NhanVien nv = qlNhanVien_dao.getNVTheoMa(login.maNhanVien);
		LocalDateTime ngayXuatPhieu = LocalDateTime.now();
		PhieuDatPhong pd = new PhieuDatPhong(maPhieu,kh,nv,ngayXuatPhieu);
		return pd;	
	}
	
	// -------------------- Hàm kiểm tra dữ liệu nhập vào ở box thong tin khách hàng --------------------------- //
	// ---------- Có 2 trường hợp nếu nhận phòng ngay thì thời gian phải sau hoặc bằng ngày giờ hiện tại còn đặt trước phòng thì phải sau ngày giờ hiện tại ---------------------//
	private boolean validData(boolean nhanPhong) {
		LocalDate ngayCheckIn = datePickerCheckIn.getDate();
		LocalTime gioCheckIn = timePickerCheckIn.getTime();
		LocalDate ngayCheckOut = datePickerCheckOut.getDate();
		LocalTime gioCheckOut = timePickerCheckOut.getTime();
		
		
		String tenKH = txtTen.getText().trim();
		String soCCCD = txtSoCCCD.getText().trim();
		String gioiTinh = cmbGioiTinh.getSelectedItem().toString();
		String queQuan = cmbQueQuan.getSelectedItem().toString();
		String quocTich = cmbQuocTich.getSelectedItem().toString();
		LocalDate ngaySinh = datePickerNgaySinh.getDate();
		String soDienThoai = txtSoDienThoai.getText().trim();
		String email = txtEmail.getText().trim();
		
		String ngayNhanPhongTable = mdlPhongChon.getValueAt(0, 5).toString();
		String ngayTraPhongTable = mdlPhongChon.getValueAt(0, 6).toString();
		

		if (ngayCheckIn == null || gioCheckIn == null) {
			showMessage("Vui lòng chọn ngày giờ check in", txtMess);
			return false;
		}else {
			showMessage("",txtMess);
		}
		
		if (nhanPhong) {
		    LocalDateTime now = LocalDateTime.now();
		    LocalDate today = now.toLocalDate();
		    LocalDateTime checkIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);

		    // Giờ chuẩn check-in (14:00 hôm nay)
		    LocalTime standardCheckIn = LocalTime.of(14, 0);
		    LocalDateTime standardCheckInTime = LocalDateTime.of(ngayCheckIn, standardCheckIn);

		    // Kiểm tra ngày phải là hôm nay
		    if (!ngayCheckIn.isEqual(today)) {
		        JOptionPane.showMessageDialog(this,
		            "Ngày nhận phòng phải là ngày hôm nay.");
		        datePickerCheckIn.setDateToToday();
		        timePickerCheckIn.setTimeToNow();
		        return false;
		    }

		    // Không cho nhận phòng trong quá khứ
		    if (checkIn.isBefore(now.minusSeconds(60))) {
		        JOptionPane.showMessageDialog(this,
		            "Không thể nhận phòng trong quá khứ. Vui lòng chọn lại giờ nhận phòng.");
		        datePickerCheckIn.setDateToToday();
		        timePickerCheckIn.setTimeToNow();
		        return false;
		    }
		    
		    if (checkIn.isAfter(now.plusSeconds(60))) {
		        JOptionPane.showMessageDialog(this,
		            "Không thể nhận phòng trong tương lai. Vui lòng chọn lại giờ nhận phòng.");
		        datePickerCheckIn.setDateToToday();
		        timePickerCheckIn.setTimeToNow();
		        return false;
		    }

		    // Nếu giờ nhận phòng trễ hơn 14:00
		    if (checkIn.isAfter(standardCheckInTime)) {
		        // Tính số phút trễ
		        long minutesLate = java.time.Duration.between(standardCheckInTime, checkIn).toMinutes();

		        // Chuyển đổi sang giờ + phút cho dễ đọc
		        long hours = minutesLate / 60;
		        long minutes = minutesLate % 60;

		        String message = "Giờ nhận phòng bạn chọn trễ hơn 14:00 là ";
		        if (hours > 0) {
		            message += hours + " giờ ";
		        }
		        if (minutes > 0) {
		            message += minutes + " phút";
		        }
		        message += ".\nBạn có chắc muốn tiếp tục đặt không?";

		        int option = JOptionPane.showConfirmDialog(
		            this,
		            message,
		            "Xác nhận nhận phòng trễ",
		            JOptionPane.YES_NO_OPTION,
		            JOptionPane.WARNING_MESSAGE
		        );

		        if (option == JOptionPane.NO_OPTION) {
		            datePickerCheckIn.setDateToToday();
		            timePickerCheckIn.setTimeToNow();
		            return false;
		        }
		    }
		}	else {
		    LocalDateTime checkIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);
		    if (!checkIn.isAfter(LocalDateTime.now())) {
		        JOptionPane.showMessageDialog(this,
		            "Không thể đặt trước phòng trong quá khứ. Vui lòng chọn thời gian sau hiện tại.");
		        return false;
		    }

		}
		if (ngayCheckOut == null ) {
			showMessage("Vui lòng chọn ngày check out", txtMess);
			return false;
		}else {
			showMessage("",txtMess);
		}
		
		
		if (!(tenKH.length()>0)) {
			showMessage("Tên khách hàng không được trống", txtTen);
			return false;
		}if (!tenKH.matches("^([AÁẠÀẢÃĂẮẶẰẲẴÂẤẬẦẨẪBCDĐEÉẸÈẺẼÊẾỆỀỂỄFGHIÍỊÌỈĨJKLMNOÓỌÒỎÕÔỐỘỒỔỖƠỚỢỜỞỠPQRSTUÚỤÙỦŨƯỨỰỪỬỮVWXYZ][aáạàảãăắặằẳẵâấậầẩẫbcdđeéẹèẻẽêếệềểễfghiíịìỉĩjklmnoóọòỏõôốộồổỗơớợờởỡpqrstuúụùủũưứựừửữvwxyz]*)(\\s[AÁẠÀẢÃĂẮẶẰẲẴÂẤẬẦẨẪBCDĐEÉẸÈẺẼÊẾỆỀỂỄFGHIÍỊÌỈĨJKLMNOÓỌÒỎÕÔỐỘỒỔỖƠỚỢỜỞỠPQRSTUÚỤÙỦŨƯỨỰỪỬỮVWXYZ][aáạàảãăắặằẳẵâấậầẩẫbcdđeéẹèẻẽêếệềểễfghiíịìỉĩjklmnoóọòỏõôốộồổỗơớợờởỡpqrstuúụùủũưứựừửữvwxyz]*)*$")) {
		    showMessage("Mỗi chữ cái đầu trong tên phải viết hoa", txtTen);
		    return false;
		}else {
			showMessage("", txtMess);
		}
		
		if (!(soCCCD.length()>0)) {
			showMessage("Số CCCD không được để trống", txtSoCCCD);
			return false;
		}else if (!(soCCCD.matches("0\\d{11}"))){
			showMessage("Sai định dạng CCCD", txtSoCCCD);
			return false;
			
		}else if (!(soCCCD.length() - 1 !=12)) {
			showMessage("Số CCCD phải đủ 12 số", txtSoCCCD);
			return false;
		}else {
			showMessage("", txtMess);
		}
		
		
		if (ngaySinh == null) {
			showMessage("Vui lòng nhập ngày sinh", txtMess);
			return false;
		}else {
			showMessage("", txtMess);
		}
		
		
		
		if (!(soDienThoai.length()>0)) {
			showMessage("Vui lòng nhập số điện thoại",txtSoDienThoai);
			return false;
		}else if (!(soDienThoai.matches("(03|02|08|09|05|07)\\d{8}"))) {
			showMessage("Số điện thoại chưa đúng", txtSoDienThoai);
			return false;
		}else {
			showMessage("", txtMess);
		}
		
		LocalDateTime ngayGioCheckIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);
		LocalDateTime ngayGioCheckOut = LocalDateTime.of(ngayCheckOut, gioCheckOut);
		
		if (ngayGioCheckIn.isAfter(ngayGioCheckOut)) {
			showMessage("Ngày check in không được trước ngày check out", txtMess);
			return false;
		}else {
			showMessage("", txtMess);
		}
		
		
		return true;
	
		
	}
	public Double kiemtracheckout(LocalDate ngayCheckoutDaChon, LocalDateTime thoiDiemTraPhong) {
	    // Giờ chuẩn check-out: 12:00 trưa của ngày khách đã chọn
	    LocalDateTime gioCheckoutChuan = LocalDateTime.of(ngayCheckoutDaChon, LocalTime.of(12, 0));

	    // Nếu khách trả trước hoặc đúng 12:00 → không phụ thu
	    if (!thoiDiemTraPhong.isAfter(gioCheckoutChuan)) {
	        return 0.0;
	    }

	    LocalDateTime gio15h = LocalDateTime.of(ngayCheckoutDaChon, LocalTime.of(15, 0));
	    LocalDateTime gio18h = LocalDateTime.of(ngayCheckoutDaChon, LocalTime.of(18, 0));

	    if (thoiDiemTraPhong.isAfter(gioCheckoutChuan) && !thoiDiemTraPhong.isAfter(gio15h)) {
	        return 0.3; // phụ thu 30%
	    } else if (thoiDiemTraPhong.isAfter(gio15h) && !thoiDiemTraPhong.isAfter(gio18h)) {
	        return 0.5; // phụ thu 50%
	    } else {
	        return 1.0; // sau 18h → phụ thu 100%
	    }
	}
	public Double kiemtracheckin(LocalDateTime thoiDiemCheckIn) {
	    // Các mốc giờ chuẩn
	    LocalTime gio06h = LocalTime.of(6, 0);
	    LocalTime gio12h = LocalTime.of(12, 0);
	    LocalTime gio14h = LocalTime.of(14, 0);

	    LocalTime gioKhachNhan = thoiDiemCheckIn.toLocalTime();

	    // Nếu nhận phòng trước 06:00 → tính như thêm 1 đêm (100%)
	    if (gioKhachNhan.isBefore(gio06h)) {
	        return 1.0;
	    }

	    // Nếu nhận phòng từ 06:00 – 12:00 → phụ thu 30%
	    if (!gioKhachNhan.isBefore(gio06h) && gioKhachNhan.isBefore(gio12h)) {
	        return 0.3;
	    }

	    // Nếu nhận phòng từ 12:00 – 14:00 → miễn phí phụ thu
	    if (!gioKhachNhan.isBefore(gio12h) && gioKhachNhan.isBefore(gio14h)) {
	        return 0.0;
	    }

	    // Từ 14:00 trở đi → giờ chuẩn, không phụ thu
	    return 0.0;
	}
	
	public void doiGioNhanPhongTrongBang(DefaultTableModel mdlPhongChon, JTable tblPhongChon) {
	    LocalDate ngayCheckIn = datePickerCheckIn.getDate();
	    LocalTime gioCheckIn  = timePickerCheckIn.getTime();

	  
	    if (ngayCheckIn == null) {
	        ngayCheckIn = LocalDate.now();
	        datePickerCheckIn.setDate(ngayCheckIn);
	    }
	    if (gioCheckIn == null) {
	        gioCheckIn = LocalTime.now();
	        timePickerCheckIn.setTime(gioCheckIn);
	    }

	    LocalDateTime checkIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
	    String thoiGianCheckIn = checkIn.format(formatter);

	  
	    for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
	        mdlPhongChon.setValueAt(thoiGianCheckIn, i, 5); 
	    }


	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	   
	}

	@Override
	public void mouseExited(MouseEvent e) {
	  
	}


	
}