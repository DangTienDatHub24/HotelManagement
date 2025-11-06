package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import DAO.DichVu_DAO;
import DAO.Login_DAO;
import DAO.QuanLyKhachHang_DAO;
import connectDB.ConnectDB;
import entity.KhachHang;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class timKiemKhachHang extends JFrame {
    private JTextField txtTuKhoa;
    private JRadioButton rdoSDT, rdoCCCD;
    private JButton btnTimKiem, btnLamMoi;
    private JTable tblKetQua;
    private JLabel lblTuKhoa;
    private DefaultTableModel model;
    private QuanLyKhachHang_DAO qlKhachHang_dao;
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
	 private DichVu_DAO dv_dao;

    public timKiemKhachHang() {
        setTitle("Tìm kiếm khách hàng");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        //--- Kết nối DB
    	ConnectDB.getInstance().connect();
    	
    	qlKhachHang_dao = new QuanLyKhachHang_DAO();
    	dv_dao = new DichVu_DAO();
    	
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
//    			itemdatphong.addActionListener(e->{
//    				dispose();
//    				new quanLyDatPhong().setVisible(true);
//    			});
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
    			itemqlnhanvien.addActionListener(e->{
    				dispose();
    				new quanlyNhanVien().setVisible(true);
    			});
    			itemqldichvu.addActionListener(e->{
    				dispose();
    				new quanlyDV(dv_dao).setVisible(true);
    			});
 

        // Panel tìm kiếm
        JPanel pnlTimKiem = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtTuKhoa = new JTextField(20);
        rdoSDT = new JRadioButton("Số điện thoại", true);
        rdoCCCD = new JRadioButton("Số CCCD");
        ButtonGroup group = new ButtonGroup();
        group.add(rdoSDT);
        group.add(rdoCCCD);
        btnTimKiem = new JButton("Tìm kiếm");
        btnLamMoi = new JButton("Làm mới");
        
        

        pnlTimKiem.add(lblTuKhoa = new JLabel("Nhập từ khóa:"));
        lblTuKhoa.setFont(new Font("Arial", Font.PLAIN, 20));
        pnlTimKiem.add(txtTuKhoa);
        txtTuKhoa.setPreferredSize(new Dimension(400,50));
        txtTuKhoa.setMaximumSize(new Dimension(400,50));
        txtTuKhoa.setMinimumSize(new Dimension(400,50));
        txtTuKhoa.setFont(new Font("Arial", Font.BOLD, 25));
        pnlTimKiem.add(rdoSDT);
        pnlTimKiem.add(rdoCCCD);
        pnlTimKiem.add(btnTimKiem);
        pnlTimKiem.add(btnLamMoi);

        // Bảng kết quả
        String[] cols = {"Mã KH", "Họ tên", "SĐT", "CCCD", "Email"};
        model = new DefaultTableModel(cols, 0);
        tblKetQua = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tblKetQua);
        List<KhachHang> dskh = qlKhachHang_dao.getAll();
        for (KhachHang kh : dskh) {
            model.addRow(new Object[]{
                kh.getMaKH(),
                kh.getHoTen(),
                kh.getSoDienThoai(),
                kh.getSoCCCD(),
                kh.getEmail()
            });
        }
        
        tblKetQua.setFont(new Font("Arial", Font.PLAIN, 18));
        tblKetQua.setRowHeight(30); 
        tblKetQua.setDefaultEditor(Object.class, null);


        add(pnlTimKiem, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Sự kiện tìm kiếm
        btnTimKiem.addActionListener(e -> timKiemKhachHang());
        btnLamMoi.addActionListener(e-> load());
    }
    
    private void load() {
    	model.setRowCount(0);
    	 List<KhachHang> kh = qlKhachHang_dao.getAll();
    	 for (KhachHang k : kh) {
             model.addRow(new Object[]{
                 k.getMaKH(),
                 k.getHoTen(),
                 k.getSoDienThoai(),
                 k.getSoCCCD(),
                 k.getEmail()
             });
    	 }
    	 txtTuKhoa.setText("");
    	 rdoSDT.setSelected(true);

    }

    private void timKiemKhachHang() {
        String tuKhoa = txtTuKhoa.getText().trim();
        if (tuKhoa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập từ khóa tìm kiếm!");
            return;
        }

      
        if (rdoSDT.isSelected()) {
            if (!tuKhoa.matches("^0\\d{9}$")) {
                JOptionPane.showMessageDialog(this, "Số điện thoại phải có 10 chữ số và bắt đầu bằng số 0!");
                return;
            }
            model.setRowCount(0);
            KhachHang khachHang = qlKhachHang_dao.getKHTheoSDT(tuKhoa);
            if (khachHang == null) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy khách hàng!");
                return;
            }
            model.addRow(new Object[]{
                khachHang.getMaKH(),
                khachHang.getHoTen(),
                khachHang.getSoDienThoai(),
                khachHang.getSoCCCD(),
                khachHang.getEmail()
            });

            
        } else if (rdoCCCD.isSelected()) {
            if (!tuKhoa.matches("^\\d{12}$")) {
                JOptionPane.showMessageDialog(this, "Số CCCD phải có đúng 12 chữ số!");
                return;
            }
            model.setRowCount(0);
            KhachHang khachHang = qlKhachHang_dao.getKHTheoCCCD(tuKhoa);
            if (khachHang == null) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy khách hàng!");
                return;
            }
            model.addRow(new Object[]{
                khachHang.getMaKH(),
                khachHang.getHoTen(),
                khachHang.getSoDienThoai(),
                khachHang.getSoCCCD(),
                khachHang.getEmail()
            });

        }

     
    }


    public static void main(String[] args) {
        new timKiemKhachHang().setVisible(true);
    }
    
	private ImageIcon resizeIcon(ImageIcon originalIcon, int width, int height) {
	    if (originalIcon == null) return null; 
	    Image img = originalIcon.getImage();
	    Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
	    return new ImageIcon(newImg);
	}
}