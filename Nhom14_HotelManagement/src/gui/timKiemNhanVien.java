package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import DAO.QuanLyNhanVien_DAO;
import connectDB.ConnectDB;
import entity.ChucVu;
import entity.NhanVien;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class timKiemNhanVien extends JPanel {

    private JTextField txtTuKhoa;
    private JRadioButton rdoMaNV, rdoSDT, rdoCCCD, rdoTen;
    private JButton btnTimKiem, btnLamMoi;
    private JTable tblKetQua;
    private DefaultTableModel model;
    private QuanLyNhanVien_DAO qlNhanVien_dao;

    public timKiemNhanVien() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        setBackground(new Color(245, 247, 250));

        // Kết nối DB
        ConnectDB.getInstance().connect();
        qlNhanVien_dao = new QuanLyNhanVien_DAO();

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
        JLabel lblTitle = new JLabel("Tìm kiếm nhân viên");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(33, 150, 243));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 5;
        gbc.anchor = GridBagConstraints.CENTER;
        pnlTimKiem.add(lblTitle, gbc);

        // Từ khóa
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        pnlTimKiem.add(new JLabel("Từ khóa:"), gbc);

        txtTuKhoa = new JTextField(25);
        txtTuKhoa.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        txtTuKhoa.setPreferredSize(new Dimension(420, 48));
        txtTuKhoa.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));

        // Placeholder
        String placeholder = "Nhập mã NV, tên, SĐT hoặc CCCD...";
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
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        pnlTimKiem.add(txtTuKhoa, gbc);

        // Icon tìm kiếm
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

        rdoMaNV = new JRadioButton("Mã nhân viên", true);
        rdoSDT = new JRadioButton("Số điện thoại");
        rdoCCCD = new JRadioButton("Số CCCD");
        rdoTen = new JRadioButton("Tên (tương đối)");

        ButtonGroup group = new ButtonGroup();
        group.add(rdoMaNV);
        group.add(rdoSDT);
        group.add(rdoCCCD);
        group.add(rdoTen);

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        radioPanel.setBackground(Color.WHITE);
        radioPanel.add(rdoMaNV);
        radioPanel.add(rdoSDT);
        radioPanel.add(rdoCCCD);
        radioPanel.add(rdoTen);
        gbc.gridx = 1;
        gbc.gridwidth = 3;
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
        String[] cols = {"Mã NV", "Họ tên", "Ngày sinh", "Giới tính", "SĐT", "CCCD", "Chức vụ", "Tên đăng nhập", "Trạng thái"};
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

        add(pnlTimKiem, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Tải dữ liệu ban đầu
        loadAllNhanVien();

        // Sự kiện
        btnTimKiem.addActionListener(e -> timKiemNhanVien());
        btnLamMoi.addActionListener(e -> loadAllNhanVien());
    }

    private ImageIcon resizeIcon(ImageIcon icon, int width, int height) {
        if (icon == null || icon.getImage() == null) return null;
        Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    private void loadAllNhanVien() {
        model.setRowCount(0);
        List<NhanVien> list = qlNhanVien_dao.getallNhanVien(true); // Chỉ lấy nhân viên đang hoạt động
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (NhanVien nv : list) {
            model.addRow(new Object[]{
                    nv.getMaNV(),
                    nv.getHoTen(),
                    nv.getNgaySinh().format(formatter),
                    nv.getGioiTinh(),
                    nv.getSoDienThoai(),
                    nv.getSoCCCD(),
                    nv.getChucVu().getTenChucVu(),
                    nv.getTenDangNhap(),
                    nv.isTrangThai() ? "Đang làm" : "Đã nghỉ"
            });
        }

        txtTuKhoa.setText("");
        txtTuKhoa.setForeground(Color.GRAY);
        txtTuKhoa.setText("Nhập mã NV, tên, SĐT hoặc CCCD...");
        rdoMaNV.setSelected(true);
    }

    private void timKiemNhanVien() {
        String tuKhoa = txtTuKhoa.getText().trim();
        String placeholder = "Nhập mã NV, tên, SĐT hoặc CCCD...";

        if (tuKhoa.isEmpty() || tuKhoa.equals(placeholder)) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập từ khóa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        model.setRowCount(0);
        List<NhanVien> ketQua = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        if (rdoMaNV.isSelected()) {
            NhanVien nv = qlNhanVien_dao.getNVTheoMa(tuKhoa);
            if (nv != null) ketQua = List.of(nv);
        } else if (rdoSDT.isSelected()) {
            // Bạn chưa có phương thức getNhanVienTheoSDT trong DAO → tạm dùng getall rồi lọc
            ketQua = qlNhanVien_dao.getallNhanVien(true).stream()
                    .filter(nv -> nv.getSoDienThoai().equals(tuKhoa))
                    .toList();
        } else if (rdoCCCD.isSelected()) {
            // Tương tự, chưa có phương thức getNhanVienTheoCCCD → lọc thủ công
            ketQua = qlNhanVien_dao.getallNhanVien(true).stream()
                    .filter(nv -> nv.getSoCCCD().equals(tuKhoa))
                    .toList();
        } else if (rdoTen.isSelected()) {
            // Tìm tương đối theo tên
            ketQua = qlNhanVien_dao.getallNhanVien(true).stream()
                    .filter(nv -> nv.getHoTen().toLowerCase().contains(tuKhoa.toLowerCase()))
                    .toList();
        }

        if (ketQua == null || ketQua.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên nào!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        for (NhanVien nv : ketQua) {
            model.addRow(new Object[]{
                    nv.getMaNV(),
                    nv.getHoTen(),
                    nv.getNgaySinh().format(formatter),
                    nv.getGioiTinh(),
                    nv.getSoDienThoai(),
                    nv.getSoCCCD(),
                    nv.getChucVu().getTenChucVu(),
                    nv.getTenDangNhap(),
                    nv.isTrangThai() ? "Đang làm" : "Đã nghỉ"
            });
        }
    }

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
            JFrame frame = new JFrame("Quản lý nhân viên");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 750);
            frame.setLocationRelativeTo(null);
            frame.add(new timKiemNhanVien());
            frame.setVisible(true);
        });
    }
}