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
import java.time.LocalDateTime;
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
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;

import DAO.QuanLyDatPhong_DAO;
import connectDB.ConnectDB;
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
	private JMenu doanhthu;
	private JMenuItem itemDoanhThuNgay;
	private JMenuItem itemDoanhThuThang;
	private JMenuItem itemDoanhThuNam;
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
	private QuanLyDatPhong_DAO qlDatPhong_dao;
	private ArrayList<Phong> dsPhong;
	private ArrayList<Integer> dsTang;
	private final ImageIcon ICON_SAN_SANG;
	private final ImageIcon ICON_DANG_SU_DUNG;
	private final ImageIcon ICON_CHO_DON_DEP;
	private final ImageIcon ICON_BAO_TRI;
	private JLabel lblNgayHienTai;
	private JLabel lblThoiGianHienTai;
	private DefaultTableModel mdlPhongThem;
	private DefaultTableModel mdlPhongChon;
	private JTable tblPhongChon;
	private JTable tblPhongThem;

	
	public quanLyDatPhong() {
		setTitle("HỆ THỐNG QUẢN LÝ KHÁCH SẠN MINH TÂM MASSAGE");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1600,900);
		setLocationRelativeTo(null);
		
		dsPhong = new ArrayList<Phong>();
		dsTang = new ArrayList<Integer>();
		 ICON_SAN_SANG = loadIcon("/icon/PhongTrong.png");
		    ICON_DANG_SU_DUNG = loadIcon("/icon/PhongDat.png");
		    ICON_CHO_DON_DEP = loadIcon("/icon/PhongChuaDon.png");
		    ICON_BAO_TRI = loadIcon("/icon/PhongBaoTri.png");
		//Ket noi DB
		
		ConnectDB.getInstance().connect(); // mở kết nối
		qlDatPhong_dao = new QuanLyDatPhong_DAO();

		
		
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
		JPanel pMainTopMid = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10)); // khoảng cách giữa các thành phần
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

		// Ô màu xám + chữ "Đang bảo trì/sửa chữa"
		JLabel grayBox = new JLabel();
		grayBox.setPreferredSize(new Dimension(20, 20));
		grayBox.setOpaque(true);
		grayBox.setBackground(Color.GRAY);
		JLabel lblGray = new JLabel("Đang bảo trì/sửa chữa");
		pLegend.add(grayBox);
		pLegend.add(lblGray);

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
		doanhthu = new JMenu("Doanh thu");
		doanhthu.setIcon(resizeIcon(imgDoanhThu , 20, 20));
		itemDoanhThuNgay = new JMenuItem("Theo ngày");
		itemDoanhThuThang = new JMenuItem("Theo tháng");
		itemDoanhThuNam = new JMenuItem("Theo năm");
		itemkhachhang = new JMenuItem("Khách hàng");
		itemkhachhang = new JMenuItem("Khách hàng",resizeIcon(imgThongKeKH , 20, 20));
		doanhthu.add(itemDoanhThuNgay);
		doanhthu.add(itemDoanhThuThang);
		doanhthu.add(itemDoanhThuNam);
		
		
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
		
		
		thongke.add(doanhthu);
		thongke.add(itemkhachhang);
		
		//menubar
		menubar = new JMenuBar();
		menubar.setPreferredSize(new Dimension(0, 35));
		menubar.add(hethong);
		menubar.add(danhmuc);
		menubar.add(timkiem);
		menubar.add(xuly);
		menubar.add(thongke);
		menubar.add(Box.createRigidArea(new Dimension(780, 0)));

		Image imgnhanvien = imgNhanVien.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
		ImageIcon iconNhanVien = new ImageIcon(imgnhanvien);

		JLabel lblNhanVien = new JLabel("Quản lý: Nguyễn Văn A", iconNhanVien, JLabel.LEFT);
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

		doanhthu.setFont(itemFont);
		itemDoanhThuNgay.setFont(itemFont);
		itemDoanhThuThang.setFont(itemFont);
		itemDoanhThuNam.setFont(itemFont);
		itemkhachhang.setFont(itemFont);
		
		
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
	

	
	private void loadPhongTheoTang (int tang, JPanel pMainCenter) {
		pMainCenter.removeAll();

		ArrayList<Phong> dsPhongTheoTang = qlDatPhong_dao.getPhongTheoTang(tang);
		for (Phong ph : dsPhongTheoTang) {
			if (ph.getTang()!= tang) continue;
			String tenPhong = "Phòng " + ph.getSoPhong();
			String trangThai = ph.getTrangThai();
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
			}else if (trangThai.equalsIgnoreCase("Đang sử dụng")) {
				btnRoom.setIcon(ICON_DANG_SU_DUNG);
			}else if (trangThai.equalsIgnoreCase("Chờ dọn dẹp")) {
				btnRoom.setIcon(ICON_CHO_DON_DEP);
			}else if (trangThai.equalsIgnoreCase("Bảo trì")) {
				btnRoom.setIcon(ICON_BAO_TRI);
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
	
	private void loadTatCaPhong(JPanel pMainCenter) {
	    pMainCenter.removeAll();
	    pMainCenter.setLayout(new GridLayout(0, 5, 30, 30)); // ⚠️ PHẢI CÓ DÒNG NÀY
	    dsPhong.clear();
	    dsPhong = qlDatPhong_dao.getAllPhongFromDb();
	    for (Integer t : dsTang) {
			for (Phong p : dsPhong) {
				if (p.getTang() != t) continue;
				String tenPhong = "Phòng " + p.getSoPhong();
				String trangThai = p.getTrangThai();
				
				JPanel roomPanel = new JPanel(new BorderLayout());
				roomPanel.setPreferredSize(new Dimension(200,220));
				JLabel lblPhong = new JLabel(tenPhong);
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
					    datPhong.setSize(1400, 1000);
					    datPhong.setLocationRelativeTo(this); 
					   
					    datPhong.setLayout(new BorderLayout());
					    DatePicker datePickerCheckIn = new DatePicker();
					    TimePicker timePickerCheckIn = new TimePicker();

					    DatePicker datePickerCheckOut = new DatePicker();
					    TimePicker timePickerCheckOut = new TimePicker();

					    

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
					    
					    Box b1,b2,b3,b4,b5;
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
					    JTextField txtTen;
					    JComboBox<String> cmbGioiTinh;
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
					    JTextField txtSoCCCD, txtQueQuan;
					    JComboBox<String> cmbQueQuan;
					    boxThongTinKH.add(b3 = Box.createHorizontalBox());
					    b3.add(lblSoCCCD = new JLabel("Số CCCD: "));
					    b3.add(Box.createHorizontalStrut(10));
					    b3.add(txtSoCCCD = new JTextField());
					    txtSoCCCD.setPreferredSize(textField);
					    txtSoCCCD.setMaximumSize(textField);
					    txtSoCCCD.setMinimumSize(textField);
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
					    	    "TP Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", "Vĩnh Long", "Vĩnh Phúc", "Yên Bái"
					    	};
					    b3.add(cmbQueQuan = new JComboBox<String>(tinhThanh));
					    cmbQueQuan.setPreferredSize(cmb);
					    cmbQueQuan.setMaximumSize(cmb);
					    cmbQueQuan.setMinimumSize(cmb);
					    b3.setAlignmentX(Component.LEFT_ALIGNMENT);
					    b3.setAlignmentY(Component.TOP_ALIGNMENT);
					    
					    boxThongTinKH.add(Box.createVerticalStrut(10));
					    
					    JLabel lblNgaySinh, lblQuocTich;
					    JComboBox<String> cmbQuocTich;
					    DatePicker datePickerNgaySinh  = new DatePicker();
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
					    JTextField txtDiaChi, txtEmail;
					    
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
					    
					    
					   
					    Box thongTinPhongThem = Box.createVerticalBox();
					    thongTinPhongThem.setPreferredSize(new Dimension(500, 300)); 
					    thongTinPhongThem.setMaximumSize(new Dimension(500, 300));

					    Box b6,b7,b8;
					   
					    thongTinPhongThem.setBorder(BorderFactory.createTitledBorder(vien,"Thêm phòng thuê khác"));
					    thongTinPhongThem.add(Box.createVerticalStrut(40));
					    
					    
					    thongTinPhongThem.add(b6 = Box.createHorizontalBox());
					    JLabel lblTang;
					 
					    JComboBox cmbTang = new JComboBox<>();
					    
					   
					    
					    cmbTang.addItem("");
					    for (Integer tang : dsTang) {
					    	cmbTang.addItem("Tầng "+tang);
					    }
					    
					   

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
					  
					    b7.add(scrPhongThem);
					 
					    pTTDat.add(thongTinPhongThem,BorderLayout.EAST);
					    
					    cmbTang.addActionListener(a->{
					    	String selectedItem = (String) cmbTang.getSelectedItem();
					    	if (selectedItem.equals("")) {
					    		mdlPhongThem.setRowCount(0);
					    	}else {
					    		int tangChon = Integer.parseInt(selectedItem.replace("Tầng ", ""));
					    		ArrayList<Phong> dsPhongTrong = qlDatPhong_dao.getPhongTrongTheoTang(tangChon);
					    		mdlPhongThem.setRowCount(0);
					    		for (Phong ph : dsPhongTrong) {
					    			DecimalFormat df = new DecimalFormat("#,###");
					    			String giaFormatted = df.format(ph.getGiaPhong()) + " VNĐ";
					    			Object[] row = {ph.getMaPhong(),ph.getSoPhong(),ph.getLoaiPhong(),giaFormatted};
					    			mdlPhongThem.addRow(row);
					    		}
					    		
					    		
					    	}
					    });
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
					     			  
					    String[] column = {"Mã phòng", "Tên phòng","Loại Phòng","Tầng","Giá"};
					    mdlPhongChon = new DefaultTableModel(column,0);
					    JScrollPane scrPhongChon = new JScrollPane(tblPhongChon);
					  
					    scrPhongChon.setViewportView(tblPhongChon = new JTable(mdlPhongChon));
					    tblPhongChon.setPreferredScrollableViewportSize(new Dimension(300, 500));
					    tblPhongChon.setFillsViewportHeight(true);
					    chiTietPhong.add(b9 = Box.createHorizontalBox());
					    b9.add(scrPhongChon);
					    
					    DecimalFormat df = new DecimalFormat("#,###");
					    String giaFormatted = df.format(p.getGiaPhong()) + " VNĐ";

					    // Tạo dòng dữ liệu
					    Object[] row = {
					        p.getMaPhong(),
					        "Phòng " + p.getSoPhong(),
					        p.getLoaiPhong(),
					        p.getTang(),
					        giaFormatted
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
					    
					  
					   btnThem.addActionListener(a->{
					    	int dongChon = tblPhongThem.getSelectedRow();
					    	if (dongChon != -1) {
					    		String maphong = (String) tblPhongThem.getValueAt(dongChon, 0);
					    		String tenphong = (String) tblPhongThem.getValueAt(dongChon, 1);
					    		String loaiphong = (String) tblPhongThem.getValueAt(dongChon, 2);
					    		String tang = (String)cmbTang.getSelectedItem();					   					    		
					    	        String gia       = (String) tblPhongThem.getValueAt(dongChon, 3);

					    	Object[] thongTinChon = {maphong,"Phòng "+tenphong,loaiphong,tang.replaceAll("Tầng ", ""),gia};
					    	mdlPhongChon.addRow(thongTinChon);
					    	mdlPhongThem.removeRow(dongChon);
					    	cmbPhongChonDichVu.addItem("Phòng "+ tenphong);
					    	int soluongphongdat = mdlPhongChon.getRowCount();
					    	lblSo.setText(String.valueOf(soluongphongdat));
					    	
					    	}else {
					    		JOptionPane.showMessageDialog(null,"Vui lòng chọn phòng cần thêm");
					    	}
				    });
					   
					   // Các dịch vụ
					   JPanel pFooter = new JPanel(new BorderLayout());
					   
					   Box bangDichVu = Box.createVerticalBox();
					   Box b11;
					   bangDichVu.add(b11 = Box.createHorizontalBox());
					   bangDichVu.setBorder(BorderFactory.createTitledBorder(vien,"Thông tin dịch vụ của phòng"));
					   bangDichVu.add(b11 = Box.createHorizontalBox());
					   DefaultTableModel mdlDichVu;
					   JTable tblDichVu = new JTable();
					   String[] colDichVu = {"Số phòng","Tầng","Tên dịch vụ","Loại dịch vụ","Đơn vị tính","Giá"};
					   mdlDichVu = new DefaultTableModel(colDichVu,0 );
					   JScrollPane scrDichVu = new JScrollPane(tblDichVu);
					   scrDichVu.setViewportView(tblDichVu = new JTable(mdlDichVu));
					   tblDichVu.setPreferredScrollableViewportSize(new Dimension(300,300));
					   b11.add(scrDichVu);
					   pFooter.add(bangDichVu,BorderLayout.CENTER);
					  
					   Box chonDichVu = Box.createVerticalBox();
					   JLabel lblChonDichVu, lblPhongChonDichVu, lblLoaiDichVu;
					   JComboBox cmbChonDichVu,cmbLoaiDichVu;
					  
					   chonDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Chọn dịch vụ"));
					   chonDichVu.setPreferredSize(new Dimension(600,100));
					   chonDichVu.setMaximumSize(new Dimension(600,100));
					   chonDichVu.setMinimumSize(new Dimension(600,100));
					   Box b12,b13,b14,b15;
					 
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
					  
					   b13.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b13.setAlignmentY(Component.TOP_ALIGNMENT);
					   
					   
					   chonDichVu.add(b14 = Box.createHorizontalBox());
					
					   b14.add(lblChonDichVu = new JLabel("Chọn dịch vụ:"));
					   b14.add(Box.createHorizontalStrut(5));
					   b14.add(cmbChonDichVu = new JComboBox<String>());
					   cmbChonDichVu.setPreferredSize(cmb);
					   cmbChonDichVu.setMaximumSize(cmb);
					   cmbChonDichVu.setMinimumSize(cmb);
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
					  
					   chonDichVu.add(b15 = Box.createHorizontalBox());
					   JButton btnThemDichVu = new JButton("Thêm dịch vụ");
					   btnThemDichVu.setForeground(Color.WHITE);
					   btnThemDichVu.setBackground(new Color(82, 52, 102));
					   b15.add(btnThemDichVu);
					   b15.setAlignmentX(Component.LEFT_ALIGNMENT);
					   b15.setAlignmentY(Component.TOP_ALIGNMENT);
					   
					   pFooter.add(chonDichVu, BorderLayout.EAST);					   
					    datPhong.add(pTTDat, BorderLayout.NORTH);
					    datPhong.add(chiTietPhong,BorderLayout.CENTER);
					    datPhong.add(pFooter,BorderLayout.SOUTH);
					   
					 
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
				}else if (trangThai.equalsIgnoreCase("Đang sử dụng")) {
					btnRoom.setIcon(ICON_DANG_SU_DUNG);
					
				
				}else if (trangThai.equalsIgnoreCase("Chờ dọn dẹp")) {
					btnRoom.setIcon(ICON_CHO_DON_DEP);
					
				}else if (trangThai.equalsIgnoreCase("Bảo trì")) {
					btnRoom.setIcon(ICON_BAO_TRI);
					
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
