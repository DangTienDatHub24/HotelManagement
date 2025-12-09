package gui;

import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

import com.github.lgooddatepicker.components.DatePicker; // Thư viện LGoodDatePicker

import DAO.ChucVu_DAO;
import DAO.QuanLyNhanVien_DAO;
import connectDB.ConnectDB;
import entity.ChucVu;
import entity.NhanVien;

public class quanlyNhanVien extends JPanel {

    // --- Component Giao diện ---
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtSearch;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnTim;
    private JComboBox<String> cbLocChucVu, cbLocGioiTinh;

    // --- DAO ---
    private QuanLyNhanVien_DAO nhanVienDAO;
    private ChucVu_DAO chucVuDAO;

    // --- Color Palette (Modern UI) ---
    private final Color PRIMARY = new Color(79, 70, 229);      // Indigo
    private final Color PRIMARY_DARK = new Color(67, 56, 202);
    private final Color SUCCESS = new Color(16, 185, 129);     // Emerald
    private final Color WARNING = new Color(245, 158, 11);     // Amber
    private final Color DANGER = new Color(239, 68, 68);       // Red
    private final Color BACKGROUND = new Color(249, 250, 251); // Light Gray
    private final Color CARD_BG = Color.WHITE;
    private final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private final Color TEXT_SECONDARY = new Color(107, 114, 128);

    public quanlyNhanVien() {
        setLayout(new BorderLayout(0, 0));
        setBackground(BACKGROUND);

        // Kết nối Database
        ConnectDB.getInstance().connect();
        nhanVienDAO = new QuanLyNhanVien_DAO();
        chucVuDAO = new ChucVu_DAO();

        // Container chính
        JPanel mainContainer = new JPanel(new BorderLayout(0, 20));
        mainContainer.setBackground(BACKGROUND);
        mainContainer.setBorder(new EmptyBorder(30, 35, 30, 35));

        // 1. Header
        mainContainer.add(createHeaderPanel(), BorderLayout.NORTH);

        // 2. Action & Filter
        mainContainer.add(createActionPanel(), BorderLayout.CENTER);

        // 3. Table
        mainContainer.add(createTablePanel(), BorderLayout.SOUTH);

        add(mainContainer, BorderLayout.CENTER);

        // Sự kiện & Load dữ liệu ban đầu
        setupEventListeners();
        loadData();
    }

    // ================== PHẦN GIAO DIỆN CHÍNH ==================

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND);

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        titlePanel.setBackground(BACKGROUND);

        JLabel iconLabel = new JLabel("👥");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        iconLabel.setBorder(new EmptyBorder(0, 0, 0, 15));

        JLabel lblTitle = new JLabel("Quản Lý Nhân Viên");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(TEXT_PRIMARY);

        titlePanel.add(iconLabel);
        titlePanel.add(lblTitle);

        JLabel lblSubtitle = new JLabel("Quản lý hồ sơ, tài khoản và thông tin nhân sự");
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblSubtitle.setForeground(TEXT_SECONDARY);
        lblSubtitle.setBorder(new EmptyBorder(8, 0, 0, 0));

        panel.add(titlePanel, BorderLayout.NORTH);
        panel.add(lblSubtitle, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createActionPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 15));
        mainPanel.setBackground(BACKGROUND);

        // --- Top: Search & CRUD Buttons ---
        JPanel topPanel = new JPanel(new BorderLayout(20, 0));
        topPanel.setBackground(CARD_BG);
        topPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(229, 231, 235), 1, true),
            new EmptyBorder(20, 25, 20, 25)
        ));

        // Search
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        searchPanel.setBackground(CARD_BG);
        
        txtSearch = new JTextField();
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSearch.setPreferredSize(new Dimension(300, 42));
        txtSearch.putClientProperty("JTextField.placeholderText", "Tìm theo tên hoặc mã NV...");
        
        // Nút tìm kiếm (Giữ nguyên hoặc bỏ icon tùy bạn, ở đây tôi để text only cho đồng bộ)
        btnTim = createModernButton("Tìm", PRIMARY, PRIMARY_DARK);
        searchPanel.add(txtSearch);
        searchPanel.add(btnTim);

        // Buttons (Đã bỏ icon)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        buttonPanel.setBackground(CARD_BG);

        btnThem = createModernButton("Thêm", SUCCESS, new Color(5, 150, 105));
        btnSua = createModernButton("Sửa", WARNING, new Color(217, 119, 6));
        btnXoa = createModernButton("Xóa", DANGER, new Color(220, 38, 38));
        btnLamMoi = createModernButton("Làm mới", new Color(107, 114, 128), new Color(75, 85, 99));

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);

        topPanel.add(searchPanel, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.EAST);

        // --- Bottom: Filters ---
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        filterPanel.setBackground(CARD_BG);
        filterPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(229, 231, 235), 1, true),
            new EmptyBorder(15, 25, 15, 25)
        ));

        cbLocChucVu = new JComboBox<>();
        styleComboBox(cbLocChucVu);
        cbLocChucVu.addItem("Tất cả chức vụ");
        List<ChucVu> listCV = chucVuDAO.getAllChucVu();
        for(ChucVu cv : listCV) cbLocChucVu.addItem(cv.getTenChucVu());

        cbLocGioiTinh = new JComboBox<>(new String[]{"Tất cả giới tính", "Nam", "Nữ"});
        styleComboBox(cbLocGioiTinh);

        JLabel lblLoc = new JLabel("Bộ lọc: ");
        lblLoc.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        filterPanel.add(lblLoc);
        filterPanel.add(cbLocChucVu);
        filterPanel.add(cbLocGioiTinh);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(filterPanel, BorderLayout.SOUTH);

        return mainPanel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_BG);
        panel.setBorder(new LineBorder(new Color(229, 231, 235), 1, true));

        // Cập nhật cột cho khớp với Entity NhanVien
        String[] cols = {
            "Mã NV", "Họ tên", "Ngày sinh", "Giới tính", "SĐT", "CCCD", 
            "Chức vụ", "Địa chỉ", "Quê quán", "Lương", "Trạng thái"
        };
        model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        customizeTable();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new EmptyBorder(0, 0, 0, 0));
        scroll.getViewport().setBackground(CARD_BG);

        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private void customizeTable() {
        table.setRowHeight(40);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(224, 231, 255));
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setGridColor(new Color(243, 244, 246));
        table.setShowVerticalLines(false);
        
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(249, 250, 251));
        header.setForeground(TEXT_SECONDARY);
        header.setPreferredSize(new Dimension(0, 45));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(229, 231, 235)));

        // Custom Renderer
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(249, 250, 251));
                }
                
                setBorder(new EmptyBorder(0, 10, 0, 10));
                
                // Cột Lương (index 9) căn phải
                if (column == 9) setHorizontalAlignment(RIGHT); 
                else setHorizontalAlignment(LEFT);

                // Cột Trạng thái (index 10)
                if (column == 10) { 
                    String status = value != null ? value.toString() : "";
                    if ("Đang làm việc".equals(status)) {
                        setForeground(isSelected ? TEXT_PRIMARY : SUCCESS);
                        setFont(getFont().deriveFont(Font.BOLD));
                    } else {
                        setForeground(isSelected ? TEXT_PRIMARY : DANGER);
                    }
                } else {
                    setForeground(TEXT_PRIMARY);
                    setFont(getFont().deriveFont(Font.PLAIN));
                }
                return c;
            }
        });
    }

    // ================== LOGIC XỬ LÝ ==================

    private void setupEventListeners() {
        btnLamMoi.addActionListener(e -> {
            txtSearch.setText("");
            cbLocChucVu.setSelectedIndex(0);
            cbLocGioiTinh.setSelectedIndex(0);
            loadData();
        });

        // Mở Dialog thêm
        btnThem.addActionListener(e -> openNhanVienDialog(null));

        // Mở Dialog sửa
        btnSua.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần sửa!");
                return;
            }
            String maNV = model.getValueAt(row, 0).toString();
            // Lấy NV từ list đã load để có đầy đủ thông tin (cả password)
            List<NhanVien> list = nhanVienDAO.getallNhanVien(true);
            NhanVien selected = list.stream().filter(nv -> nv.getMaNV().equals(maNV)).findFirst().orElse(null);
            
            if(selected != null) openNhanVienDialog(selected);
        });
        
        // Double click để sửa
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) btnSua.doClick();
            }
        });

        btnXoa.addActionListener(e -> xoaNhanVien());
        
        // Sự kiện lọc/tìm kiếm
        ActionListener filterAction = e -> filterData();
        btnTim.addActionListener(filterAction);
        cbLocChucVu.addActionListener(filterAction);
        cbLocGioiTinh.addActionListener(filterAction);
    }

    public void loadData() {
        model.setRowCount(0);
        // Load danh sách nhân viên đang làm việc (trangThai = true)
        List<NhanVien> ds = nhanVienDAO.getallNhanVien(true);
        DecimalFormat df = new DecimalFormat("#,### VNĐ");
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (NhanVien nv : ds) {
            model.addRow(new Object[]{
                nv.getMaNV(),
                nv.getHoTen(),
                nv.getNgaySinh() != null ? nv.getNgaySinh().format(dtf) : "",
                nv.getGioiTinh(),
                nv.getSoDienThoai(),
                nv.getSoCCCD(),
                nv.getChucVu() != null ? nv.getChucVu().getTenChucVu() : "",
                nv.getDiaChi(),
                nv.getQueQuan(),
                df.format(nv.getLuong()),
                nv.isTrangThai() ? "Đang làm việc" : "Đã nghỉ"
            });
        }
    }
    
    private void filterData() {
        String tuKhoa = txtSearch.getText().toLowerCase();
        String chucVu = cbLocChucVu.getSelectedItem() != null ? cbLocChucVu.getSelectedItem().toString() : "Tất cả chức vụ";
        String gioiTinh = cbLocGioiTinh.getSelectedItem() != null ? cbLocGioiTinh.getSelectedItem().toString() : "Tất cả giới tính";
        
        model.setRowCount(0);
        List<NhanVien> ds = nhanVienDAO.getallNhanVien(true);
        DecimalFormat df = new DecimalFormat("#,### VNĐ");
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (NhanVien nv : ds) {
            boolean matchTen = nv.getHoTen().toLowerCase().contains(tuKhoa) || nv.getMaNV().toLowerCase().contains(tuKhoa);
            boolean matchCV = chucVu.equals("Tất cả chức vụ") || (nv.getChucVu() != null && nv.getChucVu().getTenChucVu().equals(chucVu));
            boolean matchGT = gioiTinh.equals("Tất cả giới tính") || nv.getGioiTinh().equals(gioiTinh);

            if (matchTen && matchCV && matchGT) {
                model.addRow(new Object[]{
                    nv.getMaNV(), nv.getHoTen(), nv.getNgaySinh().format(dtf), nv.getGioiTinh(),
                    nv.getSoDienThoai(), nv.getSoCCCD(), nv.getChucVu().getTenChucVu(),
                    nv.getDiaChi(), nv.getQueQuan(), df.format(nv.getLuong()),
                    nv.isTrangThai() ? "Đang làm việc" : "Đã nghỉ"
                });
            }
        }
    }

    private void xoaNhanVien() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Chọn nhân viên để xóa");
            return;
        }
        String maNV = model.getValueAt(row, 0).toString();
        if (JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa nhân viên " + maNV + "?", 
                "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if(nhanVienDAO.xoaNhanVien(maNV)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa thất bại!");
            }
        }
    }

    // ================== FORM NHẬP LIỆU (DIALOG) ==================
    
    private void openNhanVienDialog(NhanVien nvEdit) {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), 
                nvEdit == null ? "Thêm Nhân Viên Mới" : "Cập Nhật Thông Tin", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setSize(900, 650);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        // --- Khai báo các Components nhập liệu ---
        JTextField dTxtHoTen = new JTextField();
        DatePicker dDate = new DatePicker();
        JComboBox<String> dCbGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ"});
        JTextField dTxtSDT = new JTextField();
        JTextField dTxtCCCD = new JTextField();
        JComboBox<String> dCbChucVu = new JComboBox<>();
        JTextField dTxtLuong = new JTextField();
        JTextField dTxtDiaChi = new JTextField();
        JTextField dTxtQueQuan = new JTextField();
        JTextField dTxtTaiKhoan = new JTextField();
        JTextField dTxtMatKhau = new JTextField(); 

        // Load danh sách chức vụ
        List<ChucVu> listCV = chucVuDAO.getAllChucVu();
        for(ChucVu cv : listCV) dCbChucVu.addItem(cv.getTenChucVu());

        // --- Fill dữ liệu nếu là Sửa (Mapping từ Entity vào Form) ---
        if(nvEdit != null) {
            dTxtHoTen.setText(nvEdit.getHoTen());
            dDate.setDate(nvEdit.getNgaySinh());
            dCbGioiTinh.setSelectedItem(nvEdit.getGioiTinh());
            dTxtSDT.setText(nvEdit.getSoDienThoai());
            dTxtCCCD.setText(nvEdit.getSoCCCD());
            if (nvEdit.getChucVu() != null) dCbChucVu.setSelectedItem(nvEdit.getChucVu().getTenChucVu());
            dTxtLuong.setText(String.format("%.0f", nvEdit.getLuong())); // Format double về string không có E
            dTxtDiaChi.setText(nvEdit.getDiaChi());
            dTxtQueQuan.setText(nvEdit.getQueQuan());
            dTxtTaiKhoan.setText(nvEdit.getTenDangNhap());
            dTxtMatKhau.setText(nvEdit.getMatKhau());
            
            dTxtTaiKhoan.setEditable(false); // Không cho sửa tên đăng nhập
        }

        // --- Layout Form (GridBagLayout) ---
        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBackground(Color.WHITE);
        pnlForm.setBorder(new EmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.5;

        // Thêm từng dòng vào Form
        int y = 0;
        addFormRow(pnlForm, gbc, y++, "Họ và tên:", dTxtHoTen, "Giới tính:", dCbGioiTinh);
        addFormRow(pnlForm, gbc, y++, "Ngày sinh:", dDate, "Số điện thoại:", dTxtSDT);
        addFormRow(pnlForm, gbc, y++, "CCCD:", dTxtCCCD, "Chức vụ:", dCbChucVu);
        addFormRow(pnlForm, gbc, y++, "Mức lương:", dTxtLuong, "Địa chỉ:", dTxtDiaChi);
        addFormRow(pnlForm, gbc, y++, "Quê quán:", dTxtQueQuan, "Tài khoản:", dTxtTaiKhoan);
        addFormRow(pnlForm, gbc, y++, "Mật khẩu:", dTxtMatKhau, null, null);

        // --- Buttons ---
        JPanel pnlBtn = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlBtn.setBackground(new Color(249, 250, 251));
        
        JButton btnHuy = new JButton("Hủy");
        btnHuy.addActionListener(e -> dialog.dispose());
        
        JButton btnLuu = new JButton("Lưu");
        btnLuu.setBackground(PRIMARY);
        btnLuu.setForeground(Color.WHITE);
        
        // --- Xử lý sự kiện LƯU ---
        btnLuu.addActionListener(e -> {
            // 1. Validate sơ bộ
            if(dTxtHoTen.getText().isEmpty() || dDate.getDate() == null) {
                JOptionPane.showMessageDialog(dialog, "Vui lòng nhập tên và ngày sinh!");
                return;
            }
            try {
                // 2. Lấy giá trị từ Form
                String ten = dTxtHoTen.getText().trim();
                LocalDate sinh = dDate.getDate();
                String gt = dCbGioiTinh.getSelectedItem().toString();
                String sdt = dTxtSDT.getText().trim();
                String cccd = dTxtCCCD.getText().trim();
                double luong = Double.parseDouble(dTxtLuong.getText().trim());
                String dc = dTxtDiaChi.getText().trim();
                String qq = dTxtQueQuan.getText().trim();
                String tk = dTxtTaiKhoan.getText().trim();
                String mk = dTxtMatKhau.getText().trim();
                
                String tenCV = dCbChucVu.getSelectedItem().toString();
                // Giả sử có hàm lấy ID chức vụ
                String maCV = nhanVienDAO.machucvutheotenchucvu(tenCV); 
                ChucVu cv = new ChucVu(maCV, tenCV);

                if(nvEdit == null) { 
                    // === THÊM MỚI ===
                    // Sử dụng Constructor đúng thứ tự Entity bạn cung cấp:
                    // maNV, hoTen, ngaySinh, gioiTinh, sdt, cccd, chucVu, tenDangNhap, matKhau, diaChi, queQuan, luong, trangThai
                    NhanVien nvMoi = new NhanVien(
                        null,       // maNV (để null để DB tự sinh nếu cần, hoặc DAO xử lý)
                        ten,        // hoTen
                        sinh,       // ngaySinh
                        gt,         // gioiTinh
                        sdt,        // soDienThoai
                        cccd,       // soCCCD
                        cv,         // chucVu
                        tk,         // tenDangNhap
                        mk,         // matKhau
                        dc,         // diaChi
                        qq,         // queQuan
                        luong,      // luong
                        true        // trangThai
                    );

                    if(nhanVienDAO.themNhanVien(nvMoi)) {
                        JOptionPane.showMessageDialog(dialog, "Thêm thành công!");
                        loadData();
                        dialog.dispose();
                    }
                } else { 
                    // === CẬP NHẬT ===
                    // Sử dụng các setter của Entity để cập nhật dữ liệu
                    nvEdit.setHoTen(ten);
                    nvEdit.setNgaySinh(sinh);
                    nvEdit.setGioiTinh(gt);
                    nvEdit.setSoDienThoai(sdt);
                    nvEdit.setSoCCCD(cccd);
                    nvEdit.setChucVu(cv);
                    nvEdit.setDiaChi(dc);
                    nvEdit.setQueQuan(qq);
                    nvEdit.setLuong(luong);
                    nvEdit.setMatKhau(mk); // Cho phép sửa mật khẩu
                    // Không sửa maNV, tenDangNhap, trangThai ở form này

                    if(nhanVienDAO.suaNhanVien(nvEdit)) {
                        JOptionPane.showMessageDialog(dialog, "Cập nhật thành công!");
                        loadData();
                        dialog.dispose();
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Lương phải là số!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Lỗi dữ liệu: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        pnlBtn.add(btnHuy);
        pnlBtn.add(btnLuu);

        dialog.add(pnlForm, BorderLayout.CENTER);
        dialog.add(pnlBtn, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    // Helper: Tạo 1 hàng trong Form (2 cột input)
    private void addFormRow(JPanel p, GridBagConstraints gbc, int y, String l1, JComponent c1, String l2, JComponent c2) {
        gbc.gridy = y;
        
        // Cột trái
        gbc.gridx = 0; p.add(new JLabel(l1), gbc);
        gbc.gridx = 1; 
        c1.setPreferredSize(new Dimension(220, 35));
        c1.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        p.add(c1, gbc);

        // Cột phải (nếu có)
        if(l2 != null) {
            gbc.gridx = 2; p.add(new JLabel(l2), gbc);
            gbc.gridx = 3; 
            c2.setPreferredSize(new Dimension(220, 35));
            c2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            p.add(c2, gbc);
        }
    }

    // ================== HELPER UI (Đã sửa bỏ tham số icon) ==================

    private JButton createModernButton(String text, Color bg, Color hover) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(hover); }
            public void mouseExited(MouseEvent e) { btn.setBackground(bg); }
        });
        return btn;
    }
    
    private void styleComboBox(JComboBox box) {
        box.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        box.setBackground(BACKGROUND);
        box.setPreferredSize(new Dimension(150, 38));
    }
}