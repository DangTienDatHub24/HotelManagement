package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import DAO.QuanLyPhong_DAO;
import entity.Phong;

public class quanLyPhong extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private JTextField txtSearch;
    private JButton btnThem, btnLamMoi, btnTim, btnXemTatCa;
    private JComboBox<String> cbLocTang, cbLocLoaiPhong;
    private QuanLyPhong_DAO phongDAO = new QuanLyPhong_DAO();

    // Modern Color Palette
    private final Color PRIMARY = new Color(79, 70, 229);      // Indigo
    private final Color PRIMARY_DARK = new Color(67, 56, 202);
    private final Color SUCCESS = new Color(16, 185, 129);     // Emerald
    private final Color SUCCESS_DARK = new Color(5, 150, 105);
    private final Color WARNING = new Color(245, 158, 11);     // Amber
    private final Color WARNING_DARK = new Color(217, 119, 6);
    private final Color INFO = new Color(59, 130, 246);        // Blue
    private final Color INFO_DARK = new Color(37, 99, 235);
    private final Color BACKGROUND = new Color(249, 250, 251); // Light gray
    private final Color CARD_BG = Color.WHITE;
    private final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private final Color TEXT_SECONDARY = new Color(107, 114, 128);

    public quanLyPhong() {
        setLayout(new BorderLayout(0, 0));
        setBackground(BACKGROUND);

        // MAIN CONTAINER
        JPanel mainContainer = new JPanel(new BorderLayout(0, 20));
        mainContainer.setBackground(BACKGROUND);
        mainContainer.setBorder(new EmptyBorder(30, 35, 30, 35));

        // HEADER SECTION
        JPanel headerPanel = createHeaderPanel();
        mainContainer.add(headerPanel, BorderLayout.NORTH);

        // SEARCH AND ACTION PANEL
        JPanel actionPanel = createActionPanel();
        mainContainer.add(actionPanel, BorderLayout.CENTER);

        // TABLE SECTION
        JPanel tablePanel = createTablePanel();
        mainContainer.add(tablePanel, BorderLayout.SOUTH);

        add(mainContainer, BorderLayout.CENTER);

        // EVENTS
        setupEventListeners();
        loadData();
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND);

        // Title with icon
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        titlePanel.setBackground(BACKGROUND);

        JLabel iconLabel = new JLabel("🏨");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        iconLabel.setBorder(new EmptyBorder(0, 0, 0, 15));

        JLabel lblTitle = new JLabel("Quản Lý Phòng");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(TEXT_PRIMARY);

        titlePanel.add(iconLabel);
        titlePanel.add(lblTitle);

        JLabel lblSubtitle = new JLabel("Quản lý và theo dõi thông tin phòng khách sạn");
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

        // Top panel - Search and Filters
        JPanel topPanel = new JPanel(new BorderLayout(20, 0));
        topPanel.setBackground(CARD_BG);
        topPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(229, 231, 235), 1, true),
            new EmptyBorder(20, 25, 20, 25)
        ));

        // Search Section
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        searchPanel.setBackground(CARD_BG);

        JLabel searchIcon = new JLabel("🔍");
        searchIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));

        txtSearch = new JTextField();
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtSearch.setPreferredSize(new Dimension(280, 42));
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(209, 213, 219), 1, true),
            new EmptyBorder(8, 15, 8, 15)
        ));
        txtSearch.setBackground(BACKGROUND);

        // Placeholder
        txtSearch.setForeground(TEXT_SECONDARY);
        txtSearch.setText("Tìm theo số phòng...");
        txtSearch.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (txtSearch.getText().equals("Tìm theo số phòng...")) {
                    txtSearch.setText("");
                    txtSearch.setForeground(TEXT_PRIMARY);
                }
            }
            public void focusLost(FocusEvent e) {
                if (txtSearch.getText().isEmpty()) {
                    txtSearch.setForeground(TEXT_SECONDARY);
                    txtSearch.setText("Tìm theo số phòng...");
                }
            }
        });

        btnTim = createModernButton("Tìm", "", PRIMARY, PRIMARY_DARK);

        searchPanel.add(searchIcon);
        searchPanel.add(txtSearch);
        searchPanel.add(btnTim);

        // Button Section
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        buttonPanel.setBackground(CARD_BG);

        btnThem = createModernButton("Thêm phòng", "", SUCCESS, SUCCESS_DARK);
        btnLamMoi = createModernButton("Làm mới", "", WARNING, WARNING_DARK);

        buttonPanel.add(btnThem);
        buttonPanel.add(btnLamMoi);

        topPanel.add(searchPanel, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.EAST);

        // Filter Panel
        JPanel filterPanel = createFilterPanel();

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(filterPanel, BorderLayout.SOUTH);

        return mainPanel;
    }

    private JPanel createFilterPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        panel.setBackground(CARD_BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(229, 231, 235), 1, true),
            new EmptyBorder(15, 25, 15, 25)
        ));

        JLabel filterLabel = new JLabel(" Bộ lọc:");
        filterLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        filterLabel.setForeground(TEXT_PRIMARY);

        // Filter by Floor
        JLabel lblTang = new JLabel("Tầng:");
        lblTang.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblTang.setForeground(TEXT_SECONDARY);

        cbLocTang = new JComboBox<>();
        cbLocTang.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cbLocTang.setPreferredSize(new Dimension(100, 38));
        cbLocTang.setBackground(BACKGROUND);
        cbLocTang.addItem("Tất cả");
        for (int i = 1; i <= 10; i++) {
            cbLocTang.addItem("Tầng " + i);
        }

        // Filter by Room Type
        JLabel lblLoaiPhong = new JLabel("Loại phòng:");
        lblLoaiPhong.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblLoaiPhong.setForeground(TEXT_SECONDARY);

        cbLocLoaiPhong = new JComboBox<>();
        cbLocLoaiPhong.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cbLocLoaiPhong.setPreferredSize(new Dimension(150, 38));
        cbLocLoaiPhong.setBackground(BACKGROUND);
        cbLocLoaiPhong.addItem("Tất cả");
        loadLoaiPhongFilter();

        btnXemTatCa = createModernButton("Xem tất cả", "", INFO, INFO_DARK);

        panel.add(filterLabel);
        panel.add(lblTang);
        panel.add(cbLocTang);
        panel.add(lblLoaiPhong);
        panel.add(cbLocLoaiPhong);
        panel.add(btnXemTatCa);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(229, 231, 235), 1, true),
            new EmptyBorder(0, 0, 0, 0)
        ));

        // Table Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(CARD_BG);
        headerPanel.setBorder(new EmptyBorder(20, 25, 15, 25));

        JLabel tableTitle = new JLabel(" Danh sách phòng");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        tableTitle.setForeground(TEXT_PRIMARY);

        headerPanel.add(tableTitle, BorderLayout.WEST);

        // Table
        String[] cols = {"Mã phòng", "Số phòng", "Loại phòng", "Giá phòng", "Tầng", "Trạng thái"};
        model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        table = new JTable(model);
        customizeTable();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new EmptyBorder(0, 25, 25, 25));
        scroll.getViewport().setBackground(CARD_BG);

        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private void customizeTable() {
        table.setRowHeight(50);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setForeground(TEXT_PRIMARY);
        table.setShowGrid(true);
        table.setGridColor(new Color(243, 244, 246));
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(224, 231, 255));
        table.setSelectionForeground(TEXT_PRIMARY);

        // Header styling
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(249, 250, 251));
        header.setForeground(TEXT_SECONDARY);
        header.setPreferredSize(new Dimension(0, 45));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(229, 231, 235)));

        // Custom renderer
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(249, 250, 251));
                }
                
                setBorder(new EmptyBorder(5, 15, 5, 15));
                setHorizontalAlignment(column == 3 ? RIGHT : LEFT); // Align price to right
                
                // Status column coloring
                if (column == 5 && value != null) {
                    String status = value.toString();
                    if (status.equals("Hoạt động")) {
                        setForeground(isSelected ? TEXT_PRIMARY : SUCCESS);
                        setFont(getFont().deriveFont(Font.BOLD));
                    } else {
                        setForeground(isSelected ? TEXT_PRIMARY : new Color(239, 68, 68));
                        setFont(getFont().deriveFont(Font.BOLD));
                    }
                } else {
                    setForeground(isSelected ? TEXT_PRIMARY : TEXT_PRIMARY);
                    setFont(getFont().deriveFont(Font.PLAIN));
                }
                
                return c;
            }
        });

        // Column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(100);
        table.getColumnModel().getColumn(1).setPreferredWidth(100);
        table.getColumnModel().getColumn(2).setPreferredWidth(180);
        table.getColumnModel().getColumn(3).setPreferredWidth(130);
        table.getColumnModel().getColumn(4).setPreferredWidth(80);
        table.getColumnModel().getColumn(5).setPreferredWidth(120);
    }

    private JButton createModernButton(String text, String icon, Color bgColor, Color hoverColor) {
        JButton btn = new JButton(icon + " " + text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bgColor);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hoverColor);
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bgColor);
            }
        });

        return btn;
    }

    private void setupEventListeners() {
        btnThem.addActionListener(e -> new AddPhongFrame(this).setVisible(true));
        btnLamMoi.addActionListener(e -> loadData());
        btnTim.addActionListener(e -> timPhong());
        btnXemTatCa.addActionListener(e -> {
            cbLocTang.setSelectedIndex(0);
            cbLocLoaiPhong.setSelectedIndex(0);
            loadData();
        });

        // Filter listeners
        cbLocTang.addActionListener(e -> applyFilters());
        cbLocLoaiPhong.addActionListener(e -> applyFilters());

        // Enter key for search
        txtSearch.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    timPhong();
                }
            }
        });

        // Double click to view details
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int r = table.getSelectedRow();
                    if (r != -1) {
                        String maPhong = model.getValueAt(r, 0).toString();
                        new RoomDetailFrame(quanLyPhong.this, maPhong).setVisible(true);
                    }
                }
            }
        });
    }

    private void loadLoaiPhongFilter() {
        List<Phong> list = phongDAO.getAllPhong();
        java.util.Set<String> loaiPhongSet = new java.util.HashSet<>();
        for (Phong p : list) {
            loaiPhongSet.add(p.getLoaiPhong().getTenLoaiPhong());
        }
        for (String loai : loaiPhongSet) {
            cbLocLoaiPhong.addItem(loai);
        }
    }

    public void loadData() {
        model.setRowCount(0);
        List<Phong> ds = phongDAO.getAllPhong();

        for (Phong p : ds) {
            model.addRow(new Object[]{
                p.getMaPhong(),
                p.getSoPhong(),
                p.getLoaiPhong().getTenLoaiPhong(),
                String.format("%,.0f VNĐ", p.getLoaiPhong().getGiaPhong()),
                p.getTang(),
                p.isHoatDong() ? "Hoạt động" : "Ngừng hoạt động"
            });
        }
    }


    private void applyFilters() {
        model.setRowCount(0);
        List<Phong> ds = phongDAO.getAllPhong();

        String selectedTang = (String) cbLocTang.getSelectedItem();
        String selectedLoai = (String) cbLocLoaiPhong.getSelectedItem();

        for (Phong p : ds) {

            boolean matchTang = selectedTang.equals("Tất cả") ||
                                selectedTang.equals("Tầng " + p.getTang());

            boolean matchLoai = selectedLoai.equals("Tất cả") ||
                                selectedLoai.equals(p.getLoaiPhong().getTenLoaiPhong());

            if (matchTang && matchLoai) {
                model.addRow(new Object[]{
                    p.getMaPhong(),
                    p.getSoPhong(),
                    p.getLoaiPhong().getTenLoaiPhong(),
                    String.format("%,.0f VNĐ", p.getLoaiPhong().getGiaPhong()),
                    p.getTang(),
                    p.isHoatDong() ? "Hoạt động" : "Ngừng hoạt động"
                });
            }
        }
    }


    private void timPhong() {
        String kw = txtSearch.getText().trim();
        if (kw.isEmpty() || kw.equals("Tìm theo số phòng...")) {
            loadData();
            return;
        }

        model.setRowCount(0);
        List<Phong> ds = phongDAO.timPhongTheoSo(kw);

        for (Phong p : ds) {
            model.addRow(new Object[]{
                p.getMaPhong(),
                p.getSoPhong(),
                p.getLoaiPhong().getTenLoaiPhong(),
                String.format("%,.0f VNĐ", p.getLoaiPhong().getGiaPhong()),
                p.getTang(),
                p.isHoatDong() ? "Hoạt động" : "Ngừng hoạt động"
            });
        }
    }

}