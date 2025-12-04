package gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

import DAO.LoaiPhong_DAO;
import DAO.QuanLyPhong_DAO;
import entity.LoaiPhong;
import entity.Phong;

public class RoomDetailFrame extends JFrame {

    private JTextField txtMaPhong, txtSoPhong;
    private JComboBox<String> cbLoaiPhong, cbTrangThai, cbTang;
    private JLabel lblGiaPhong;

    private QuanLyPhong_DAO phongDAO = new QuanLyPhong_DAO();
    private LoaiPhong_DAO loaiDAO = new LoaiPhong_DAO();
    private quanLyPhong parent;
    private Phong phong;

    private final Color PRIMARY = new Color(79, 70, 229);
    private final Color SUCCESS = new Color(16, 185, 129);
    private final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private final Color TEXT_SECONDARY = new Color(107, 114, 128);

    public RoomDetailFrame(quanLyPhong parent, String maPhong) {
        this.parent = parent;
        this.phong = phongDAO.getPhongTheoMa(maPhong);

        setTitle("Chi tiết phòng");
        setSize(800, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(249, 250, 251));
        setContentPane(main);

        JPanel container = new JPanel(new BorderLayout(0, 25));
        container.setBackground(Color.WHITE);
        container.setBorder(new CompoundBorder(
                new EmptyBorder(25, 25, 25, 25),
                new LineBorder(new Color(229, 231, 235), 1, true)
        ));

        container.add(createHeaderPanel(), BorderLayout.NORTH);
        container.add(createInfoCard(), BorderLayout.CENTER);
        container.add(createButtonPanel(), BorderLayout.SOUTH);

        main.add(container, BorderLayout.CENTER);

        fillForm();
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(0, 0, 20, 0));

        JLabel title = new JLabel("Thông Tin Phòng", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(PRIMARY);

        JLabel subtitle = new JLabel("Xem và chỉnh sửa chi tiết phòng", JLabel.CENTER);
        subtitle.setForeground(TEXT_SECONDARY);

        panel.add(title, BorderLayout.CENTER);
        panel.add(subtitle, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createInfoCard() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(249, 250, 251));
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(229, 231, 235), 1, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(new Color(249, 250, 251));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 0, 12, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtMaPhong = createTextField();
        txtMaPhong.setEditable(false);
        addField(form, gbc, 0, "Mã phòng", txtMaPhong);

        txtSoPhong = createTextField();
        addField(form, gbc, 1, "Số phòng", txtSoPhong);

        cbTang = new JComboBox<>();
        for (int i = 1; i <= 10; i++) cbTang.addItem("Tầng " + i);
        addField(form, gbc, 2, "Tầng", cbTang);

        cbLoaiPhong = new JComboBox<>();
        loaiDAO.getAllLoaiPhong().forEach(lp -> cbLoaiPhong.addItem(lp.getTenLoaiPhong()));
        cbLoaiPhong.addActionListener(e -> updatePrice());
        addField(form, gbc, 3, "Loại phòng", cbLoaiPhong);

        lblGiaPhong = new JLabel("0 VNĐ");
        lblGiaPhong.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblGiaPhong.setForeground(SUCCESS);
        addField(form, gbc, 4, "Giá phòng", lblGiaPhong);

        cbTrangThai = new JComboBox<>();
        cbTrangThai.addItem("Hoạt động");
        cbTrangThai.addItem("Ngừng hoạt động");
        addField(form, gbc, 5, "Trạng thái", cbTrangThai);

        card.add(form, BorderLayout.CENTER);
        return card;
    }

    private void addField(JPanel form, GridBagConstraints gbc, int row, String title, JComponent input) {
        gbc.gridx = 0;
        gbc.gridy = row;

        JPanel panel = new JPanel(new BorderLayout(0, 5));
        panel.setBackground(new Color(249, 250, 251));

        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lbl.setForeground(TEXT_PRIMARY);

        panel.add(lbl, BorderLayout.NORTH);
        panel.add(input, BorderLayout.CENTER);

        form.add(panel, gbc);
    }

    private JTextField createTextField() {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txt.setPreferredSize(new Dimension(480, 45));
        txt.setBorder(new CompoundBorder(
                new LineBorder(new Color(209, 213, 219), 1, true),
                new EmptyBorder(10, 15, 10, 15)
        ));
        return txt;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panel.setBackground(Color.WHITE);

        JButton btnSave = createButton("Lưu thay đổi", SUCCESS);
        JButton btnClose = createButton("Đóng", new Color(156, 163, 175));

        btnSave.addActionListener(e -> capNhat());
        btnClose.addActionListener(e -> dispose());

        panel.add(btnSave);
        panel.add(btnClose);

        return panel;
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(160, 45));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void fillForm() {
        txtMaPhong.setText(phong.getMaPhong());
        txtSoPhong.setText(phong.getSoPhong());
        cbTang.setSelectedItem("Tầng " + phong.getTang());
        cbLoaiPhong.setSelectedItem(phong.getLoaiPhong().getTenLoaiPhong());
        cbTrangThai.setSelectedItem(phong.isHoatDong() ? "Hoạt động" : "Ngừng hoạt động");
        updatePrice();
    }

    private void updatePrice() {
        String tenLoai = (String) cbLoaiPhong.getSelectedItem();
        if (tenLoai == null) return;

        String maLoai = loaiDAO.getMaLoaiPhongTheoTen(tenLoai);
        LoaiPhong lp = loaiDAO.getLoaiPhongTheoMa(maLoai);

        if (lp != null) {
            lblGiaPhong.setText(String.format("%,.0f VNĐ", lp.getGiaPhong()));
        }
    }

    private void capNhat() {
        try {
            String maPhong = txtMaPhong.getText();
            String soPhong = txtSoPhong.getText().trim();

            if (soPhong.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠ Vui lòng nhập số phòng!");
                return;
            }

            String tangStr = cbTang.getSelectedItem().toString();
            int tang = Integer.parseInt(tangStr.replace("Tầng ", ""));

            String tenLoai = cbLoaiPhong.getSelectedItem().toString();
            String maLoai = loaiDAO.getMaLoaiPhongTheoTen(tenLoai);
            boolean trangThai = cbTrangThai.getSelectedItem().equals("Hoạt động");

            if (!soPhong.equals(phong.getSoPhong())) {
                if (phongDAO.isSoPhongTonTai(soPhong)) {
                    JOptionPane.showMessageDialog(this,
                            "⚠ Số phòng đã tồn tại!",
                            "Lỗi",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            Phong p = new Phong(
                    maPhong,
                    soPhong,
                    new LoaiPhong(maLoai, tenLoai, null, 0),
                    tang,
                    trangThai
            );

            if (phongDAO.suaPhong(p)) {
                JOptionPane.showMessageDialog(this, "✔ Cập nhật thành công!");
                parent.loadData();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Không thể cập nhật!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "⚠ Lỗi dữ liệu!");
            e.printStackTrace();
        }
    }
}
