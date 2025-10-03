package gui;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class quanLyPhong extends JFrame implements ActionListener {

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
	private JLabel lblimgnv;

	public quanLyPhong() {
		setTitle("HỆ THỐNG QUẢN LÝ KHÁCH SẠN MINH TÂM MASSAGE");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1600,900);
		setLocationRelativeTo(null);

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
		itemphieudatphong = new JMenuItem("Phiếu đặt phòng", resizeIcon(imgPhieuDatPhong, 20, 20));
		
		//xuly
		itemdatphong = new JMenuItem("Đặt phòng", resizeIcon(imgDatPhong, 20, 20));
		itemhoadon = new JMenuItem("Hóa đơn", resizeIcon(imgHoaDon, 20, 20));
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
		
		xuly.add(itemdatphong);
		xuly.add(itemhoadon);
		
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

		itemdatphong.setFont(itemFont);
		itemhoadon.setFont(itemFont);

		doanhthu.setFont(itemFont);
		itemDoanhThuNgay.setFont(itemFont);
		itemDoanhThuThang.setFont(itemFont);
		itemDoanhThuNam.setFont(itemFont);
		itemkhachhang.setFont(itemFont);
		

		 // ========== MAIN LAYOUT ==========
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 20, 20)); 
       
        JPanel box1 = new JPanel();
        box1.setLayout(new BoxLayout(box1, BoxLayout.Y_AXIS)); // Sắp xếp theo chiều dọc
        box1.setBackground(Color.decode("#caedd3"));

        // Thêm padding cho toàn bộ panel
        box1.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Khai báo textfield với kích thước dài hơn
        JTextField txtMaPhong = new JTextField();
        txtMaPhong.setPreferredSize(new Dimension(1000, 25));

        JTextField txtSoPhong = new JTextField();
        txtSoPhong.setPreferredSize(new Dimension(1000, 25));

        JTextField txtLoaiPhong = new JTextField();
        txtLoaiPhong.setPreferredSize(new Dimension(1000, 25));

        JTextField txtTrangThai = new JTextField();
        txtTrangThai.setPreferredSize(new Dimension(1000, 25));

        JTextField txtGiaPhong = new JTextField();
        txtGiaPhong.setPreferredSize(new Dimension(1000, 25));

        // Tạo các panel con để chứa label và text field theo hàng ngang
        JPanel row1 = new JPanel();
        row1.setLayout(new BoxLayout(row1, BoxLayout.X_AXIS));
        row1.add(new JLabel("Mã phòng: "));
        row1.add(Box.createHorizontalStrut(10)); // Khoảng cách giữa label và text field
        row1.add(txtMaPhong);

        JPanel row2 = new JPanel();
        row2.setLayout(new BoxLayout(row2, BoxLayout.X_AXIS));
        row2.add(new JLabel("Số phòng: "));
        row2.add(Box.createHorizontalStrut(10));
        row2.add(txtSoPhong);

        JPanel row3 = new JPanel();
        row3.setLayout(new BoxLayout(row3, BoxLayout.X_AXIS));
        row3.add(new JLabel("Loại phòng: "));
        row3.add(Box.createHorizontalStrut(10));
        row3.add(txtLoaiPhong);

        JPanel row4 = new JPanel();
        row4.setLayout(new BoxLayout(row4, BoxLayout.X_AXIS));
        row4.add(new JLabel("Trạng thái: "));
        row4.add(Box.createHorizontalStrut(10));
        row4.add(txtTrangThai);

        JPanel row5 = new JPanel();
        row5.setLayout(new BoxLayout(row5, BoxLayout.X_AXIS));
        row5.add(new JLabel("Giá phòng: "));
        row5.add(Box.createHorizontalStrut(10));
        row5.add(txtGiaPhong);

        row1.setBackground(Color.decode("#caedd3"));
        row2.setBackground(Color.decode("#caedd3"));
        row3.setBackground(Color.decode("#caedd3"));
        row4.setBackground(Color.decode("#caedd3"));
        row5.setBackground(Color.decode("#caedd3"));


        // Thêm các hàng vào box1
        box1.add(row1);
        box1.add(Box.createVerticalStrut(150)); 
        box1.add(row2);
        box1.add(Box.createVerticalStrut(150));
        box1.add(row3);
        box1.add(Box.createVerticalStrut(150));
        box1.add(row4);
        box1.add(Box.createVerticalStrut(150));
        box1.add(row5);

        // ==== Box2: Panel phụ ====
        JPanel box2 = new JPanel();
        box2.setLayout(new BoxLayout(box2, BoxLayout.Y_AXIS));
//        box2.setBackground(Color.decode("#a19aed"));
        box2.add(new JLabel("Danh sách phòng"));
        box2.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));




        String[] columnNames = {"Mã phòng", "Số phòng", "Loại phòng", "Trạng thái", "Giá phòng"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        Object[] row1Data = {"MP001", "101", "VIP", "Trống", "500000"};
        Object[] row2Data = {"MP002", "102", "Thường", "Đã đặt", "300000"};
        Object[] row3Data = {"MP003", "103", "Đặc biệt", "Trống", "700000"};
        tableModel.addRow(row1Data);
        tableModel.addRow(row2Data);
        tableModel.addRow(row3Data);

        JTable table = new JTable(tableModel);
        table.setPreferredScrollableViewportSize(new Dimension(500, 400));
        table.setFillsViewportHeight(true);
        table.setBackground(Color.decode("#cecafa"));

        JScrollPane scrollPane = new JScrollPane(table);
        box2.add(scrollPane);
        box2.add(Box.createVerticalStrut(350));
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new BoxLayout(searchPanel, BoxLayout.X_AXIS));
        JTextField searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(100, 25));
        JButton searchButton = new JButton("Tìm kiếm phòng");
        searchButton.setBackground(Color.decode("#5ad2ed"));
        searchPanel.add(new JLabel("Nhập mã phòng để tìm kiếm: "));
        searchPanel.add(Box.createHorizontalStrut(10));
        searchPanel.add(searchField);
        searchPanel.add(Box.createHorizontalStrut(10));
        searchPanel.add(searchButton);
        box2.add(searchPanel);
        // Add vào main panel
        mainPanel.add(box1);
        mainPanel.add(box2);

        // Add vào JFrame
        add(mainPanel);
		
		
		
	}
	public static void main(String[] args) {
		new quanLyPhong().setVisible(true);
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

}

