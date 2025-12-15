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
import java.text.NumberFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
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
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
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
import entity.DichVu;
import entity.HoaDon;
import entity.KhachHang;
import entity.NhanVien;
import entity.PhieuDatPhong;
import entity.Phong;
import entity.TrangThaiPhieuDat;

import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.TimePicker;
import com.github.lgooddatepicker.components.TimePickerSettings;
import com.github.lgooddatepicker.optionalusertools.DateVetoPolicy;
import com.github.lgooddatepicker.optionalusertools.TimeVetoPolicy;

public class quanLyDatPhong extends JPanel implements ActionListener, MouseListener {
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
//	private QuanLyPhong_DAO qlPhong_dao;
	private DichVu_DAO dv_dao;
	private ArrayList<Phong> dsPhong;
	private ArrayList<Integer> dsTang;
	private final ImageIcon ICON_SAN_SANG;
	private final ImageIcon ICON_DANG_SU_DUNG;
	private final ImageIcon ICON_CHO_DON_DEP;

	private final ImageIcon ICON_DAT_TRUOC;

	private JLabel lblNgayHienTai, lblRed, lblGreen,lblBlue;
	private JLabel lblThoiGianHienTai;
	private DefaultTableModel mdlPhongThem;
	private DefaultTableModel mdlPhongChon;
	private DefaultTableModel mdlDichVu;
	private JTable tblPhongChon;
	private JTable tblPhongThem;
	private JTable tblDichVu;
	private JTextField txtTen, txtSoCCCD, txtDiaChi, txtEmail, txtSoDienThoai, txtMess;
	private JComboBox cmbGioiTinh, cmbQuocTich, cmbQueQuan, cmbTang;
	private DatePicker datePickerNgaySinh, datePickerCheckIn, datePickerCheckOut, datePickerFrom, datePickerTo;
	private TimePicker timePickerCheckIn, timePickerCheckOut, timePickerFrom, timePickerTo;
	private JButton btnPhongTrong;

	private JPanel pMain,pLegend, pMainCenter;
	private JDialog thongTinDatPhong;

	public quanLyDatPhong() {

		dsPhong = new ArrayList<Phong>();
		dsTang = new ArrayList<Integer>();
		ICON_SAN_SANG = loadIcon("/icon/PhongTrong.png");
		ICON_DANG_SU_DUNG = loadIcon("/icon/PhongDat.png");
		ICON_CHO_DON_DEP = loadIcon("/icon/PhongChuaDon.png");
		ICON_DAT_TRUOC = loadIcon("/icon/PhongDatTruoc.png");
		// Ket noi DB

		ConnectDB.getInstance().connect(); // mở kết nối
		qlDatPhong_dao = new QuanLyDatPhong_DAO();
		qlKhachHang_dao = new QuanLyKhachHang_DAO();
		qlNhanVien_dao = new QuanLyNhanVien_DAO();
//		qlPhong_dao = new QuanLyPhong_DAO();
		dv_dao = new DichVu_DAO();

		// Trang chính
		JPanel pNor = new JPanel();
		JLabel lblTitle = new JLabel("QUẢN LÝ ĐẶT PHÒNG KHÁCH SẠN MINH TÂM MASSAGE");
		lblTitle.setFont(new Font("Arial", Font.BOLD, 25));
		pNor.setBackground(new Color(82, 181, 235));
		pNor.add(lblTitle);

		 pMain = new JPanel(new BorderLayout());
		// BÊN TRÊN TRÁI
		// Panel top chứa cả 2 bên
		JPanel pMainTop = new JPanel(new BorderLayout());
		pMainTop.setOpaque(false);

		// ===== BÊN TRÁI =====
		JPanel pMainTopLeft = new JPanel(new FlowLayout(FlowLayout.LEFT));
		dsTang = qlDatPhong_dao.getAllTangFromDb();
		JLabel lblTang = new JLabel("Danh sách các tầng: ");
		 cmbTang = new JComboBox<>();

		cmbTang.addItem("Tất cả");
		for (Integer tang : dsTang) {
			cmbTang.addItem("Tầng " + tang);
		}
		cmbTang.setBackground(Color.WHITE);
		cmbTang.setFont(new Font("Arial", Font.PLAIN, 20));
		lblTang.setFont(new Font("Arial", Font.PLAIN, 20));
		cmbTang.setPreferredSize(new Dimension(200, 35));

		
		

	

		
		pMainTopLeft.add(lblTang);
		pMainTopLeft.add(cmbTang);
		pMainTopLeft.setOpaque(false);

//		// ===== BÊN GIỮA =====
//		JPanel pMainTopMid = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
//		pMainTopMid.setOpaque(false);
//
//		// Label tiêu đề
//		JLabel lblLoaiPhong = new JLabel("Loại phòng:");
//		lblLoaiPhong.setFont(new Font("Arial", Font.BOLD, 20));
//		pMainTopMid.add(lblLoaiPhong);
//
//		// Tạo các checkbox
//		Font fontCheck = new Font("Arial", Font.BOLD, 16);
//		JCheckBox cbStandard = new JCheckBox("Standard");
//		JCheckBox cbDeluxe = new JCheckBox("Deluxe");
//		JCheckBox cbSuite = new JCheckBox("Suite");
//		cbStandard.setOpaque(false);
//		cbDeluxe.setOpaque(false);
//		cbSuite.setOpaque(false);
//		cbStandard.setFont(fontCheck);
//		cbDeluxe.setFont(fontCheck);
//		cbSuite.setFont(fontCheck);
//
//		// Thêm vào panel chính
//		pMainTopMid.add(cbStandard);
//		pMainTopMid.add(cbDeluxe);
//		pMainTopMid.add(cbSuite);

		// ===== BÊN PHẢI =====
		JPanel pMainTopRight = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		
		
		ImageIcon iconLamMoi = new ImageIcon(getClass().getResource("/icon/icon-fresh.png"));

	
		JButton btnLamMoi = new JButton("Làm mới",iconLamMoi);
		btnLamMoi.setFont(new Font("Arial", Font.PLAIN, 18));
		btnLamMoi.setBackground(new Color(200, 230, 255));
		
		Image img = iconLamMoi.getImage();
		Image newImg = img.getScaledInstance(20, 20, Image.SCALE_SMOOTH);
	

		pMainTopRight.add(btnLamMoi);
		
		pMainTopRight.setOpaque(false);

		// Add vào pMainTop
		pMainTop.add(pMainTopLeft, BorderLayout.WEST);
//		pMainTop.add(pMainTopMid, BorderLayout.CENTER);
		pMainTop.add(pMainTopRight, BorderLayout.EAST);

		// Add vào pMain (CENTER)
		pMain.add(pMainTop, BorderLayout.NORTH);

		// ===== PANEL CHÚ THÍCH =====
		 pLegend = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
		pLegend.setOpaque(false);

		// Ô màu đỏ + chữ "Đã đặt"
		JLabel redBox = new JLabel();
		redBox.setPreferredSize(new Dimension(20, 20));
		redBox.setOpaque(true);
		redBox.setBackground(Color.RED);
		 lblRed = new JLabel("Đã đặt");
		pLegend.add(redBox);
		pLegend.add(lblRed);

	

		// Ô màu xanh lá + chữ "Sẵn sàng nhận khách"
		JLabel greenBox = new JLabel();
		greenBox.setPreferredSize(new Dimension(20, 20));
		greenBox.setOpaque(true);
		greenBox.setBackground(Color.GREEN);
		 lblGreen = new JLabel("Sẵn sàng nhận khách");
		pLegend.add(greenBox);
		pLegend.add(lblGreen);

		// Ô màu xanh + chữ "Đang đặt trước"
		JLabel blueBox = new JLabel();
		blueBox.setPreferredSize(new Dimension(20, 20));
		blueBox.setOpaque(true);
		blueBox.setBackground(new Color(20, 69, 97));
		 lblBlue = new JLabel("Đang đặt trước");
		pLegend.add(blueBox);
		pLegend.add(lblBlue);
		
		


		// Add vào dưới cùng
		pMain.add(pLegend, BorderLayout.SOUTH);

		// Panel chứa danh sách phòngs
		JPanel pMainMid = new JPanel(new BorderLayout());

		JPanel pMainLeft = new JPanel();
		pMainMid.setOpaque(false);

		 btnPhongTrong = new JButton("Hiển thị phòng trống");
//		JButton btnPhongDat = new JButton("Hiển thị phòng đang sử dụng");
//		btnPhongDat.setFont(new Font("Arial", Font.BOLD, 16));
		btnPhongTrong.setFont(new Font("Arial", Font.BOLD, 16));
		Dimension btnSize = new Dimension(270, 40);
//		btnPhongDat.setBackground(new Color(99, 58, 76));
//		btnPhongDat.setForeground(Color.WHITE);
		btnPhongTrong.setBackground(new Color(99, 58, 76));
		btnPhongTrong.setForeground(Color.WHITE);

//		btnPhongDat.setPreferredSize(btnSize);
		btnPhongTrong.setPreferredSize(btnSize);

		pMainLeft.setPreferredSize(new Dimension(300, 150));
		pMainLeft.setBackground(new Color(255, 255, 204));

//		pMainLeft.add(btnPhongDat);
		pMainLeft.add(btnPhongTrong);

		JLabel lblThoiGian;
		lblThoiGian = new JLabel("Ngày giờ hiện tại: ");
		lblThoiGian.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));
		lblThoiGian.setFont(new Font("Arial", Font.BOLD, 16));
		lblThoiGian.setForeground(Color.BLACK);
		
	



		pMainLeft.add(lblThoiGian);

		lblNgayHienTai = new JLabel();
		lblNgayHienTai.setFont(new Font("Arial", Font.BOLD, 25));
		lblNgayHienTai.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));
		lblThoiGianHienTai = new JLabel();
		lblThoiGianHienTai.setFont(new Font("Arial", Font.BOLD, 50));
		clock();

		pMainLeft.add(lblNgayHienTai);
		pMainLeft.add(lblThoiGianHienTai);
		
		

		// Gán mặc định: từ hôm nay giờ hiện tại → đến hôm sau 23:59
		LocalDate today = LocalDate.now();
		LocalTime now = LocalTime.now();
		datePickerFrom = new DatePicker();
		timePickerFrom = new TimePicker();
		datePickerTo = new DatePicker();
		timePickerTo = new TimePicker();
		
		datePickerFrom.setDate(today);
		timePickerFrom.setTime(now);

		datePickerTo.setDate(today.plusDays(1));
		timePickerTo.setTime(LocalTime.of(23, 59));
		
		LocalDateTime from = LocalDateTime.of(datePickerFrom.getDate(),timePickerFrom.getTime());
		LocalDateTime to = LocalDateTime.of(datePickerTo.getDate(),timePickerTo.getTime());
		
		
			
		

		// Tạo panel chứa bộ chọn thời gian
		JPanel timeFilterPanel = new JPanel(new GridLayout(4, 2, 5, 5));
		timeFilterPanel.setBorder(BorderFactory.createTitledBorder("Chọn khoảng thời gian"));
		timeFilterPanel.setBackground(new Color(255, 255, 204));

		timeFilterPanel.add(new JLabel("Từ ngày:"));
		timeFilterPanel.add(datePickerFrom);
		timeFilterPanel.add(new JLabel("Từ giờ:"));
		timeFilterPanel.add(timePickerFrom);
		timeFilterPanel.add(new JLabel("Đến ngày:"));
		timeFilterPanel.add(datePickerTo);
		timeFilterPanel.add(new JLabel("Đến giờ:"));
		timeFilterPanel.add(timePickerTo);

		// Thêm vào pMainLeft
		pMainLeft.add(timeFilterPanel);
		
	

		
		pMainLeft.add(timeFilterPanel);
		

		


		// PMain

//		dsPhong = qlDatPhong_dao.getPhongTheoKhoang(from,to);
		 pMainCenter = new JPanel(new GridLayout(0, 5, 30, 30));
		pMainCenter.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

//		// Set preferred size để kích hoạt scroll: Chiều rộng = 5 cột * (200px phòng +
//		// 30px gap), chiều cao = số hàng * (220px + gap)
//		int roomWidth = 200 + 30; // Ước lượng width mỗi phòng + gap
//		int roomHeight = 220 + 30; // Ước lượng height mỗi phòng + gap
//		int numRows = (int) Math.ceil((double) dsPhong.size() / 5); // Số hàng (làm tròn lên)
//		pMainCenter.setPreferredSize(new Dimension(5 * roomWidth, numRows * roomHeight));

		// Hiển thị tất cả các phòng lên
//		loadTatCaPhong(pMainCenter,from,to); // Giả sử hàm này có removeAll() + add roomPanels + revalidate/repaint
		loadPhong(pMainCenter, from, to, null);
		
		

		JScrollPane scp = new JScrollPane(pMainCenter);
		scp.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		scp.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		// Set viewport size cố định để test (tùy chỉnh theo màn hình)
		scp.setPreferredSize(new Dimension(1220, 700)); // Ví dụ: rộng 900px, cao 500px

//		cmbTang.addActionListener(e -> {
//			String selectedItem = (String) cmbTang.getSelectedItem();
//			if (selectedItem.equalsIgnoreCase("Tất cả")) {
//				loadTatCaPhong(pMainCenter,from,to);
//			} else {
//				int soTang = Integer.parseInt(selectedItem.replace("Tầng ", ""));
//				loadPhongTheoTang(soTang, pMainCenter);
//			}
//			// Update UI sau khi load
//			pMainCenter.revalidate();
//			pMainCenter.repaint();
//			scp.revalidate(); // Buộc scroll update
//		});
		
		cmbTang.addActionListener(e -> {
		    String selectedItem = (String) cmbTang.getSelectedItem();

		    LocalDateTime f = LocalDateTime.of(datePickerFrom.getDate(), timePickerFrom.getTime());
		    LocalDateTime t   = LocalDateTime.of(datePickerTo.getDate(), timePickerTo.getTime());

		    if (selectedItem.equalsIgnoreCase("Tất cả")) {
		        loadPhong(pMainCenter, f, t, null);
		    } else {
		        int soTang = Integer.parseInt(selectedItem.replace("Tầng ", ""));
		        loadPhong(pMainCenter, f, t, soTang); 
		    }

		    // Update UI sau khi load
		    pMainCenter.revalidate();
		    pMainCenter.repaint();
		    scp.revalidate(); // Buộc scroll update
		});

		
//		btnLamMoi.addActionListener(e -> {
//			if (cmbTang.getSelectedItem().toString().equalsIgnoreCase("Tất cả")) {
//				loadTatCaPhong(pMainCenter, LocalDateTime.of(datePickerFrom.getDate(), timePickerFrom.getTime()),
//						LocalDateTime.of(datePickerTo.getDate(), timePickerTo.getTime()));
//			} else {
//				int soTang = Integer.parseInt(cmbTang.getSelectedItem().toString().replace("Tầng ", ""));
//				loadPhongTheoTang(soTang, pMainCenter);
//			}
//		});
		
		btnLamMoi.addActionListener(e -> {
		    String selectedItem = (String) cmbTang.getSelectedItem();

		    LocalDateTime f = LocalDateTime.of(datePickerFrom.getDate(), timePickerFrom.getTime());
		    LocalDateTime t   = LocalDateTime.of(datePickerTo.getDate(), timePickerTo.getTime());

		    if (selectedItem.equalsIgnoreCase("Tất cả")) {
		        loadPhong(pMainCenter, f, t, null);
		    } else {
		        int soTang = Integer.parseInt(selectedItem.replace("Tầng ", ""));
		        loadPhong(pMainCenter, f, t, soTang);
		    }

		    pMainCenter.revalidate();
		    pMainCenter.repaint();
		    scp.revalidate();
		});


		pMainMid.add(scp, BorderLayout.CENTER);
		pMainMid.add(pMainLeft, BorderLayout.WEST);

		pMain.add(pMainMid);

		pMain.setBackground(new Color(240, 240, 194));

		add(pNor, BorderLayout.NORTH);
		add(pMain, BorderLayout.CENTER);
		pMain.setPreferredSize(new Dimension(1900, 1030));

		// Buộc update toàn bộ UI sau khi add
		revalidate();
		repaint();
		
		datePickerFrom.addDateChangeListener(e ->{
			LocalDate fromDate = datePickerFrom.getDate();
			LocalDate toDate = datePickerTo.getDate();
			if (toDate.isBefore(fromDate)) {
				datePickerTo.setDate(fromDate.plusDays(1));
			}
			reloadPhongTheoThoiGian(pMainCenter);
		});
		timePickerFrom.addTimeChangeListener(e -> { 
			reloadPhongTheoThoiGian(pMainCenter);
			
		});
		datePickerTo.addDateChangeListener(e -> {
		    reloadPhongTheoThoiGian(pMainCenter);
		});
		timePickerTo.addTimeChangeListener(e -> reloadPhongTheoThoiGian(pMainCenter));
		datePickerFrom.getSettings().setVetoPolicy(new DateVetoPolicy() {
		    @Override
		    public boolean isDateAllowed(LocalDate date) {
		        // Chỉ cho phép chọn ngày <= hôm nay
		        return !date.isBefore(LocalDate.now());
		    }
		});
		datePickerTo.getSettings().setVetoPolicy(new DateVetoPolicy() {
		    @Override
		    public boolean isDateAllowed(LocalDate date) {
		  
		    	return !date.isBefore(LocalDate.now());
		    }
		});
		timePickerFrom.getSettings().setVetoPolicy(new TimeVetoPolicy() {
		    @Override
		    public boolean isTimeAllowed(LocalTime time) {
		        LocalDate selectedDate = datePickerFrom.getDate();
		        LocalDate today = LocalDate.now();
		        LocalTime nowTime = LocalTime.now();

		       
		        if (selectedDate != null && selectedDate.equals(today)) {
		            return !time.isBefore(nowTime);
		        }

		        // Nếu ngày khác → cho phép tất cả giờ
		        return true;
		    }
		});



		
		btnPhongTrong.addActionListener(this);
	

	}

	
	private void reloadPhongTheoThoiGian(JPanel pMainCenter) {
		LocalDate dateFrom = datePickerFrom.getDate();
		LocalTime timeFrom = timePickerFrom.getTime();
		LocalDate dateTo   = datePickerTo.getDate();
		LocalTime timeTo   = timePickerTo.getTime();

		if (dateFrom == null || timeFrom == null || dateTo == null || timeTo == null) {
		    return;
		}

		LocalDateTime from = LocalDateTime.of(dateFrom, timeFrom);
		LocalDateTime to   = LocalDateTime.of(dateTo, timeTo);

		String selectedItem = (String) cmbTang.getSelectedItem();
	
		    if (selectedItem.equalsIgnoreCase("Tất cả")) {
		     
		        loadPhong(pMainCenter, from, to,null);
		    } else  {
		 
		        int tangChon = Integer.parseInt(selectedItem.replace("Tầng ", ""));
		        loadPhong(pMainCenter,from,to,tangChon);
		    }
		

	    revalidate();
	    repaint();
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
					for (;;) {
						Calendar calendar = new GregorianCalendar();
						int day = calendar.get(calendar.DAY_OF_MONTH);
						int month = calendar.get(calendar.MONTH) + 1;
						int year = calendar.get(calendar.YEAR);

						int hour = calendar.get(calendar.HOUR_OF_DAY);
						int minute = calendar.get(calendar.MINUTE);
						int second = calendar.get(calendar.SECOND);

						String gio = String.format("%02d:%02d:%02d", hour, minute, second);

						lblNgayHienTai.setText(day + "/" + month + "/" + year + "");
						lblThoiGianHienTai.setText(gio);
						sleep(1000);
					}
				} catch (InterruptedException e) {
					e.printStackTrace();
				}

			}
		};

		clock.start();
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			JFrame frame = new JFrame("Quản Lý Đặt Phòng");
			frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
			frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Maximize full screen (hoặc setSize(1400, 900))
			frame.setLocationRelativeTo(null);
			quanLyDatPhong panel = new quanLyDatPhong();
			frame.add(panel);
			frame.pack(); // Tự fit theo preferred size
			frame.setVisible(true);
		});
	}

	

	private ImageIcon resizeIcon(ImageIcon originalIcon, int width, int height) {
		if (originalIcon == null)
			return null;
		Image img = originalIcon.getImage();
		Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
		return new ImageIcon(newImg);
	}

	// ---------------------------------- HÀM LOAD PHÒNG

	
	private void loadPhong(JPanel pMainCenter, LocalDateTime from, LocalDateTime to, Integer tang) {
		 pMainCenter.removeAll();
		 
		 if (tang == null) {
		        int dangSuDung = qlDatPhong_dao.countPhongDangSuDung(from, to);
		        int datTruoc   = qlDatPhong_dao.countPhongDatTruoc(from, to);
		        int sanSang    = qlDatPhong_dao.countPhongSanSang(from, to);

		        lblRed.setText("Đang sử dụng (" + dangSuDung + " phòng)");
		        lblBlue.setText("Đặt trước (" + datTruoc + " phòng)");
		        lblGreen.setText("Sẵn sàng (" + sanSang + " phòng)");
		        pLegend.revalidate();
		        pLegend.repaint();
		    }
		 ArrayList<Phong> dsPhong;
		    if (tang == null) {
		        dsPhong = qlDatPhong_dao.getAllPhongFromDb();
		    } else {
		        dsPhong = qlDatPhong_dao.getPhongTheoTang(tang);
		        
		    }
		    System.out.println("Số phòng lấy được: " + dsPhong.size());

		    for (Phong p : dsPhong) {
//				if (p.getTang() != t)
//					continue;
				String tenPhong = "Phòng " + p.getSoPhong();
				String trangThai = qlDatPhong_dao.getTrangThaiPhongTheoKhoang(from,to, p.getMaPhong());

				JPanel roomPanel = new JPanel(new BorderLayout());
				roomPanel.setPreferredSize(new Dimension(200, 220));
				JLabel lblPhong = new JLabel(tenPhong);
				JButton btnRoom = new JButton();
				btnRoom.setPreferredSize(new Dimension(200, 200));
				btnRoom.setOpaque(false);
				btnRoom.setContentAreaFilled(false);
				btnRoom.setBorderPainted(false);
				btnRoom.setBorder(BorderFactory.createLineBorder(Color.BLACK));

				// --------------------------------------------------- Xử lí cho các phòng đang
				// sẵn sàng đón khách -----------------------------------//
				if (trangThai.equalsIgnoreCase("Sẵn sàng")) {
					btnRoom.setIcon(ICON_SAN_SANG);
					btnRoom.addActionListener(e -> {
						JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(quanLyDatPhong.this);
						JDialog datPhong = new JDialog(parentFrame, "Đặt phòng", true);
						datPhong.getContentPane().setBackground(new Color(224, 224, 224));
						datPhong.setSize(1400, 950);
						datPhong.setLocationRelativeTo(this);

						datPhong.setLayout(new BorderLayout());
						
						
						datePickerCheckIn = new DatePicker();
						timePickerCheckIn = new TimePicker();

						datePickerCheckOut = new DatePicker();
						timePickerCheckOut = new TimePicker();
						datePickerCheckIn.setDate(datePickerFrom.getDate());
						timePickerCheckIn.setTime(LocalTime.now());
						datePickerCheckOut.setDate(datePickerTo.getDate());
					
						timePickerCheckOut.setTime(LocalTime.of(12, 0));
						LocalDateTime checkIn = LocalDateTime.of(datePickerCheckIn.getDate(), timePickerCheckIn.getTime());
						LocalDateTime checkOut = LocalDateTime.of(datePickerCheckOut.getDate(), timePickerCheckOut.getTime());
						// Cố định giờ check-out là 12:00 trưa
					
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
						
						datePickerCheckIn.getSettings().setVetoPolicy(new DateVetoPolicy() {
						    @Override
						    public boolean isDateAllowed(LocalDate date) {
						        // Chỉ cho phép chọn ngày <= hôm nay
						        return !date.isBefore(LocalDate.now());
						    }
						});
						datePickerCheckOut.getSettings().setVetoPolicy(new DateVetoPolicy() {
						    @Override
						    public boolean isDateAllowed(LocalDate date) {
						        LocalDate today = LocalDate.now();
						        LocalDate dateFrom = datePickerCheckIn.getDate();
						        LocalTime timeFrom = timePickerCheckIn.getTime();

						        // Không cho chọn ngày quá khứ
						        if (date.isBefore(today)) {
						            return false;
						        }

						        // Nếu chưa chọn check-in thì cho phép
						        if (dateFrom == null || timeFrom == null) {
						            return true;
						        }

						        // Nếu ngày check-out = ngày check-in
						        if (date.equals(dateFrom)) {
						            // Giờ check-out cố định là 12:00
						            LocalTime fixedCheckOut = LocalTime.of(12, 0);
						            // Nếu giờ check-in >= 12:00 → ẩn ngày đó
						            if (!fixedCheckOut.isAfter(timeFrom)) {
						                return false;
						            }
						        }

						        // Các trường hợp còn lại → cho phép
						        return true;
						    }
						});

						timePickerCheckIn.getSettings().setVetoPolicy(new TimeVetoPolicy() {
						    @Override
						    public boolean isTimeAllowed(LocalTime time) {
						        LocalDate selectedDate = datePickerCheckIn.getDate();
						        LocalDate today = LocalDate.now();
						        LocalTime nowTime = LocalTime.now().withSecond(0).withNano(0);

						        // Nếu ngày check-in = hôm nay → chỉ cho phép giờ >= hiện tại
						        if (selectedDate != null && selectedDate.isEqual(today)) {
						            return (time != null) && !time.isBefore(nowTime);
						        }

						        // Nếu ngày khác → cho phép tất cả giờ
						        return true;
						    }
						});


						JPanel pTTDat = new JPanel(new BorderLayout());
						pTTDat.setOpaque(false);
					

						Box boxThongTinKH = Box.createVerticalBox();

						Border vien = BorderFactory.createLineBorder(Color.BLACK);
						boxThongTinKH
								.setBorder(BorderFactory.createTitledBorder(vien, "Chi tiết thông tin khách hàng"));

						pTTDat.add(boxThongTinKH, BorderLayout.CENTER);

						// Tiêu đề
						JLabel lblTitle = new JLabel("TẠO THÔNG TIN ĐẶT PHÒNG - " + tenPhong, SwingConstants.LEFT);
						lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
						lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
						lblTitle.setForeground(Color.RED);
						pTTDat.add(lblTitle, BorderLayout.NORTH);

						Box b1, b2, b3, b4, b5, bMess;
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

						String[] gt = { "Nam", "Nữ" };
						Dimension textField = new Dimension(300, 30);
						Dimension cmb = new Dimension(200, 30);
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
								"Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", "Vĩnh Long", "Vĩnh Phúc", "Yên Bái", "Khác"
						};
						b3.add(cmbQueQuan = new JComboBox<String>(tinhThanh));
						cmbQueQuan.setPreferredSize(cmb);
						cmbQueQuan.setMaximumSize(cmb);
						cmbQueQuan.setMinimumSize(cmb);
						b3.setAlignmentX(Component.LEFT_ALIGNMENT);
						b3.setAlignmentY(Component.TOP_ALIGNMENT);

						boxThongTinKH.add(Box.createVerticalStrut(10));

						JLabel lblNgaySinh, lblQuocTich;

						datePickerNgaySinh = new DatePicker();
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
								"Khác" };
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

						// Chỉnh label đều bên trái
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

						// Chỉnh label đều bên phải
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

						Box b6, b7, b8;

						thongTinPhongThem.setBorder(BorderFactory.createTitledBorder(vien, "Thêm phòng thuê khác"));
						thongTinPhongThem.add(Box.createVerticalStrut(10));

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
						
						

						Box bFilterFrom = Box.createHorizontalBox();
						DatePicker dateFilterFrom = new DatePicker();
						dateFilterFrom.setDate(datePickerCheckIn.getDate());
						TimePicker timeFilterFrom = new TimePicker();
						timeFilterFrom.setTime(timePickerCheckIn.getTime());
						LocalDateTime timeFrom = LocalDateTime.of(dateFilterFrom.getDate(), timeFilterFrom.getTime());

						bFilterFrom.add(new JLabel("Từ ngày: "));
						bFilterFrom.add(dateFilterFrom);
						bFilterFrom.add(Box.createHorizontalStrut(5));
						bFilterFrom.add(new JLabel("Từ giờ: "));
						bFilterFrom.add(timeFilterFrom);

						Box bFilterTo = Box.createHorizontalBox();
						DatePicker dateFilterTo = new DatePicker();
						dateFilterTo.setDate(datePickerCheckOut.getDate());
						TimePicker timeFilterTo = new TimePicker();
						timeFilterTo.setTime(timePickerCheckOut.getTime());
						timeFilterTo.setEnabled(false);
						LocalDateTime timeTo = LocalDateTime.of(dateFilterTo.getDate(), timePickerTo.getTime());
						
						dateFilterFrom.getSettings().setVetoPolicy(new DateVetoPolicy() {
						    @Override
						    public boolean isDateAllowed(LocalDate date) {
						        // Chỉ cho phép chọn ngày <= hôm nay
						        return !date.isBefore(LocalDate.now());
						    }
						});
						dateFilterTo.getSettings().setVetoPolicy(new DateVetoPolicy() {
						    @Override
						    public boolean isDateAllowed(LocalDate date) {
						        // Chỉ cho phép chọn ngày <= hôm nay
						    	return !date.isBefore(LocalDate.now());
						    }
						});

						bFilterTo.add(new JLabel("Đến ngày: "));
						bFilterTo.add(dateFilterTo);
						bFilterTo.add(Box.createHorizontalStrut(5));
						bFilterTo.add(new JLabel("Đến giờ: "));
						bFilterTo.add(timeFilterTo);

						// Thêm vào panel chính
						thongTinPhongThem.add(Box.createVerticalStrut(20));
						thongTinPhongThem.add(bFilterFrom);
						thongTinPhongThem.add(Box.createVerticalStrut(10));
						thongTinPhongThem.add(bFilterTo);
						
						String[] col = { "Mã phòng", "Số phòng", "Loại phòng", "Giá" };
						DefaultTableModel mdlPhongThem = new DefaultTableModel(col, 0);
						tblPhongThem = new JTable();
						JScrollPane scrPhongThem = new JScrollPane(tblPhongThem);
						scrPhongThem.setViewportView(tblPhongThem = new JTable(mdlPhongThem));
						tblPhongThem.setPreferredScrollableViewportSize(new Dimension(450, 200));
						tblPhongThem.setDefaultEditor(Object.class, null);
						tblPhongThem.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

						b7.add(scrPhongThem);

						pTTDat.add(thongTinPhongThem, BorderLayout.EAST);

						b7.setAlignmentX(Component.CENTER_ALIGNMENT);
						b7.setAlignmentY(Component.CENTER_ALIGNMENT);

						thongTinPhongThem.add(Box.createVerticalStrut(3));
						thongTinPhongThem.add(b8 = Box.createHorizontalBox());
						JButton btnThem = new JButton("Thêm phòng");

						b8.add(btnThem);
						// btnThem.setOpaque(false);
						// btnThem.setContentAreaFilled(false);
						// btnThem.setBorderPainted(false);
						btnThem.setBackground(new Color(235, 214, 157));
						b8.setAlignmentX(Component.RIGHT_ALIGNMENT);
						b8.setAlignmentY(Component.BOTTOM_ALIGNMENT);

						// Chi tiet phong them

						JComboBox cmbPhongChonDichVu;

						cmbPhongChonDichVu = new JComboBox<String>();
						cmbPhongChonDichVu.addItem("");

						Box chiTietPhong;
						Box b9, b10;
						chiTietPhong = Box.createVerticalBox();
						chiTietPhong.setPreferredSize(new Dimension(300, 400));
						chiTietPhong.setMaximumSize(new Dimension(300, 400));
						chiTietPhong.setMinimumSize(new Dimension(300, 400));

						chiTietPhong.setBorder(BorderFactory.createTitledBorder(vien, "Thông tin các phòng được chọn"));

						String[] column = { "Mã phòng", "Tên phòng", "Loại Phòng", "Tầng", "Giá", "Ngày check in",
								"Ngày check out","Số ngày ở" };
						mdlPhongChon = new DefaultTableModel(column, 0);

						JScrollPane scrPhongChon = new JScrollPane(tblPhongChon);

						scrPhongChon.setViewportView(tblPhongChon = new JTable(mdlPhongChon));
						tblPhongChon.setPreferredScrollableViewportSize(new Dimension(300, 500));
						tblPhongChon.setFillsViewportHeight(true);
						tblPhongChon.setDefaultEditor(Object.class, null);
						
						chiTietPhong.add(b9 = Box.createHorizontalBox());
						b9.add(scrPhongChon);

						DecimalFormat df = new DecimalFormat("#,###");
						String giaFormatted = df.format(p.getLoaiPhong().getGiaPhong()) + " VNĐ";
						DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
						double soNgayO = Duration.between(checkIn, checkOut).toHours() / 24.0;
						if (soNgayO < 1) {
							soNgayO = 1;
						}
						String hienThiSoNgayO = String.format("%.1f ngày", soNgayO);
						LocalDateTime ngaygiocheckout = LocalDateTime.of(datePickerCheckOut.getDate(),
								timePickerCheckOut.getTime());
							
						// Tạo dòng dữ liệu
						Object[] row = {
								p.getMaPhong(),
								"Phòng " + p.getSoPhong(),
								p.getLoaiPhong().getTenLoaiPhong(),
								p.getTang(),
								giaFormatted,
								dtf.format(checkIn), dtf.format(ngaygiocheckout), hienThiSoNgayO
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
						bangDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Thông tin dịch vụ của phòng"));
						bangDichVu.add(b11 = Box.createHorizontalBox());
						String[] colDichVu = { "Số phòng", "Tầng", "Tên dịch vụ", "Loại dịch vụ", "Số lượng",
								"Đơn vị tính", "Giá", "Thời gian đặt" };
						mdlDichVu = new DefaultTableModel(colDichVu, 0);
						JScrollPane scrDichVu = new JScrollPane(tblDichVu);
						scrDichVu.setViewportView(tblDichVu = new JTable(mdlDichVu));
						tblDichVu.setPreferredScrollableViewportSize(new Dimension(300, 300));
						tblDichVu.setDefaultEditor(Object.class, null);
						b11.add(scrDichVu);
						pFooter.add(bangDichVu, BorderLayout.CENTER);

						Box chonDichVu = Box.createVerticalBox();
						JLabel lblChonDichVu, lblPhongChonDichVu, lblLoaiDichVu;
						JComboBox cmbChonDichVu, cmbLoaiDichVu;

						chonDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Chọn dịch vụ"));
						chonDichVu.setPreferredSize(new Dimension(600, 100));
						chonDichVu.setMaximumSize(new Dimension(600, 100));
						chonDichVu.setMinimumSize(new Dimension(600, 100));
						Box b12, b13, b14, b15, b16;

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
						cmbChonDichVu.setPreferredSize(new Dimension(300, 40));
						cmbChonDichVu.setMaximumSize(new Dimension(300, 40));
						cmbChonDichVu.setMinimumSize(new Dimension(300, 40));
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
						JButton btnDatPhong = new JButton("ĐẶT PHÒNG");
						btnDatPhong.setBackground(new Color(42, 98, 120));
						btnDatPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
						btnDatPhong.setForeground(Color.white);	
						JButton btnDatTruoc = new JButton("ĐẶT TRƯỚC");
						btnDatTruoc.setBackground(new Color(255, 5, 5));
						btnDatTruoc.setFont(new Font("Segoe UI", Font.BOLD, 20));
						btnDatTruoc.setForeground(Color.white);
//						JButton btnHuy = new JButton("HỦY");
//						btnHuy.setBackground(new Color(64, 16, 48));
//						btnHuy.setFont(new Font("Segoe UI", Font.BOLD, 20));
//						btnHuy.setForeground(Color.white);

						nutHoanThanh.add(btnDatPhong);
						nutHoanThanh.add(btnDatTruoc);
//						nutHoanThanh.add(btnHuy);

						pFooter.add(nutHoanThanh, BorderLayout.SOUTH);

						ArrayList<DichVu> dsDv = qlDatPhong_dao.getAllDichVu();
						for (DichVu dsdv : dsDv) {
							cmbChonDichVu.addItem(dsdv.getTenDV());
						}

						chonDichVu.add(b15 = Box.createHorizontalBox());
						JLabel lblsoLuongDV = new JLabel("Số lượng:");
						SpinnerModel spinnerModel = new SpinnerNumberModel(0, 0, 100, 1);
						JSpinner soLuongDVSpinner = new JSpinner(spinnerModel);
						soLuongDVSpinner.setFont(new Font("Segoe UI", Font.BOLD, 15));
						JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) soLuongDVSpinner.getEditor();
						editor.getTextField().setEditable(false);

						b15.add(lblsoLuongDV);
						b15.add(Box.createHorizontalStrut(10));
						b15.add(soLuongDVSpinner);
						soLuongDVSpinner.setPreferredSize(new Dimension(50, 50));
						soLuongDVSpinner.setMaximumSize(new Dimension(50, 50));
						soLuongDVSpinner.setMinimumSize(new Dimension(50, 50));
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
						datPhong.add(chiTietPhong, BorderLayout.CENTER);
						datPhong.add(pFooter, BorderLayout.SOUTH);

						cmbLoaiDichVu.addActionListener(a -> {
							String loaidv = cmbLoaiDichVu.getSelectedItem().toString();
							if (loaidv.equalsIgnoreCase("Tất cả")) {
								cmbChonDichVu.removeAllItems();
								for (DichVu dsdv : dsDv) {
									cmbChonDichVu.addItem(dsdv.getTenDV());
								}
							} else {
								ArrayList<DichVu> dsDvTheoLoai = qlDatPhong_dao.getDichVuTheoLoai(loaidv);
								cmbChonDichVu.removeAllItems();
								for (DichVu dsdvtheoloai : dsDvTheoLoai) {
									cmbChonDichVu.addItem(dsdvtheoloai.getTenDV());
								}
							}
						});

						cmbTang.addItem("");
						for (Integer t : dsTang) {
							cmbTang.addItem("Tầng " + t);
						}

						cmbTang.addActionListener(a -> {
							String selectedItem = (String) cmbTang.getSelectedItem();
							if (selectedItem.equals("")) {
								mdlPhongThem.setRowCount(0);
							} else {
								int tangChon = Integer.parseInt(selectedItem.replace("Tầng ", ""));
								ArrayList<Phong> dsPhongTrong = qlDatPhong_dao.getPhongTrongTheoTang(tangChon,
										p.getMaPhong(), timeFrom, timeTo);
								mdlPhongThem.setRowCount(0);
								for (Phong ph : dsPhongTrong) {
									Object[] dong = { ph.getMaPhong(), ph.getSoPhong(),
											ph.getLoaiPhong().getTenLoaiPhong(), giaFormatted };
									mdlPhongThem.addRow(dong);
								}

							}
						});
						
						// Date From
						dateFilterFrom.addDateChangeListener(a -> {
						    if (dateFilterFrom.getDate() == null || timeFilterFrom.getTime() == null 
						        || dateFilterTo.getDate() == null || timeFilterTo.getTime() == null) {
						        return;
						    }
						    LocalDateTime timefrom = LocalDateTime.of(dateFilterFrom.getDate(), timeFilterFrom.getTime());
						    LocalDateTime timeto   = LocalDateTime.of(dateFilterTo.getDate(), timeFilterTo.getTime());
						    if (timefrom.isAfter(timeto)) {
						        LocalDateTime newTo = timefrom.plusDays(1);
						        dateFilterTo.setDate(newTo.toLocalDate());
						       
						        timeto = newTo;
						    }

						    capNhatBangPhong(cmbTang, mdlPhongThem, p, timefrom, timeto);
						    capNhatGioPhongChonTheoDong(timefrom, timeto);
						  
						});

						// Time From
						timeFilterFrom.addTimeChangeListener(a -> {
						    if (dateFilterFrom.getDate() == null || timeFilterFrom.getTime() == null 
						        || dateFilterTo.getDate() == null || timeFilterTo.getTime() == null) {
						        return;
						    }
						    LocalDateTime timefrom = LocalDateTime.of(dateFilterFrom.getDate(), timeFilterFrom.getTime());
						    LocalDateTime timeto   = LocalDateTime.of(dateFilterTo.getDate(), timeFilterTo.getTime());
						    capNhatBangPhong(cmbTang, mdlPhongThem, p, timefrom, timeto);
						    capNhatGioPhongChonTheoDong(timefrom, timeto);
						   
						});

						// Date To
						dateFilterTo.addDateChangeListener(a -> {
						    if (dateFilterFrom.getDate() == null || timeFilterFrom.getTime() == null 
						        || dateFilterTo.getDate() == null || timeFilterTo.getTime() == null) {
						        return;
						    }
						    LocalDateTime timefrom = LocalDateTime.of(dateFilterFrom.getDate(), timeFilterFrom.getTime());
						    LocalDateTime timeto   = LocalDateTime.of(dateFilterTo.getDate(), timeFilterTo.getTime());
						    capNhatBangPhong(cmbTang, mdlPhongThem, p, timefrom, timeto);
						    capNhatGioPhongChonTheoDong(timefrom, timeto);
						  
						});

						// Time To
						timeFilterTo.addTimeChangeListener(a -> {
						    if (dateFilterFrom.getDate() == null || timeFilterFrom.getTime() == null 
						        || dateFilterTo.getDate() == null || timeFilterTo.getTime() == null) {
						        return;
						    }
						    LocalDateTime timefrom = LocalDateTime.of(dateFilterFrom.getDate(), timeFilterFrom.getTime());
						    LocalDateTime timeto   = LocalDateTime.of(dateFilterTo.getDate(), timeFilterTo.getTime());
						    capNhatBangPhong(cmbTang, mdlPhongThem, p, timefrom, timeto);
						    capNhatGioPhongChonTheoDong(timefrom, timeto);
						   
						});
						
						
						

						btnKiemTra.addActionListener(a -> {
							String soCCCD = txtSoCCCD.getText().trim();
							if (!(soCCCD.length() > 0)) {
								JOptionPane.showMessageDialog(this, "Vui lòng nhập số CCCD của khách hàng để kiểm tra");
								txtSoCCCD.requestFocus();
								return;
							} else if (!(soCCCD.matches("0\\d{11}"))) {
								JOptionPane.showMessageDialog(this, "Số CCCD phải đủ 12 số");
								txtSoCCCD.requestFocus();
								return;
							}
							if (qlKhachHang_dao.kiemTraKhachHangTrongDB(soCCCD)) {
								txtSoCCCD.setEditable(false);
								JOptionPane.showMessageDialog(this, "Khách hàng đã có trong hệ thống");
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

							} else {
								JOptionPane.showMessageDialog(this,
										"Khách hàng chưa có trong hệ thống! Vui lòng nhập thông tin khách hàng");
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

						btnThem.addActionListener(a -> {
						    int[] dongChon = tblPhongThem.getSelectedRows();
						    if (dongChon.length == 0) {
						        JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng cần thêm");
						        return;
						    }

						    LocalDate ngayCheckIn = dateFilterFrom.getDate();
						    LocalTime gioCheckIn = timeFilterFrom.getTime();
						    LocalDate ngayCheckOut = dateFilterTo.getDate();
						    LocalTime gioCheckOut = timeFilterTo.getTime();

						    if (ngayCheckIn == null || gioCheckIn == null || ngayCheckOut == null || gioCheckOut == null) {
						        JOptionPane.showMessageDialog(this, "Vui lòng chọn đầy đủ ngày giờ check-in và check-out");
						        return;
						    }

						    LocalDateTime ngayGioCheckIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);
						    LocalDateTime ngayGioCheckOut = LocalDateTime.of(ngayCheckOut, gioCheckOut);
						    double songayo = Duration.between(ngayGioCheckIn, ngayGioCheckOut).toHours() / 24.0;
							if (songayo < 1) {
								songayo = 1;
							}
						    String hienthiSoNgay = String.format("%.1f ngày", songayo);

						    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
						    String thoiGianCheckIn = ngayGioCheckIn.format(formatter);
						    String thoiGianCheckOut = ngayGioCheckOut.format(formatter);

						    for (int r : dongChon) {
						        String maphong   = (String) tblPhongThem.getValueAt(r, 0);
						        String tenphong  = (String) tblPhongThem.getValueAt(r, 1);
						        String loaiphong = (String) tblPhongThem.getValueAt(r, 2);
						        String t      = (String) cmbTang.getSelectedItem();
						        String gia       = (String) tblPhongThem.getValueAt(r, 3);

						        Object[] thongTinChon = {
						            maphong, "Phòng " + tenphong, loaiphong,
						            t.replaceAll("Tầng ", ""), gia, thoiGianCheckIn, thoiGianCheckOut, hienthiSoNgay
						        };
						        mdlPhongChon.addRow(thongTinChon);
						        cmbPhongChonDichVu.addItem("Phòng " + tenphong);
						    }

						   
						    for (int i = dongChon.length-1; i >= 0; i--) {
						        mdlPhongThem.removeRow(dongChon[i]);
						    }

						    int soluongphongdat = mdlPhongChon.getRowCount();
						    lblSo.setText(String.valueOf(soluongphongdat));
						});


						btnXoaPhong.addActionListener(a -> {
							int dongChon = tblPhongChon.getSelectedRow();
							if (dongChon == -1 || dongChon == 0) {
								return;
							} else {
								String soPhongXoa = tblPhongChon.getValueAt(dongChon, 1).toString();
								mdlPhongChon.removeRow(dongChon);
								int soLuongPhongDat = mdlPhongChon.getRowCount();
								cmbPhongChonDichVu.removeItem(soPhongXoa);
								lblSo.setText(String.valueOf(soLuongPhongDat));

							}
						});

//						btnThemDichVu.addActionListener(a -> {
//							String itemChonPhong = cmbPhongChonDichVu.getSelectedItem().toString();
//							if (itemChonPhong.equalsIgnoreCase("")) {
//								JOptionPane.showMessageDialog(null, "Vui lòng chọn phòng cần thêm dịch vụ");
//								return;
//							}
//							if (datePickerCheckIn.getDate() == null || timePickerCheckIn.getTime() == null) {
//								JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày giờ check-in");
//								return;
//							}
//
//							String loaiChon = cmbLoaiDichVu.getSelectedItem().toString();
//							String tenDVChon = cmbChonDichVu.getSelectedItem().toString();
//
//							ArrayList<DichVu> danhsachDichVu = loaiChon.equalsIgnoreCase("Tất cả")
//									? qlDatPhong_dao.getAllDichVu()
//									: qlDatPhong_dao.getDichVuTheoLoai(loaiChon);
//
//							for (DichVu dsdv : danhsachDichVu) {
//								if (dsdv.getTenDV().equalsIgnoreCase(tenDVChon)) {
//									String soPhong = itemChonPhong.toString().replace("Phòng ", "");
//									int t = qlDatPhong_dao.getTangTheoPhong(soPhong);
//
//									int soLuongDV = Integer.parseInt(soLuongDVSpinner.getValue().toString());
//									if (soLuongDV == 0) {
//										JOptionPane.showMessageDialog(this, "Vui lòng chọn số lượng phù hợp");
//										return;
//									}
//
//									String thoiGianCheckIn = "";
//
//									for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
//										String tenPhongTrongBang = mdlPhongChon.getValueAt(i, 1).toString();
//										if (tenPhongTrongBang.equalsIgnoreCase(itemChonPhong)) {
//											thoiGianCheckIn = mdlPhongChon.getValueAt(i, 5).toString();
//											break;
//										}
//
//									}
//
//									Object[] rowDichVu = {
//											itemChonPhong.toString(),
//											t,
//											dsdv.getTenDV(),
//											dsdv.getLoaiDichVu().getTenLoaiDV(),
//											soLuongDV, dsdv.getDonViTinh().getTenDVT(),
//											df.format(dsdv.getGiaDV()),
//											thoiGianCheckIn
//									};
//
//									mdlDichVu.addRow(rowDichVu);
//									break;
//								}
//							}
//						});
						
						btnThemDichVu.addActionListener(b -> {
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
							DecimalFormat dff = new DecimalFormat("#,###");
							
							

							ArrayList<DichVu> danhsachDichVu = loaiChon.equalsIgnoreCase("Tất cả")
									? qlDatPhong_dao.getAllDichVu()
									: qlDatPhong_dao.getDichVuTheoLoai(loaiChon);

							for (DichVu dsdv : danhsachDichVu) {
								if (dsdv.getTenDV().equalsIgnoreCase(tenDVChon)) {
									String soPhong = itemChonPhong.toString().replace("Phòng ", "");
									int t = qlDatPhong_dao.getTangTheoPhong(soPhong);

									int soLuongDV = Integer.parseInt(soLuongDVSpinner.getValue().toString());
									if (soLuongDV == 0) {
										JOptionPane.showMessageDialog(this, "Vui lòng chọn số lượng phù hợp");
										return;
									}

									String thoiGianCheckIn = "";

									for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
										String tenPhongTrongBang = mdlPhongChon.getValueAt(i, 1).toString();
										if (tenPhongTrongBang.equalsIgnoreCase(itemChonPhong)) {
											thoiGianCheckIn = mdlPhongChon.getValueAt(i, 5).toString();
											break;
										}

									}

									String giaFormat = dff.format(dsdv.getGiaDV()) + " VNĐ";
									Object[] rowDichVu = {
											itemChonPhong.toString(),
											t,
											dsdv.getTenDV(),
											dsdv.getLoaiDichVu().getTenLoaiDV(),
											soLuongDV, dsdv.getDonViTinh().getTenDVT(),
//											df.format(dsdv.getGiaDV()),
											giaFormat,
											thoiGianCheckIn
									};

									mdlDichVu.addRow(rowDichVu);
									break;
								}
							}
						});

//						btnHuy.addActionListener(a -> {
//							datPhong.dispose();
//						});

//						btnDatPhong.addActionListener(a -> {
////							if (!(txtSoCCCD.getText().trim().length() > 0)) {
////								JOptionPane.showMessageDialog(this, "Vui lòng nhập số CCCD của khách hàng để kiểm tra");
////								txtSoCCCD.requestFocus();
////								return;
////							}
////							if (txtSoCCCD.getText().trim().length() > 0 && !txtTen.isEditable()
////									&& !(txtTen.getText().trim().length() > 0)) {
////								JOptionPane.showMessageDialog(this, "Vui lòng kiểm tra khách hàng");
////								txtSoCCCD.requestFocus();
////								return;
////							}
//							
//							if (btnKiemTra.isShowing()) {
//								JOptionPane.showMessageDialog(this,
//										" Vui lòng nhập số CCCD của khách hàng để kiểm tra");
//								return;
//							}
//							
//							
//							if (validData(true)) {
//								try {
//									
//									if (!qlDatPhong_dao.kiemTraKhachHangTrongDB(txtSoCCCD.getText())) {
//										KhachHang kh = revertFromField(true);
////										PhieuDatPhong pd = taoPhieuDat(kh,"TTP002");
////										NhanVien nv = new NhanVien();
////										nv.setMaNV(login.maNhanVien);
////										HoaDon hd = new HoaDon(qlDatPhong_dao.taoMaHoaDon(), nv, kh, pd,
////												LocalDateTime.now(), 0.10, "Chưa thanh toán");
////										
//										if (qlKhachHang_dao.taoKhachHang(kh))
////												&& qlDatPhong_dao.taoPhieuDatPhong(pd)
////												&& qlDatPhong_dao.taoHoaDon(hd)) {
//												{
//											themCacChiTiet(kh);
//											
//
//											
//
//										}
//									} else {
//										KhachHang kh = revertFromField(false);
//										PhieuDatPhong pd = taoPhieuDat(kh,"TTP002");
//										NhanVien nv = new NhanVien();
//										nv.setMaNV(login.maNhanVien);
//										HoaDon hd = new HoaDon(qlDatPhong_dao.taoMaHoaDon(), nv, kh, pd,
//												LocalDateTime.now(), 0.10, "Chưa thanh toán");
//
//										if (qlDatPhong_dao.taoPhieuDatPhong(pd)
//												&& qlDatPhong_dao.taoHoaDon(hd)) {
//											themCacChiTiet(pd, hd);
//										
//										}
//									}
//									
//
//									
//								reloadPhongTheoThoiGian(pMainCenter);
//
//
//							            JOptionPane.showMessageDialog(this, "Đặt phòng thành công!");
//							            datPhong.dispose();
//
//								} catch (Exception ex) {
//									ex.printStackTrace();
//									// JOptionPane.showMessageDialog(this,"Đã có lỗi xảy ra trong lúc đặt phòng");
//								}
//							}
//
//						});
						
						btnDatPhong.addActionListener(a -> {
						    if (btnKiemTra.isShowing()) {
						        JOptionPane.showMessageDialog(this,
						                "Vui lòng nhập số CCCD của khách hàng để kiểm tra");
						        return;
						    }

						    if (validData(true)) {
						        try {
						            KhachHang kh;
						            if (!qlDatPhong_dao.kiemTraKhachHangTrongDB(txtSoCCCD.getText())) {
						             
						                kh = revertFromField(true);
						                if (qlKhachHang_dao.taoKhachHang(kh)) {
						                    themCacChiTiet(kh); 
						                }
						            } else {
						             
						                kh = revertFromField(false);
						                themCacChiTiet(kh); 
						            }

						            reloadPhongTheoThoiGian(pMainCenter);
						            JOptionPane.showMessageDialog(this, "Đặt phòng thành công!");
						            datPhong.dispose();

						        } catch (Exception ex) {
						            ex.printStackTrace();
						            JOptionPane.showMessageDialog(this, "Đã có lỗi xảy ra trong lúc đặt phòng");
						        }
						    }
						});
						
//						btnDatTruoc.addActionListener(a -> {
//							if (btnKiemTra.isShowing()) {
//								JOptionPane.showMessageDialog(this,
//										" Vui lòng nhập số CCCD của khách hàng để kiểm tra");
//								return;
//							}
//							
//							if (validData(false)) {
//								try {
//									StringBuilder sb = new StringBuilder("Chi tiết tiền cọc:\n");
//									double tongTienCoc = 0;
//									for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
//										String giaPhongStr = mdlPhongChon.getValueAt(i, 4).toString()
//												.replace(" VNĐ", "").replace(",", "");
//										double giaPhong = Double.parseDouble(giaPhongStr);
//										String soNgayOstr = mdlPhongChon.getValueAt(i, 7).toString().replace(" ngày",
//												"");
//										double songayO = Double.parseDouble(soNgayOstr);
//										double tienCocPhong = giaPhong * songayO * 0.7;
//									
//										tongTienCoc += tienCocPhong;
//										sb.append(mdlPhongChon.getValueAt(i, 1)).append(": ").append(df.format(tienCocPhong)).append("\n");												
//									}
//									sb.append("\nTổng tiền cọc: ").append(df.format(tongTienCoc));
//									
//									int option = JOptionPane.showConfirmDialog(this, sb.toString(), "Xác nhận tiền cọc",
//											JOptionPane.YES_NO_OPTION);
//									if (option == JOptionPane.YES_OPTION) {
//										if (!qlDatPhong_dao.kiemTraKhachHangTrongDB(txtSoCCCD.getText())) {
//											KhachHang kh = revertFromField(true);
//											PhieuDatPhong pd = taoPhieuDat(kh,"TTP001");
//
//											if (qlKhachHang_dao.taoKhachHang(kh)
//													&& qlDatPhong_dao.taoPhieuDatPhong(pd)) {
//												themcacchitietdattruoc(pd);
//												
//
//				
//											}
//										} else {
//											KhachHang kh = revertFromField(false);
//											PhieuDatPhong pd = taoPhieuDat(kh,"TTP001");
//											if (qlDatPhong_dao.taoPhieuDatPhong(pd)) {
//												themcacchitietdattruoc(pd);
//												
//
//								
//											}
//										}
//									}
//									
//
//									reloadPhongTheoThoiGian(pMainCenter);
//
//
//
//							            JOptionPane.showMessageDialog(this, "Đặt trước thành công!");
//							            datPhong.dispose();
//									
//								} catch (Exception ex) {
//									ex.printStackTrace();
//									JOptionPane.showMessageDialog(this, "Đã có lỗi xảy ra trong lúc đặt phòng");
//								}
//							}
//						});
						
						btnDatTruoc.addActionListener(a -> {
						    if (btnKiemTra.isShowing()) {
						        JOptionPane.showMessageDialog(this,
						                "Vui lòng nhập số CCCD của khách hàng để kiểm tra");
						        return;
						    }

						    if (validData(false)) {
						        try {
						            StringBuilder sb = new StringBuilder("Chi tiết tiền cọc:\n");
						            double tongTienCoc = 0;
						            NumberFormat nfVN = NumberFormat.getInstance(new Locale("vi", "VN"));
						            for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
						                String giaPhongStr = mdlPhongChon.getValueAt(i, 4).toString()
						                        .replace(" VNĐ", "").replace(",", "").replace(",", "")
;
						                double giaPhong = nfVN.parse(giaPhongStr).doubleValue();


						                String soNgayOstr = mdlPhongChon.getValueAt(i, 7).toString()
						                        .replace(" ngày", "")
						                        .replace(",", ".");
						                double songayO = Double.parseDouble(soNgayOstr);

						                double tienCocPhong = giaPhong * songayO * 0.7;
						                tongTienCoc += tienCocPhong;

						                sb.append(mdlPhongChon.getValueAt(i, 1))
						                  .append(": ")
						                  .append(df.format(tienCocPhong))
						                  .append("\n");
						            }
						            sb.append("\nTổng tiền cọc: ").append(df.format(tongTienCoc));

						            int option = JOptionPane.showConfirmDialog(this, sb.toString(),
						                    "Xác nhận tiền cọc", JOptionPane.YES_NO_OPTION);

						            if (option == JOptionPane.YES_OPTION) {
						                KhachHang kh;
						                if (!qlDatPhong_dao.kiemTraKhachHangTrongDB(txtSoCCCD.getText())) {
						                    // Khách hàng chưa có → tạo mới
						                    kh = revertFromField(true);
						                    if (qlKhachHang_dao.taoKhachHang(kh)) {
						                        themCacChiTietDatTruoc(kh,tongTienCoc); // tự tạo phiếu bên trong
						                    }
						                } else {
						                    // Khách hàng đã có
						                    kh = revertFromField(false);
						                    themCacChiTietDatTruoc(kh,tongTienCoc); // cũng gọi hàm mới
						                }
						            }

						            reloadPhongTheoThoiGian(pMainCenter);
						            JOptionPane.showMessageDialog(this, "Đặt trước thành công!");
						            datPhong.dispose();

						        } catch (Exception ex) {
						            ex.printStackTrace();
						            JOptionPane.showMessageDialog(this, "Đã có lỗi xảy ra trong lúc đặt phòng");
						        }
						    }
						});

						btnXoaDichVu.addActionListener(a -> {
							int dongChon = tblDichVu.getSelectedRow();
							if (dongChon == -1) {
								JOptionPane.showMessageDialog(this, "Vui lòng chọn dịch vụ cần xóa!");
								return;
							} else {
								mdlDichVu.removeRow(dongChon);
							}
						});

						datePickerCheckIn.addDateChangeListener(a -> {
							int phongChon = tblPhongChon.getSelectedRow();
							if (phongChon == -1)
								phongChon = 0;

							LocalDate ngayCheckIn = datePickerCheckIn.getDate();
							LocalTime gioCheckIn = timePickerCheckIn.getTime();
							LocalDate ngayCheckOut = datePickerCheckOut.getDate();
							LocalTime gioCheckOut = timePickerCheckOut.getTime();

							if (ngayCheckIn == null || gioCheckIn == null || ngayCheckOut == null || gioCheckOut == null)
								
								return;


							if ( ngayCheckIn.isAfter(ngayCheckOut)) {
								JOptionPane.showMessageDialog(this, "Ngày check-in phải trước ngày check-out");
								datePickerCheckIn.clear();
								return;
							}
							
							if (ngayCheckIn.isEqual(ngayCheckOut)) {
								if (gioCheckIn.isAfter(gioCheckOut)) {
									JOptionPane.showMessageDialog(this,"Thời gian check in phải trước thời gian check out");
									datePickerCheckIn.clear();
									return;
								}
							}

					
								capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut,
										timePickerCheckOut,
										mdlPhongChon, mdlDichVu, mdlPhongChon.getValueAt(phongChon, 1).toString(),
										phongChon);
							
						
						});

						timePickerCheckIn.addTimeChangeListener(a -> {
						    int phongChon = tblPhongChon.getSelectedRow();
						    if (phongChon == -1) phongChon = 0;

						    LocalDate ngayCheckIn = datePickerCheckIn.getDate();
						    LocalTime gioCheckIn = timePickerCheckIn.getTime();
						    LocalDate ngayCheckOut = datePickerCheckOut.getDate();
						    LocalTime gioCheckOut = timePickerCheckOut.getTime();

						    if (ngayCheckIn == null || gioCheckIn == null || ngayCheckOut == null || gioCheckOut == null) return;

						    if (ngayCheckIn.isEqual(ngayCheckOut) && !gioCheckIn.isBefore(gioCheckOut)) {
						        JOptionPane.showMessageDialog(this, "Giờ check-in phải trước giờ check-out");
						        timePickerCheckIn.clear();
						        return;
						    }

						    capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut,
						                         timePickerCheckOut, mdlPhongChon, mdlDichVu,
						                         mdlPhongChon.getValueAt(phongChon, 1).toString(), phongChon);
						});


						datePickerCheckOut.addDateChangeListener(a -> {
						    int phongChon = tblPhongChon.getSelectedRow();
						    if (phongChon == -1) phongChon = 0;

						    LocalDate ngayCheckOut = datePickerCheckOut.getDate();
						    LocalDate ngayCheckIn  = datePickerCheckIn.getDate();

						    if (ngayCheckOut == null || ngayCheckIn == null) return;

						    if (ngayCheckOut.isBefore(LocalDate.now())) {
						        JOptionPane.showMessageDialog(this, "Ngày check-out phải sau ngày hiện tại");
						        datePickerCheckOut.clear();
						        return;
						    }

						    if (ngayCheckOut.isBefore(ngayCheckIn)) {
						        JOptionPane.showMessageDialog(this, "Ngày check-out phải sau ngày check-in");
						        datePickerCheckOut.clear();
						        return;
						    }

						    capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut,
						                         timePickerCheckOut, mdlPhongChon, mdlDichVu,
						                         mdlPhongChon.getValueAt(phongChon, 1).toString(), phongChon);
						});

						timePickerCheckOut.addTimeChangeListener(a -> {
						    int phongChon = tblPhongChon.getSelectedRow();
						    if (phongChon == -1) phongChon = 0;

						    LocalDate ngayCheckIn  = datePickerCheckIn.getDate();
						    LocalTime gioCheckIn   = timePickerCheckIn.getTime();
						    LocalDate ngayCheckOut = datePickerCheckOut.getDate();
						    LocalTime gioCheckOut  = timePickerCheckOut.getTime();

						    if (ngayCheckOut == null || gioCheckOut == null || ngayCheckIn == null || gioCheckIn == null) return;

						    if (ngayCheckIn.isEqual(ngayCheckOut) && !gioCheckOut.isAfter(gioCheckIn)) {
						        JOptionPane.showMessageDialog(this, "Giờ check-out phải sau giờ check-in");
						        timePickerCheckOut.clear();
						        return;
						    }

						    capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut,
						                         timePickerCheckOut, mdlPhongChon, mdlDichVu,
						                         mdlPhongChon.getValueAt(phongChon, 1).toString(), phongChon);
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
							btnRoom.setFont(new Font("Arial", Font.BOLD, 16));
						}

						@Override
						public void mouseExited(MouseEvent e) {
							btnRoom.setIcon(ICON_SAN_SANG);
							btnRoom.setText("");
							btnRoom.setOpaque(false);
						}
					});

					// --------------------- Xử lí cho các phòng đang được sử dụng
					// ----------------------------------//

				} else if (trangThai.equalsIgnoreCase("Đang sử dụng")) {
					btnRoom.setIcon(ICON_DANG_SU_DUNG);
					btnRoom.addActionListener(a -> {
						JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(quanLyDatPhong.this);
						thongTinDatPhong = new JDialog(parentFrame, "Thông tin đặt phòng", true);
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
						boxThongTinKH
								.setBorder(BorderFactory.createTitledBorder(vien, "Chi tiết thông tin khách hàng"));

						pTTDat.add(boxThongTinKH, BorderLayout.CENTER);

						// Tiêu đề
						JLabel lblTitle = new JLabel("THÔNG TIN PHÒNG ĐẶT - " + tenPhong, SwingConstants.LEFT);
						lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
						lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
						lblTitle.setForeground(Color.RED);
						pTTDat.add(lblTitle, BorderLayout.NORTH);

						Box b1, b2, b3, b4, b5, bMess;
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

						String[] gt = { "Nam", "Nữ" };
						Dimension textField = new Dimension(300, 30);
						Dimension cmb = new Dimension(200, 30);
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
								"TP Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", "Vĩnh Long", "Vĩnh Phúc", "Yên Bái", "Khác"
						};
						b3.add(cmbQueQuan = new JComboBox<String>(tinhThanh));
						cmbQueQuan.setPreferredSize(cmb);
						cmbQueQuan.setMaximumSize(cmb);
						cmbQueQuan.setMinimumSize(cmb);
						b3.setAlignmentX(Component.LEFT_ALIGNMENT);
						b3.setAlignmentY(Component.TOP_ALIGNMENT);

						boxThongTinKH.add(Box.createVerticalStrut(10));

						JLabel lblNgaySinh, lblQuocTich;

						datePickerNgaySinh = new DatePicker();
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
								"Khác" };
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

						// Chỉnh label đều bên trái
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

						// Chỉnh label đều bên phải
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
						bangDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Thông tin dịch vụ của phòng"));
						bangDichVu.add(b11 = Box.createHorizontalBox());
						String[] colDichVu = { "Tên dịch vụ", "Loại dịch vụ", "Số lượng", "Đơn vị tính", "Giá",
								"Thời gian đặt" };
						mdlDichVu = new DefaultTableModel(colDichVu, 0);
						JScrollPane scrDichVu = new JScrollPane(tblDichVu);
						scrDichVu.setViewportView(tblDichVu = new JTable(mdlDichVu));
						tblDichVu.setPreferredScrollableViewportSize(new Dimension(300, 300));
						tblDichVu.setDefaultEditor(Object.class, null);
						b11.add(scrDichVu);
						pFooter.add(bangDichVu, BorderLayout.CENTER);

						Box chonDichVu = Box.createVerticalBox();
						JLabel lblChonDichVu, lblPhongChonDichVu, lblLoaiDichVu;
						JComboBox cmbChonDichVu, cmbLoaiDichVu;

						chonDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Chọn dịch vụ"));

						Box b12, b13, b14, b15, b16;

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
						cmbChonDichVu.setPreferredSize(new Dimension(300, 40));
						cmbChonDichVu.setMaximumSize(new Dimension(300, 40));
						cmbChonDichVu.setMinimumSize(new Dimension(300, 40));
						b14.setAlignmentX(Component.LEFT_ALIGNMENT);
						b14.setAlignmentX(Component.TOP_ALIGNMENT);

						b14.setAlignmentX(Component.LEFT_ALIGNMENT);
						b14.setAlignmentY(Component.TOP_ALIGNMENT);

//						JPanel nutHoanThanh = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 30));
//						JButton btnTraPhong = new JButton("TRẢ PHÒNG");
//						btnTraPhong.setBackground(new Color(42, 98, 120));
//						btnTraPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
//						btnTraPhong.setForeground(Color.white);
//
//						JButton btnHuy = new JButton("HỦY");
//						btnHuy.setBackground(new Color(64, 16, 48));
//						btnHuy.setFont(new Font("Segoe UI", Font.BOLD, 20));
//						btnHuy.setForeground(Color.white);
//
//						nutHoanThanh.add(btnTraPhong);
//						nutHoanThanh.add(btnHuy);
//
//						pFooter.add(nutHoanThanh, BorderLayout.SOUTH);

						ArrayList<DichVu> dsDv = qlDatPhong_dao.getAllDichVu();
						for (DichVu dsdv : dsDv) {
							cmbChonDichVu.addItem(dsdv.getTenDV());
						}

						chonDichVu.add(b15 = Box.createHorizontalBox());
						JLabel lblsoLuongDV = new JLabel("Số lượng:");
						SpinnerModel spinnerModel = new SpinnerNumberModel(0, 0, 100, 1);
						JSpinner soLuongDVSpinner = new JSpinner(spinnerModel);
						soLuongDVSpinner.setFont(new Font("Segoe UI", Font.BOLD, 15));
						JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) soLuongDVSpinner.getEditor();
						editor.getTextField().setEditable(false);

						b15.add(lblsoLuongDV);
						b15.add(Box.createHorizontalStrut(10));
						b15.add(soLuongDVSpinner);
						soLuongDVSpinner.setPreferredSize(new Dimension(50, 50));
						soLuongDVSpinner.setMaximumSize(new Dimension(50, 50));
						soLuongDVSpinner.setMinimumSize(new Dimension(50, 50));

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

						thongTinDatPhong.add(pFooter, BorderLayout.SOUTH);

						cmbLoaiDichVu.addActionListener(b -> {
							String loaidv = cmbLoaiDichVu.getSelectedItem().toString();
							if (loaidv.equalsIgnoreCase("Tất cả")) {
								cmbChonDichVu.removeAllItems();
								for (DichVu dsdv : dsDv) {
									cmbChonDichVu.addItem(dsdv.getTenDV());
								}
							} else {
								ArrayList<DichVu> dsDvTheoLoai = qlDatPhong_dao.getDichVuTheoLoai(loaidv);
								cmbChonDichVu.removeAllItems();
								for (DichVu dsdvtheoloai : dsDvTheoLoai) {
									cmbChonDichVu.addItem(dsdvtheoloai.getTenDV());
								}
							}
						});

						// thong tin khach hang da dat phong

						datePickerCheckIn.setEnabled(false);
						datePickerCheckOut.setEnabled(false);
						timePickerCheckIn.setEnabled(false);
						timePickerCheckOut.setEnabled(false);

						// ngay gio checkin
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

						// thong tin dich vu cua khach hang

						// Lấy danh sách dịch vụ của phòng
						ArrayList<ChiTietHoaDonDichVu> listhdv = qlDatPhong_dao.getAllThongTinDichVu(p.getMaPhong(),
								qlDatPhong_dao.getHoaDonMoiNhatTheoMaPhong(p.getMaPhong()));

						// Đổ dữ liệu vào bảng
						DecimalFormat df = new DecimalFormat("#,###" + " VNĐ");
						DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
						double giaDichVu;
						for (ChiTietHoaDonDichVu ct : listhdv) {

							mdlDichVu.addRow(new Object[] {
									ct.getDichVu().getTenDV(), // Tên dịch vụ
									ct.getDichVu().getLoaiDichVu().getTenLoaiDV(), // Loại dịch vụ
									ct.getSoLuong(), // Số lượng
									ct.getDichVu().getDonViTinh().getTenDVT(), // Đơn vị tính
									df.format(ct.getGia()), // Giá
									ct.getNgayDat().format(dtf) // Thời gian đặt
							});
						}

//						btnHuy.addActionListener(e -> {
//							thongTinDatPhong.dispose();
//						});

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
									giaDV = dsdv.getGiaDV();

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
							ChiTietHoaDonDichVu cthddv = new ChiTietHoaDonDichVu(hd, p, dv, soLuongDV, giaDV,
									LocalDateTime.now());
							qlDatPhong_dao.themDichVuVaoChiTietHoaDon(cthddv);

						});

						btnXoaDichVu.addActionListener(e -> {
							int dongChon = tblDichVu.getSelectedRow();
							if (dongChon == -1) {
								JOptionPane.showMessageDialog(this, "Vui lòng chọn dịch vụ cần xóa!");
								return;
							}
							String thoiGianDatStr = mdlDichVu.getValueAt(dongChon, 5).toString();
							DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
							LocalDateTime thoiGianDat = LocalDateTime.parse(thoiGianDatStr, formatter);

							LocalDateTime now = LocalDateTime.now();
							Duration duration = Duration.between(thoiGianDat, now);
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


						thongTinDatPhong.setVisible(true);
					});

					// ----------------------------- Xử lí cho các phòng đang được đặt trước
					// -------------------------------------------//

				} else if (trangThai.equalsIgnoreCase("Đặt trước")) {
					btnRoom.setIcon(ICON_DAT_TRUOC);
					btnRoom.addActionListener(e -> {
						JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(quanLyDatPhong.this);
						JDialog thongTinDatPhongTruoc = new JDialog(parentFrame, "Thông tin đặt phòng", true);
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
						boxThongTinKH
								.setBorder(BorderFactory.createTitledBorder(vien, "Chi tiết thông tin khách hàng"));

						pTTDat.add(boxThongTinKH, BorderLayout.CENTER);

						// Tiêu đề
						JLabel lblTitle = new JLabel("THÔNG TIN PHÒNG ĐẶT - " + tenPhong, SwingConstants.LEFT);
						lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
						lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
						lblTitle.setForeground(Color.RED);
						pTTDat.add(lblTitle, BorderLayout.NORTH);

						Box b1, b2, b3, b4, b5, bMess;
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

						String[] gt = { "Nam", "Nữ" };
						Dimension textField = new Dimension(300, 30);
						Dimension cmb = new Dimension(200, 30);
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
								"TP Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", "Vĩnh Long", "Vĩnh Phúc", "Yên Bái", "Khác"
						};
						b3.add(cmbQueQuan = new JComboBox<String>(tinhThanh));
						cmbQueQuan.setPreferredSize(cmb);
						cmbQueQuan.setMaximumSize(cmb);
						cmbQueQuan.setMinimumSize(cmb);
						b3.setAlignmentX(Component.LEFT_ALIGNMENT);
						b3.setAlignmentY(Component.TOP_ALIGNMENT);

						boxThongTinKH.add(Box.createVerticalStrut(10));

						JLabel lblNgaySinh, lblQuocTich;

						datePickerNgaySinh = new DatePicker();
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
								"Khác" };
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

						// Chỉnh label đều bên trái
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

						// Chỉnh label đều bên phải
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
						bangDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Thông tin dịch vụ của phòng"));
						bangDichVu.add(b11 = Box.createHorizontalBox());
						String[] colDichVu = { "Tên dịch vụ", "Loại dịch vụ", "Số lượng", "Đơn vị tính", "Giá",
								"Thời gian đặt" };
						JTable tblDichVuDatTruoc = new JTable();
						DefaultTableModel mdlDichVuDatTruoc = new DefaultTableModel(colDichVu, 0);
						JScrollPane scrDichVu = new JScrollPane(tblDichVuDatTruoc);
						scrDichVu.setViewportView(tblDichVuDatTruoc = new JTable(mdlDichVuDatTruoc));
						tblDichVuDatTruoc.setPreferredScrollableViewportSize(new Dimension(300, 300));
						tblDichVuDatTruoc.setDefaultEditor(Object.class, null);
						b11.add(scrDichVu);
						pFooter.add(bangDichVu, BorderLayout.CENTER);

						Box chonDichVu = Box.createVerticalBox();
						JLabel lblChonDichVu, lblPhongChonDichVu, lblLoaiDichVu;
						JComboBox cmbChonDichVu, cmbLoaiDichVu;

						chonDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Chọn dịch vụ"));

						Box b12, b13, b14, b15, b16;



						pFooter.add(chonDichVu, BorderLayout.EAST);
						thongTinDatPhongTruoc.add(pTTDat, BorderLayout.CENTER);

						thongTinDatPhongTruoc.add(pFooter, BorderLayout.SOUTH);


						// thong tin khach hang da dat phong

						datePickerCheckIn.setEnabled(false);
						datePickerCheckOut.setEnabled(false);
						timePickerCheckIn.setEnabled(false);
						timePickerCheckOut.setEnabled(false);

						// ngay gio checkin
						LocalDateTime tuNgay = LocalDateTime.of(datePickerFrom.getDate(), timePickerFrom.getTime());
						LocalDateTime denNgay = LocalDateTime.of(datePickerTo.getDate(), timePickerTo.getTime());

						ArrayList<LocalDateTime> checkincheckout = qlDatPhong_dao.getCheckInCheckOutDatTruoc(p.getMaPhong(), tuNgay, denNgay);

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

						// thong tin dich vu cua khach hang

						// Lấy danh sách dịch vụ của phòng
						
						String maDatPhongTheoMaPhong = qlDatPhong_dao.getmadatphongtheomaphong(p.getMaPhong(),tuNgay,denNgay);
						ArrayList<ChitietPhieuDatDichVu> listctpddv = qlDatPhong_dao
								.getAllThongTinDichVuDatTruoc(maDatPhongTheoMaPhong, p.getMaPhong());

						// Đổ dữ liệu vào bảng
						for (ChitietPhieuDatDichVu ct : listctpddv) {
							mdlDichVuDatTruoc.addRow(new Object[] {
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

				// -------------------------------- XỬ LÍ CÁC PHÒNG CHỞ DỌN DẸP
				// --------------------------------- //
				else if (trangThai.equalsIgnoreCase("Chờ dọn dẹp")) {
					btnRoom.setIcon(ICON_CHO_DON_DEP);
					btnRoom.addActionListener(e -> {
						int hoiNhac = JOptionPane.showConfirmDialog(this, "Xác nhận phòng đã dọn dẹp xong",
								"Đổi trạng thái phòng", JOptionPane.YES_NO_OPTION);
						if (hoiNhac == JOptionPane.YES_OPTION) {
							qlDatPhong_dao.capNhatTrangThaiPhong("TT001", p.getMaPhong());
							JOptionPane.showMessageDialog(this, "Đã cập nhật trạng thái phòng thành công");
							String selectedItem = (String) cmbTang.getSelectedItem();
							if (selectedItem.equalsIgnoreCase("Tất cả")) {
							    loadPhong(pMainCenter, from, to, null);
							} else {
							    int tangChon = Integer.parseInt(selectedItem.replace("Tầng ", ""));
							    loadPhong(pMainCenter, from, to, tangChon);
							}

							return;
						}
					});

				}

				btnRoom.setVerticalAlignment(SwingConstants.CENTER);
				btnRoom.setHorizontalAlignment(SwingConstants.CENTER);

				lblPhong.setHorizontalAlignment(SwingConstants.CENTER);
				lblPhong.setFont(new Font("Arial", Font.BOLD, 14));
				// add vào panel
				roomPanel.add(btnRoom, BorderLayout.CENTER);
				roomPanel.add(lblPhong, BorderLayout.SOUTH);

				pMainCenter.add(roomPanel);
			}
		    pMainCenter.revalidate();
			pMainCenter.repaint();
	}

	// ------------------------ Hàm kiểm tra dữ liệu để cập nhật thời gian khi chọn
	// datetimepicker ------------------------//

	private void capNhatThoiGianPhong(DatePicker datePickerCheckIn, TimePicker timePickerCheckIn,
			DatePicker datePickerCheckOut, TimePicker timePickerCheckOut,
			DefaultTableModel mdlPhongChon, DefaultTableModel mdlDichVu, String soPhong, int phongChon) {

		LocalDate ngayCheckIn = datePickerCheckIn.getDate();
		LocalTime gioCheckIn = timePickerCheckIn.getTime();
		LocalDate ngayCheckOut = datePickerCheckOut.getDate();
		LocalTime gioCheckOut = timePickerCheckOut.getTime();

		if (ngayCheckIn == null || gioCheckIn == null || ngayCheckOut == null || gioCheckOut == null) {
			return;
		}

		LocalDateTime checkIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);
		LocalDateTime checkOut = LocalDateTime.of(ngayCheckOut, gioCheckOut);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		String thoiGianCheckIn = checkIn.format(formatter);
		String thoiGianCheckOut = checkOut.format(formatter);
		double soNgayO = Duration.between(checkIn, checkOut).toHours() / 24.0;
		if (soNgayO < 1 )  soNgayO = 1;
		String hienThiSoNgayO = String.format("%.1f ngày", soNgayO); // ví dụ: 2.8 ngày

		mdlPhongChon.setValueAt(thoiGianCheckIn, phongChon, 5);
		mdlPhongChon.setValueAt(thoiGianCheckOut, phongChon, 6);
		mdlPhongChon.setValueAt(hienThiSoNgayO, phongChon, 7);
		
		for (int i = 0; i< mdlPhongChon.getRowCount();i++) {
			String soPhongChon = mdlPhongChon.getValueAt(i, 1).toString();
			for (int j = 0; j< mdlDichVu.getRowCount();j++) {
				String soPhongDV = mdlDichVu.getValueAt(j, 0).toString();
				if (soPhongChon.equalsIgnoreCase(soPhongDV)) {
					mdlDichVu.setValueAt(thoiGianCheckIn, j, 7);
				}
			}
		}
	}

	// ---------------------- Hàm để text field show ra lỗi
	// --------------------------- //

	private void showMessage(String message, JTextField tf) {
		tf.requestFocus();
		txtMess.setText(message);
	}

//	private void themCacChiTiet(KhachHang kh) {
//		DateTimeFormatter hienThiFmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
//		for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
//			String checkInI = mdlPhongChon.getValueAt(i, 5).toString();
//			String checkOutI = mdlPhongChon.getValueAt(i, 6).toString();
//			ArrayList<Phong> dsPhong = new  ArrayList<>();
//			String mapPhongI = mdlPhongChon.getValueAt(i, 0).toString();
//			Phong p = new Phong();
//			p.setMaPhong(mapPhongI);
//			dsPhong.add(p);
//			for (int j = i + 1; j < mdlPhongChon.getRowCount(); j++) {
//				String checkInJ = mdlPhongChon.getValueAt(j, 5).toString();
//				String checkOutJ = mdlPhongChon.getValueAt(j, 6).toString();
//				if (checkInI.equalsIgnoreCase(checkInJ) && checkOutI.equalsIgnoreCase(checkOutJ)) {
//					String maPhongJ = mdlPhongChon.getValueAt(j, 0).toString();
//					Phong pJ = new Phong();
//					pJ.setMaPhong(maPhongJ);
//					dsPhong.add(pJ);
//					mdlPhongChon.removeRow(j);
//					j--;
//				}
//			}
//			PhieuDatPhong pd = taoPhieuDat(kh, "TTP002");
//	        NhanVien nv = new NhanVien();
//	        nv.setMaNV(login.maNhanVien);
//	        HoaDon hd = new HoaDon(qlDatPhong_dao.taoMaHoaDon(), nv, kh, pd,
//	                                   LocalDateTime.now(), 0.10, "Chưa thanh toán");
//
//	        qlDatPhong_dao.taoPhieuDatPhong(pd);
//	        qlDatPhong_dao.taoHoaDon(hd);
//	        LocalDateTime ngayNhanPhong = LocalDateTime.parse(checkInI, hienThiFmt);
//	        LocalDateTime ngayTraPhong = LocalDateTime.parse(checkOutI, hienThiFmt);
//
//			for (Phong ph : dsPhong) {
//			
//				String giaphong = mdlPhongChon.getValueAt(i, 4).toString();
//				String giaphongbovnd = giaphong.replaceAll(" VNĐ", "");
//				String giaphongfinal = giaphongbovnd.replaceAll(",", "");
//				Double giaphongfinal2 = Double.parseDouble(giaphongfinal);
//				String maTrangThaiPhieu = pd.getTrangThai().getMaTrangThai();
//				ChiTietPhieuDatPhong ctpd = new ChiTietPhieuDatPhong(pd, ph, ngayNhanPhong, ngayTraPhong,0.0);
//
//				ChiTietHoaDonPhong cthdp = new ChiTietHoaDonPhong(hd, ph, 1, ngayNhanPhong, ngayTraPhong, giaphongfinal2);
//				qlDatPhong_dao.taoChiTietDatPhong(ctpd);
//				qlDatPhong_dao.taoChiTietHoaDonPhong(cthdp);
//			}
//			
//			for (int k = 0; k< mdlDichVu.getRowCount();k++) {
//				String soPhong = mdlDichVu.getValueAt(k, 0).toString();
//				String sophong = soPhong.replaceAll("Phòng ", "");
//				String maphong = qlDatPhong_dao.getMaPhongTheoSoPhong(sophong);
//				boolean phongThuocDs = false;
//				for (Phong phCheck : dsPhong) {
//					if (phCheck.getMaPhong().equalsIgnoreCase(maphong)) {
//						phongThuocDs = true;
//						break;
//					}
//				}
//				if (phongThuocDs) {
//					Phong ph = new Phong();
//					ph.setMaPhong(maphong);
//
//					String tenDichVu = mdlDichVu.getValueAt(k, 2).toString();
//					String maDichVu = qlDatPhong_dao.getMaDichVuTheoTen(tenDichVu);
//
//					DichVu dv = new DichVu();
//					dv.setMaDV(maDichVu);
//					dv.setTenDV(tenDichVu);
//
//					int soLuong = Integer.parseInt(mdlDichVu.getValueAt(k, 4).toString());
//
//					// Lấy giá từ cột 6
//					String giaStr = mdlDichVu.getValueAt(k, 6).toString();
//					String giaBoVND = giaStr.replaceAll(" VNĐ", "");
//					String giaCuoi = giaBoVND.replaceAll(",", "");
//					double gia = Double.parseDouble(giaCuoi);
//
//					// Lấy ngày đặt từ cột 7
//					String ngayDatDV = mdlDichVu.getValueAt(k, 7).toString();
//					LocalDateTime ngayDatDichVu = LocalDateTime.parse(ngayDatDV, hienThiFmt);
//
//					ChiTietHoaDonDichVu cthddv = new ChiTietHoaDonDichVu(hd, ph, dv, soLuong, gia, ngayDatDichVu);
//					qlDatPhong_dao.taoChiTietHoaDonDichVu(cthddv);
//				}
//			}
//		}
//			
//			
//			
//			
//			
//			
//////			String maPhong = mdlPhongChon.getValueAt(i, 0).toString();
//////			Phong ph = new Phong();
//////			ph.setMaPhong(maPhong);
//////			String strNgayCheckIn = mdlPhongChon.getValueAt(i, 5).toString();
//////			String strNgayCheckOut = mdlPhongChon.getValueAt(i, 6).toString();
////
////			LocalDateTime ngayNhanPhong = LocalDateTime.parse(strNgayCheckIn, hienThiFmt);
////			LocalDateTime ngayTraPhong = LocalDateTime.parse(strNgayCheckOut, hienThiFmt);
////
////			String giaphong = mdlPhongChon.getValueAt(i, 4).toString();
////			String giaphongbovnd = giaphong.replaceAll(" VNĐ", "");
////			String giaphongfinal = giaphongbovnd.replaceAll(",", "");
////			Double giaphongfinal2 = Double.parseDouble(giaphongfinal);
////			String maTrangThaiPhieu = pd.getTrangThai().getMaTrangThai();
////			
////			
////			ChiTietPhieuDatPhong ctpd = new ChiTietPhieuDatPhong(pd, ph, ngayNhanPhong, ngayTraPhong);
////
////			ChiTietHoaDonPhong cthdp = new ChiTietHoaDonPhong(hd, ph, 1, ngayNhanPhong, ngayTraPhong, giaphongfinal2);
////			qlDatPhong_dao.taoChiTietDatPhong(ctpd);
////			qlDatPhong_dao.taoChiTietHoaDonPhong(cthdp);
////		}
////		for (int i = 0; i < mdlDichVu.getRowCount(); i++) {
////			String soPhong = mdlDichVu.getValueAt(i, 0).toString();
////			String sophong = soPhong.replaceAll("Phòng ", "");
////			String maphong = qlDatPhong_dao.getMaPhongTheoSoPhong(sophong);
////			Phong ph = new Phong();
////			ph.setMaPhong(maphong);
////
////			String tenDichVu = mdlDichVu.getValueAt(i, 2).toString();
////			String maDichVu = qlDatPhong_dao.getMaDichVuTheoTen(tenDichVu);
////
////			DichVu dv = new DichVu();
////			dv.setMaDV(maDichVu);
////			dv.setTenDV(tenDichVu);
////
////			int soLuong = Integer.parseInt(mdlDichVu.getValueAt(i, 4).toString());
////
////			// Lấy giá từ cột 6
////			String giaStr = mdlDichVu.getValueAt(i, 6).toString();
////			String giaBoVND = giaStr.replaceAll(" VNĐ", "").replaceAll(",", "");
////			double gia = Double.parseDouble(giaBoVND);
////
////			// Lấy ngày đặt từ cột 7
////			String ngayDatDV = mdlDichVu.getValueAt(i, 7).toString();
////			LocalDateTime ngayDatDichVu = LocalDateTime.parse(ngayDatDV, hienThiFmt);
////
////			ChiTietHoaDonDichVu cthddv = new ChiTietHoaDonDichVu(hd, ph, dv, soLuong, gia, ngayDatDichVu);
////			qlDatPhong_dao.taoChiTietHoaDonDichVu(cthddv);
////		}
//	}
	
	private void themCacChiTiet(KhachHang kh) {
	    DateTimeFormatter hienThiFmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
	    NumberFormat nfVN = NumberFormat.getInstance(new Locale("vi", "VN"));

	    for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {

	        String checkInI = mdlPhongChon.getValueAt(i, 5).toString();
	        String checkOutI = mdlPhongChon.getValueAt(i, 6).toString();

	        ArrayList<Phong> dsPhong = new ArrayList<>();
	        String mapPhongI = mdlPhongChon.getValueAt(i, 0).toString();

	        Phong p = new Phong();
	        p.setMaPhong(mapPhongI);
	        dsPhong.add(p);

	        // Gom các phòng có cùng thời gian check-in/out
	        for (int j = i + 1; j < mdlPhongChon.getRowCount(); j++) {
	            String checkInJ = mdlPhongChon.getValueAt(j, 5).toString();
	            String checkOutJ = mdlPhongChon.getValueAt(j, 6).toString();

	            if (checkInI.equalsIgnoreCase(checkInJ) && checkOutI.equalsIgnoreCase(checkOutJ)) {
	                String maPhongJ = mdlPhongChon.getValueAt(j, 0).toString();
	                Phong pJ = new Phong();
	                pJ.setMaPhong(maPhongJ);
	                dsPhong.add(pJ);
	                mdlPhongChon.removeRow(j);
	                j--;
	            }
	        }

	        PhieuDatPhong pd = taoPhieuDat(kh, "TTP002");
	        NhanVien nv = new NhanVien();
	        nv.setMaNV(login.maNhanVien);

	        HoaDon hd = new HoaDon(
	                qlDatPhong_dao.taoMaHoaDon(),
	                nv, kh, pd,
	                LocalDateTime.now(),
	                0.10,
	                "Chưa thanh toán"
	        );

	        qlDatPhong_dao.taoPhieuDatPhong(pd);
	        qlDatPhong_dao.taoHoaDon(hd);

	        LocalDateTime ngayNhanPhong = LocalDateTime.parse(checkInI, hienThiFmt);
	        LocalDateTime ngayTraPhong = LocalDateTime.parse(checkOutI, hienThiFmt);

	        // ==========================
	        // XỬ LÝ GIÁ PHÒNG (ĐÃ SỬA)
	        // ==========================
	        String giaPhongStr = mdlPhongChon.getValueAt(i, 4).toString();
	        giaPhongStr = giaPhongStr.replace(" VNĐ", "").trim();

	        double giaPhong = 0;
	        try {
	            giaPhong = nfVN.parse(giaPhongStr).doubleValue();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        for (Phong ph : dsPhong) {
	            ChiTietPhieuDatPhong ctpd = new ChiTietPhieuDatPhong(
	                    pd, ph, ngayNhanPhong, ngayTraPhong, 0.0
	            );

	            ChiTietHoaDonPhong cthdp = new ChiTietHoaDonPhong(
	                    hd, ph, 1, ngayNhanPhong, ngayTraPhong, giaPhong
	            );

	            qlDatPhong_dao.taoChiTietDatPhong(ctpd);
	            qlDatPhong_dao.taoChiTietHoaDonPhong(cthdp);
	        }

	        // ==========================
	        // XỬ LÝ DỊCH VỤ (ĐÃ SỬA)
	        // ==========================
	        for (int k = 0; k < mdlDichVu.getRowCount(); k++) {

	            String soPhong = mdlDichVu.getValueAt(k, 0).toString();
	            String sophong = soPhong.replace("Phòng ", "");
	            String maphong = qlDatPhong_dao.getMaPhongTheoSoPhong(sophong);

	            boolean phongThuocDs = dsPhong.stream()
	                    .anyMatch(phCheck -> phCheck.getMaPhong().equalsIgnoreCase(maphong));

	            if (phongThuocDs) {

	                Phong ph = new Phong();
	                ph.setMaPhong(maphong);

	                String tenDichVu = mdlDichVu.getValueAt(k, 2).toString();
	                String maDichVu = qlDatPhong_dao.getMaDichVuTheoTen(tenDichVu);

	                DichVu dv = new DichVu();
	                dv.setMaDV(maDichVu);
	                dv.setTenDV(tenDichVu);

	                int soLuong = Integer.parseInt(mdlDichVu.getValueAt(k, 4).toString());

	                // Giá dịch vụ (ĐÃ SỬA)
	                String giaStr = mdlDichVu.getValueAt(k, 6).toString();
	                giaStr = giaStr.replace(" VNĐ", "").trim();

	                double giaDV = 0;
	                try {
	                    giaDV = nfVN.parse(giaStr).doubleValue();
	                } catch (Exception e) {
	                    e.printStackTrace();
	                }

	                // Ngày đặt dịch vụ
	                String ngayDatDV = mdlDichVu.getValueAt(k, 7).toString();
	                LocalDateTime ngayDatDichVu = LocalDateTime.parse(ngayDatDV, hienThiFmt);

	                ChiTietHoaDonDichVu cthddv = new ChiTietHoaDonDichVu(
	                        hd, ph, dv, soLuong, giaDV, ngayDatDichVu
	                );

	                qlDatPhong_dao.taoChiTietHoaDonDichVu(cthddv);
	            }
	        }
	    }
	}
	
	public void themCacChiTietDatTruoc(KhachHang kh,double tienCoc) {
	    DateTimeFormatter hienThiFmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
	    NumberFormat nfVN = NumberFormat.getInstance(new Locale("vi", "VN"));

	    for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
	        String checkInI = mdlPhongChon.getValueAt(i, 5).toString();
	        String checkOutI = mdlPhongChon.getValueAt(i, 6).toString();

	        ArrayList<Phong> dsPhong = new ArrayList<>();
	        String maPhongI = mdlPhongChon.getValueAt(i, 0).toString();
	        Phong p = new Phong();
	        p.setMaPhong(maPhongI);
	        dsPhong.add(p);

	        // Gom nhóm phòng cùng ngày giờ
	        for (int j = i + 1; j < mdlPhongChon.getRowCount(); j++) {
	            String checkInJ = mdlPhongChon.getValueAt(j, 5).toString();
	            String checkOutJ = mdlPhongChon.getValueAt(j, 6).toString();
	            if (checkInI.equalsIgnoreCase(checkInJ) && checkOutI.equalsIgnoreCase(checkOutJ)) {
	                String maPhongJ = mdlPhongChon.getValueAt(j, 0).toString();
	                Phong pJ = new Phong();
	                pJ.setMaPhong(maPhongJ);
	                dsPhong.add(pJ);
	                mdlPhongChon.removeRow(j);
	                j--;
	            }
	        }

	        // Tạo phiếu đặt phòng cho nhóm này
	        PhieuDatPhong pd = taoPhieuDat(kh, "TTP001");
	        qlDatPhong_dao.taoPhieuDatPhong(pd);

	        LocalDateTime ngayNhanPhong = LocalDateTime.parse(checkInI, hienThiFmt);
	        LocalDateTime ngayTraPhong = LocalDateTime.parse(checkOutI, hienThiFmt);

	        // Thêm chi tiết phòng
	        for (Phong ph : dsPhong) {
	            ChiTietPhieuDatPhong ctpd = new ChiTietPhieuDatPhong(pd, ph, ngayNhanPhong, ngayTraPhong,tienCoc);
	            qlDatPhong_dao.taoChiTietDatPhong(ctpd);
	        }

	        // Thêm dịch vụ cho nhóm này
	        for (int k = 0; k < mdlDichVu.getRowCount(); k++) {
	            String soPhong = mdlDichVu.getValueAt(k, 0).toString();
	            String sophong = soPhong.replaceAll("Phòng ", "");
	            String maphong = qlDatPhong_dao.getMaPhongTheoSoPhong(sophong);

	            boolean thuocNhom = false;
	            for (Phong phCheck : dsPhong) {
	                if (phCheck.getMaPhong().equalsIgnoreCase(maphong)) {
	                    thuocNhom = true;
	                    break;
	                }
	            }
	            if (!thuocNhom) continue;
	            if (thuocNhom) {
	            	Phong ph = new Phong();
					ph.setMaPhong(maphong);
					   String tenDichVu = mdlDichVu.getValueAt(k, 2).toString();
			            String maDichVu = qlDatPhong_dao.getMaDichVuTheoTen(tenDichVu);

			            DichVu dv = new DichVu();
			            dv.setMaDV(maDichVu);
			            dv.setTenDV(tenDichVu);

			            int soLuong = Integer.parseInt(mdlDichVu.getValueAt(k, 4).toString());

			            String giaStr = mdlDichVu.getValueAt(k, 6).toString();
			            String giaBoVND = giaStr.replaceAll(" VNĐ", "").replaceAll(",", "").replace(",", "");
			            double gia = 0;
			            try {
			                gia = nfVN.parse(giaStr).doubleValue();
			            } catch (Exception e) {
			                e.printStackTrace();
			            }

			            String ngayDatDV = mdlDichVu.getValueAt(k, 7).toString();
			            LocalDateTime ngayDatDichVu = LocalDateTime.parse(ngayDatDV, hienThiFmt);

			            // kiểm tra ngày dịch vụ có nằm trong khoảng check-in/check-out
			            if ((ngayDatDichVu.isEqual(ngayNhanPhong) || ngayDatDichVu.isAfter(ngayNhanPhong)) &&
			                (ngayDatDichVu.isBefore(ngayTraPhong) || ngayDatDichVu.isEqual(ngayTraPhong))) {

			                ChitietPhieuDatDichVu ctpddv = new ChitietPhieuDatDichVu(pd, dv, ph, soLuong, gia, ngayDatDichVu);
			                qlDatPhong_dao.taochitietphieudatdichvu(ctpddv);
			            }
	            }

	         
	        }
	    }
	}
	
	
	private void capNhatGioPhongChonTheoDong(LocalDateTime timeFrom, LocalDateTime timeTo) {
	    int selectedRow = tblPhongChon.getSelectedRow();
	    if (selectedRow < 0) return; // không có dòng nào được chọn
	    
	


	    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

	    // Cập nhật giờ nhận
	    mdlPhongChon.setValueAt(dtf.format(timeFrom), selectedRow, 5); 

	    // Cập nhật giờ trả
	    mdlPhongChon.setValueAt(dtf.format(timeTo), selectedRow, 6); // cột 6: Ngày check out

	    // Tính lại số ngày ở
	    double soNgayO = Duration.between(timeFrom, timeTo).toHours() / 24.0;
	    if (soNgayO < 0) soNgayO = 0;
	    String hienThiSoNgayO = String.format("%.1f ngày", soNgayO);

	    mdlPhongChon.setValueAt(hienThiSoNgayO, selectedRow, 7); // cột 7: Số ngày ở
	}


	
	
	private void capNhatBangPhong(JComboBox cmbTang, DefaultTableModel mdlPhongThem,
            Phong p, LocalDateTime timefrom, LocalDateTime timeto) {
			String selectedItem = (String) cmbTang.getSelectedItem();
			if (selectedItem == null || selectedItem.isEmpty()) {
			mdlPhongThem.setRowCount(0);
			return;
			}
			int tangChon = Integer.parseInt(selectedItem.replace("Tầng ", ""));
			ArrayList<Phong> dsPhongTrong = qlDatPhong_dao.getPhongTrongTheoTang(tangChon, p.getMaPhong(), timefrom, timeto);
			
			mdlPhongThem.setRowCount(0);
			for (Phong ph : dsPhongTrong) {
			String giaFormatted = String.format("%,.0f VNĐ", ph.getLoaiPhong().getGiaPhong());
			Object[] dong = { ph.getMaPhong(), ph.getSoPhong(),
			        ph.getLoaiPhong().getTenLoaiPhong(), giaFormatted };
			mdlPhongThem.addRow(dong);
}
}

//	public void themcacchitietdattruoc(PhieuDatPhong pd) {
//		DateTimeFormatter hienThiFmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
//		for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
//			String maPhong = mdlPhongChon.getValueAt(i, 0).toString();
//			Phong ph = new Phong();
//			ph.setMaPhong(maPhong);
//			String strNgayCheckIn = mdlPhongChon.getValueAt(i, 5).toString();
//			String strNgayCheckOut = mdlPhongChon.getValueAt(i, 6).toString();
//
//			LocalDateTime ngayNhanPhong = LocalDateTime.parse(strNgayCheckIn, hienThiFmt);
//			LocalDateTime ngayTraPhong = LocalDateTime.parse(strNgayCheckOut, hienThiFmt);
//
//			String giaphong = mdlPhongChon.getValueAt(i, 4).toString();
//			String giaphongbovnd = giaphong.replaceAll(" VNĐ", "");
//			String giaphongfinal = giaphongbovnd.replaceAll(",", "");
//			Double giaphongfinal2 = Double.parseDouble(giaphongfinal);
//			ChiTietPhieuDatPhong ctpd = new ChiTietPhieuDatPhong(pd, ph, ngayNhanPhong, ngayTraPhong);
//
//			qlDatPhong_dao.taoChiTietDatPhong(ctpd);
//		}
//		for (int i = 0; i < mdlDichVu.getRowCount(); i++) {
//			String soPhong = mdlDichVu.getValueAt(i, 0).toString();
//			String sophong = soPhong.replaceAll("Phòng ", "");
//			String maphong = qlDatPhong_dao.getMaPhongTheoSoPhong(sophong);
//			Phong ph = new Phong();
//			ph.setMaPhong(maphong);
//
//			String tenDichVu = mdlDichVu.getValueAt(i, 2).toString();
//			String maDichVu = qlDatPhong_dao.getMaDichVuTheoTen(tenDichVu);
//
//			DichVu dv = new DichVu();
//			dv.setMaDV(maDichVu);
//			dv.setTenDV(tenDichVu);
//
//			int soLuong = Integer.parseInt(mdlDichVu.getValueAt(i, 4).toString());
//
//			// Lấy giá từ cột 6
//			String giaStr = mdlDichVu.getValueAt(i, 6).toString();
//			String giaBoVND = giaStr.replaceAll(" VNĐ", "").replaceAll(",", "");
//			double gia = Double.parseDouble(giaBoVND);
//
//			// Lấy ngày đặt từ cột 7
//			String ngayDatDV = mdlDichVu.getValueAt(i, 7).toString();
//			LocalDateTime ngayDatDichVu = LocalDateTime.parse(ngayDatDV, hienThiFmt);
//			ChitietPhieuDatDichVu ctpddv = new ChitietPhieuDatDichVu(pd, dv, ph, soLuong, gia, ngayDatDichVu);
//			qlDatPhong_dao.taochitietphieudatdichvu(ctpddv);
//		}
//	}
	
	

	// --------------------------------------------- Hàm khởi tạo khách hàng mới
	// chia ra 2 trường hợp
	// --------------------nếu chưa có khách hàng trong DB thì tạo mã khách hàng mới
	// còn có rồi thì lấy mã khách hàng theo số CCCD ----------------//

	private KhachHang revertFromField(boolean khMoi) {
		String maKh;
		if (khMoi) {
			maKh = qlDatPhong_dao.taoMaKhachHang();
		} else {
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
		KhachHang kh = new KhachHang(maKh, hoTen, ngaySinh, gioiTinh, soCCCD, soDienThoai, quocTich, email, diaChi,
				queQuan);
		return kh;
	}

	// ---------------------- Hàm khởi tạo phiếu đặt phòng
	// ----------------------------//

	private PhieuDatPhong taoPhieuDat(KhachHang kh, String maTrangThaiPhieu) {
		String maPhieu = qlDatPhong_dao.taoMaPhieuDat();
		NhanVien nv = qlNhanVien_dao.getNVTheoMa(login.maNhanVien);
		LocalDateTime ngayXuatPhieu = LocalDateTime.now();
		TrangThaiPhieuDat ttpd = new TrangThaiPhieuDat();
		ttpd.setMaTrangThai(maTrangThaiPhieu);
		PhieuDatPhong pd = new PhieuDatPhong(maPhieu, kh, nv, ngayXuatPhieu, ttpd, "");
		return pd;
	}

	// -------------------- Hàm kiểm tra dữ liệu nhập vào ở box thong tin khách hàng
	// --------------------------- //
	// ---------- Có 2 trường hợp nếu nhận phòng ngay thì thời gian phải sau hoặc
	// bằng ngày giờ hiện tại còn đặt trước phòng thì phải sau ngày giờ hiện tại
	// ---------------------//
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
		} else {
			showMessage("", txtMess);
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

			boolean coPhongSai = false;
		

				for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
				    String ngayCheckinStr = mdlPhongChon.getValueAt(i, 5).toString();
				    LocalDateTime ngayChkIn = LocalDateTime.parse(
				        ngayCheckinStr, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
				    );
	
				    // Nếu nhận phòng trong quá khứ hoặc tương lai (lệch hơn 60s)
				    if (ngayChkIn.isBefore(now.minusSeconds(60)) || ngayChkIn.isAfter(now.plusSeconds(60))) {
				        coPhongSai = true;
	
				        // Cập nhật lại về thời điểm hiện tại
				        datePickerCheckIn.setDateToToday();
				        timePickerCheckIn.setTimeToNow();
				        LocalDateTime newCheckIn = LocalDateTime.of(now.toLocalDate(), now.toLocalTime());
	
				        mdlPhongChon.setValueAt(
				            newCheckIn.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
				            i, 5
				        );
				    }
				}
	
				// Sau khi duyệt xong, nếu có dòng sai thì báo 1 lần
				if (coPhongSai) {
				    JOptionPane.showMessageDialog(this,
				        "Không thể nhận phòng trong quá khứ hoặc tương lai. Hệ thống đã cập nhật giờ nhận phòng về hiện tại.");
				    return false;
				}
				
		        ArrayList<String> danhSachPhongSai = new ArrayList<>();
		        for (int i =0 ; i< mdlPhongChon.getRowCount();i++) {
					String ngayCheckinStr = mdlPhongChon.getValueAt(i, 5).toString();
					LocalDateTime ngayChkIn = LocalDateTime.parse(ngayCheckinStr,
							DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
					String ngayTraPhongStr = mdlPhongChon.getValueAt(i, 6).toString();
					LocalDateTime ngayChkOut = LocalDateTime.parse(ngayTraPhongStr,DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
					String maPhong = mdlPhongChon.getValueAt(i, 0).toString();
					if (!qlDatPhong_dao.kiemTraPhongRanh(maPhong, ngayChkIn, ngayChkOut)) {
						danhSachPhongSai.add(mdlPhongChon.getValueAt(i, 1).toString());
					}
					
		        }
		        
		        if (!danhSachPhongSai.isEmpty()) {
					JOptionPane.showMessageDialog(this, "Phòng " + String.join(", ", danhSachPhongSai)
							+ " đã được đặt trong khoảng thời gian này. Vui lòng chọn lại giờ nhận phòng.");
					return false;
		        }
				
			

//			if (checkIn.isAfter(now.plusSeconds(60))) {
//				JOptionPane.showMessageDialog(this,
//						"Không thể nhận phòng trong tương lai. Vui lòng chọn lại giờ nhận phòng.");
//				datePickerCheckIn.setDateToToday();
//				timePickerCheckIn.setTimeToNow();
//				return false;
//			}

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
						JOptionPane.WARNING_MESSAGE);

				if (option == JOptionPane.NO_OPTION) {
					datePickerCheckIn.setDateToToday();
					timePickerCheckIn.setTimeToNow();
					return false;
				}
			}
		} else {
			LocalDateTime now = LocalDateTime.now();
		    ArrayList<String> danhSachPhongSai = new ArrayList<>();

		    for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
		        String ngayCheckinStr = mdlPhongChon.getValueAt(i, 5).toString();
		        LocalDateTime ngayChkIn = LocalDateTime.parse(
		            ngayCheckinStr, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
		        );

		        // Nếu giờ nhận không sau hiện tại → thêm vào danh sách sai
		        if (!ngayChkIn.isAfter(now)) {
		            danhSachPhongSai.add(mdlPhongChon.getValueAt(i, 1).toString()); // tên phòng
		        }
		    }

		    if (!danhSachPhongSai.isEmpty()) {
		        JOptionPane.showMessageDialog(this,
		             String.join(", ", danhSachPhongSai)
		            + " có giờ nhận không hợp lệ. Đặt trước chỉ áp dụng cho thời gian sau hiện tại.");
		        return false;
		    }


		}
		if (ngayCheckOut == null) {
			showMessage("Vui lòng chọn ngày check out", txtMess);
			return false;
		} else {
			showMessage("", txtMess);
		}

		if (!(tenKH.length() > 0)) {
			showMessage("Tên khách hàng không được trống", txtTen);
			return false;
		}
		if (!tenKH.matches(
				"^([AÁẠÀẢÃĂẮẶẰẲẴÂẤẬẦẨẪBCDĐEÉẸÈẺẼÊẾỆỀỂỄFGHIÍỊÌỈĨJKLMNOÓỌÒỎÕÔỐỘỒỔỖƠỚỢỜỞỠPQRSTUÚỤÙỦŨƯỨỰỪỬỮVWXYZ][aáạàảãăắặằẳẵâấậầẩẫbcdđeéẹèẻẽêếệềểễfghiíịìỉĩjklmnoóọòỏõôốộồổỗơớợờởỡpqrstuúụùủũưứựừửữvwxyz]*)(\\s[AÁẠÀẢÃĂẮẶẰẲẴÂẤẬẦẨẪBCDĐEÉẸÈẺẼÊẾỆỀỂỄFGHIÍỊÌỈĨJKLMNOÓỌÒỎÕÔỐỘỒỔỖƠỚỢỜỞỠPQRSTUÚỤÙỦŨƯỨỰỪỬỮVWXYZ][aáạàảãăắặằẳẵâấậầẩẫbcdđeéẹèẻẽêếệềểễfghiíịìỉĩjklmnoóọòỏõôốộồổỗơớợờởỡpqrstuúụùủũưứựừửữvwxyz]*)*$")) {
			showMessage("Mỗi chữ cái đầu trong tên phải viết hoa", txtTen);
			return false;
		} else {
			showMessage("", txtMess);
		}

		if (!(soCCCD.length() > 0)) {
			showMessage("Số CCCD không được để trống", txtSoCCCD);
			return false;
		} else if (!(soCCCD.matches("0\\d{11}"))) {
			showMessage("Sai định dạng CCCD", txtSoCCCD);
			return false;

		} else if (!(soCCCD.length() - 1 != 12)) {
			showMessage("Số CCCD phải đủ 12 số", txtSoCCCD);
			return false;
		} else {
			showMessage("", txtMess);
		}

		if (ngaySinh == null) {
			showMessage("Vui lòng nhập ngày sinh", txtMess);
			return false;
		} else {
			showMessage("", txtMess);
		}

		if (!(soDienThoai.length() > 0)) {
			showMessage("Vui lòng nhập số điện thoại", txtSoDienThoai);
			return false;
		} else if (!(soDienThoai.matches("(03|02|08|09|05|07)\\d{8}"))) {
			showMessage("Số điện thoại chưa đúng", txtSoDienThoai);
			return false;
		} else {
			showMessage("", txtMess);
		}

		LocalDateTime ngayGioCheckIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);
		LocalDateTime ngayGioCheckOut = LocalDateTime.of(ngayCheckOut, gioCheckOut);

		if (ngayGioCheckIn.isAfter(ngayGioCheckOut)) {
			showMessage("Ngày check in không được trước ngày check out", txtMess);
			return false;
		} else {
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

//	public void doiGioNhanPhongTrongBang(DefaultTableModel mdlPhongChon, JTable tblPhongChon) {
//		LocalDate ngayCheckIn = datePickerCheckIn.getDate();
//		LocalTime gioCheckIn = timePickerCheckIn.getTime();
//
//		if (ngayCheckIn == null) {
//			ngayCheckIn = LocalDate.now();
//			datePickerCheckIn.setDate(ngayCheckIn);
//		}
//		if (gioCheckIn == null) {
//			gioCheckIn = LocalTime.now();
//			timePickerCheckIn.setTime(gioCheckIn);
//		}
//
//		LocalDateTime checkIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);
//		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
//		String thoiGianCheckIn = checkIn.format(formatter);
//
//		for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
//			mdlPhongChon.setValueAt(thoiGianCheckIn, i, 5);
//		}
//
//	}
	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o == btnPhongTrong) {
			  LocalDate dateFrom = datePickerFrom.getDate();
		        LocalTime timeFrom = timePickerFrom.getTime();
		        LocalDate dateTo   = datePickerTo.getDate();
		        LocalTime timeTo   = timePickerTo.getTime();

		        if (dateFrom == null || timeFrom == null || dateTo == null || timeTo == null) {
		        
		            return;
		        }

		        LocalDateTime from = LocalDateTime.of(dateFrom, timeFrom);
		        LocalDateTime to   = LocalDateTime.of(dateTo, timeTo);

		        // Xác định tầng đang chọn
		        String selectedItem = cmbTang.getSelectedItem().toString();
		        ArrayList<Phong> dsPhongTrong;

		        if (selectedItem.equalsIgnoreCase("Tất cả")) {
		            dsPhongTrong = qlDatPhong_dao.getAllPhongTrong(from, to);
		        } else {
		            int tangChon = Integer.parseInt(selectedItem.replace("Tầng ", ""));
		            dsPhongTrong = qlDatPhong_dao.getPhongTrongTheoTang(tangChon, "", from, to);
		        }

		        // Hiển thị danh sách phòng trống lên giao diện
		        pMainCenter.removeAll();
		        for (Phong ph : dsPhongTrong) {
		            String tenPhong = "Phòng " + ph.getSoPhong();
		           
		            JPanel roomPanel = new JPanel(new BorderLayout());
		            roomPanel.setPreferredSize(new Dimension(200, 220));

		            JButton btnRoom = new JButton();
		            btnRoom.setPreferredSize(new Dimension(200, 200));
		            btnRoom.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		    		
					btnRoom.setOpaque(false);
					btnRoom.setContentAreaFilled(false);
					btnRoom.setBorderPainted(false);
					
					btnRoom.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		            btnRoom.setIcon(ICON_SAN_SANG); 
		        	btnRoom.addActionListener(a -> {
						JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(quanLyDatPhong.this);
						JDialog datPhong = new JDialog(parentFrame, "Đặt phòng", true);
						datPhong.getContentPane().setBackground(new Color(224, 224, 224));
						datPhong.setSize(1400, 950);
						datPhong.setLocationRelativeTo(this);

						datPhong.setLayout(new BorderLayout());
						
						
						datePickerCheckIn = new DatePicker();
						timePickerCheckIn = new TimePicker();

						datePickerCheckOut = new DatePicker();
						timePickerCheckOut = new TimePicker();
						datePickerCheckIn.setDate(datePickerFrom.getDate());
						timePickerCheckIn.setTime(timePickerFrom.getTime());
						datePickerCheckOut.setDate(datePickerTo.getDate());
						timePickerCheckOut.setTime(timePickerTo.getTime());
						LocalDateTime checkIn = LocalDateTime.of(datePickerCheckIn.getDate(), timePickerCheckIn.getTime());
						LocalDateTime checkOut = LocalDateTime.of(datePickerCheckOut.getDate(), timePickerCheckOut.getTime());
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
						
						datePickerCheckIn.getSettings().setVetoPolicy(new DateVetoPolicy() {
						    @Override
						    public boolean isDateAllowed(LocalDate date) {
						        // Chỉ cho phép chọn ngày <= hôm nay
						        return !date.isBefore(LocalDate.now());
						    }
						});
						datePickerCheckOut.getSettings().setVetoPolicy(new DateVetoPolicy() {
						    @Override
						    public boolean isDateAllowed(LocalDate date) {
						        // Chỉ cho phép chọn ngày <= hôm nay
						    	return !date.isBefore(LocalDate.now());
						    }
						});

						JPanel pTTDat = new JPanel(new BorderLayout());
						pTTDat.setOpaque(false);
					

						Box boxThongTinKH = Box.createVerticalBox();

						Border vien = BorderFactory.createLineBorder(Color.BLACK);
						boxThongTinKH
								.setBorder(BorderFactory.createTitledBorder(vien, "Chi tiết thông tin khách hàng"));

						pTTDat.add(boxThongTinKH, BorderLayout.CENTER);

						// Tiêu đề
						JLabel lblTitle = new JLabel("TẠO THÔNG TIN ĐẶT PHÒNG - " + tenPhong, SwingConstants.LEFT);
						lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
						lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
						lblTitle.setForeground(Color.RED);
						pTTDat.add(lblTitle, BorderLayout.NORTH);

						Box b1, b2, b3, b4, b5, bMess;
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

						String[] gt = { "Nam", "Nữ" };
						Dimension textField = new Dimension(300, 30);
						Dimension cmb = new Dimension(200, 30);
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
								"Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", "Vĩnh Long", "Vĩnh Phúc", "Yên Bái", "Khác"
						};
						b3.add(cmbQueQuan = new JComboBox<String>(tinhThanh));
						cmbQueQuan.setPreferredSize(cmb);
						cmbQueQuan.setMaximumSize(cmb);
						cmbQueQuan.setMinimumSize(cmb);
						b3.setAlignmentX(Component.LEFT_ALIGNMENT);
						b3.setAlignmentY(Component.TOP_ALIGNMENT);

						boxThongTinKH.add(Box.createVerticalStrut(10));

						JLabel lblNgaySinh, lblQuocTich;

						datePickerNgaySinh = new DatePicker();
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
								"Khác" };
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

						// Chỉnh label đều bên trái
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

						// Chỉnh label đều bên phải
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

						Box b6, b7, b8;

						thongTinPhongThem.setBorder(BorderFactory.createTitledBorder(vien, "Thêm phòng thuê khác"));
						thongTinPhongThem.add(Box.createVerticalStrut(10));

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
						
						

						Box bFilterFrom = Box.createHorizontalBox();
						DatePicker dateFilterFrom = new DatePicker();
						dateFilterFrom.setDate(datePickerCheckIn.getDate());
						TimePicker timeFilterFrom = new TimePicker();
						timeFilterFrom.setTime(timePickerCheckIn.getTime());
						LocalDateTime timefrom = LocalDateTime.of(dateFilterFrom.getDate(), timeFilterFrom.getTime());

						bFilterFrom.add(new JLabel("Từ ngày: "));
						bFilterFrom.add(dateFilterFrom);
						bFilterFrom.add(Box.createHorizontalStrut(5));
						bFilterFrom.add(new JLabel("Từ giờ: "));
						bFilterFrom.add(timeFilterFrom);

						Box bFilterTo = Box.createHorizontalBox();
						DatePicker dateFilterTo = new DatePicker();
						dateFilterTo.setDate(datePickerCheckOut.getDate());
						TimePicker timeFilterTo = new TimePicker();
						timeFilterTo.setTime(timePickerCheckOut.getTime());
						LocalDateTime timeto = LocalDateTime.of(dateFilterTo.getDate(), timePickerTo.getTime());
						
						dateFilterFrom.getSettings().setVetoPolicy(new DateVetoPolicy() {
						    @Override
						    public boolean isDateAllowed(LocalDate date) {
						        // Chỉ cho phép chọn ngày <= hôm nay
						        return !date.isBefore(LocalDate.now());
						    }
						});
						dateFilterTo.getSettings().setVetoPolicy(new DateVetoPolicy() {
						    @Override
						    public boolean isDateAllowed(LocalDate date) {
						        // Chỉ cho phép chọn ngày <= hôm nay
						    	return !date.isBefore(LocalDate.now());
						    }
						});

						bFilterTo.add(new JLabel("Đến ngày: "));
						bFilterTo.add(dateFilterTo);
						bFilterTo.add(Box.createHorizontalStrut(5));
						bFilterTo.add(new JLabel("Đến giờ: "));
						bFilterTo.add(timeFilterTo);

						// Thêm vào panel chính
						thongTinPhongThem.add(Box.createVerticalStrut(20));
						thongTinPhongThem.add(bFilterFrom);
						thongTinPhongThem.add(Box.createVerticalStrut(10));
						thongTinPhongThem.add(bFilterTo);
						
						String[] col = { "Mã phòng", "Số phòng", "Loại phòng", "Giá" };
						DefaultTableModel mdlPhongThem = new DefaultTableModel(col, 0);
						tblPhongThem = new JTable();
						JScrollPane scrPhongThem = new JScrollPane(tblPhongThem);
						scrPhongThem.setViewportView(tblPhongThem = new JTable(mdlPhongThem));
						tblPhongThem.setPreferredScrollableViewportSize(new Dimension(450, 200));
						tblPhongThem.setDefaultEditor(Object.class, null);
						tblPhongThem.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

						b7.add(scrPhongThem);

						pTTDat.add(thongTinPhongThem, BorderLayout.EAST);

						b7.setAlignmentX(Component.CENTER_ALIGNMENT);
						b7.setAlignmentY(Component.CENTER_ALIGNMENT);

						thongTinPhongThem.add(Box.createVerticalStrut(3));
						thongTinPhongThem.add(b8 = Box.createHorizontalBox());
						JButton btnThem = new JButton("Thêm phòng");

						b8.add(btnThem);
						// btnThem.setOpaque(false);
						// btnThem.setContentAreaFilled(false);
						// btnThem.setBorderPainted(false);
						btnThem.setBackground(new Color(235, 214, 157));
						b8.setAlignmentX(Component.RIGHT_ALIGNMENT);
						b8.setAlignmentY(Component.BOTTOM_ALIGNMENT);

						// Chi tiet phong them

						JComboBox cmbPhongChonDichVu;

						cmbPhongChonDichVu = new JComboBox<String>();
						cmbPhongChonDichVu.addItem("");

						Box chiTietPhong;
						Box b9, b10;
						chiTietPhong = Box.createVerticalBox();
						chiTietPhong.setPreferredSize(new Dimension(300, 400));
						chiTietPhong.setMaximumSize(new Dimension(300, 400));
						chiTietPhong.setMinimumSize(new Dimension(300, 400));

						chiTietPhong.setBorder(BorderFactory.createTitledBorder(vien, "Thông tin các phòng được chọn"));

						String[] column = { "Mã phòng", "Tên phòng", "Loại Phòng", "Tầng", "Giá", "Ngày check in",
								"Ngày check out","Số ngày ở" };
						mdlPhongChon = new DefaultTableModel(column, 0);

						JScrollPane scrPhongChon = new JScrollPane(tblPhongChon);

						scrPhongChon.setViewportView(tblPhongChon = new JTable(mdlPhongChon));
						tblPhongChon.setPreferredScrollableViewportSize(new Dimension(300, 500));
						tblPhongChon.setFillsViewportHeight(true);
						tblPhongChon.setDefaultEditor(Object.class, null);
						
						chiTietPhong.add(b9 = Box.createHorizontalBox());
						b9.add(scrPhongChon);

						DecimalFormat df = new DecimalFormat("#,###");
						String giaFormatted = df.format(ph.getLoaiPhong().getGiaPhong()) + " VNĐ";
						DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
						double soNgayO = Duration.between(checkIn, checkOut).toHours() / 24.0;
						if (soNgayO < 1) {
							soNgayO = 1;
						}
						String hienThiSoNgayO = String.format("%.1f ngày", soNgayO);
						LocalDateTime ngaygiocheckout = LocalDateTime.of(datePickerCheckOut.getDate(),
								timePickerCheckOut.getTime());
							
						// Tạo dòng dữ liệu
						Object[] row = {
								ph.getMaPhong(),
								"Phòng " + ph.getSoPhong(),
								ph.getLoaiPhong().getTenLoaiPhong(),
								ph.getTang(),
								giaFormatted,
								dtf.format(checkIn), dtf.format(ngaygiocheckout), hienThiSoNgayO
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
						bangDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Thông tin dịch vụ của phòng"));
						bangDichVu.add(b11 = Box.createHorizontalBox());
						String[] colDichVu = { "Số phòng", "Tầng", "Tên dịch vụ", "Loại dịch vụ", "Số lượng",
								"Đơn vị tính", "Giá", "Thời gian đặt" };
						mdlDichVu = new DefaultTableModel(colDichVu, 0);
						JScrollPane scrDichVu = new JScrollPane(tblDichVu);
						scrDichVu.setViewportView(tblDichVu = new JTable(mdlDichVu));
						tblDichVu.setPreferredScrollableViewportSize(new Dimension(300, 300));
						tblDichVu.setDefaultEditor(Object.class, null);
						b11.add(scrDichVu);
						pFooter.add(bangDichVu, BorderLayout.CENTER);

						Box chonDichVu = Box.createVerticalBox();
						JLabel lblChonDichVu, lblPhongChonDichVu, lblLoaiDichVu;
						JComboBox cmbChonDichVu, cmbLoaiDichVu;

						chonDichVu.setBorder(BorderFactory.createTitledBorder(vien, "Chọn dịch vụ"));
						chonDichVu.setPreferredSize(new Dimension(600, 100));
						chonDichVu.setMaximumSize(new Dimension(600, 100));
						chonDichVu.setMinimumSize(new Dimension(600, 100));
						Box b12, b13, b14, b15, b16;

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
						cmbChonDichVu.setPreferredSize(new Dimension(300, 40));
						cmbChonDichVu.setMaximumSize(new Dimension(300, 40));
						cmbChonDichVu.setMinimumSize(new Dimension(300, 40));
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
						JButton btnDatPhong = new JButton("ĐẶT PHÒNG");
						btnDatPhong.setBackground(new Color(42, 98, 120));
						btnDatPhong.setFont(new Font("Segoe UI", Font.BOLD, 20));
						btnDatPhong.setForeground(Color.white);	
						JButton btnDatTruoc = new JButton("ĐẶT TRƯỚC");
						btnDatTruoc.setBackground(new Color(255, 5, 5));
						btnDatTruoc.setFont(new Font("Segoe UI", Font.BOLD, 20));
						btnDatTruoc.setForeground(Color.white);
//						JButton btnHuy = new JButton("HỦY");
//						btnHuy.setBackground(new Color(64, 16, 48));
//						btnHuy.setFont(new Font("Segoe UI", Font.BOLD, 20));
//						btnHuy.setForeground(Color.white);

						nutHoanThanh.add(btnDatPhong);
						nutHoanThanh.add(btnDatTruoc);
//						nutHoanThanh.add(btnHuy);

						pFooter.add(nutHoanThanh, BorderLayout.SOUTH);

						ArrayList<DichVu> dsDv = qlDatPhong_dao.getAllDichVu();
						for (DichVu dsdv : dsDv) {
							cmbChonDichVu.addItem(dsdv.getTenDV());
						}

						chonDichVu.add(b15 = Box.createHorizontalBox());
						JLabel lblsoLuongDV = new JLabel("Số lượng:");
						SpinnerModel spinnerModel = new SpinnerNumberModel(0, 0, 100, 1);
						JSpinner soLuongDVSpinner = new JSpinner(spinnerModel);
						soLuongDVSpinner.setFont(new Font("Segoe UI", Font.BOLD, 15));
						JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) soLuongDVSpinner.getEditor();
						editor.getTextField().setEditable(false);

						b15.add(lblsoLuongDV);
						b15.add(Box.createHorizontalStrut(10));
						b15.add(soLuongDVSpinner);
						soLuongDVSpinner.setPreferredSize(new Dimension(50, 50));
						soLuongDVSpinner.setMaximumSize(new Dimension(50, 50));
						soLuongDVSpinner.setMinimumSize(new Dimension(50, 50));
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
						datPhong.add(chiTietPhong, BorderLayout.CENTER);
						datPhong.add(pFooter, BorderLayout.SOUTH);

						cmbLoaiDichVu.addActionListener(b -> {
							String loaidv = cmbLoaiDichVu.getSelectedItem().toString();
							if (loaidv.equalsIgnoreCase("Tất cả")) {
								cmbChonDichVu.removeAllItems();
								for (DichVu dsdv : dsDv) {
									cmbChonDichVu.addItem(dsdv.getTenDV());
								}
							} else {
								ArrayList<DichVu> dsDvTheoLoai = qlDatPhong_dao.getDichVuTheoLoai(loaidv);
								cmbChonDichVu.removeAllItems();
								for (DichVu dsdvtheoloai : dsDvTheoLoai) {
									cmbChonDichVu.addItem(dsdvtheoloai.getTenDV());
								}
							}
						});

						cmbTang.addItem("");
						for (Integer t : dsTang) {
							cmbTang.addItem("Tầng " + t);
						}

						cmbTang.addActionListener(b -> {
							String tangStr = (String) cmbTang.getSelectedItem();
							if (tangStr.equals("")) {
								mdlPhongThem.setRowCount(0);
							} else {
								int tangChon = Integer.parseInt(tangStr.replace("Tầng ", ""));
								ArrayList<Phong> dsPhongTrongg = qlDatPhong_dao.getPhongTrongTheoTang(tangChon,
										ph.getMaPhong(), timefrom, timeto);
								mdlPhongThem.setRowCount(0);
								for (Phong phh : dsPhongTrongg) {
									Object[] dong = { ph.getMaPhong(), ph.getSoPhong(),
											ph.getLoaiPhong().getTenLoaiPhong(), giaFormatted };
									mdlPhongThem.addRow(dong);
								}

							}
						});
						
						// Date From
						dateFilterFrom.addDateChangeListener(b -> {
						    if (dateFilterFrom.getDate() == null || timeFilterFrom.getTime() == null 
						        || dateFilterTo.getDate() == null || timeFilterTo.getTime() == null) {
						        return;
						    }
						    LocalDateTime fr = LocalDateTime.of(dateFilterFrom.getDate(), timeFilterFrom.getTime());
						    LocalDateTime t   = LocalDateTime.of(dateFilterTo.getDate(), timeFilterTo.getTime());
						    if (fr.isAfter(t)) {
						        LocalDateTime newTo = fr.plusDays(1);
						        dateFilterTo.setDate(t.toLocalDate());
						       
						        t = newTo;
						    }

						    capNhatBangPhong(cmbTang, mdlPhongThem, ph, fr, t);
						    capNhatGioPhongChonTheoDong(fr, t);
						  
						});

						// Time From
						timeFilterFrom.addTimeChangeListener(b -> {
						    if (dateFilterFrom.getDate() == null || timeFilterFrom.getTime() == null 
						        || dateFilterTo.getDate() == null || timeFilterTo.getTime() == null) {
						        return;
						    }
						    LocalDateTime fr = LocalDateTime.of(dateFilterFrom.getDate(), timeFilterFrom.getTime());
						    LocalDateTime t   = LocalDateTime.of(dateFilterTo.getDate(), timeFilterTo.getTime());
						    capNhatBangPhong(cmbTang, mdlPhongThem, ph, fr, t);
						    capNhatGioPhongChonTheoDong(fr, t);
						   
						});

						// Date To
						dateFilterTo.addDateChangeListener(b -> {
						    if (dateFilterFrom.getDate() == null || timeFilterFrom.getTime() == null 
						        || dateFilterTo.getDate() == null || timeFilterTo.getTime() == null) {
						        return;
						    }
						    LocalDateTime fr = LocalDateTime.of(dateFilterFrom.getDate(), timeFilterFrom.getTime());
						    LocalDateTime t   = LocalDateTime.of(dateFilterTo.getDate(), timeFilterTo.getTime());
						    capNhatBangPhong(cmbTang, mdlPhongThem, ph, fr, t);
						    capNhatGioPhongChonTheoDong(fr, t);
						  
						});

						// Time To
						timeFilterTo.addTimeChangeListener(b -> {
						    if (dateFilterFrom.getDate() == null || timeFilterFrom.getTime() == null 
						        || dateFilterTo.getDate() == null || timeFilterTo.getTime() == null) {
						        return;
						    }
						    LocalDateTime fr = LocalDateTime.of(dateFilterFrom.getDate(), timeFilterFrom.getTime());
						    LocalDateTime t   = LocalDateTime.of(dateFilterTo.getDate(), timeFilterTo.getTime());
						    capNhatBangPhong(cmbTang, mdlPhongThem, ph, fr, t);
						    capNhatGioPhongChonTheoDong(fr, t);
						   
						});
						
						
						

						btnKiemTra.addActionListener(b -> {
							String soCCCD = txtSoCCCD.getText().trim();
							if (!(soCCCD.length() > 0)) {
								JOptionPane.showMessageDialog(this, "Vui lòng nhập số CCCD của khách hàng để kiểm tra");
								txtSoCCCD.requestFocus();
								return;
							} else if (!(soCCCD.matches("0\\d{11}"))) {
								JOptionPane.showMessageDialog(this, "Số CCCD phải đủ 12 số");
								txtSoCCCD.requestFocus();
								return;
							}
							if (qlKhachHang_dao.kiemTraKhachHangTrongDB(soCCCD)) {
								txtSoCCCD.setEditable(false);
								JOptionPane.showMessageDialog(this, "Khách hàng đã có trong hệ thống");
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

							} else {
								JOptionPane.showMessageDialog(this,
										"Khách hàng chưa có trong hệ thống! Vui lòng nhập thông tin khách hàng");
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

						btnThem.addActionListener(b -> {
						    int[] dongChon = tblPhongThem.getSelectedRows();
						    if (dongChon.length == 0) {
						        JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng cần thêm");
						        return;
						    }

						    LocalDate ngayCheckIn = dateFilterFrom.getDate();
						    LocalTime gioCheckIn = timeFilterFrom.getTime();
						    LocalDate ngayCheckOut = dateFilterTo.getDate();
						    LocalTime gioCheckOut = timeFilterTo.getTime();

						    if (ngayCheckIn == null || gioCheckIn == null || ngayCheckOut == null || gioCheckOut == null) {
						        JOptionPane.showMessageDialog(this, "Vui lòng chọn đầy đủ ngày giờ check-in và check-out");
						        return;
						    }

						    LocalDateTime ngayGioCheckIn = LocalDateTime.of(ngayCheckIn, gioCheckIn);
						    LocalDateTime ngayGioCheckOut = LocalDateTime.of(ngayCheckOut, gioCheckOut);
						    double songayo = Duration.between(ngayGioCheckIn, ngayGioCheckOut).toHours() / 24.0;
						    String hienthiSoNgay = String.format("%.1f ngày", songayo);

						    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
						    String thoiGianCheckIn = ngayGioCheckIn.format(formatter);
						    String thoiGianCheckOut = ngayGioCheckOut.format(formatter);

						    for (int r : dongChon) {
						        String maphong   = (String) tblPhongThem.getValueAt(r, 0);
						        String tenphong  = (String) tblPhongThem.getValueAt(r, 1);
						        String loaiphong = (String) tblPhongThem.getValueAt(r, 2);
						        String t      = (String) cmbTang.getSelectedItem();
						        String gia       = (String) tblPhongThem.getValueAt(r, 3);

						        Object[] thongTinChon = {
						            maphong, "Phòng " + tenphong, loaiphong,
						            t.replaceAll("Tầng ", ""), gia, thoiGianCheckIn, thoiGianCheckOut, hienthiSoNgay
						        };
						        mdlPhongChon.addRow(thongTinChon);
						        cmbPhongChonDichVu.addItem("Phòng " + tenphong);
						    }

						   
						    for (int i = dongChon.length-1; i >= 0; i--) {
						        mdlPhongThem.removeRow(dongChon[i]);
						    }

						    int soluongphongdat = mdlPhongChon.getRowCount();
						    lblSo.setText(String.valueOf(soluongphongdat));
						});


						btnXoaPhong.addActionListener(b -> {
							int dongChon = tblPhongChon.getSelectedRow();
							if (dongChon == -1 || dongChon == 0) {
								return;
							} else {
								String soPhongXoa = tblPhongChon.getValueAt(dongChon, 1).toString();
								mdlPhongChon.removeRow(dongChon);
								int soLuongPhongDat = mdlPhongChon.getRowCount();
								cmbPhongChonDichVu.removeItem(soPhongXoa);
								lblSo.setText(String.valueOf(soLuongPhongDat));

							}
						});

						btnThemDichVu.addActionListener(b -> {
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
							DecimalFormat dff = new DecimalFormat("#,###");
							
							

							ArrayList<DichVu> danhsachDichVu = loaiChon.equalsIgnoreCase("Tất cả")
									? qlDatPhong_dao.getAllDichVu()
									: qlDatPhong_dao.getDichVuTheoLoai(loaiChon);

							for (DichVu dsdv : danhsachDichVu) {
								if (dsdv.getTenDV().equalsIgnoreCase(tenDVChon)) {
									String soPhong = itemChonPhong.toString().replace("Phòng ", "");
									int t = qlDatPhong_dao.getTangTheoPhong(soPhong);

									int soLuongDV = Integer.parseInt(soLuongDVSpinner.getValue().toString());
									if (soLuongDV == 0) {
										JOptionPane.showMessageDialog(this, "Vui lòng chọn số lượng phù hợp");
										return;
									}

									String thoiGianCheckIn = "";

									for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
										String tenPhongTrongBang = mdlPhongChon.getValueAt(i, 1).toString();
										if (tenPhongTrongBang.equalsIgnoreCase(itemChonPhong)) {
											thoiGianCheckIn = mdlPhongChon.getValueAt(i, 5).toString();
											break;
										}

									}

									String giaFormat = dff.format(dsdv.getGiaDV()) + " VNĐ";
									Object[] rowDichVu = {
											itemChonPhong.toString(),
											t,
											dsdv.getTenDV(),
											dsdv.getLoaiDichVu().getTenLoaiDV(),
											soLuongDV, dsdv.getDonViTinh().getTenDVT(),
//											df.format(dsdv.getGiaDV()),
											giaFormat,
											thoiGianCheckIn
									};

									mdlDichVu.addRow(rowDichVu);
									break;
								}
							}
						});

//						btnHuy.addActionListener(a -> {
//							datPhong.dispose();
//						});

						btnDatPhong.addActionListener(b -> {
//							if (!(txtSoCCCD.getText().trim().length() > 0)) {
//								JOptionPane.showMessageDialog(this, "Vui lòng nhập số CCCD của khách hàng để kiểm tra");
//								txtSoCCCD.requestFocus();
//								return;
//							}
//							if (txtSoCCCD.getText().trim().length() > 0 && !txtTen.isEditable()
//									&& !(txtTen.getText().trim().length() > 0)) {
//								JOptionPane.showMessageDialog(this, "Vui lòng kiểm tra khách hàng");
//								txtSoCCCD.requestFocus();
//								return;
//							}
							
							if (btnKiemTra.isShowing()) {
								JOptionPane.showMessageDialog(this,
										" Vui lòng nhập số CCCD của khách hàng để kiểm tra");
								return;
							}
							
							
							if (validData(true)) {
						        try {
						            KhachHang kh;
						            if (!qlDatPhong_dao.kiemTraKhachHangTrongDB(txtSoCCCD.getText())) {
						             
						                kh = revertFromField(true);
						                if (qlKhachHang_dao.taoKhachHang(kh)) {
						                    themCacChiTiet(kh); 
						                }
						            } else {
						             
						                kh = revertFromField(false);
						                themCacChiTiet(kh); 
						            }

						            reloadPhongTheoThoiGian(pMainCenter);
						            JOptionPane.showMessageDialog(this, "Đặt phòng thành công!");
						            datPhong.dispose();

						        } catch (Exception ex) {
						            ex.printStackTrace();
						            JOptionPane.showMessageDialog(this, "Đã có lỗi xảy ra trong lúc đặt phòng");
						        }
						    }

						});
//						btnDatTruoc.addActionListener(b -> {
//							if (btnKiemTra.isShowing()) {
//								JOptionPane.showMessageDialog(this,
//										" Vui lòng nhập số CCCD của khách hàng để kiểm tra");
//								return;
//							}
//							
//							if (validData(false)) {
//								try {
//									StringBuilder sb = new StringBuilder("Chi tiết tiền cọc:\n");
//									double tongTienCoc = 0;
//									for (int i = 0; i < mdlPhongChon.getRowCount(); i++) {
//										String giaPhongStr = mdlPhongChon.getValueAt(i, 4).toString()
//												.replace(" VNĐ", "").replace(",", "");
//										double giaPhong = Double.parseDouble(giaPhongStr);
//										String soNgayOstr = mdlPhongChon.getValueAt(i, 7).toString().replace(" ngày",
//												"");
//										double songayO = Double.parseDouble(soNgayOstr);
//										double tienCocPhong = giaPhong * songayO * 0.7;
//									
//										tongTienCoc += tienCocPhong;
//										sb.append(mdlPhongChon.getValueAt(i, 1)).append(": ").append(df.format(tienCocPhong)).append("\n");												
//									}
//									sb.append("\nTổng tiền cọc: ").append(df.format(tongTienCoc));
//									
//									int option = JOptionPane.showConfirmDialog(this, sb.toString(), "Xác nhận tiền cọc",
//											JOptionPane.YES_NO_OPTION);
//									if (option == JOptionPane.YES_OPTION) {
//										if (!qlDatPhong_dao.kiemTraKhachHangTrongDB(txtSoCCCD.getText())) {
//											KhachHang kh = revertFromField(true);
//											PhieuDatPhong pd = taoPhieuDat(kh,"TTP001");
//
//											if (qlKhachHang_dao.taoKhachHang(kh)
//													&& qlDatPhong_dao.taoPhieuDatPhong(pd)) {
//												themcacchitietdattruoc(pd);
//												
//
//				
//											}
//										} else {
//											KhachHang kh = revertFromField(false);
//											PhieuDatPhong pd = taoPhieuDat(kh,"TTP001");
//											if (qlDatPhong_dao.taoPhieuDatPhong(pd)) {
//												themcacchitietdattruoc(pd);
//												
//
//								
//											}
//										}
//									}
//									
//
//									reloadPhongTheoThoiGian(pMainCenter);
//
//
//
//							            JOptionPane.showMessageDialog(this, "Đặt trước thành công!");
//							            datPhong.dispose();
//									
//								} catch (Exception ex) {
//									ex.printStackTrace();
//									JOptionPane.showMessageDialog(this, "Đã có lỗi xảy ra trong lúc đặt phòng");
//								}
//							}
//						});

						btnXoaDichVu.addActionListener(b -> {
							int dongChon = tblDichVu.getSelectedRow();
							if (dongChon == -1) {
								JOptionPane.showMessageDialog(this, "Vui lòng chọn dịch vụ cần xóa!");
								return;
							} else {
								mdlDichVu.removeRow(dongChon);
							}
						});

						datePickerCheckIn.addDateChangeListener(b -> {
							int phongChon = tblPhongChon.getSelectedRow();
							if (phongChon == -1)
								phongChon = 0;

							LocalDate ngayCheckIn = datePickerCheckIn.getDate();
							LocalTime gioCheckIn = timePickerCheckIn.getTime();
							LocalDate ngayCheckOut = datePickerCheckOut.getDate();
							LocalTime gioCheckOut = timePickerCheckOut.getTime();

							if (ngayCheckIn == null || gioCheckIn == null || ngayCheckOut == null || gioCheckOut == null)
								
								return;


							if ( ngayCheckIn.isAfter(ngayCheckOut)) {
								JOptionPane.showMessageDialog(this, "Ngày check-in phải trước ngày check-out");
								datePickerCheckIn.clear();
								return;
							}

					
								capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut,
										timePickerCheckOut,
										mdlPhongChon, mdlDichVu, mdlPhongChon.getValueAt(phongChon, 1).toString(),
										phongChon);
							
						
						});

						timePickerCheckIn.addTimeChangeListener(b -> {
						    int phongChon = tblPhongChon.getSelectedRow();
						    if (phongChon == -1) phongChon = 0;

						    LocalDate ngayCheckIn = datePickerCheckIn.getDate();
						    LocalTime gioCheckIn = timePickerCheckIn.getTime();
						    LocalDate ngayCheckOut = datePickerCheckOut.getDate();
						    LocalTime gioCheckOut = timePickerCheckOut.getTime();

						    if (ngayCheckIn == null || gioCheckIn == null || ngayCheckOut == null || gioCheckOut == null) return;

						    if (ngayCheckIn.isEqual(ngayCheckOut) && !gioCheckIn.isBefore(gioCheckOut)) {
						        JOptionPane.showMessageDialog(this, "Giờ check-in phải trước giờ check-out");
						        timePickerCheckIn.clear();
						        return;
						    }

						    capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut,
						                         timePickerCheckOut, mdlPhongChon, mdlDichVu,
						                         mdlPhongChon.getValueAt(phongChon, 1).toString(), phongChon);
						});


						datePickerCheckOut.addDateChangeListener(b -> {
						    int phongChon = tblPhongChon.getSelectedRow();
						    if (phongChon == -1) phongChon = 0;

						    LocalDate ngayCheckOut = datePickerCheckOut.getDate();
						    LocalDate ngayCheckIn  = datePickerCheckIn.getDate();

						    if (ngayCheckOut == null || ngayCheckIn == null) return;

						    if (ngayCheckOut.isBefore(LocalDate.now())) {
						        JOptionPane.showMessageDialog(this, "Ngày check-out phải sau ngày hiện tại");
						        datePickerCheckOut.clear();
						        return;
						    }

						    if (ngayCheckOut.isBefore(ngayCheckIn) || (ngayCheckOut.isEqual(ngayCheckIn) && timePickerCheckIn.getTime().isAfter(timePickerCheckOut.getTime()))) {
						        JOptionPane.showMessageDialog(this, "Ngày check-out phải sau ngày check-in");
						        datePickerCheckOut.clear();
						        return;
						    }

						    capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut,
						                         timePickerCheckOut, mdlPhongChon, mdlDichVu,
						                         mdlPhongChon.getValueAt(phongChon, 1).toString(), phongChon);
						});

						timePickerCheckOut.addTimeChangeListener(b -> {
						    int phongChon = tblPhongChon.getSelectedRow();
						    if (phongChon == -1) phongChon = 0;

						    LocalDate ngayCheckIn  = datePickerCheckIn.getDate();
						    LocalTime gioCheckIn   = timePickerCheckIn.getTime();
						    LocalDate ngayCheckOut = datePickerCheckOut.getDate();
						    LocalTime gioCheckOut  = timePickerCheckOut.getTime();

						    if (ngayCheckOut == null || gioCheckOut == null || ngayCheckIn == null || gioCheckIn == null) return;

						    if (ngayCheckIn.isEqual(ngayCheckOut) && !gioCheckOut.isAfter(gioCheckIn)) {
						        JOptionPane.showMessageDialog(this, "Giờ check-out phải sau giờ check-in");
						        timePickerCheckOut.clear();
						        return;
						    }

						    capNhatThoiGianPhong(datePickerCheckIn, timePickerCheckIn, datePickerCheckOut,
						                         timePickerCheckOut, mdlPhongChon, mdlDichVu,
						                         mdlPhongChon.getValueAt(phongChon, 1).toString(), phongChon);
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
							btnRoom.setFont(new Font("Arial", Font.BOLD, 16));
						}

						@Override
						public void mouseExited(MouseEvent e) {
							btnRoom.setIcon(ICON_SAN_SANG);
							btnRoom.setText("");
							btnRoom.setOpaque(false);
						}
					});
 
		            
		            btnRoom.setVerticalAlignment(SwingConstants.CENTER);
					btnRoom.setHorizontalAlignment(SwingConstants.CENTER);

					JLabel lblPhong = new JLabel(tenPhong);
					lblPhong.setHorizontalAlignment(SwingConstants.CENTER);
					lblPhong.setFont(new Font("Arial", Font.BOLD, 14));
					// add vào panel
					roomPanel.add(btnRoom, BorderLayout.CENTER);
					roomPanel.add(lblPhong, BorderLayout.SOUTH);

		          

		            pMainCenter.add(roomPanel);
		        }

		        pMainCenter.revalidate();
		        pMainCenter.repaint();

				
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