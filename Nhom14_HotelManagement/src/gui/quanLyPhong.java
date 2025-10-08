package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

import DAO.QuanLyPhong_DAO;
import connectDB.ConnectDB;
import entity.Phong;

public class quanLyPhong extends JFrame implements ActionListener {
    private JTextField txtMaPhong, txtSoPhong, txtLoaiPhong, txtTrangThai, txtGiaPhong, txtSearch;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnTimKiem;
    private JTable table;
    private DefaultTableModel model;
    private QuanLyPhong_DAO phongDAO;

    public quanLyPhong() {
        setTitle("🏨 HỆ THỐNG QUẢN LÝ PHÒNG KHÁCH SẠN MINH TÂM");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1500, 850);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        // Kết nối DB
        ConnectDB.getInstance().connect();
        phongDAO = new QuanLyPhong_DAO();

        // ======= TIÊU ĐỀ =======
        JLabel lblTitle = new JLabel("QUẢN LÝ PHÒNG KHÁCH SẠN", JLabel.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new Color(26, 83, 92));
        lblTitle.setBorder(new EmptyBorder(20, 0, 20, 0));
        add(lblTitle, BorderLayout.NORTH);

        // ===================== PANEL CHÍNH =====================
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 25, 15));
        mainPanel.setBorder(new EmptyBorder(10, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        // ======== PANEL NHẬP THÔNG TIN PHÒNG ========
        JPanel pnlThongTin = new JPanel();
        pnlThongTin.setLayout(new BoxLayout(pnlThongTin, BoxLayout.Y_AXIS));
        pnlThongTin.setBackground(new Color(235, 250, 243));
        pnlThongTin.setBorder(BorderFactory.createTitledBorder(
            new LineBorder(new Color(69, 123, 157), 2, true),
            "Thông tin phòng",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 18),
            new Color(69, 123, 157)
        ));

        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);

        txtMaPhong = createTextField();
        txtSoPhong = createTextField();
        txtLoaiPhong = createTextField();
        txtTrangThai = createTextField();
        txtGiaPhong = createTextField();

        pnlThongTin.add(createRow("Mã phòng:", txtMaPhong, labelFont));
        pnlThongTin.add(Box.createVerticalStrut(15));
        pnlThongTin.add(createRow("Số phòng:", txtSoPhong, labelFont));
        pnlThongTin.add(Box.createVerticalStrut(15));
        pnlThongTin.add(createRow("Loại phòng:", txtLoaiPhong, labelFont));
        pnlThongTin.add(Box.createVerticalStrut(15));
        pnlThongTin.add(createRow("Trạng thái:", txtTrangThai, labelFont));
        pnlThongTin.add(Box.createVerticalStrut(15));
        pnlThongTin.add(createRow("Giá phòng:", txtGiaPhong, labelFont));

        // ===== Nút chức năng =====
        JPanel pnlButtons = new JPanel(new GridLayout(1, 4, 15, 15));
        pnlButtons.setBorder(new EmptyBorder(30, 10, 0, 10));
        pnlButtons.setBackground(new Color(235, 250, 243));

        btnThem = createButton("Thêm", new Color(76, 175, 80));
        btnSua = createButton("Sửa", new Color(33, 150, 243));
        btnXoa = createButton("Xóa", new Color(244, 67, 54));
        btnLamMoi = createButton("Làm mới", new Color(255, 193, 7));
        

        pnlButtons.add(btnThem);
        pnlButtons.add(btnSua);
        pnlButtons.add(btnXoa);
        pnlButtons.add(btnLamMoi);

        pnlThongTin.add(pnlButtons);

        // ======== PANEL DANH SÁCH PHÒNG ========
        JPanel pnlDanhSach = new JPanel(new BorderLayout(10, 10));
        pnlDanhSach.setBackground(Color.WHITE);
        pnlDanhSach.setBorder(BorderFactory.createTitledBorder(
            new LineBorder(new Color(69, 123, 157), 2, true),
            "Danh sách phòng",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 18),
            new Color(69, 123, 157)
        ));

        String[] columns = { "Mã phòng", "Số phòng", "Loại phòng", "Trạng thái", "Giá phòng", "Tầng" };
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(144, 224, 239));
        table.getTableHeader().setForeground(Color.DARK_GRAY);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(144, 224, 239), 2));
        pnlDanhSach.add(scrollPane, BorderLayout.CENTER);

        // ===== Panel tìm kiếm =====
        JPanel pnlSearch = new JPanel();
        pnlSearch.setLayout(new BoxLayout(pnlSearch, BoxLayout.X_AXIS));
        pnlSearch.setBorder(new EmptyBorder(10, 10, 10, 10));
        pnlSearch.setBackground(new Color(235, 250, 243));

        txtSearch = new JTextField();
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtSearch.setPreferredSize(new Dimension(200, 30));

        btnTimKiem = createButton("Tìm kiếm", new Color(41, 182, 246));
        pnlSearch.add(new JLabel("🔍 Tìm phòng: "));
        pnlSearch.add(Box.createHorizontalStrut(10));
        pnlSearch.add(txtSearch);
        pnlSearch.add(Box.createHorizontalStrut(10));
        pnlSearch.add(btnTimKiem);

        pnlDanhSach.add(pnlSearch, BorderLayout.SOUTH);

        mainPanel.add(pnlThongTin);
        mainPanel.add(pnlDanhSach);
        add(mainPanel, BorderLayout.CENTER);

        // ======= SỰ KIỆN =======
        btnThem.addActionListener(this);
        btnSua.addActionListener(this);
        btnXoa.addActionListener(this);
        btnLamMoi.addActionListener(this);
        btnTimKiem.addActionListener(this);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    txtMaPhong.setText(model.getValueAt(row, 0).toString());
                    txtSoPhong.setText(model.getValueAt(row, 1).toString());
                    txtLoaiPhong.setText(model.getValueAt(row, 2).toString());
                    txtTrangThai.setText(model.getValueAt(row, 3).toString());
                    txtGiaPhong.setText(model.getValueAt(row, 4).toString());
                }
            }
        });

        loadData();
    }

    private JTextField createTextField() {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txt.setMaximumSize(new Dimension(400, 30));
        txt.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(0, 150, 136), 1, true),
            new EmptyBorder(5, 8, 5, 8)
        ));
        return txt;
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setBorder(new RoundedBorder(10));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JPanel createRow(String labelText, JTextField txt, Font font) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setBackground(new Color(235, 250, 243));

        JLabel lbl = new JLabel(labelText);
        lbl.setFont(font);
        lbl.setPreferredSize(new Dimension(120, 30));

        panel.add(lbl);
        panel.add(Box.createHorizontalStrut(10));
        panel.add(txt);
        return panel;
    }

    private void loadData() {
        model.setRowCount(0);
        List<Phong> dsPhong = phongDAO.getAllPhong();
        for (Phong p : dsPhong) {
            model.addRow(new Object[] {
                p.getMaPhong(), p.getSoPhong(), p.getLoaiPhong(), p.getTrangThai(),
                p.getGiaPhong(), p.getTang()
            });
        }
    }

    private void clearForm() {
        txtMaPhong.setText("");
        txtSoPhong.setText("");
        txtLoaiPhong.setText("");
        txtTrangThai.setText("");
        txtGiaPhong.setText("");
        txtSearch.setText("");
        table.clearSelection();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == btnThem) {
            try {
                Phong p = new Phong(
                    txtMaPhong.getText(),
                    txtSoPhong.getText(),
                    txtLoaiPhong.getText(),
                    txtTrangThai.getText(),
                    Double.parseDouble(txtGiaPhong.getText()),
                    1
                );
                if (phongDAO.themPhong(p)) {
                    JOptionPane.showMessageDialog(this, "✅ Thêm phòng thành công!");
                    loadData();
                    clearForm();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Thêm thất bại!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Lỗi nhập dữ liệu!");
            }
        }
        else if (src == btnSua) {
            try {
                Phong p = new Phong(
                    txtMaPhong.getText(),
                    txtSoPhong.getText(),
                    txtLoaiPhong.getText(),
                    txtTrangThai.getText(),
                    Double.parseDouble(txtGiaPhong.getText()),
                    1
                );
                if (phongDAO.suaPhong(p)) {
                    JOptionPane.showMessageDialog(this, "✅ Cập nhật thành công!");
                    loadData();
                    clearForm();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Không tìm thấy phòng cần sửa!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Lỗi nhập dữ liệu!");
            }
        }
        else if (src == btnXoa) {
            String maPhong = txtMaPhong.getText();
            if (maPhong.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Vui lòng nhập mã phòng cần xóa!");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa?", "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (phongDAO.xoaPhong(maPhong)) {
                    JOptionPane.showMessageDialog(this, "🗑️ Xóa thành công!");
                    loadData();
                    clearForm();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Xóa thất bại!");
                }
            }
        }
        else if (src == btnLamMoi) {
            clearForm();
            loadData();
        }
        else if (src == btnTimKiem) {
            String keyword = txtSearch.getText().trim();
            if (keyword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Nhập từ khóa để tìm kiếm!");
                return;
            }
            List<Phong> ds = phongDAO.timKiemPhong(keyword);
            model.setRowCount(0);
            for (Phong p : ds) {
                model.addRow(new Object[] {
                    p.getMaPhong(), p.getSoPhong(), p.getLoaiPhong(), p.getTrangThai(),
                    p.getGiaPhong(), p.getTang()
                });
            }
            if (ds.isEmpty())
                JOptionPane.showMessageDialog(this, "🔍 Không tìm thấy phòng phù hợp!");
        }
    }

    public static void main(String[] args) {
        new quanLyPhong().setVisible(true);
    }

    // ========== CLASS NÚT BO TRÒN ==========
    static class RoundedBorder implements Border {
        private int radius;
        RoundedBorder(int radius) { this.radius = radius; }
        public Insets getBorderInsets(Component c) { return new Insets(this.radius + 1, this.radius + 1, this.radius + 2, this.radius); }
        public boolean isBorderOpaque() { return true; }
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
    }
}