package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.ScrollPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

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
	private JLabel lblimgnv;
	
	public quanLyDatPhong() {
		setTitle("HỆ THỐNG QUẢN LÝ KHÁCH SẠN MINH TÂM MASSAGE");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1600,900);
		setLocationRelativeTo(null);
		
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
		JLabel lblTang = new JLabel("Danh sách các tầng: ");
		String tang[] = {"Tầng 1","Tầng 2","Tầng 3","Tầng 4","Tầng 5"};
		JComboBox<String> cmbTang = new JComboBox<>(tang);
		
		lblTang.setFont(new Font("Arial", Font.PLAIN, 20));
		cmbTang.setPreferredSize(new Dimension(200, 35));

		pMainTopLeft.add(lblTang);
		pMainTopLeft.add(cmbTang);
		pMainTopLeft.setOpaque(false);

		// ===== BÊN PHẢI =====
		JPanel pMainTopRight = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		JTextField txtSearch = new JTextField(15); // ô nhập
		txtSearch.setPreferredSize(new Dimension(120,30));
	
		ImageIcon iconTimKiem = new ImageIcon(getClass().getResource("/icon/timkiem.png"));

		// Resize ảnh về kích thước mong muốn (ví dụ 20x20)
		Image img = iconTimKiem.getImage();
		Image newImg = img.getScaledInstance(20, 20, Image.SCALE_SMOOTH);
		ImageIcon scaledIcon = new ImageIcon(newImg);

		JLabel lblIcon = new JLabel(scaledIcon);

		
		pMainTopRight.add(txtSearch);
		pMainTopRight.add(lblIcon);   // thêm icon thay vì button
		pMainTopRight.setOpaque(false);


		// Add vào pMainTop
		pMainTop.add(pMainTopLeft, BorderLayout.WEST);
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
		JPanel pMainCenter = new JPanel(new GridLayout(5,5,30,30));
		for (int i = 1;i<=30;i++) {
			JButton btnRoom = new JButton("P"+(100+i));
			btnRoom.setPreferredSize(new Dimension(200, 200)); 
			btnRoom.setOpaque(true);
			 btnRoom.addMouseListener(this);

			
			 if (i % 4 == 0) {
			        btnRoom.setBackground(Color.RED); // đã đặt
			    } else if (i % 3 == 0) {
			        btnRoom.setBackground(Color.YELLOW); // chờ dọn dẹp
			    } else if (i % 5 == 0) {
			        btnRoom.setBackground(Color.GRAY); // bảo trì
			    } else {
			        btnRoom.setBackground(Color.GREEN); // sẵn sàng
			    }

			 
			 btnRoom.setBorder(BorderFactory.createLineBorder(Color.BLACK));
			pMainCenter.add(btnRoom);
		}
		JScrollPane scp = new JScrollPane(pMainCenter);
		
		cmbTang.addActionListener(e->{
			int soTang = cmbTang.getSelectedIndex()+1;
			loadPhong(soTang, pMainCenter);
		});

		
		pMain.add(scp,BorderLayout.CENTER);
		

		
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
	
	private void loadPhong (int tang, JPanel pMainCenter) {
		pMainCenter.removeAll();
		int soPhong = 30;
		int textPhong = tang * 100;
		for (int i=1;i<=soPhong;i++) {
			JButton btnRoom = new JButton("P"+(textPhong+i));
			btnRoom.setPreferredSize(new Dimension(200,200));
			btnRoom.setOpaque(true);
			 if (i % 4 == 0) {
			        btnRoom.setBackground(Color.RED); // đã đặt
			    } else if (i % 3 == 0) {
			        btnRoom.setBackground(Color.YELLOW); // chờ dọn dẹp
			    } else if (i % 5 == 0) {
			        btnRoom.setBackground(Color.GRAY); // bảo trì
			    } else {
			        btnRoom.setBackground(Color.GREEN); // sẵn sàng
			    }

			 
			 btnRoom.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		
			pMainCenter.add(btnRoom);
			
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
