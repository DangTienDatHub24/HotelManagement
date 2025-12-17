package gui;

import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

import DAO.DichVu_DAO;
import DAO.DonViTinh_DAO;
import DAO.LoaiDichVu_DAO;
import connectDB.ConnectDB;
import entity.DichVu;
import entity.DonViTinh;
import entity.LoaiDichVu;

public class quanlyDV extends JPanel {

    // --- Component Giao diện ---
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtSearch;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnTim;
    private JComboBox<String> cbLocLoai, cbLocDVT;

    // --- DAO ---
    private DichVu_DAO dichVuDAO; 
    private LoaiDichVu_DAO loaiDichVuDAO;
    private DonViTinh_DAO donViTinhDAO;

    // --- Color Palette (Modern UI) ---
    private final Color PRIMARY = new Color(79, 70, 229);      // Indigo
    private final Color SUCCESS = new Color(16, 185, 129);     // Emerald
    private final Color WARNING = new Color(245, 158, 11);     // Amber
    private final Color DANGER = new Color(239, 68, 68);       // Red
    private final Color BACKGROUND = new Color(249, 250, 251); // Light Gray
    private final Color CARD_BG = Color.WHITE;
    private final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private final Color TEXT_SECONDARY = new Color(107, 114, 128);

    // --- CONSTRUCTOR KHỚP VỚI TRANG CHỦ ---
    public quanlyDV(DichVu_DAO dv_dao) {
        this.dichVuDAO = dv_dao; // Nhận DAO từ trang chủ
        
        setLayout(new BorderLayout(0, 0));
        setBackground(BACKGROUND);

        // Khởi tạo các DAO phụ trợ
        try {
            ConnectDB.getInstance().connect();
        } catch (Exception e) {}
        
        loaiDichVuDAO = new LoaiDichVu_DAO();
        donViTinhDAO = new DonViTinh_DAO();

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

        JLabel iconLabel = new JLabel("🛒"); 
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        iconLabel.setBorder(new EmptyBorder(0, 0, 0, 15));

        JLabel lblTitle = new JLabel("Quản Lý Dịch Vụ");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(TEXT_PRIMARY);

        titlePanel.add(iconLabel);
        titlePanel.add(lblTitle);

        JLabel lblSubtitle = new JLabel("Quản lý danh sách dịch vụ, giá cả và phân loại");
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
        txtSearch.putClientProperty("JTextField.placeholderText", "Tìm theo tên, mã dịch vụ...");
        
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

        cbLocLoai = new JComboBox<>();
        styleComboBox(cbLocLoai);
        cbLocLoai.addItem("Tất cả loại");
        List<LoaiDichVu> listLoai = loaiDichVuDAO.getAll();
        for(LoaiDichVu l : listLoai) cbLocLoai.addItem(l.getTenLoaiDV());

        cbLocDVT = new JComboBox<>();
        styleComboBox(cbLocDVT);
        cbLocDVT.addItem("Tất cả ĐVT");
        List<DonViTinh> listDVT = donViTinhDAO.getAll();
        for(DonViTinh d : listDVT) cbLocDVT.addItem(d.getTenDVT());

        JLabel lblLoc = new JLabel("Bộ lọc: ");
        lblLoc.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        filterPanel.add(lblLoc);
        filterPanel.add(cbLocLoai);
        filterPanel.add(cbLocDVT);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(filterPanel, BorderLayout.SOUTH);

        return mainPanel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_BG);
        panel.setBorder(new LineBorder(new Color(229, 231, 235), 1, true));

        String[] cols = {"Mã DV", "Tên dịch vụ", "Giá (VNĐ)", "Loại dịch vụ", "Đơn vị tính"};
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

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(249, 250, 251));
                }
                setBorder(new EmptyBorder(0, 10, 0, 10));
                
                if(column == 2) setHorizontalAlignment(RIGHT);
                else setHorizontalAlignment(LEFT);
                
                return c;
            }
        });
    }

    // ================== LOGIC XỬ LÝ ==================

    private void setupEventListeners() {
        btnLamMoi.addActionListener(e -> {
            txtSearch.setText("");
            cbLocLoai.setSelectedIndex(0);
            cbLocDVT.setSelectedIndex(0);
            loadData();
        });

        btnThem.addActionListener(e -> openDichVuDialog(null));

        btnSua.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn dịch vụ cần sửa!");
                return;
            }
            String maDV = model.getValueAt(row, 0).toString();
            // Lấy object đầy đủ
            List<DichVu> list = dichVuDAO.getAllDichVu(); 
            DichVu selected = list.stream().filter(dv -> dv.getMaDV().equals(maDV)).findFirst().orElse(null);
            
            if(selected != null) openDichVuDialog(selected);
        });
        
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) btnSua.doClick();
            }
        });

        btnXoa.addActionListener(e -> xoaDichVu());
        
        ActionListener filterAction = e -> filterData();
        btnTim.addActionListener(filterAction);
        cbLocLoai.addActionListener(filterAction);
        cbLocDVT.addActionListener(filterAction);
        
        txtSearch.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode() == KeyEvent.VK_ENTER) filterData();
            }
        });
    }

    public void loadData() {
        model.setRowCount(0);
        List<DichVu> ds = dichVuDAO.getAllDichVu();
        DecimalFormat df = new DecimalFormat("#,###");
        
        for (DichVu dv : ds) {
            String tenLoai = (dv.getLoaiDichVu() != null) ? dv.getLoaiDichVu().getTenLoaiDV() : "";
            String tenDVT = (dv.getDonViTinh() != null) ? dv.getDonViTinh().getTenDVT() : "";
            
            model.addRow(new Object[]{
                dv.getMaDV(), dv.getTenDV(), df.format(dv.getGiaDV()), tenLoai, tenDVT
            });
        }
    }
    
    private void filterData() {
        String tuKhoa = txtSearch.getText().toLowerCase().trim();
        String loai = cbLocLoai.getSelectedItem().toString();
        String dvt = cbLocDVT.getSelectedItem().toString();
        
        model.setRowCount(0);
        List<DichVu> ds = dichVuDAO.getAllDichVu();
        DecimalFormat df = new DecimalFormat("#,###");

        for (DichVu dv : ds) {
            String tenLoai = (dv.getLoaiDichVu() != null) ? dv.getLoaiDichVu().getTenLoaiDV() : "";
            String tenDVT = (dv.getDonViTinh() != null) ? dv.getDonViTinh().getTenDVT() : "";

            boolean matchTuKhoa = tuKhoa.isEmpty() || 
                                  dv.getTenDV().toLowerCase().contains(tuKhoa) ||
                                  dv.getMaDV().toLowerCase().contains(tuKhoa);
                                  
            boolean matchLoai = loai.equals("Tất cả loại") || tenLoai.equals(loai);
            boolean matchDVT = dvt.equals("Tất cả ĐVT") || tenDVT.equals(dvt);

            if (matchTuKhoa && matchLoai && matchDVT) {
                model.addRow(new Object[]{
                    dv.getMaDV(), dv.getTenDV(), df.format(dv.getGiaDV()), tenLoai, tenDVT
                });
            }
        }
    }

    private void xoaDichVu() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Chọn dịch vụ để xóa");
            return;
        }
        String maDV = model.getValueAt(row, 0).toString();
        if (JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa dịch vụ " + maDV + "?", 
                "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if(dichVuDAO.xoaDichVu(maDV)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa thất bại!");
            }
        }
    }

    // ================== FORM NHẬP LIỆU (DIALOG) ==================
    
    private void openDichVuDialog(DichVu dvEdit) {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), 
                dvEdit == null ? "Thêm Dịch Vụ Mới" : "Cập Nhật Dịch Vụ", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setSize(600, 450);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JTextField dTxtMaDV = new JTextField(); 
        JTextField dTxtTenDV = new JTextField();
        JTextField dTxtGia = new JTextField();
        
        // Combobox cho Dialog
        JComboBox<LoaiDichVu> dCbLoai = new JComboBox<>();
        List<LoaiDichVu> listLoai = loaiDichVuDAO.getAll();
        for(LoaiDichVu l : listLoai) dCbLoai.addItem(l);
        dCbLoai.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if(value instanceof LoaiDichVu) setText(((LoaiDichVu)value).getTenLoaiDV());
                return this;
            }
        });

        JComboBox<DonViTinh> dCbDVT = new JComboBox<>();
        List<DonViTinh> listDVT = donViTinhDAO.getAll();
        for(DonViTinh d : listDVT) dCbDVT.addItem(d);
        dCbDVT.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if(value instanceof DonViTinh) setText(((DonViTinh)value).getTenDVT());
                return this;
            }
        });

        if(dvEdit != null) {
            dTxtMaDV.setText(dvEdit.getMaDV());
            dTxtTenDV.setText(dvEdit.getTenDV());
            dTxtGia.setText(String.format("%.0f", dvEdit.getGiaDV()));
            
            // Chọn đúng item
            for(int i=0; i<dCbLoai.getItemCount(); i++) {
                if(dCbLoai.getItemAt(i).getMaLoaiDV().equals(dvEdit.getLoaiDichVu().getMaLoaiDV())) {
                    dCbLoai.setSelectedIndex(i); break;
                }
            }
            for(int i=0; i<dCbDVT.getItemCount(); i++) {
                if(dCbDVT.getItemAt(i).getMaDVT().equals(dvEdit.getDonViTinh().getMaDVT())) {
                    dCbDVT.setSelectedIndex(i); break;
                }
            }
            dTxtMaDV.setEditable(false); 
        } else {
             // dTxtMaDV.setText("DV...");
        }

        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBackground(Color.WHITE);
        pnlForm.setBorder(new EmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        int y = 0;
        addFormRow(pnlForm, gbc, y++, "Mã Dịch Vụ:", dTxtMaDV);
        addFormRow(pnlForm, gbc, y++, "Tên Dịch Vụ:", dTxtTenDV);
        addFormRow(pnlForm, gbc, y++, "Giá (VNĐ):", dTxtGia);
        addFormRow(pnlForm, gbc, y++, "Loại Dịch Vụ:", dCbLoai);
        addFormRow(pnlForm, gbc, y++, "Đơn Vị Tính:", dCbDVT);

        JPanel pnlBtn = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlBtn.setBackground(new Color(249, 250, 251));
        
        JButton btnHuy = new JButton("Hủy");
        btnHuy.addActionListener(e -> dialog.dispose());
        
        JButton btnLuu = new JButton("Lưu");
        btnLuu.setBackground(PRIMARY);
        btnLuu.setForeground(Color.WHITE);
        
        btnLuu.addActionListener(e -> {
            if(dTxtTenDV.getText().isEmpty() || dTxtGia.getText().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Vui lòng nhập Tên và Giá!");
                return;
            }
            try {
                String ma = dTxtMaDV.getText().trim();
                String ten = dTxtTenDV.getText().trim();
                double gia = Double.parseDouble(dTxtGia.getText().replace(",", "").trim());
                LoaiDichVu ldv = (LoaiDichVu) dCbLoai.getSelectedItem();
                DonViTinh dvt = (DonViTinh) dCbDVT.getSelectedItem();

                DichVu dvNew = new DichVu(ma, ten, gia, ldv, dvt);

                if(dvEdit == null) { // THÊM
                    if(dichVuDAO.themDichVu(dvNew)) {
                        JOptionPane.showMessageDialog(dialog, "Thêm thành công!");
                        loadData();
                        dialog.dispose();
                    } else {
                        JOptionPane.showMessageDialog(dialog, "Thêm thất bại (Trùng mã?)");
                    }
                } else { // SỬA
                    if(dichVuDAO.suaDichVu(dvNew)) {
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

    private void addFormRow(JPanel p, GridBagConstraints gbc, int y, String label, JComponent comp) {
        gbc.gridy = y;
        gbc.gridx = 0; gbc.weightx = 0; p.add(new JLabel(label), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; 
        comp.setPreferredSize(new Dimension(250, 35));
        comp.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        p.add(comp, gbc);
    }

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