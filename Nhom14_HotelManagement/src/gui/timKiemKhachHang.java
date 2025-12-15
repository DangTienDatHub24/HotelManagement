package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import DAO.QuanLyKhachHang_DAO;
import connectDB.ConnectDB;
import entity.KhachHang;

import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class timKiemKhachHang extends JPanel {

    private JTextField txtTuKhoa;
    private JRadioButton rdoSDT, rdoCCCD;
    private JButton btnTimKiem, btnLamMoi;
    private JTable tblKetQua;
    private DefaultTableModel model;
    private QuanLyKhachHang_DAO qlKhachHang_dao;

    public timKiemKhachHang() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        setBackground(new Color(245, 247, 250));

        // Kết nối DB
        ConnectDB.getInstance().connect();
        qlKhachHang_dao = new QuanLyKhachHang_DAO();

        // ----------------- Phần tìm kiếm -----------------
        JPanel pnlTimKiem = new JPanel(new GridBagLayout());
        pnlTimKiem.setBackground(Color.WHITE);
        pnlTimKiem.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Tiêu đề
        JLabel lblTitle = new JLabel("Tìm kiếm khách hàng");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(33, 150, 243));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        pnlTimKiem.add(lblTitle, gbc);

        // Từ khóa
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        pnlTimKiem.add(new JLabel("Từ khóa:"), gbc);

        txtTuKhoa = new JTextField(25);
        txtTuKhoa.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        txtTuKhoa.setPreferredSize(new Dimension(420, 48));
        txtTuKhoa.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));

        // Placeholder
        String placeholder = "Nhập số điện thoại hoặc CCCD...";
        txtTuKhoa.setText(placeholder);
        txtTuKhoa.setForeground(Color.GRAY);

        txtTuKhoa.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (txtTuKhoa.getText().equals(placeholder)) {
                    txtTuKhoa.setText("");
                    txtTuKhoa.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (txtTuKhoa.getText().isEmpty()) {
                    txtTuKhoa.setForeground(Color.GRAY);
                    txtTuKhoa.setText(placeholder);
                }
            }
        });

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        pnlTimKiem.add(txtTuKhoa, gbc);

        // Icon tìm kiếm nhỏ gọn
        txtTuKhoa.setLayout(new BorderLayout());
        ImageIcon searchIcon = new ImageIcon(getClass().getResource("/icon/timkiem.png"));
        JLabel iconSearch = new JLabel(resizeIcon(searchIcon, 24, 24));
        if (iconSearch.getIcon() == null) {
            iconSearch.setText("🔍");
            iconSearch.setFont(new Font("Segoe UI", Font.BOLD, 18));
        }
        iconSearch.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 12));
        txtTuKhoa.add(iconSearch, BorderLayout.EAST);

        // Radio buttons
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        pnlTimKiem.add(new JLabel("Tìm theo:"), gbc);

        rdoSDT = new JRadioButton("Số điện thoại", true);
        rdoCCCD = new JRadioButton("Số CCCD");
        ButtonGroup group = new ButtonGroup();
        group.add(rdoSDT);
        group.add(rdoCCCD);

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 0));
        radioPanel.setBackground(Color.WHITE);
        radioPanel.add(rdoSDT);
        radioPanel.add(rdoCCCD);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        pnlTimKiem.add(radioPanel, gbc);

        // Nút
        btnTimKiem = createStyledButton("Tìm kiếm", new Color(33, 150, 243));
        btnLamMoi = createStyledButton("Làm mới", new Color(156, 39, 176));

        gbc.gridy = 3;
        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        pnlTimKiem.add(btnTimKiem, gbc);

        gbc.gridx = 2;
        pnlTimKiem.add(btnLamMoi, gbc);

        // ----------------- Bảng kết quả -----------------
        String[] cols = {"Mã KH", "Họ tên", "SĐT", "CCCD", "Email"};
        model = new DefaultTableModel(cols, 0);
        tblKetQua = new JTable(model);
        tblKetQua.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        tblKetQua.setRowHeight(38);
        tblKetQua.setDefaultEditor(Object.class, null);
        tblKetQua.setShowGrid(true);
        tblKetQua.setGridColor(new Color(230, 230, 230));

        JTableHeader header = tblKetQua.getTableHeader();
        header.setBackground(new Color(33, 150, 243));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.setReorderingAllowed(false);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tblKetQua.getColumnCount(); i++) {
            tblKetQua.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        tblKetQua.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int row = tblKetQua.rowAtPoint(e.getPoint());
                if (row >= 0) {
                    tblKetQua.setRowSelectionInterval(row, row);
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(tblKetQua);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        // Thêm vào panel chính
        add(pnlTimKiem, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Tải dữ liệu ban đầu
        loadAllKhachHang();

        // Sự kiện
        btnTimKiem.addActionListener(e -> timKiemKhachHang());
        btnLamMoi.addActionListener(e -> loadAllKhachHang());
    }

    // Hàm resize icon
    private ImageIcon resizeIcon(ImageIcon icon, int width, int height) {
        if (icon == null || icon.getImage() == null) return null;
        Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    // Tải toàn bộ khách hàng
    private void loadAllKhachHang() {
        model.setRowCount(0);
        List<KhachHang> list = qlKhachHang_dao.getAll();
        for (KhachHang kh : list) {
            model.addRow(new Object[]{
                    kh.getMaKH(),
                    kh.getHoTen(),
                    kh.getSoDienThoai(),
                    kh.getSoCCCD(),
                    kh.getEmail()
            });
        }
        txtTuKhoa.setText("");
        txtTuKhoa.setForeground(Color.GRAY);
        txtTuKhoa.setText("Nhập số điện thoại hoặc CCCD...");
        rdoSDT.setSelected(true);
    }

    // Tìm kiếm
    private void timKiemKhachHang() {
        String tuKhoa = txtTuKhoa.getText().trim();
        String placeholder = "Nhập số điện thoại hoặc CCCD...";

        if (tuKhoa.isEmpty() || tuKhoa.equals(placeholder)) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập từ khóa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        model.setRowCount(0);

        KhachHang khachHang = null;
        if (rdoSDT.isSelected()) {
            if (!tuKhoa.matches("^0\\d{9}$")) {
                JOptionPane.showMessageDialog(this, "Số điện thoại phải có 10 chữ số và bắt đầu bằng 0!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            khachHang = qlKhachHang_dao.getKHTheoSDT(tuKhoa);
        } else {
            if (!tuKhoa.matches("^\\d{12}$")) {
                JOptionPane.showMessageDialog(this, "Số CCCD phải có đúng 12 chữ số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            khachHang = qlKhachHang_dao.getKHTheoCCCD(tuKhoa);
        }

        if (khachHang == null) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy khách hàng!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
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

    // Nút đẹp
    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setPreferredSize(new Dimension(160, 48));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(bgColor.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bgColor);
            }
        });
        return btn;
    }

    // Để test nhanh
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Quản lý khách hàng");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1100, 750);
            frame.setLocationRelativeTo(null);

            frame.add(new timKiemKhachHang());
            frame.setVisible(true);
        });
    }
}