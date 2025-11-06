package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import com.github.lgooddatepicker.components.DatePicker;

import DAO.ChucVu_DAO;
import DAO.DichVu_DAO;
import DAO.Login_DAO;
import DAO.QuanLyNhanVien_DAO;
import connectDB.ConnectDB;
import entity.ChucVu;
import entity.NhanVien;

public class quanlyNhanVien extends JFrame implements ActionListener,MouseListener{
    private JTextField txtMaNV, txtHoTen, txtSoDienThoai, txtCCCD, 
                       txtTenDangNhap, txtMatKhau, txtDiaChi, txtQueQuan, txtLuong;
    private JComboBox<String> cboGioiTinh;
    private DatePicker datePickerNgaySinh;
	private JComboBox<String> cboChucvu;
	private JLabel lbltim;
	private JTextField txttim;
	private JButton btntim;
	private JButton btnthem;
	private JButton btnxoatrang;
	private JButton btnxoa;
	private JButton btnsua;
	private JButton btnluu;
	private JSplitPane split;
	private DefaultTableModel modeltable;
	private JTable table;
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
	private QuanLyNhanVien_DAO nhanVien_DAO;
	private ChucVu_DAO chucVu_DAO;
	 private DichVu_DAO dv_dao;
	
    public quanlyNhanVien() {
        setTitle("HỆ THỐNG QUẢN LÝ KHÁCH SẠN MINH TÂM MASSAGE");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1600, 900);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);//full screen
        JPanel pnor = new JPanel(new BorderLayout());
        add(pnor, BorderLayout.NORTH);
        
        // Kết nối DB
        ConnectDB.getInstance().connect();
        nhanVien_DAO = new QuanLyNhanVien_DAO();
        chucVu_DAO = new ChucVu_DAO();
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
        // =============== TITLE ===============
        JPanel pnor1 = new JPanel();
        JLabel lbltitle = new JLabel("Quản lý nhân viên");
        lbltitle.setFont(new Font("Arial", Font.BOLD, 28));
        lbltitle.setForeground(Color.WHITE);
        pnor1.setBackground(new Color(82, 181, 235));
        pnor1.add(lbltitle);
        pnor.add(pnor1, BorderLayout.NORTH);

        // =============== NHẬP THÔNG TIN ===============
        JPanel pnor2 = new JPanel(new GridLayout(1, 2, 20, 0));
        TitledBorder border1 = BorderFactory.createTitledBorder("NHẬP DỮ LIỆU");
        border1.setTitleFont(new Font("Arial", Font.BOLD, 18));
        border1.setTitleColor(new Color(0, 102, 204));
        pnor2.setBorder(border1);
        pnor.add(pnor2, BorderLayout.CENTER);

        // ==== Cột trái ====
        Box boxLeft = Box.createVerticalBox();
        pnor2.add(boxLeft);
        txtMaNV = new JTextField(20);
        txtMaNV.setEditable(false); 
        boxLeft.add(createInputField("Mã nhân viên:", txtMaNV));
        boxLeft.add(Box.createVerticalStrut(10));
        boxLeft.add(createInputField("Họ và tên:", txtHoTen = new JTextField(20)));
        boxLeft.add(Box.createVerticalStrut(10));
        boxLeft.add(createDateField("Ngày sinh:", datePickerNgaySinh = new DatePicker()));
        boxLeft.add(Box.createVerticalStrut(10));
        boxLeft.add(createComboGioitinh("Giới tính:", cboGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ"})));
        boxLeft.add(Box.createVerticalStrut(10));
        boxLeft.add(createInputField("Số điện thoại:", txtSoDienThoai = new JTextField(20)));
        boxLeft.add(Box.createVerticalStrut(10));
        boxLeft.add(createInputField("Số CCCD:", txtCCCD = new JTextField(20)));

        // ==== Cột phải ====
        Box boxRight = Box.createVerticalBox();
        pnor2.add(boxRight);
        	
        cboChucvu = new JComboBox<>();

        for (ChucVu cv : chucVu_DAO.getAllChucVu()) {
            cboChucvu.addItem(cv.getTenChucVu()); 
        }

        // Thêm combobox vào giao diện
        boxRight.add(createComboChucVu("Chức vụ:", cboChucvu));
        
        boxRight.add(Box.createVerticalStrut(10));
        boxRight.add(createInputField("Tên đăng nhập:", txtTenDangNhap = new JTextField(20)));
        boxRight.add(Box.createVerticalStrut(10));
        boxRight.add(createInputField("Mật khẩu:", txtMatKhau = new JTextField(20)));
        boxRight.add(Box.createVerticalStrut(10));
        boxRight.add(createInputField("Địa chỉ:", txtDiaChi = new JTextField(20)));
        boxRight.add(Box.createVerticalStrut(10));
        boxRight.add(createInputField("Quê quán:", txtQueQuan = new JTextField(20)));
        boxRight.add(Box.createVerticalStrut(10));
        boxRight.add(createInputField("Lương:", txtLuong = new JTextField(20)));
        
        
        JPanel pcenter = new JPanel();
        pcenter.setLayout(new BorderLayout());
        TitledBorder border2 = BorderFactory.createTitledBorder("THÔNG TIN NHÂN VIÊN");
        border2.setTitleFont(new Font("Arial", Font.BOLD, 18));
        border2.setTitleColor(new Color(0, 102, 204));
        pcenter.setBorder(border2);
        add(pcenter,BorderLayout.CENTER);
        
        String[] headers = {
        	    "Mã NV", "Họ tên", "Ngày sinh", "Giới tính", "SĐT",
        	    "Số CCCD", "Chức vụ", "Tên đăng nhập", "Mật khẩu",
        	    "Địa chỉ", "Quê quán", "Lương"
        	};

        	// Model cho bảng (ban đầu chưa có dữ liệu)
        	modeltable = new DefaultTableModel(headers, 0);

        	// Bảng JTable
        	table = new JTable(modeltable);
        	table.setRowHeight(25);
        	table.setFont(new Font("Tahoma", Font.PLAIN, 13));
        	table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 14));
        	
        	JScrollPane scroll = new JScrollPane(table);
        	pcenter.add(scroll, BorderLayout.CENTER);
       
    		JPanel pleft =new JPanel();
    		pleft.add(lbltim = new JLabel("Nhập mã cần tìm"));
    		lbltim.setFont(new Font("Tahoma", Font.BOLD, 14));
    		pleft.add(txttim  = new JTextField(20));
    		pleft.add(btntim = new JButton("Tìm"));
    		btntim.setBackground(new Color(156, 39, 176)); 
    		btntim.setForeground(Color.WHITE);

    		
    		JPanel prigth = new JPanel();
    		prigth.add(btnthem = new JButton("Thêm"));
    		btnthem.setBackground(new Color(76, 175, 80));   
    		btnthem.setForeground(Color.WHITE);
    		prigth.add(btnxoatrang = new JButton("Xóa Trắng"));
    		btnxoatrang.setBackground(new Color(255, 152, 0)); 
    		btnxoatrang.setForeground(Color.WHITE);
    		prigth.add(btnxoa =new JButton("Xóa"));
    		btnxoa.setBackground(new Color(244, 67, 54));   
    		btnxoa.setForeground(Color.WHITE);
    		prigth.add(btnsua = new JButton("Sửa"));
    		btnsua.setBackground(new Color(33, 150, 243));  
    		btnsua.setForeground(Color.WHITE);

    		
    		split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
    		split.add(pleft);
    		split.add(prigth);
    		pnor.add(split,BorderLayout.SOUTH);

    		//dieu chinh kich thuoc o 
    		table.getColumnModel().getColumn(0).setPreferredWidth(80);   // Mã NV
    		table.getColumnModel().getColumn(1).setPreferredWidth(150);  // Họ tên
    		table.getColumnModel().getColumn(2).setPreferredWidth(100);  // Ngày sinh
    		table.getColumnModel().getColumn(3).setPreferredWidth(80);   // Giới tính
    		table.getColumnModel().getColumn(4).setPreferredWidth(120);  // SĐT
    		table.getColumnModel().getColumn(5).setPreferredWidth(120);  // CCCD
    		table.getColumnModel().getColumn(6).setPreferredWidth(100);  // Chức vụ
    		table.getColumnModel().getColumn(7).setPreferredWidth(130);  // Tên đăng nhập
    		table.getColumnModel().getColumn(8).setPreferredWidth(130);  // Mật khẩu
    		table.getColumnModel().getColumn(9).setPreferredWidth(200);  // Địa chỉ
    		table.getColumnModel().getColumn(10).setPreferredWidth(150); // Quê quán
    		table.getColumnModel().getColumn(11).setPreferredWidth(100); // Lương
    		
    		//su kien
    		table.addMouseListener(this);

    		//upload du lieu nhan vien
    		data();
    		btnxoatrang.addActionListener(e -> {
    		    // Xóa nội dung các TextField
    		    txtMaNV.setText("");
    		    txtHoTen.setText("");
    		    txtSoDienThoai.setText("");
    		    txtCCCD.setText("");
    		    txtDiaChi.setText("");
    		    txtQueQuan.setText("");
    		    txtLuong.setText("");
    		    txtTenDangNhap.setText("");
    		    txtMatKhau.setText("");

    		    // Reset DateChooser hoặc DatePicker (nếu có)
    		    datePickerNgaySinh.setDate(null);

    		    // Reset combobox về item đầu tiên
    		    cboChucvu.setSelectedIndex(0);

    		    // Reset giới tính (radio button)
    		    cboGioiTinh.setSelectedIndex(0);


    		    // Đưa focus về ô đầu tiên
    		    txtMaNV.requestFocus();
    		});
    		
    		btnthem.addActionListener(e -> {
    		    try {
    		        // 1. Lấy dữ liệu từ form
    		        String hoTen = txtHoTen.getText().trim();
    		        LocalDate ngaysinh = datePickerNgaySinh.getDate();
    		        String gioiTinh = cboGioiTinh.getSelectedItem().toString();
    		        String soDienThoai = txtSoDienThoai.getText().trim();
    		        String soCCCD = txtCCCD.getText().trim();
    		        String diaChi = txtDiaChi.getText().trim();
    		        String queQuan = txtQueQuan.getText().trim();
    		        String tendangnhap = txtTenDangNhap.getText().trim();
    		        String matkhau = txtMatKhau.getText().trim();
    		        String luongStr = txtLuong.getText().trim();

    		        // Lấy chức vụ từ combobox
    		        String cv = cboChucvu.getSelectedItem().toString();
    		        String macv = nhanVien_DAO.machucvutheotenchucvu(cv);
    		        ChucVu chucvu = new ChucVu();
    		        chucvu.setMaChucVu(macv);

    		        // 2. Kiểm tra dữ liệu
    		        if (!validData(hoTen, soDienThoai, soCCCD, luongStr, tendangnhap, matkhau, diaChi, queQuan)) {
    		            return; // nếu dữ liệu không hợp lệ thì dừng
    		        }

    		        double luong = Double.parseDouble(luongStr);

    		        // 3. Tạo đối tượng nhân viên
    		        NhanVien nv = new NhanVien();
    		        nv.setHoTen(hoTen);
    		        nv.setNgaySinh(ngaysinh);
    		        nv.setGioiTinh(gioiTinh);
    		        nv.setSoDienThoai(soDienThoai);
    		        nv.setSoCCCD(soCCCD);
    		        nv.setDiaChi(diaChi);
    		        nv.setQueQuan(queQuan);
    		        nv.setLuong(luong);
    		        nv.setChucVu(chucvu);
    		        nv.setTenDangNhap(tendangnhap);
    		        nv.setMatKhau(matkhau);
    		        nv.setTrangThai(true);

    		        // 4. Gọi DAO thêm nhân viên
    		        boolean kq = nhanVien_DAO.themNhanVien(nv);

    		        // 5. Thông báo kết quả
    		        if (kq) {
    		            JOptionPane.showMessageDialog(this, "Thêm nhân viên thành công!");
    		            data(); // load lại bảng
    		        } else {
    		            JOptionPane.showMessageDialog(this, "Thêm nhân viên thất bại!");
    		        }
    		    } catch (Exception ex) {
    		        ex.printStackTrace();
    		        JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
    		    }
    		});
    		btnxoa.addActionListener(e -> {
    		    int row = table.getSelectedRow(); 
    		    if (row == -1) {
    		        JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng cần xóa");
    		    } else {
    		        String maNV = modeltable.getValueAt(row, 0).toString();

    		        int confirm = JOptionPane.showConfirmDialog(
    		                this,
    		                "Bạn có chắc muốn xóa nhân viên " + maNV + " không?",
    		                "Xác nhận",
    		                JOptionPane.YES_NO_OPTION
    		        );

    		        if (confirm == JOptionPane.YES_OPTION) {
    		            boolean kq = nhanVien_DAO.xoaNhanVien(maNV); 
    		            if (kq) {
    		                JOptionPane.showMessageDialog(this, "Xóa nhân viên thành công!");
    		                data(); 
    		            } else {
    		                JOptionPane.showMessageDialog(this, "Xóa nhân viên thất bại!");
    		            }
    		        }
    		    }
    		});
    		
    		btnsua.addActionListener(e -> {
    		    int row = table.getSelectedRow();
    		    if (row == -1) {
    		        JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần sửa");
    		    } else {
    		        try {
    		        	 String maNV = modeltable.getValueAt(row, 0).toString();
    		        	 String hoTen = txtHoTen.getText().trim();
    	    		     LocalDate ngaysinh = datePickerNgaySinh.getDate();
    	    		     String gioiTinh = cboGioiTinh.getSelectedItem().toString();
    	    		     String soDienThoai = txtSoDienThoai.getText().trim();
    	    		     String soCCCD = txtCCCD.getText().trim();
    	    		     String diaChi = txtDiaChi.getText().trim();
    	    		     String queQuan = txtQueQuan.getText().trim();
    	    		     String luongStr = txtLuong.getText().trim();
    	    		     String tendangnhap = txtTenDangNhap.getText();
    	    		     String matkhau = txtMatKhau.getText();
    	    		     // Lấy chức vụ từ combobox
    	    		     String  cv = cboChucvu.getSelectedItem().toString();
    	    		     String macv = nhanVien_DAO.machucvutheotenchucvu(cv);
    	    		     ChucVu chucvu = new ChucVu();
    	    		     chucvu.setMaChucVu(macv);
    	    		        if (!validData(hoTen, soDienThoai, soCCCD, luongStr, tendangnhap, matkhau, diaChi, queQuan)) {
    	    		            return; // nếu dữ liệu không hợp lệ thì dừng
    	    		        }
    	    		    double luong = Double.parseDouble(luongStr);
    	    		     
    		            // Tạo đối tượng nhân viên với dữ liệu mới
    		            NhanVien nv = new NhanVien();
    		            nv.setMaNV(maNV);
    		            nv.setHoTen(hoTen);
    		            nv.setNgaySinh(ngaysinh);
    		            nv.setGioiTinh(gioiTinh);
    		            nv.setSoDienThoai(soDienThoai);
    		            nv.setSoCCCD(soCCCD);
    		            nv.setDiaChi(diaChi);
    		            nv.setQueQuan(queQuan);
    		            nv.setLuong(luong);
    		            nv.setChucVu(chucvu);
    		            nv.setTrangThai(true); 
    		            nv.setTenDangNhap(txtTenDangNhap.getText().trim());
    		            nv.setMatKhau(txtMatKhau.getText().trim());

    		            // Gọi DAO để update
    		            boolean kq = nhanVien_DAO.suaNhanVien(nv);

    		            if (kq) {
    		                JOptionPane.showMessageDialog(this, "Cập nhật nhân viên thành công!");
    		                data(); // load lại bảng
    		            } else {
    		                JOptionPane.showMessageDialog(this, "Cập nhật thất bại!");
    		            }
    		        } catch (Exception ex) {
    		            ex.printStackTrace();
    		            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
    		        }
    		    }
    		});
    		btntim.addActionListener(e -> {
    		    String maNV = txttim.getText().trim();
    		    modeltable.setRowCount(0); // xóa dữ liệu cũ

    		    if (maNV.isEmpty()) {
    		        // Nếu không nhập gì thì hiển thị tất cả nhân viên
    		        for (NhanVien nv : nhanVien_DAO.getallNhanVien(true)) {
    		            modeltable.addRow(new Object[]{
    		                nv.getMaNV(),
    		                nv.getHoTen(),
    		                nv.getNgaySinh() != null ? nv.getNgaySinh().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) : "",
    		                nv.getGioiTinh(),
    		                nv.getSoDienThoai(),
    		                nv.getSoCCCD(),
    		                nv.getChucVu().getTenChucVu(),
    		                nv.getTenDangNhap(),
    		                nv.getMatKhau(),
    		                nv.getDiaChi(),
    		                nv.getQueQuan(),
    		                new DecimalFormat("#,###").format(nv.getLuong()) + " VNĐ"
    		            });
    		        }
    		    } else {
    		        // Nếu có nhập mã NV thì tìm theo mã
    		        for (NhanVien nv : nhanVien_DAO.getallNhanVien(true)) {
    		            if (nv.getMaNV().equalsIgnoreCase(maNV)) {
    		                modeltable.addRow(new Object[]{
    		                    nv.getMaNV(),
    		                    nv.getHoTen(),
    		                    nv.getNgaySinh() != null ? nv.getNgaySinh().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) : "",
    		                    nv.getGioiTinh(),
    		                    nv.getSoDienThoai(),
    		                    nv.getSoCCCD(),
    		                    nv.getChucVu().getTenChucVu(),
    		                    nv.getTenDangNhap(),
    		                    nv.getMatKhau(),
    		                    nv.getDiaChi(),
    		                    nv.getQueQuan(),
    		                    new DecimalFormat("#,###").format(nv.getLuong()) + " VNĐ"
    		                });
    		            }
    		        }
    		    }
    		});
        
    }
    
    // ====== Các phương thức tiện ích ======
    private Box createInputField(String labelText, JTextField textField) {
        Box box = Box.createHorizontalBox();
        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(150, 30));
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        box.add(label);
        box.add(Box.createHorizontalStrut(10));
        box.add(textField);
        return box;
    }

    private Box createComboGioitinh(String labelText, JComboBox<String> comboBox) {
        Box box = Box.createHorizontalBox();
        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(150, 30));
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        box.add(label);
        box.add(Box.createHorizontalStrut(10));
        box.add(comboBox);
        return box;
    }
    private Box createComboChucVu(String labelText, JComboBox<String> comboBox) {
        Box box = Box.createHorizontalBox();
        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(150, 30));
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        box.add(label);
        box.add(Box.createHorizontalStrut(10));
        box.add(comboBox);
        return box;
    }

    private Box createDateField(String labelText, DatePicker datePicker) {
        Box box = Box.createHorizontalBox();
        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(150, 30));
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        box.add(label);
        box.add(Box.createHorizontalStrut(10));
        box.add(datePicker);
        return box;
    }


    public void data() {
        modeltable.setRowCount(0);
        Boolean trangthai = true;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy"); 
        DecimalFormat df = new DecimalFormat("#,### ");
        for (NhanVien nv : nhanVien_DAO.getallNhanVien(trangthai)) {
            String ngaySinhFormatted = "";
            String luong = df.format(nv.getLuong()) + " VNĐ";
            if (nv.getNgaySinh() != null) {
                ngaySinhFormatted = nv.getNgaySinh().format(formatter);
            }
            modeltable.addRow(new Object[] {
                nv.getMaNV(),
                nv.getHoTen(),
                ngaySinhFormatted,  
                nv.getGioiTinh(),
                nv.getSoDienThoai(),
                nv.getSoCCCD(),
                nv.getChucVu().getTenChucVu(),
                nv.getTenDangNhap(),
                nv.getMatKhau(),
                nv.getDiaChi(),
                nv.getQueQuan(),
                luong,
            });
        }
    }


    // ====== MAIN ======
    public static void main(String[] args) {
    	new quanlyNhanVien().setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        int r = table.getSelectedRow();
        if (r != -1) {
            txtMaNV.setText(modeltable.getValueAt(r, 0).toString());
            txtHoTen.setText(modeltable.getValueAt(r, 1).toString());

            
            String ngaySinhStr = modeltable.getValueAt(r, 2).toString();
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                LocalDate localDate = LocalDate.parse(ngaySinhStr, formatter);
                datePickerNgaySinh.setDate(localDate); 
            } catch (Exception ex) {
                datePickerNgaySinh.clear();
            }
            
            String gioiTinh = modeltable.getValueAt(r, 3).toString();
            cboGioiTinh.setSelectedItem(gioiTinh);
            
     
            txtSoDienThoai.setText(modeltable.getValueAt(r, 4).toString());
            txtCCCD.setText(modeltable.getValueAt(r, 5).toString());

     
            String chucVu = modeltable.getValueAt(r, 6).toString();
            cboChucvu.setSelectedItem(chucVu);

          
            txtTenDangNhap.setText(modeltable.getValueAt(r, 7).toString());
            txtMatKhau.setText(modeltable.getValueAt(r, 8).toString());
            txtDiaChi.setText(modeltable.getValueAt(r, 9).toString());
            txtQueQuan.setText(modeltable.getValueAt(r, 10).toString());
            txtLuong.setText(modeltable.getValueAt(r, 11).toString());
        }
    }
	private ImageIcon resizeIcon(ImageIcon originalIcon, int width, int height) {
	    if (originalIcon == null) return null; 
	    Image img = originalIcon.getImage();
	    Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
	    return new ImageIcon(newImg);
	}
	public boolean validData(String hoTen, String soDienThoai, String soCCCD, 
			String luongStr,String tenDangNhap, String matKhau, String diaChi,String queQuan) {
	    // Kiểm tra tên khách hàng
	    if (hoTen == null || hoTen.trim().isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Tên khách hàng không được để trống");
	        return false;
	    }
	    // Regex: mỗi từ bắt đầu bằng chữ hoa (có hỗ trợ tiếng Việt)
	    String regexTen = "^([AÁẠÀẢÃĂẮẶẰẲẴÂẤẬẦẨẪBCDĐEÉẸÈẺẼÊẾỆỀỂỄFGHIÍỊÌỈĨJKLMNOÓỌÒỎÕÔỐỘỒỔỖƠỚỢỜỞỠPQRSTUÚỤÙỦŨƯỨỰỪỬỮVWXYZ]"
	                    + "[aáạàảãăắặằẳẵâấậầẩẫbcdđeéẹèẻẽêếệềểễfghiíịìỉĩjklmnoóọòỏõôốộồổỗơớợờởỡpqrstuúụùủũưứựừửữvwxyz]*"
	                    + ")(\\s[AÁẠÀẢÃĂẮẶẰẲẴÂẤẬẦẨẪBCDĐEÉẸÈẺẼÊẾỆỀỂỄFGHIÍỊÌỈĨJKLMNOÓỌÒỎÕÔỐỘỒỔỖƠỚỢỜỞỠPQRSTUÚỤÙỦŨƯỨỰỪỬỮVWXYZ]"
	                    + "[aáạàảãăắặằẳẵâấậầẩẫbcdđeéẹèẻẽêếệềểễfghiíịìỉĩjklmnoóọòỏõôốộồổỗơớợờởỡpqrstuúụùủũưứựừửữvwxyz]*)*$";
	    if (!hoTen.matches(regexTen)) {
	        JOptionPane.showMessageDialog(null, "Mỗi chữ cái đầu trong tên phải viết hoa");
	        return false;
	    }

	    // Kiểm tra số điện thoại
	    if (soDienThoai == null || soDienThoai.trim().isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Số điện thoại không được để trống");
	        return false;
	    }
	    if (!soDienThoai.matches("^\\d{10}$")) {
	        JOptionPane.showMessageDialog(null, "Số điện thoại phải gồm đúng 10 chữ số");
	        return false;
	    }

	    // Kiểm tra số CCCD
	    if (soCCCD == null || soCCCD.trim().isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Số CCCD không được để trống");
	        return false;
	    }
	    if (!soCCCD.matches("^\\d{12}$")) {
	        JOptionPane.showMessageDialog(null, "Số CCCD phải gồm đúng 12 chữ số");
	        return false;
	    }
	    if (tenDangNhap == null || tenDangNhap.trim().isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Tên đăng nhập không được để trống");
	        return false;
	    }

	    // Mật khẩu
	    if (matKhau == null || matKhau.trim().isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Mật khẩu không được để trống");
	        return false;
	    }

	    // Địa chỉ
	    if (diaChi == null || diaChi.trim().isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Địa chỉ không được để trống");
	        return false;
	    }

	    // Quê quán
	    if (queQuan == null || queQuan.trim().isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Quê quán không được để trống");
	        return false;
	    }

	    // Kiểm tra lương
	    if (luongStr == null || luongStr.trim().isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Lương không được để trống");
	        return false;
	    }
	    if (!luongStr.matches("\\d+")) {
	        JOptionPane.showMessageDialog(null, "Lương phải là số hợp lệ");
	        return false;
	    }
	    double luong = Double.parseDouble(luongStr.trim());
	    if (luong <= 0) {
	        JOptionPane.showMessageDialog(null, "Lương phải lớn hơn 0");
	        return false;
	    }

	    return true;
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
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
	}
}
