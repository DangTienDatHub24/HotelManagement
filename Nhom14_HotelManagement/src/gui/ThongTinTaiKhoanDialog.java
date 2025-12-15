package gui;

import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;

public class ThongTinTaiKhoanDialog extends JDialog {

    public ThongTinTaiKhoanDialog(
            JFrame parent,
            String tenNV,
            String chucVu,
            String maNV,
            LocalDate ngaySinh,
            String gioiTinh,
            String soDienThoai,
            String soCCCD,
            String tenDangNhap,
            String diaChi,
            String queQuan,
            ImageIcon avatarIcon) {

        super(parent, "Thông tin tài khoản", true);
        setSize(650, 800);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        mainPanel.setBackground(Color.WHITE);

        // HEADER
        JPanel headerPanel = new JPanel(new BorderLayout(20, 0));
        headerPanel.setBackground(Color.WHITE);

        JLabel avatarLabel = new JLabel();
        avatarLabel.setIcon(resizeAvatar(avatarIcon, 150));

        JLabel lblTen = new JLabel(tenNV);
        lblTen.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTen.setForeground(new Color(33, 150, 243));

        JLabel lblChucVu = new JLabel(chucVu);
        lblChucVu.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblChucVu.setForeground(Color.GRAY);

        JPanel panelName = new JPanel(new GridLayout(2, 1, 0, 8));
        panelName.setBackground(Color.WHITE);
        panelName.add(lblTen);
        panelName.add(lblChucVu);

        headerPanel.add(avatarLabel, BorderLayout.WEST);
        headerPanel.add(panelName, BorderLayout.CENTER);

        // INFO PANEL – GỌN HƠN 50%
        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 5, 10, 5);

        int row = 0;
        addRow(infoPanel, gbc, row++, "Mã nhân viên:", maNV);
        addRow(infoPanel, gbc, row++, "Ngày sinh:", ngaySinh != null ? ngaySinh.toString() : "");
        addRow(infoPanel, gbc, row++, "Giới tính:", gioiTinh);
        addRow(infoPanel, gbc, row++, "Số điện thoại:", soDienThoai);
        addRow(infoPanel, gbc, row++, "CCCD:", soCCCD);
        addRow(infoPanel, gbc, row++, "Tên đăng nhập:", tenDangNhap);
        addRow(infoPanel, gbc, row++, "Địa chỉ:", diaChi);
        addRow(infoPanel, gbc, row++, "Quê quán:", queQuan);

        // BUTTON
        JButton btnOK = new JButton("Đóng");
        btnOK.setPreferredSize(new Dimension(130, 45));
        btnOK.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnOK.setBackground(new Color(33, 150, 243));
        btnOK.setForeground(Color.WHITE);
        btnOK.addActionListener(e -> dispose());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(Color.WHITE);
        bottom.add(btnOK);

        // ADD PANELS
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(infoPanel, BorderLayout.CENTER);
        mainPanel.add(bottom, BorderLayout.SOUTH);

        add(mainPanel);
    }

    // Avatar resize
    private Icon resizeAvatar(ImageIcon icon, int size) {
        if (icon == null || icon.getImage() == null)
            return new ImageIcon();
        return new ImageIcon(icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH));
    }

    // Gọn – 1 dòng = 2 cột
    private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, String value) {

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lbl.setForeground(new Color(70, 70, 70));
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.BOLD, 15));
        val.setForeground(Color.BLACK);
        panel.add(val, gbc);
    }
}
