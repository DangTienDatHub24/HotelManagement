package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.MenuItem;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class trangChuNhanVien extends JFrame implements ActionListener{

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

	public trangChuNhanVien() {
		setTitle("HỆ THỐNG QUẢN LÝ KHÁCH SẠN MINH TÂM MASSAGE");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1600,900);
		setLocationRelativeTo(null);
		
		
		//Hinh trang chinh
		ImageIcon icon = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\image\\hotel.png");
		Image img = icon.getImage().getScaledInstance(1700,1000, Image.SCALE_SMOOTH); 
		JLabel lblTrangChinh = new JLabel(new ImageIcon(img));
		add(lblTrangChinh, BorderLayout.CENTER);

		// Hệ thống
		imghethong = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\hethong.png");
		imgdanhmuc = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\danhmuc.png");
		imgtimkiem = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\timkiem.png");
		imgthongke = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\thongke.png");
		imgxuly = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\xuly.png");
		// ===== Khai báo hình ảnh cho menu con =====
		// Hệ thống
		imgTrangChu  = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\trangchu.png");
		imgTaiKhoan  = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\taikhoan.png");
		imgTroGiup   = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\trogiup.png");
		imgDangXuat  = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\dangxuat.png");
		imgThoat     = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\thoat.png");
		// Danh mục
		imgPhong     = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\phong.png");
		imgKhachHang = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\khachhang.png");
		imgNhanVien  = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\nhanvien.png");
		imgDichVu    = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\dichvu.png");
		imgKhuyenMai = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\khuyenmai.png");
		// Tìm kiếm
		imgPhieuDatPhong = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\phieudatphong.png");

		// Xử lý
		imgDatPhong  = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\datphong.png");
		imgHoaDon    = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\hoadon.png");

		// Thống kê
		imgDoanhThu  = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\doanhthu.png");
		imgThongKeKH = new ImageIcon("E:\\codehuongsukien\\Nhom14_HotelManagement\\icon\\tkkhachhang.png");
		
		
		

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
		new trangChuNhanVien().setVisible(true);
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
