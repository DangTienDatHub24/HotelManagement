package gui;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.*;

import DAO.DichVu_DAO;
import DAO.Login_DAO;
import DAO.QuanLyKhachHang_DAO;
import entity.KhachHang;
import connectDB.ConnectDB;

public class quanLyKhachHang extends JFrame {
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

    // ====== DAO & Format ======
    private QuanLyKhachHang_DAO khDAO;
    private static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // ====== Header / Toolbar ======
    private JTextField txtSearch;
    private JComboBox<String> cboFilterGioiTinh;

    // ====== Table ======
    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<TableModel> sorter;

    // ====== Form ======
    private JTextField txtMaKH, txtHoTen, txtNgaySinh, txtCCCD, txtSDT, txtQuocTich, txtEmail, txtDiaChi, txtQueQuan;
    private JComboBox<String> cboGioiTinh;
    private JButton btnThem, btnSua, btnXoa, btnMoi;

    public quanLyKhachHang() {
        // Kết nối DB (nếu đã connect ở trang chủ thì có thể bỏ dòng dưới)
        ConnectDB.getInstance().connect();
        khDAO = new QuanLyKhachHang_DAO();
        dv_dao = new DichVu_DAO();

//        setLayout(new BorderLayout(12, 12));
//        setBackground(new Color(245, 245, 250));
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1600,900);
		setLocationRelativeTo(null);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
       

        add(buildHeader(), BorderLayout.NORTH);

        // Phần trung tâm: form (trên) + bảng (dưới), không chia tỉ lệ
        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setOpaque(false);
        center.add(buildFormPanel(), BorderLayout.NORTH);
        center.add(buildTablePanel(), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        add(buildBottomBar(), BorderLayout.SOUTH);

        initActions();
        loadDataFromDAO();
        
        
        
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
    		thongke.addActionListener(e->{
    			dispose();
    			new thongKe().setVisible(true);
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

    // =================== UI ===================
    private JComponent buildHeader() {
        JPanel headerWrap = new JPanel(new BorderLayout(10, 10));
        headerWrap.setOpaque(false);

        JLabel title = new JLabel("QUẢN LÝ KHÁCH HÀNG");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(52, 58, 64));
        headerWrap.add(title, BorderLayout.WEST);

        JPanel tools = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        tools.setOpaque(false);

        txtSearch = new JTextField(22);
        txtSearch.putClientProperty("JTextField.placeholderText", "Tìm theo tên / SĐT / CCCD / Email...");
        cboFilterGioiTinh = new JComboBox<>(new String[]{"Tất cả", "Nam", "Nữ"});

        tools.add(new JLabel("Tìm:"));
        tools.add(txtSearch);
        tools.add(new JLabel("Giới tính:"));
        tools.add(cboFilterGioiTinh);

        headerWrap.add(tools, BorderLayout.EAST);
        return decorate(headerWrap);
    }

    private JComponent buildFormPanel() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(new Color(210, 210, 210), 1, true),
                "Thông tin khách hàng",
                TitledBorder.DEFAULT_JUSTIFICATION,
                TitledBorder.DEFAULT_POSITION,
                new Font("Arial", Font.BOLD, 16)
        ));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 10, 8, 10);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1.0;

        txtMaKH     = styledField();
        txtHoTen    = styledField();
        txtNgaySinh = styledField();  // yyyy-MM-dd
        cboGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ"});
        txtCCCD     = styledField();
        txtSDT      = styledField();
        txtQuocTich = styledField();
        txtEmail    = styledField();
        txtDiaChi   = styledField();
        txtQueQuan  = styledField();

        int y = 0;
        addRow(form, g, y++, "Mã KH", txtMaKH,      "Họ tên",      txtHoTen);
        addRow(form, g, y++, "Ngày sinh", txtNgaySinh, "Giới tính",   cboGioiTinh);
        addRow(form, g, y++, "Số CCCD",  txtCCCD,   "Số điện thoại", txtSDT);
        addRow(form, g, y++, "Quốc tịch",txtQuocTich,"Email",         txtEmail);
        addRow(form, g, y++, "Địa chỉ",  txtDiaChi, "Quê quán",      txtQueQuan);

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        wrap.add(form, BorderLayout.CENTER);
        return decorate(wrap);
    }

    private void addRow(JPanel p, GridBagConstraints g, int row,
                        String l1, JComponent c1, String l2, JComponent c2) {
        g.gridy = row;

        g.gridx = 0; g.weightx = 0; p.add(styledLabel(l1), g);
        g.gridx = 1; g.weightx = 1; p.add(c1, g);

        g.gridx = 2; g.weightx = 0; p.add(styledLabel(l2), g);
        g.gridx = 3; g.weightx = 1; p.add(c2, g);
    }

    private JComponent buildTablePanel() {
        String[] cols = {"Mã KH", "Họ tên", "Ngày sinh", "Giới tính", "CCCD", "SĐT", "Quốc tịch", "Email", "Địa chỉ", "Quê quán"};
        model = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        table = new JTable(model);

        table.setRowHeight(28);
        table.setFillsViewportHeight(true);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(235,235,235));
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        JTableHeader hd = table.getTableHeader();
        hd.setFont(new Font("Arial", Font.BOLD, 14));
        hd.setBackground(new Color(52, 58, 64));
        hd.setForeground(Color.WHITE);
        hd.setReorderingAllowed(false);

        sorter = new TableRowSorter<>(table.getModel());
        table.setRowSorter(sorter);

        // Chọn dòng -> đổ form
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.convertRowIndexToModel(table.getSelectedRow());
                txtMaKH.setText(s(r, 0));
                txtHoTen.setText(s(r, 1));
                txtNgaySinh.setText(s(r, 2));
                cboGioiTinh.setSelectedItem(s(r, 3));
                txtCCCD.setText(s(r, 4));
                txtSDT.setText(s(r, 5));
                txtQuocTich.setText(s(r, 6));
                txtEmail.setText(s(r, 7));
                txtDiaChi.setText(s(r, 8));
                txtQueQuan.setText(s(r, 9));
                txtMaKH.setEnabled(false);
            }
        });

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(new LineBorder(new Color(225, 225, 225), 1, true));
        return decorate(sp);
    }

    private JComponent buildBottomBar() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 6));
        panel.setOpaque(false);

        btnThem = primaryButton("Thêm");
        btnSua  = warningButton("Sửa");
        btnXoa  = dangerButton("Xóa");
        btnMoi  = neutralButton("Mới");

        panel.add(btnThem);
        panel.add(btnSua);
        panel.add(btnXoa);
        panel.add(btnMoi);
        return decorate(panel);
    }

    private JPanel decorate(JComponent inner) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.white);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(230, 230, 230), 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));
        card.add(inner, BorderLayout.CENTER);
        return card;
    }

    private JTextField styledField() {
        JTextField t = new JTextField(15);
        t.setFont(new Font("Arial", Font.PLAIN, 14));
        t.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(6, 8, 6, 8)
        ));
        t.setBackground(new Color(250, 250, 255));
        return t;
    }

    private JLabel styledLabel(String s) {
        JLabel l = new JLabel(s);
        l.setFont(new Font("Arial", Font.BOLD, 13));
        return l;
    }

    // =================== ACTIONS ===================
    private void initActions() {
        // Tìm kiếm + lọc realtime
        DocumentListener dl = new DocumentListener() {
            void apply(){ applyFilters(); }
            @Override public void insertUpdate(DocumentEvent e) { apply(); }
            @Override public void removeUpdate(DocumentEvent e) { apply(); }
            @Override public void changedUpdate(DocumentEvent e) { apply(); }
        };
        txtSearch.getDocument().addDocumentListener(dl);
        cboFilterGioiTinh.addActionListener(e -> applyFilters());

        // CRUD
        btnThem.addActionListener(e -> onAdd());
        btnSua.addActionListener(e -> onEdit());
        btnXoa.addActionListener(e -> onDelete());
        btnMoi.addActionListener(e -> clearForm());
    }

    private void applyFilters() {
        String kw = txtSearch.getText().trim();
        int gtIdx = cboFilterGioiTinh.getSelectedIndex(); // 0: tất cả, 1: Nam, 2: Nữ

        RowFilter<TableModel, Object> rf = new RowFilter<>() {
            @Override
            public boolean include(Entry<? extends TableModel, ? extends Object> entry) {
                // Lọc theo giới tính
                if (gtIdx > 0) {
                    String gt = Objects.toString(entry.getValue(3), "");
                    String expect = (gtIdx == 1) ? "Nam" : "Nữ";
                    if (!expect.equalsIgnoreCase(gt)) return false;
                }
                // Tìm theo tên / SĐT / CCCD / email
                if (!kw.isEmpty()) {
                    String regex = "(?i).*" + Pattern.quote(kw) + ".*";
                    return String.valueOf(entry.getValue(1)).matches(regex) // Họ tên
                            || String.valueOf(entry.getValue(5)).matches(regex) // SĐT
                            || String.valueOf(entry.getValue(4)).matches(regex) // CCCD
                            || String.valueOf(entry.getValue(7)).matches(regex); // Email
                }
                return true;
            }
        };
        sorter.setRowFilter(rf);
    }

    // =================== DATA OPS ===================
    public void loadDataFromDAO() {
        model.setRowCount(0);
        List<KhachHang> list = khDAO.getAll(); // đảm bảo DAO có hàm này
        for (KhachHang kh : list) {
            model.addRow(new Object[]{
                    kh.getMaKH(),
                    kh.getHoTen(),
                    kh.getNgaySinh() == null ? "" : kh.getNgaySinh().format(DF),
                    kh.getGioiTinh(),
                    kh.getSoCCCD(),
                    kh.getSoDienThoai(),
                    kh.getQuocTich(),
                    kh.getEmail(),
                    kh.getDiaChi(),
                    kh.getQueQuan()
            });
        }
        clearForm();
    }

    private void onAdd() {
        KhachHang kh = readForm(true);
        if (kh == null) return;
        boolean ok = khDAO.themKhachHang(kh);
        if (ok) {
            model.addRow(rowOf(kh));
            clearForm();
            JOptionPane.showMessageDialog(this, "Đã thêm khách hàng!");
        } else {
            JOptionPane.showMessageDialog(this, "Không thêm được. Kiểm tra trùng mã hoặc kết nối DB!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onEdit() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) { JOptionPane.showMessageDialog(this, "Chọn một dòng để sửa"); return; }
        KhachHang kh = readForm(false);
        if (kh == null) return;

        boolean ok = khDAO.suaKhachHang(kh);
        if (ok) {
            int r = table.convertRowIndexToModel(viewRow);
            Object[] row = rowOf(kh);
            for (int i=0; i<row.length; i++) model.setValueAt(row[i], r, i);
            JOptionPane.showMessageDialog(this, "Đã cập nhật!");
        } else {
            JOptionPane.showMessageDialog(this, "Không cập nhật được!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onDelete() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) { JOptionPane.showMessageDialog(this, "Chọn một dòng để xóa"); return; }
        int r = table.convertRowIndexToModel(viewRow);
        String ma = s(r, 0);
        if (JOptionPane.showConfirmDialog(this, "Xóa khách hàng " + ma + "?", "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            boolean ok = khDAO.xoaKhachHang(ma);
            if (ok) {
                model.removeRow(r);
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Không xóa được!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // =================== HELPERS ===================
    private KhachHang readForm(boolean checkUnique) {
        String ma = txtMaKH.getText().trim();
        String ten = txtHoTen.getText().trim();
        String ngay = txtNgaySinh.getText().trim();
        String gt   = String.valueOf(cboGioiTinh.getSelectedItem());
        String cccd = txtCCCD.getText().trim();
        String sdt  = txtSDT.getText().trim();
        String qt   = txtQuocTich.getText().trim();
        String email= txtEmail.getText().trim();
        String dc   = txtDiaChi.getText().trim();
        String qq   = txtQueQuan.getText().trim();

        if (ma.isEmpty() || ten.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mã KH và Họ tên không được trống!");
            return null;
        }
        LocalDate ns = null;
        if (!ngay.isEmpty()) {
            try { ns = LocalDate.parse(ngay, DF); }
            catch (Exception ex) { JOptionPane.showMessageDialog(this, "Ngày sinh phải dạng yyyy-MM-dd"); return null; }
        }
        if (checkUnique) {
            for (int i=0; i<model.getRowCount(); i++) {
                if (ma.equals(model.getValueAt(i, 0))) {
                    JOptionPane.showMessageDialog(this, "Mã khách hàng đã tồn tại trong bảng!");
                    return null;
                }
            }
        }
        return new KhachHang(ma, ten, ns, gt, cccd, sdt, qt, email, dc, qq);
    }

    private Object[] rowOf(KhachHang kh) {
        return new Object[]{
                kh.getMaKH(),
                kh.getHoTen(),
                kh.getNgaySinh() == null ? "" : kh.getNgaySinh().format(DF),
                kh.getGioiTinh(),
                kh.getSoCCCD(),
                kh.getSoDienThoai(),
                kh.getQuocTich(),
                kh.getEmail(),
                kh.getDiaChi(),
                kh.getQueQuan()
        };
    }

    private void clearForm() {
        txtMaKH.setText(""); txtHoTen.setText(""); txtNgaySinh.setText("");
        txtCCCD.setText(""); txtSDT.setText(""); txtQuocTich.setText("");
        txtEmail.setText(""); txtDiaChi.setText(""); txtQueQuan.setText("");
        cboGioiTinh.setSelectedIndex(0);
        txtMaKH.setEnabled(true);
        table.clearSelection();
        txtMaKH.requestFocus();
    }

    private String s(int r, int c) { Object v = model.getValueAt(r, c); return v==null ? "" : v.toString(); }

    // ====== Button styles ======
    private JButton baseButton(String text, Color bg, Color fg){
        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setBackground(bg);
        b.setForeground(fg);
        b.setBorder(new EmptyBorder(8,16,8,16));
        return b;
    }
    private JButton primaryButton(String text){ return baseButton(text, new Color(32,120,255), Color.WHITE); }
    private JButton warningButton(String text){ return baseButton(text, new Color(255,193,7), Color.BLACK); }
    private JButton dangerButton(String text){ return baseButton(text, new Color(230,78,78), Color.WHITE); }
    private JButton neutralButton(String text){ return baseButton(text, new Color(240,240,240), Color.BLACK); }
    
    private ImageIcon resizeIcon(ImageIcon originalIcon, int width, int height) {
	    if (originalIcon == null) return null; 
	    Image img = originalIcon.getImage();
	    Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
	    return new ImageIcon(newImg);
	}
    
    
	public static void main(String[] args) {
		new quanLyKhachHang().setVisible(true);
	}
}