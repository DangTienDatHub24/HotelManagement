package gui;

import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

import com.github.lgooddatepicker.components.DatePicker; // Cần thư viện LGoodDatePicker

import DAO.QuanLyKhachHang_DAO;
import connectDB.ConnectDB;
import entity.KhachHang;

public class quanLyKhachHang extends JPanel {

    // --- Component Giao diện ---
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtSearch;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnTim;
    private JComboBox<String> cbLocGioiTinh;

    // --- DAO ---
    private QuanLyKhachHang_DAO khachHangDAO;

    // --- Color Palette (Modern UI - Đồng bộ) ---
    private final Color PRIMARY = new Color(79, 70, 229);      // Indigo
    private final Color SUCCESS = new Color(16, 185, 129);     // Emerald
    private final Color WARNING = new Color(245, 158, 11);     // Amber
    private final Color DANGER = new Color(239, 68, 68);       // Red
    private final Color BACKGROUND = new Color(249, 250, 251); // Light Gray
    private final Color CARD_BG = Color.WHITE;
    private final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private final Color TEXT_SECONDARY = new Color(107, 114, 128);

    public quanLyKhachHang() {
        setLayout(new BorderLayout(0, 0));
        setBackground(BACKGROUND);

        // Kết nối Database
        ConnectDB.getInstance().connect();
        khachHangDAO = new QuanLyKhachHang_DAO();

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

        // Sự kiện & Load dữ liệu
        setupEventListeners();
        loadData();
    }

    // ================== PHẦN GIAO DIỆN CHÍNH ==================

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND);

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        titlePanel.setBackground(BACKGROUND);

        JLabel iconLabel = new JLabel("👥"); // Icon text
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        iconLabel.setBorder(new EmptyBorder(0, 0, 0, 15));

        JLabel lblTitle = new JLabel("Quản Lý Khách Hàng");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(TEXT_PRIMARY);

        titlePanel.add(iconLabel);
        titlePanel.add(lblTitle);

        JLabel lblSubtitle = new JLabel("Quản lý thông tin khách hàng và lịch sử giao dịch");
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
        txtSearch.putClientProperty("JTextField.placeholderText", "Tìm theo tên, SĐT, CCCD...");
        
        btnTim = createModernButton("Tìm", PRIMARY, new Color(67, 56, 202));
        
        searchPanel.add(txtSearch);
        searchPanel.add(btnTim);

        // Buttons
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

        cbLocGioiTinh = new JComboBox<>(new String[]{"Tất cả giới tính", "Nam", "Nữ"});
        styleComboBox(cbLocGioiTinh);

        JLabel lblLoc = new JLabel("Bộ lọc: ");
        lblLoc.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        filterPanel.add(lblLoc);
        filterPanel.add(cbLocGioiTinh);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(filterPanel, BorderLayout.SOUTH);

        return mainPanel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_BG);
        panel.setBorder(new LineBorder(new Color(229, 231, 235), 1, true));

        String[] cols = {
            "Mã KH", "Họ tên", "Ngày sinh", "Giới tính", "CCCD", 
            "SĐT", "Quốc tịch", "Email", "Địa chỉ", "Quê quán"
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
                return c;
            }
        });
    }

    // ================== LOGIC XỬ LÝ ==================

    private void setupEventListeners() {
        btnLamMoi.addActionListener(e -> {
            txtSearch.setText("");
            cbLocGioiTinh.setSelectedIndex(0);
            loadData();
        });

        // Mở Dialog Thêm
        btnThem.addActionListener(e -> openKhachHangDialog(null));

        // Mở Dialog Sửa
        btnSua.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng cần sửa!");
                return;
            }
            String maKH = model.getValueAt(row, 0).toString();
            // Lấy object đầy đủ từ list (vì trên bảng có thể thiếu trường hoặc cần object gốc)
            List<KhachHang> list = khachHangDAO.getAll(); 
            KhachHang selected = list.stream().filter(kh -> kh.getMaKH().equals(maKH)).findFirst().orElse(null);
            
            if(selected != null) openKhachHangDialog(selected);
        });
        
        // Double click sửa
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) btnSua.doClick();
            }
        });

        btnXoa.addActionListener(e -> xoaKhachHang());
        
        // Tìm kiếm và Lọc
        ActionListener filterAction = e -> filterData();
        btnTim.addActionListener(filterAction);
        cbLocGioiTinh.addActionListener(filterAction);
        
        txtSearch.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode() == KeyEvent.VK_ENTER) filterData();
            }
        });
    }

    public void loadData() {
        model.setRowCount(0);
        List<KhachHang> ds = khachHangDAO.getAll();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (KhachHang kh : ds) {
            model.addRow(new Object[]{
                kh.getMaKH(),
                kh.getHoTen(),
                kh.getNgaySinh() != null ? kh.getNgaySinh().format(dtf) : "",
                kh.getGioiTinh(),
                kh.getSoCCCD(),
                kh.getSoDienThoai(),
                kh.getQuocTich(),
                kh.getEmail(),
                kh.getDiaChi(),
                kh.getQueQuan()
            });
        }
    }
    
    private void filterData() {
        String tuKhoa = txtSearch.getText().toLowerCase().trim();
        String gioiTinh = cbLocGioiTinh.getSelectedItem().toString();
        
        model.setRowCount(0);
        List<KhachHang> ds = khachHangDAO.getAll();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (KhachHang kh : ds) {
            // Logic tìm kiếm đa năng (Tên, SĐT, CCCD, Email)
            boolean matchTuKhoa = tuKhoa.isEmpty() || 
                                  kh.getHoTen().toLowerCase().contains(tuKhoa) ||
                                  kh.getSoDienThoai().contains(tuKhoa) ||
                                  kh.getSoCCCD().contains(tuKhoa) ||
                                  kh.getEmail().toLowerCase().contains(tuKhoa);
                                  
            boolean matchGT = gioiTinh.equals("Tất cả giới tính") || kh.getGioiTinh().equals(gioiTinh);

            if (matchTuKhoa && matchGT) {
                model.addRow(new Object[]{
                    kh.getMaKH(), kh.getHoTen(), 
                    kh.getNgaySinh() != null ? kh.getNgaySinh().format(dtf) : "",
                    kh.getGioiTinh(), kh.getSoCCCD(), kh.getSoDienThoai(),
                    kh.getQuocTich(), kh.getEmail(), kh.getDiaChi(), kh.getQueQuan()
                });
            }
        }
    }

    private void xoaKhachHang() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Chọn khách hàng để xóa");
            return;
        }
        String maKH = model.getValueAt(row, 0).toString();
        if (JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa khách hàng " + maKH + "?", 
                "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if(khachHangDAO.xoaKhachHang(maKH)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa thất bại!");
            }
        }
    }

    // ================== FORM NHẬP LIỆU (DIALOG) ==================
    
    private void openKhachHangDialog(KhachHang khEdit) {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), 
                khEdit == null ? "Thêm Khách Hàng Mới" : "Cập Nhật Thông Tin", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setSize(850, 550);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        // --- Components ---
        JTextField dTxtMaKH = new JTextField(); // Thường KH có mã tự sinh hoặc nhập tay tùy logic
        JTextField dTxtHoTen = new JTextField();
        DatePicker dDate = new DatePicker();
        JComboBox<String> dCbGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ"});
        JTextField dTxtSDT = new JTextField();
        JTextField dTxtCCCD = new JTextField();
        JTextField dTxtQuocTich = new JTextField();
        JTextField dTxtEmail = new JTextField();
        JTextField dTxtDiaChi = new JTextField();
        JTextField dTxtQueQuan = new JTextField();

        // --- Fill Data if Editing ---
        if(khEdit != null) {
            dTxtMaKH.setText(khEdit.getMaKH());
            dTxtHoTen.setText(khEdit.getHoTen());
            dDate.setDate(khEdit.getNgaySinh());
            dCbGioiTinh.setSelectedItem(khEdit.getGioiTinh());
            dTxtSDT.setText(khEdit.getSoDienThoai());
            dTxtCCCD.setText(khEdit.getSoCCCD());
            dTxtQuocTich.setText(khEdit.getQuocTich());
            dTxtEmail.setText(khEdit.getEmail());
            dTxtDiaChi.setText(khEdit.getDiaChi());
            dTxtQueQuan.setText(khEdit.getQueQuan());
            
            dTxtMaKH.setEditable(false); // Khóa mã khi sửa
        } else {
            // Nếu thêm mới, có thể để trống hoặc tạo mã tự động hiển thị (tùy logic)
            // dTxtMaKH.setText("KH..."); 
        }

        // --- Layout Form ---
        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBackground(Color.WHITE);
        pnlForm.setBorder(new EmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.5;

        int y = 0;
        addFormRow(pnlForm, gbc, y++, "Mã KH:", dTxtMaKH, "Họ và tên:", dTxtHoTen);
        addFormRow(pnlForm, gbc, y++, "Ngày sinh:", dDate, "Giới tính:", dCbGioiTinh);
        addFormRow(pnlForm, gbc, y++, "Số điện thoại:", dTxtSDT, "CCCD:", dTxtCCCD);
        addFormRow(pnlForm, gbc, y++, "Quốc tịch:", dTxtQuocTich, "Email:", dTxtEmail);
        addFormRow(pnlForm, gbc, y++, "Địa chỉ:", dTxtDiaChi, "Quê quán:", dTxtQueQuan);

        // --- Buttons ---
        JPanel pnlBtn = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlBtn.setBackground(new Color(249, 250, 251));
        
        JButton btnHuy = new JButton("Hủy");
        btnHuy.addActionListener(e -> dialog.dispose());
        
        JButton btnLuu = new JButton("Lưu");
        btnLuu.setBackground(PRIMARY);
        btnLuu.setForeground(Color.WHITE);
        
        btnLuu.addActionListener(e -> {
            if(dTxtHoTen.getText().isEmpty() || dTxtMaKH.getText().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Vui lòng nhập Mã KH và Họ tên!");
                return;
            }
            try {
                // Get values
                String ma = dTxtMaKH.getText().trim();
                String ten = dTxtHoTen.getText().trim();
                LocalDate sinh = dDate.getDate();
                String gt = dCbGioiTinh.getSelectedItem().toString();
                String sdt = dTxtSDT.getText().trim();
                String cccd = dTxtCCCD.getText().trim();
                String qt = dTxtQuocTich.getText().trim();
                String email = dTxtEmail.getText().trim();
                String dc = dTxtDiaChi.getText().trim();
                String qq = dTxtQueQuan.getText().trim();

                KhachHang khNew = new KhachHang(ma, ten, sinh, gt, cccd, sdt, qt, email, dc, qq);

                if(khEdit == null) { // THÊM
                    if(khachHangDAO.themKhachHang(khNew)) {
                        JOptionPane.showMessageDialog(dialog, "Thêm thành công!");
                        loadData();
                        dialog.dispose();
                    } else {
                        JOptionPane.showMessageDialog(dialog, "Thêm thất bại (Trùng mã?)");
                    }
                } else { // SỬA
                    if(khachHangDAO.suaKhachHang(khNew)) {
                        JOptionPane.showMessageDialog(dialog, "Cập nhật thành công!");
                        loadData();
                        dialog.dispose();
                    } else {
                        JOptionPane.showMessageDialog(dialog, "Cập nhật thất bại!");
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Lỗi dữ liệu: " + ex.getMessage());
            }
        });

        pnlBtn.add(btnHuy);
        pnlBtn.add(btnLuu);

        dialog.add(pnlForm, BorderLayout.CENTER);
        dialog.add(pnlBtn, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void addFormRow(JPanel p, GridBagConstraints gbc, int y, String l1, JComponent c1, String l2, JComponent c2) {
        gbc.gridy = y;
        
        gbc.gridx = 0; p.add(new JLabel(l1), gbc);
        gbc.gridx = 1; 
        c1.setPreferredSize(new Dimension(200, 35));
        c1.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        p.add(c1, gbc);

        if(l2 != null) {
            gbc.gridx = 2; p.add(new JLabel(l2), gbc);
            gbc.gridx = 3; 
            c2.setPreferredSize(new Dimension(200, 35));
            c2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            p.add(c2, gbc);
        }
    }

    // ================== HELPER STYLES ==================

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