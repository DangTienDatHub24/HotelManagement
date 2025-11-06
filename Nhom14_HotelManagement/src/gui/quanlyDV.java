package gui;

import DAO.DichVu_DAO;
import DAO.LoaiDichVu_DAO;
import DAO.Login_DAO;
import DAO.DonViTinh_DAO;
import connectDB.ConnectDB;
import entity.DichVu;
import entity.LoaiDichVu;
import entity.DonViTinh;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentListener;
import javax.swing.table.*;
import javax.swing.text.NumberFormatter;
import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.*;
import java.util.regex.Pattern;

public class quanlyDV extends JFrame {
    // ===== DAO =====
    private final DichVu_DAO dichVuDAO;
    private final LoaiDichVu_DAO ldvDAO;
    private final DonViTinh_DAO dvtDAO;

    // ===== Tìm & lọc =====
    private JTextField txtTim;
    private JComboBox<String> cboLocLoai;
    private JComboBox<String> cboLocDVT;

    // ===== Form =====
    private JTextField txtMaDV;
    private JTextField txtTenDV;
    private JFormattedTextField txtGiaDV;
    private JComboBox<LoaiDichVu> cboLoaiDV;
    private JComboBox<DonViTinh> cboDVT;
    private JButton btnThem, btnSua, btnXoa, btnMoi;

    // ===== Bảng =====
    private JTable tblDichVu;
    private DefaultTableModel model;
    private TableRowSorter<TableModel> sorter;

    // ===== Menu (giống quanLyDatPhong) =====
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

    public quanlyDV(DichVu_DAO dvDAO) {
        this.dichVuDAO = Objects.requireNonNull(dvDAO);
        this.ldvDAO = new LoaiDichVu_DAO();
        this.dvtDAO = new DonViTinh_DAO();

        setTitle("HỆ THỐNG QUẢN LÝ KHÁCH SẠN MINH TÂM MASSAGE");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1400, 800);
        setLocationRelativeTo(null);
    	setExtendedState(JFrame.MAXIMIZED_BOTH);

        // === Kết nối DB ===
        ConnectDB.getInstance().connect();

        // === Tạo Menu ===
        dv_dao = new DichVu_DAO();
        taoMenu();

        // === Nội dung chính ===
        JPanel main = new JPanel(new BorderLayout(12, 12));
        main.setBackground(new Color(245, 245, 250));
        main.setBorder(new EmptyBorder(15, 15, 15, 15));

        main.add(taoHeader(), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setOpaque(false);
        center.add(taoForm(), BorderLayout.NORTH);
        center.add(taoBang(), BorderLayout.CENTER);
        main.add(center, BorderLayout.CENTER);

        main.add(taoThanhNut(), BorderLayout.SOUTH);

        add(main);

        ganSuKien();
        napNguonCombo();
        napDuLieuBang();
    }

    // ================== MENU (GIỐNG quanLyDatPhong) ==================
    private void taoMenu() {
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
    				new quanlyDV(dv_dao);
    			});
    			itemqldichvu.addActionListener(e->{
    				dispose();
    				new quanlyDV(dv_dao).setVisible(true);
    			});
    }

    private void quayVeTrangChu() {
        for (Frame f : Frame.getFrames()) {
            if (f instanceof trangChu && f.isDisplayable()) {
                f.toFront();
                dispose();
                return;
            }
        }
        new trangChu().setVisible(true);
        dispose();
    }

    private void dangXuat() {
        if (JOptionPane.showConfirmDialog(this, "Đăng xuất?", "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            dispose();
            new login().setVisible(true); // Đảm bảo có form login
        }
    }

    private void thoatChuongTrinh() {
        if (JOptionPane.showConfirmDialog(this, "Thoát chương trình?", "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private ImageIcon resizeIcon(ImageIcon icon, int w, int h) {
        if (icon == null) return null;
        Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    // ================== UI ==================
    private JComponent taoHeader() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setOpaque(false);

        JLabel lblTitle = new JLabel("QUẢN LÝ DỊCH VỤ");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(52, 58, 64));
        p.add(trangTri(lblTitle), BorderLayout.WEST);

        JPanel tools = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        tools.setOpaque(false);

        txtTim = oText(24);
        txtTim.putClientProperty("JTextField.placeholderText", "Tìm theo tên / mã loại / mã ĐVT...");

        cboLocLoai = new JComboBox<>(new String[]{"Tất cả"});
        cboLocDVT  = new JComboBox<>(new String[]{"Tất cả"});

        tools.add(new JLabel("Tìm:")); tools.add(txtTim);
        tools.add(new JLabel("Mã loại:")); tools.add(cboLocLoai);
        tools.add(new JLabel("Mã ĐVT:"));  tools.add(cboLocDVT);

        p.add(trangTri(tools), BorderLayout.EAST);
        return p;
    }

    private JComponent taoForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(210,210,210),1,true),
                "Thông tin dịch vụ", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION,
                new Font("Arial", Font.BOLD, 16)));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 10, 8, 10);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1.0;

        txtMaDV  = oText(16);
        txtTenDV = oText(16);

        // Giá dùng NumberFormatter để chặn ký tự không hợp lệ
        NumberFormatter nf = new NumberFormatter(NumberFormat.getNumberInstance());
        nf.setAllowsInvalid(false);
        nf.setMinimum(0.0);
        txtGiaDV = new JFormattedTextField(nf);
        txtGiaDV.setColumns(16);
        txtGiaDV.setFont(new Font("Arial", Font.PLAIN, 14));
        txtGiaDV.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(6, 8, 6, 8)
        ));

        cboLoaiDV = new JComboBox<>();
        cboDVT    = new JComboBox<>();

        int y = 0;
        addRow(form, g, y++, "Mã DV", txtMaDV, "Tên dịch vụ", txtTenDV);
        addRow(form, g, y++, "Giá (VND)", txtGiaDV, "Loại dịch vụ", cboLoaiDV);
        addRow(form, g, y++, "Đơn vị tính", cboDVT, "", new JLabel());

        return trangTri(form);
    }

    private JComponent taoBang() {
        String[] cols = {"Mã DV", "Tên dịch vụ", "Giá (VND)", "Mã loại DV", "Mã ĐVT"};
        model = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        tblDichVu = new JTable(model);

        // Căn giữa toàn bộ cột
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        tblDichVu.setDefaultRenderer(Object.class, center);

        // Đầu bảng
        JTableHeader hd = tblDichVu.getTableHeader();
        hd.setFont(new Font("Arial", Font.BOLD, 14));
        hd.setBackground(new Color(52, 58, 64));
        hd.setForeground(Color.WHITE);
        hd.setReorderingAllowed(false);

        tblDichVu.setRowHeight(28);
        tblDichVu.setFillsViewportHeight(true);

        sorter = new TableRowSorter<>(tblDichVu.getModel());
        tblDichVu.setRowSorter(sorter);

        // Click dòng -> đổ form
        tblDichVu.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblDichVu.getSelectedRow() >= 0) {
                int r = tblDichVu.convertRowIndexToModel(tblDichVu.getSelectedRow());
                txtMaDV.setText(val(r,0));
                txtTenDV.setText(val(r,1));
                txtGiaDV.setText(val(r,2));
                // set chọn theo mã
                chonComboTheoMa(cboLoaiDV, val(r,3));
                chonComboTheoMa(cboDVT,    val(r,4));
                txtMaDV.setEnabled(false);
            }
        });

        JScrollPane sp = new JScrollPane(tblDichVu);
        sp.setBorder(BorderFactory.createLineBorder(new Color(225,225,225),1,true));
        return trangTri(sp);
    }

    private JComponent taoThanhNut() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 6));
        bar.setOpaque(false);

        btnThem = btn("Thêm",  new Color(32,120,255), Color.WHITE);
        btnSua  = btn("Sửa",    new Color(255,193,7),  Color.BLACK);
        btnXoa  = btn("Xóa",    new Color(230,78,78),  Color.WHITE);
        btnMoi  = btn("Mới",    new Color(240,240,240),Color.BLACK);

        bar.add(btnThem); bar.add(btnSua); bar.add(btnXoa); bar.add(btnMoi);
        return trangTri(bar);
    }

    private void addRow(JPanel p, GridBagConstraints g, int row,
                        String lb1, JComponent c1, String lb2, JComponent c2) {
        g.gridy = row;
        g.gridx = 0; g.weightx = 0; p.add(nhan(lb1), g);
        g.gridx = 1; g.weightx = 1; p.add(c1, g);
        g.gridx = 2; g.weightx = 0; p.add(nhan(lb2), g);
        g.gridx = 3; g.weightx = 1; p.add(c2, g);
    }

    private JPanel trangTri(JComponent inner) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.white);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230,230,230),1,true),
                new EmptyBorder(10,12,10,12)
        ));
        card.add(inner, BorderLayout.CENTER);
        return card;
    }

    private JTextField oText(int cols) {
        JTextField t = new JTextField(cols);
        t.setFont(new Font("Arial", Font.PLAIN, 14));
        t.setBackground(new Color(250,250,255));
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200,200,200),1,true),
                new EmptyBorder(6,8,6,8)
        ));
        return t;
    }
    private JLabel nhan(String s){ JLabel l=new JLabel(s); l.setFont(new Font("Arial", Font.BOLD, 13)); return l; }
    private JButton btn(String text, Color bg, Color fg){
        JButton b=new JButton(text); b.setFocusPainted(false);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setBackground(bg); b.setForeground(fg);
        b.setBorder(new EmptyBorder(8,16,8,16));
        return b;
    }

    // ================== SỰ KIỆN ==================
    private void ganSuKien() {
        // Tìm & lọc realtime
        DocumentListener dl = new DocumentListener() {
            private void apply(){ apLoc(); }
            @Override public void insertUpdate(DocumentEvent e) { apply(); }
            @Override public void removeUpdate(DocumentEvent e) { apply(); }
            @Override public void changedUpdate(DocumentEvent e) { apply(); }
        };
        txtTim.getDocument().addDocumentListener(dl);
        cboLocLoai.addActionListener(e -> apLoc());
        cboLocDVT.addActionListener(e -> apLoc());

        // CRUD
        btnMoi.addActionListener(e -> lamMoiForm());
        btnThem.addActionListener(e -> xuLyThem());
        btnSua.addActionListener(e -> xuLySua());
        btnXoa.addActionListener(e -> xuLyXoa());

        // Enter -> như Tab
        KeyAdapter enterAsTab = new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    KeyboardFocusManager.getCurrentKeyboardFocusManager().focusNextComponent();
                    e.consume();
                }
            }
        };
        txtMaDV.addKeyListener(enterAsTab);
        txtTenDV.addKeyListener(enterAsTab);
        txtGiaDV.addKeyListener(enterAsTab);
        cboLoaiDV.getEditor().getEditorComponent().addKeyListener(enterAsTab);
        cboDVT.getEditor().getEditorComponent().addKeyListener(enterAsTab);
    }

    private void apLoc() {
        String kw = txtTim.getText().trim();
        int idxLoai = cboLocLoai.getSelectedIndex(); // 0: tất cả
        int idxDVT  = cboLocDVT.getSelectedIndex();

        List<RowFilter<Object, Object>> filters = new ArrayList<>();

        if (!kw.isEmpty()) {
            RowFilter<Object, Object> fTen  = RowFilter.regexFilter("(?i)" + Pattern.quote(kw), 1);
            RowFilter<Object, Object> fLoai = RowFilter.regexFilter("(?i)" + Pattern.quote(kw), 3);
            RowFilter<Object, Object> fDVT  = RowFilter.regexFilter("(?i)" + Pattern.quote(kw), 4);
            filters.add(RowFilter.orFilter(Arrays.asList(fTen, fLoai, fDVT)));
        }
        if (idxLoai > 0) {
            String maloai = Objects.toString(cboLocLoai.getSelectedItem(), "");
            filters.add(RowFilter.regexFilter("^" + Pattern.quote(maloai) + "$", 3));
        }
        if (idxDVT > 0) {
            String madvt = Objects.toString(cboLocDVT.getSelectedItem(), "");
            filters.add(RowFilter.regexFilter("^" + Pattern.quote(madvt) + "$", 4));
        }
        sorter.setRowFilter(filters.isEmpty() ? null : RowFilter.andFilter(filters));
    }

    // ================== DỮ LIỆU ==================
    private void napNguonCombo() {
        // Loại DV
        DefaultComboBoxModel<LoaiDichVu> mLoai = new DefaultComboBoxModel<>();
        for (LoaiDichVu ldv : ldvDAO.getAll()) mLoai.addElement(ldv);
        cboLoaiDV.setModel(mLoai);

        // DVT
        DefaultComboBoxModel<DonViTinh> mDVT = new DefaultComboBoxModel<>();
        for (DonViTinh dvt : dvtDAO.getAll()) mDVT.addElement(dvt);
        cboDVT.setModel(mDVT);

        // Lọc theo mã
        cboLocLoai.removeAllItems(); cboLocLoai.addItem("Tất cả");
        ldvDAO.getAll().forEach(ldv -> cboLocLoai.addItem(ldv.getMaLoaiDV()));

        cboLocDVT.removeAllItems();  cboLocDVT.addItem("Tất cả");
        dvtDAO.getAll().forEach(dvt -> cboLocDVT.addItem(dvt.getMaDVT()));
    }

    private void napDuLieuBang() {
        model.setRowCount(0);
        List<DichVu> ds = dichVuDAO.getAllDichVu();
        for (DichVu dv : ds) {
            model.addRow(new Object[] {
                    dv.getMaDV(),
                    dv.getTenDV(),
                    dv.getGiaDV(),
                    dv.getLoaiDichVu() != null ? dv.getLoaiDichVu().getMaLoaiDV() : "",
                    dv.getDonViTinh()  != null ? dv.getDonViTinh().getMaDVT()     : ""
            });
        }
        lamMoiForm();
        if (sorter == null) sorter = new TableRowSorter<>(tblDichVu.getModel());
        tblDichVu.setRowSorter(sorter);
    }

    private void xuLyThem() {
        Optional<String> loi = kiemTraNhap(true);
        if (loi.isPresent()) { baoLoi(loi.get()); return; }

        DichVu dv = docForm();
        if (dichVuDAO.themDichVu(dv)) {
            model.addRow(new Object[]{
                    dv.getMaDV(), dv.getTenDV(), dv.getGiaDV(),
                    dv.getLoaiDichVu().getMaLoaiDV(), dv.getDonViTinh().getMaDVT()
            });
            // cập nhật combo lọc nếu có mã mới
            if (((DefaultComboBoxModel<String>) cboLocLoai.getModel()).getIndexOf(dv.getLoaiDichVu().getMaLoaiDV()) == -1)
                cboLocLoai.addItem(dv.getLoaiDichVu().getMaLoaiDV());
            if (((DefaultComboBoxModel<String>) cboLocDVT.getModel()).getIndexOf(dv.getDonViTinh().getMaDVT()) == -1)
                cboLocDVT.addItem(dv.getDonViTinh().getMaDVT());

            lamMoiForm();
            thongBao("Đã thêm dịch vụ!");
        } else {
            baoLoi("Không thêm được. Kiểm tra mã trùng hoặc kết nối CSDL.");
        }
    }

    private void xuLySua() {
        int viewRow = tblDichVu.getSelectedRow();
        if (viewRow < 0) { thongBao("Hãy chọn một dòng để sửa."); return; }

        Optional<String> loi = kiemTraNhap(false);
        if (loi.isPresent()) { baoLoi(loi.get()); return; }

        DichVu dv = docForm();
        if (dichVuDAO.suaDichVu(dv)) {
            int r = tblDichVu.convertRowIndexToModel(viewRow);
            model.setValueAt(dv.getTenDV(), r, 1);
            model.setValueAt(dv.getGiaDV(), r, 2);
            model.setValueAt(dv.getLoaiDichVu().getMaLoaiDV(), r, 3);
            model.setValueAt(dv.getDonViTinh().getMaDVT(), r, 4);
            thongBao("Đã cập nhật dịch vụ!");
        } else {
            baoLoi("Cập nhật không thành công.");
        }
    }

    private void xuLyXoa() {
        int viewRow = tblDichVu.getSelectedRow();
        if (viewRow < 0) { thongBao("Hãy chọn một dòng để xóa."); return; }

        int r = tblDichVu.convertRowIndexToModel(viewRow);
        String ma = val(r, 0);
        if (JOptionPane.showConfirmDialog(this, "Xóa dịch vụ " + ma + "?", "Xác nhận",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (dichVuDAO.xoaDichVu(ma)) {
                model.removeRow(r);
                lamMoiForm();
                thongBao("Đã xóa dịch vụ!");
            } else {
                baoLoi("Xóa không thành công.");
            }
        }
    }

    // ================== HỖ TRỢ ==================
    private Optional<String> kiemTraNhap(boolean checkMaTrung) {
        String ma    = txtMaDV.getText().trim();
        String ten   = txtTenDV.getText().trim();
        String giaS  = txtGiaDV.getText().trim();
        LoaiDichVu ldv = (LoaiDichVu) cboLoaiDV.getSelectedItem();
        DonViTinh  dvt = (DonViTinh)  cboDVT.getSelectedItem();

        if (ma.isEmpty() || ten.isEmpty() || giaS.isEmpty() || ldv == null || dvt == null)
            return Optional.of("Vui lòng nhập đầy đủ Mã, Tên, Giá, Loại và ĐVT.");

        double gia;
        try { gia = Double.parseDouble(giaS.replace(",", "")); }
        catch (Exception e) { return Optional.of("Giá phải là số."); }
        if (gia <= 0) return Optional.of("Giá phải lớn hơn 0.");

        if (checkMaTrung) {
            for (int i = 0; i < model.getRowCount(); i++)
                if (ma.equals(model.getValueAt(i, 0))) return Optional.of("Mã dịch vụ đã tồn tại trong bảng.");
        }
        return Optional.empty();
    }

    private DichVu docForm() {
        double gia = Double.parseDouble(txtGiaDV.getText().toString().replace(",", ""));
        LoaiDichVu ldv = (LoaiDichVu) cboLoaiDV.getSelectedItem();
        DonViTinh  dvt = (DonViTinh)  cboDVT.getSelectedItem();
        return new DichVu(
                txtMaDV.getText().trim(),
                txtTenDV.getText().trim(),
                gia,
                ldv, dvt
        );
    }

    private void lamMoiForm() {
        txtMaDV.setText(""); txtTenDV.setText(""); txtGiaDV.setValue(null);
        if (cboLoaiDV.getItemCount() > 0) cboLoaiDV.setSelectedIndex(0);
        if (cboDVT.getItemCount() > 0)    cboDVT.setSelectedIndex(0);
        txtMaDV.setEnabled(true);
        tblDichVu.clearSelection();
        txtMaDV.requestFocus();
    }

    private void chonComboTheoMa(JComboBox<?> combo, String ma) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            Object it = combo.getItemAt(i);
            if (it instanceof LoaiDichVu ldv && ldv.getMaLoaiDV().equalsIgnoreCase(ma)) {
                combo.setSelectedIndex(i); return;
            }
            if (it instanceof DonViTinh dvt && dvt.getMaDVT().equalsIgnoreCase(ma)) {
                combo.setSelectedIndex(i); return;
            }
        }
    }

    private String val(int r, int c) {
        Object v = model.getValueAt(r, c);
        return v == null ? "" : v.toString();
    }

    private void baoLoi(String m){ JOptionPane.showMessageDialog(this, m, "Lỗi", JOptionPane.ERROR_MESSAGE); }
    private void thongBao(String m){ JOptionPane.showMessageDialog(this, m, "Thông báo", JOptionPane.INFORMATION_MESSAGE); }

    // ... (giữ nguyên: apLoc, napNguonCombo, napDuLieuBang, CRUD, hỗ trợ...)

    // ================== MAIN TEST ==================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new quanlyDV(new DichVu_DAO()).setVisible(true);
        });
    }
}