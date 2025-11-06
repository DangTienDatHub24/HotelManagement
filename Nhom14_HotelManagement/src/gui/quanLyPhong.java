package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import DAO.DichVu_DAO;
import DAO.LoaiPhong_DAO;
import DAO.Login_DAO;
import DAO.QuanLyPhong_DAO;
import DAO.TrangThaiPhong_DAO;
import connectDB.ConnectDB;
import entity.LoaiPhong;
import entity.Phong;
import entity.TrangThaiPhong;

public class quanLyPhong extends JFrame implements ActionListener {
    private JTextField txtMaPhong, txtSoPhong, txtTang, txtSearch;
    private JComboBox<String> cbLoaiPhong;
    private JComboBox<String> cbTrangThai;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnTimKiem;
    private JTable table;
    private DefaultTableModel model;

    private QuanLyPhong_DAO phongDAO;
    private LoaiPhong_DAO loaiPhongDAO;
    private TrangThaiPhong_DAO trangThaiDAO;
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
    private JLabel lblNhanVien;
    private DichVu_DAO dv_dao;

    public quanLyPhong() {
        setTitle("🏨 QUẢN LÝ PHÒNG KHÁCH SẠN MINH TÂM");
        setSize(1500, 850);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // ====== Kết nối DB ======
        ConnectDB.getInstance().connect();
        phongDAO = new QuanLyPhong_DAO();
        loaiPhongDAO = new LoaiPhong_DAO();
        trangThaiDAO = new TrangThaiPhong_DAO();
        dv_dao = new DichVu_DAO();

        // ====== Tiêu đề ======
        JLabel lblTitle = new JLabel("QUẢN LÝ PHÒNG KHÁCH SẠN", JLabel.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new Color(33, 150, 243));
        lblTitle.setBorder(new EmptyBorder(15, 0, 20, 0));
        add(lblTitle, BorderLayout.NORTH);
        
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

        // ====== Panel Thông tin phòng ======
        JPanel pnlLeft = new JPanel(new BorderLayout());
        pnlLeft.setBorder(new TitledBorder(new LineBorder(new Color(30, 144, 255), 2, true),
                "Thông tin phòng", TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 18), new Color(25, 25, 112)));
        pnlLeft.setBackground(new Color(240, 248, 255));

        // ====== Panel nhập dữ liệu ======
        JPanel pnlForm = new JPanel(new GridLayout(5, 2, 10, 10));
        pnlForm.setBorder(new EmptyBorder(25, 25, 25, 25));
        pnlForm.setBackground(new Color(240, 248, 255));
        Font fLabel = new Font("Segoe UI", Font.BOLD, 15);

        txtMaPhong = createTextField(false);
        txtMaPhong.setFont(new Font("Arial", Font.BOLD, 25));
        txtSoPhong = createTextField(true);
        txtSoPhong.setFont(new Font("Arial", Font.BOLD, 25));
        txtTang = createTextField(true);
        txtTang.setFont(new Font("Arial", Font.BOLD, 25));

        cbLoaiPhong = new JComboBox<>();
        cbLoaiPhong.setFont(new Font("Arial", Font.BOLD, 25));
        for (LoaiPhong lp : loaiPhongDAO.getAllLoaiPhong()) cbLoaiPhong.addItem(lp.getTenLoaiPhong().toString());

        cbTrangThai = new JComboBox<>();
        cbTrangThai.setFont(new Font("Arial", Font.BOLD, 25));
        for (TrangThaiPhong t : trangThaiDAO.getAllTrangThaiPhong()) cbTrangThai.addItem(t.getTenTrangThai());
        cbTrangThai.setEnabled(false);

        pnlForm.add(createLabel("Mã phòng:", fLabel));
        pnlForm.add(txtMaPhong);
        pnlForm.add(createLabel("Số phòng:", fLabel));
        pnlForm.add(txtSoPhong);
        pnlForm.add(createLabel("Loại phòng:", fLabel));
        pnlForm.add(cbLoaiPhong);
        pnlForm.add(createLabel("Trạng thái:", fLabel));
        pnlForm.add(cbTrangThai);
        pnlForm.add(createLabel("Tầng:", fLabel));
        pnlForm.add(txtTang);

        // ====== Nút chức năng ======
        JPanel pnlButtons = new JPanel(new GridLayout(1, 4, 15, 0));
        pnlButtons.setBorder(new EmptyBorder(15, 20, 15, 20));
        pnlButtons.setBackground(new Color(240, 248, 255));

        btnThem = createButton("Thêm", new Color(76, 175, 80));
        btnSua = createButton("Sửa", new Color(33, 150, 243));
        btnXoa = createButton("Xóa", new Color(244, 67, 54));
        btnLamMoi = createButton("Làm mới", new Color(255, 193, 7));

        pnlButtons.add(btnThem);
        pnlButtons.add(btnSua);
        pnlButtons.add(btnXoa);
        pnlButtons.add(btnLamMoi);

        pnlLeft.add(pnlForm, BorderLayout.CENTER);
        pnlLeft.add(pnlButtons, BorderLayout.SOUTH);

        // ====== Danh sách phòng ======
        JPanel pnlRight = new JPanel(new BorderLayout());
        pnlRight.setBorder(new TitledBorder(new LineBorder(new Color(30, 144, 255), 2, true),
                "Danh sách phòng", TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 18), new Color(25, 25, 112)));

        String[] cols = {"Mã phòng", "Số phòng", "Loại phòng", "Trạng thái", "Tầng", "Hoạt động"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        JScrollPane scroll = new JScrollPane(table);
        pnlRight.add(scroll, BorderLayout.CENTER);

        // ====== Thanh tìm kiếm ======
        JPanel pnlSearch = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        pnlSearch.setBackground(Color.WHITE);
        txtSearch = new JTextField(20);
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnTimKiem = createButton("Tìm kiếm", new Color(0, 188, 212));
        pnlSearch.add(new JLabel("🔍 Tìm phòng:"));
        pnlSearch.add(txtSearch);
        pnlSearch.add(btnTimKiem);
        pnlRight.add(pnlSearch, BorderLayout.SOUTH);

        // ====== Gộp 2 panel ======
        JPanel main = new JPanel(new GridLayout(1, 2, 15, 0));
        main.add(pnlLeft);
        main.add(pnlRight);
        add(main, BorderLayout.CENTER);

        // ====== Sự kiện ======
        btnThem.addActionListener(this);
        btnSua.addActionListener(this);
        btnXoa.addActionListener(this);
        btnLamMoi.addActionListener(this);
        btnTimKiem.addActionListener(this);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = table.getSelectedRow();
                if (r != -1) {
                    txtMaPhong.setText(model.getValueAt(r, 0).toString());
                    txtSoPhong.setText(model.getValueAt(r, 1).toString());
                    cbLoaiPhong.setSelectedItem(findLoai(model.getValueAt(r, 2).toString()));
                    cbTrangThai.setSelectedItem(findTrangThai(model.getValueAt(r, 3).toString()));
                    txtTang.setText(model.getValueAt(r, 4).toString());
                }else {
                	txtMaPhong.setText("");
                	txtSoPhong.setText("");
                	cbLoaiPhong.setSelectedIndex(0);
                	cbTrangThai.setSelectedIndex(0);
                	txtTang.setText("");
                }
            }
        });

        loadData();
        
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
    }
	private ImageIcon resizeIcon(ImageIcon originalIcon, int width, int height) {
	    if (originalIcon == null) return null; 
	    Image img = originalIcon.getImage();
	    Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
	    return new ImageIcon(newImg);
	}
    // ================= Helper methods =================
    private JTextField createTextField(boolean editable) {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txt.setEditable(editable);
        txt.setBorder(new LineBorder(new Color(0, 150, 136), 1, true));
        return txt;
    }

    private JLabel createLabel(String text, Font f) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(f);
        return lbl;
    }

    private JButton createButton(String text, Color c) {
        JButton btn = new JButton(text);
        btn.setBackground(c);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(100, 35));
        btn.setBorder(new LineBorder(Color.GRAY, 1, true));
        return btn;
    }

    private void loadData() {
        model.setRowCount(0);
        List<Phong> ds = phongDAO.getAllPhong();
        for (Phong p : ds) {
            if (p.isHoatDong()) {
                model.addRow(new Object[]{
                        p.getMaPhong(),
                        p.getSoPhong(),
                        p.getLoaiPhong().getTenLoaiPhong(),
                        p.getTrangThai().getTenTrangThai(),
                        p.getTang(),
                        p.isHoatDong() ? "Đang hoạt động" : "Ẩn"
                });
            }
        }
    }

    private void clearForm() {
        txtMaPhong.setText("");
        txtSoPhong.setText("");
        txtTang.setText("");
        cbLoaiPhong.setSelectedIndex(0);
        cbTrangThai.setSelectedItem(findTrangThai("Sẵn sàng"));
    }

    private String findLoai(String ten) {
        for (int i = 0; i < cbLoaiPhong.getItemCount(); i++) {
            if (cbLoaiPhong.getItemAt(i).equals(ten))
                return cbLoaiPhong.getItemAt(i);
        }
        return "";
    }

    private String findTrangThai(String ten) {
        for (int i = 0; i < cbTrangThai.getItemCount(); i++) {
            if (cbTrangThai.getItemAt(i).equals(ten))
                return cbTrangThai.getItemAt(i);
        }
        return "";
    }

    // ================= Xử lý nút =================
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == btnThem) {
            String maPhong = phongDAO.taoMaPhong();
            String soPhong = txtSoPhong.getText().trim();
            int tang = Integer.parseInt(txtTang.getText().trim());
            String  loai =  cbLoaiPhong.getSelectedItem().toString();
            String tthai = cbTrangThai.getSelectedItem().toString();
            TrangThaiPhong tt = new TrangThaiPhong();
            String maLoaiPhong =  phongDAO.getMaLoaiPhongTheoTenLoai(loai);
            LoaiPhong lp = new LoaiPhong();
            lp.setTenLoaiPhong(loai);
            lp.setMaLoaiPhong(maLoaiPhong);
            tt.setTenTrangThai(tthai);
            String maTrangThai = phongDAO.getMaTrangThaiTheoTenTrangThai(tthai);
            tt.setMaTrangThai(maTrangThai);
            Phong p = new Phong(maPhong, soPhong, lp, tt, tang, true);
            if (phongDAO.themPhong(p)) {
                JOptionPane.showMessageDialog(this, "✅ Thêm phòng thành công!");
                loadData();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Lỗi thêm phòng!");
            }
        }

        else if (src == btnSua) {
            if (txtMaPhong.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Chọn phòng cần sửa!");
                return;
            }
            String maPhong = txtMaPhong.getText();
            String soPhong = txtSoPhong.getText().trim();
            int tang = Integer.parseInt(txtTang.getText().trim());
            LoaiPhong loai = (LoaiPhong) cbLoaiPhong.getSelectedItem();
            TrangThaiPhong tt = (TrangThaiPhong) cbTrangThai.getSelectedItem();

            Phong p = new Phong(maPhong, soPhong, loai, tt, tang, true);
            if (phongDAO.suaPhong(p)) {
                JOptionPane.showMessageDialog(this, "✅ Cập nhật thành công!");
                loadData();
            } else JOptionPane.showMessageDialog(this, "❌ Lỗi cập nhật!");
        }

        else if (src == btnXoa) {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "⚠️ Chọn phòng cần ẩn!");
                return;
            }
            String maPhong = model.getValueAt(row, 0).toString();
            if (phongDAO.anPhong(maPhong)) {
                JOptionPane.showMessageDialog(this, "🗑️ Phòng đã được ẩn!");
                loadData();
            } else JOptionPane.showMessageDialog(this, "❌ Lỗi khi ẩn phòng!");
        }

        else if (src == btnLamMoi) {
            clearForm();
            loadData();
        }

        else if (src == btnTimKiem) {
            String kw = txtSearch.getText().trim();
            if (kw.isEmpty()) {
                loadData();
                return;
            }
            List<Phong> ds = phongDAO.getAllPhong();
            model.setRowCount(0);
            for (Phong p : ds) {
                if (p.getSoPhong().contains(kw))
                    model.addRow(new Object[]{
                            p.getMaPhong(), p.getSoPhong(),
                            p.getLoaiPhong().getTenLoaiPhong(), p.getTrangThai().getTenTrangThai(),
                            p.getTang(), p.isHoatDong() ? "Đang hoạt động" : "Ẩn"});
            }
        }
    }

    public static void main(String[] args) {
        new quanLyPhong().setVisible(true);
    }
}