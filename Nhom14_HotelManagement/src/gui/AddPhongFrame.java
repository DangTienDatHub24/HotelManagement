
package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

import DAO.LoaiPhong_DAO;
import DAO.QuanLyPhong_DAO;
import entity.LoaiPhong;
import entity.Phong;

public class AddPhongFrame extends JFrame {

    private JTextField txtSoPhong;
    private JComboBox<String> cbTang, cbLoaiPhong;

    private QuanLyPhong_DAO phongDAO = new QuanLyPhong_DAO();
    private LoaiPhong_DAO loaiDAO = new LoaiPhong_DAO();
    private quanLyPhong parent;

    private final Color PRIMARY = new Color(79, 70, 229);
    private final Color SUCCESS = new Color(16, 185, 129);
    private final Color DANGER = new Color(239, 68, 68);
    private final Color BACKGROUND = new Color(249, 250, 251);
    private final Color CARD_BG = Color.WHITE;
    private final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private final Color TEXT_SECONDARY = new Color(107, 114, 128);

    public AddPhongFrame(quanLyPhong parent) {
        this.parent = parent;

        setTitle("Thêm phòng mới");
        setSize(800, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BACKGROUND);
        setContentPane(main);

        JPanel container = new JPanel(new BorderLayout(0, 25));
        container.setBackground(CARD_BG);
        container.setBorder(new CompoundBorder(
                new EmptyBorder(25, 25, 25, 25),
                new LineBorder(new Color(229, 231, 235), 1, true)
        ));

        JLabel title = new JLabel("Thêm Phòng Mới", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(PRIMARY);

        JLabel subtitle = new JLabel("Nhập thông tin để thêm phòng", JLabel.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(TEXT_SECONDARY);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(CARD_BG);
        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);

        container.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(CARD_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(15, 0, 15, 0);

        txtSoPhong = createTextField();
        gbc.gridx = 0; gbc.gridy = 0;
        form.add(createFormField("Số phòng", txtSoPhong), gbc);

        cbTang = new JComboBox<>();
        for (int i = 1; i <= 10; i++) cbTang.addItem("Tầng " + i);
        gbc.gridy = 1;
        form.add(createFormField("Tầng", cbTang), gbc);

        cbLoaiPhong = createComboBox();
        loaiDAO.getAllLoaiPhong().forEach(lp -> cbLoaiPhong.addItem(lp.getTenLoaiPhong()));
        gbc.gridy = 2;
        form.add(createFormField("Loại phòng", cbLoaiPhong), gbc);

        container.add(form, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnPanel.setBackground(CARD_BG);

        JButton btnAdd = createButton("Thêm phòng", SUCCESS);
        JButton btnCancel = createButton("Hủy", DANGER);

        btnPanel.add(btnAdd);
        btnPanel.add(btnCancel);

        btnAdd.addActionListener(e -> themPhong());
        btnCancel.addActionListener(e -> dispose());

        container.add(btnPanel, BorderLayout.SOUTH);

        main.add(container, BorderLayout.CENTER);
    }

    private JPanel createFormField(String label, JComponent input) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setPreferredSize(new Dimension(480, 85));
        panel.setBackground(CARD_BG);

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lbl.setForeground(TEXT_PRIMARY);

        panel.add(lbl, BorderLayout.NORTH);
        panel.add(input, BorderLayout.CENTER);

        return panel;
    }

    private JTextField createTextField() {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txt.setPreferredSize(new Dimension(480, 45));
        txt.setBackground(BACKGROUND);
        txt.setBorder(new CompoundBorder(
                new LineBorder(new Color(209, 213, 219), 1, true),
                new EmptyBorder(10, 15, 10, 15)
        ));
        return txt;
    }

    private JComboBox<String> createComboBox() {
        JComboBox<String> cb = new JComboBox<>();
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        cb.setPreferredSize(new Dimension(480, 45));
        cb.setBackground(BACKGROUND);
        cb.setBorder(new EmptyBorder(5, 5, 5, 5));
        return cb;
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setPreferredSize(new Dimension(180, 45));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void themPhong() {
        try {
            String soPhong = txtSoPhong.getText().trim();
            if (soPhong.isEmpty()) {
                show("⚠️ Vui lòng nhập số phòng!", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (phongDAO.isSoPhongTonTai(soPhong)) {
                show("⚠️ Số phòng đã tồn tại!", JOptionPane.WARNING_MESSAGE);
                txtSoPhong.requestFocus();
                return;
            }

            String tangStr = cbTang.getSelectedItem().toString();
            int tang = Integer.parseInt(tangStr.replace("Tầng ", ""));

            String tenLoai = (String) cbLoaiPhong.getSelectedItem();
            String maLoai = loaiDAO.getMaLoaiPhongTheoTen(tenLoai);

            String maPhong = phongDAO.taoMaPhong();

            Phong p = new Phong(
                    maPhong,
                    soPhong,
                    new LoaiPhong(maLoai, tenLoai, null, 0),
                    tang,
                    true
            );

            if (phongDAO.themPhong(p)) {
                show("✅ Thêm phòng thành công!", JOptionPane.INFORMATION_MESSAGE);
                parent.loadData();
                dispose();
            } else {
                show("❌ Không thể thêm phòng!", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            show("⚠️ Lỗi dữ liệu!", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void show(String msg, int type) {
        JOptionPane.showMessageDialog(this, msg, "Thông báo", type);
    }
}
