package gui;

import DAO.PhieuDatPhong_DAO;
import entity.PhieuDatPhong;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class timKiemPhieuDatPhong extends JPanel implements ActionListener {
    private JTextField txtTimKiem;
    private JButton btnTimKiem, btnLamMoi;
    private JPanel pnlCards;
    private PhieuDatPhong_DAO dao;
    private List<PhieuDatPhong> currentList;
    private String maPhieuDangXem;

    private JButton btnXemChiTiet;
    private JButton btnNhanPhong;
    private JButton btnThemDichVu;
    private JButton btnHuy;

    public timKiemPhieuDatPhong() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 245, 250));

        dao = new PhieuDatPhong_DAO();

        // Header Panel
        JPanel pnlHeader = createHeaderPanel();
        add(pnlHeader, BorderLayout.NORTH);

        // Main Content - Scrollable Cards
        pnlCards = new JPanel();
        pnlCards.setLayout(new BoxLayout(pnlCards, BoxLayout.Y_AXIS));
        pnlCards.setBackground(new Color(245, 245, 250));
        pnlCards.setBorder(new EmptyBorder(20, 20, 20, 20));

        JScrollPane scrollPane = new JScrollPane(pnlCards);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);

        loadData();
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout(0, 15));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        // Title with gradient background
        JPanel titlePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gp = new GradientPaint(0, 0, new Color(41, 128, 185),
                        getWidth(), 0, new Color(109, 213, 250));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        titlePanel.setPreferredSize(new Dimension(0, 80));
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setOpaque(false);

        JLabel lblTitle = new JLabel("QUẢN LÝ PHIẾU ĐẶT PHÒNG", JLabel.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(Color.WHITE);
        titlePanel.add(lblTitle, BorderLayout.CENTER);

        headerPanel.add(titlePanel, BorderLayout.NORTH);

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        searchPanel.setBackground(Color.WHITE);

        txtTimKiem = new JTextField(35);
        txtTimKiem.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtTimKiem.setPreferredSize(new Dimension(350, 40));
        txtTimKiem.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(8, 15, 8, 15)));
        txtTimKiem.putClientProperty("JTextField.placeholderText", "Nhập mã phiếu, CCCD, SĐT hoặc tên khách hàng...");

        btnTimKiem = createModernButton("Tìm kiếm", new Color(52, 152, 219), new Color(41, 128, 185));
        btnLamMoi = createModernButton("Làm mới", new Color(46, 204, 113), new Color(39, 174, 96));

        searchPanel.add(txtTimKiem);
        searchPanel.add(btnTimKiem);
        searchPanel.add(btnLamMoi);

        headerPanel.add(searchPanel, BorderLayout.CENTER);

        return headerPanel;
    }

    private JButton createModernButton(String text, Color bgColor, Color hoverColor) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(130, 40));
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(8, 20, 8, 20));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });

        button.addActionListener(this);
        return button;
    }

    public void loadData() {
        pnlCards.removeAll();
        currentList = dao.getAllPhieuDatPhong();
        if (maPhieuDangXem != null) currentList.removeIf(p -> !maPhieuDangXem.equals(p.getMaDatPhong()));

        if (currentList.isEmpty()) {
            JLabel lblEmpty = new JLabel("Không có phiếu đặt phòng nào", JLabel.CENTER);
            lblEmpty.setFont(new Font("Segoe UI", Font.ITALIC, 16));
            lblEmpty.setForeground(new Color(150, 150, 150));
            pnlCards.add(lblEmpty);
        } else {
            for (PhieuDatPhong phieu : currentList) {
                pnlCards.add(createPhieuCard(phieu));
                pnlCards.add(Box.createRigidArea(new Dimension(0, 15)));
            }
        }

        pnlCards.revalidate();
        pnlCards.repaint();
    }

    public void hienThiPhieu(String maPhieu) {
        maPhieuDangXem = maPhieu;
        Component header = ((BorderLayout)getLayout()).getLayoutComponent(BorderLayout.NORTH);
        if (header != null) header.setVisible(false);
        loadData();
    }

    private JPanel createPhieuCard(PhieuDatPhong phieu) {
        JPanel card = new JPanel(new BorderLayout(15, 15));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(20, 25, 20, 25)));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 280));

        // Add shadow effect
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(52, 152, 219), 2, true),
                        new EmptyBorder(20, 25, 20, 25)));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(220, 220, 220), 1, true),
                        new EmptyBorder(20, 25, 20, 25)));
            }
        });

        // Left Panel - Main Info
        JPanel leftPanel = new JPanel(new GridLayout(5, 1, 5, 8));
        leftPanel.setOpaque(false);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        leftPanel.add(createInfoRow("Mã phiếu:", phieu.getMaDatPhong(), true));
        leftPanel.add(createInfoRow("Ngày lập:", phieu.getNgayXuatPhieu().format(dtf), false));
        leftPanel.add(createInfoRow("Khách hàng:", phieu.getKhachHang().getHoTen(), false));
        leftPanel.add(createInfoRow("Số điện thoại:", phieu.getKhachHang().getSoDienThoai(), false));
        leftPanel.add(createInfoRow("Tiền cọc:", String.format("%,.0f VNĐ%s", phieu.getTienCoc(), phieu.isDaHoanCoc()?" (đã hoàn)":""), false));

        // Center Panel - Details
        JPanel centerPanel = new JPanel(new GridLayout(4, 1, 5, 8));
        centerPanel.setOpaque(false);

        centerPanel.add(createInfoRow("CCCD:", phieu.getKhachHang().getSoCCCD(), false));
        centerPanel.add(createInfoRow("Nhân viên:", phieu.getNhanVien().getHoTen(), false));

        // Room list
        List<String> dsPhong = dao.getDanhSachPhongDat(phieu.getMaDatPhong());
        String phongStr = String.join(", ", dsPhong);
        centerPanel.add(createInfoRow("Phòng:", phongStr, false));
        centerPanel.add(Box.createVerticalBox()); // Empty space

        // Right Panel - Status & Actions
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setOpaque(false);
        rightPanel.setPreferredSize(new Dimension(420, 0));

        // Status Badge - Hiển thị trạng thái động từ database
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        statusPanel.setOpaque(false);

        String trangThai = (phieu.getTrangThai() != null && phieu.getTrangThai().getTenTrangThai() != null)
                ? phieu.getTrangThai().getTenTrangThai()
                : "Chờ xử lý";
        Color statusColor = new Color(241, 196, 15); // Vàng - mặc định

        // Xác định màu dựa trên trạng thái
        if (trangThai.toLowerCase().contains("thanh toán")) {
            statusColor = new Color(46, 204, 113); // Xanh lá
        } else if (trangThai.toLowerCase().contains("hủy")) {
            statusColor = new Color(231, 76, 60); // Đỏ
        } else if (trangThai.toLowerCase().contains("chờ")) {
            statusColor = new Color(241, 196, 15); // Vàng
        }

        JLabel lblStatus = new JLabel(trangThai);
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblStatus.setForeground(Color.WHITE);
        lblStatus.setOpaque(true);
        lblStatus.setBackground(statusColor);
        lblStatus.setBorder(new EmptyBorder(10, 20, 10, 20));
        lblStatus.setHorizontalAlignment(JLabel.CENTER);
        lblStatus.setPreferredSize(new Dimension(160, 40));
        statusPanel.add(lblStatus);

        // Action Buttons Panel - 2 hàng x 2 cột
        JPanel actionPanel = new JPanel();
        actionPanel.setOpaque(false);
        actionPanel.setLayout(new GridLayout(3, 2, 5, 8));

        btnXemChiTiet = createActionButton("Xem chi tiết", new Color(52, 152, 219));
        btnNhanPhong = createActionButton("Nhận phòng", new Color(46, 204, 113));
        btnThemDichVu = createActionButton("Thêm dịch vụ", new Color(155, 89, 182));
        btnHuy = createActionButton("Hủy phiếu", new Color(231, 76, 60));
        JButton btnHoaDon = createActionButton("Hóa đơn / Trả phòng", new Color(230, 126, 34));

        String maTrangThai = phieu.getTrangThai() == null ? "" : phieu.getTrangThai().getMaTrangThai();
        btnNhanPhong.setEnabled("TTP001".equals(maTrangThai));
        btnHuy.setEnabled("TTP001".equals(maTrangThai));
        btnThemDichVu.setEnabled("TTP001".equals(maTrangThai) || "TTP002".equals(maTrangThai));
        btnHoaDon.setEnabled("TTP002".equals(maTrangThai) || "TTP004".equals(maTrangThai));
        btnHoaDon.addActionListener(e -> {
            try {
                for (entity.ThongTinHoaDon tt : new DAO.HoaDon_DAO().timHoaDon(phieu.getMaDatPhong(), "")) {
                    if (phieu.getMaDatPhong().equals(tt.getHoaDon().getPhieuDatPhong().getMaDatPhong())) {
                        new HoaDonDialog(SwingUtilities.getWindowAncestor(this), tt.getHoaDon().getMaHoaDon()).setVisible(true);
                        loadData(); return;
                    }
                }
                JOptionPane.showMessageDialog(this, "Phiếu chưa có hóa đơn.");
            } catch (IllegalStateException ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
        });

        btnXemChiTiet.setPreferredSize(new Dimension(100, 45));
        btnNhanPhong.setPreferredSize(new Dimension(100, 44));
        btnThemDichVu.setPreferredSize(new Dimension(100, 45));
        btnHuy.setPreferredSize(new Dimension(100, 45));

        btnXemChiTiet.addActionListener(e -> xemChiTiet(phieu));
        
        
        btnNhanPhong.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(this,
                    "Xác nhận khách hàng đã nhận phòng cho phiếu " + phieu.getMaDatPhong() + "?",
                    "Xác nhận nhận phòng",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (result == JOptionPane.YES_OPTION) {
            	if(dao.nhanPhong(phieu.getMaDatPhong())) {
                    JOptionPane.showMessageDialog(this,
                            "Nhận phòng thành công!",
                            "Thành công",
                            JOptionPane.INFORMATION_MESSAGE);
                    loadData();
				} else {
					JOptionPane.showMessageDialog(this, dao.getThongBaoLoi(), "Không thể nhận phòng", JOptionPane.WARNING_MESSAGE);
            	}
            }
        });
        btnThemDichVu.addActionListener(e -> {
            new DatDichVuDialog(SwingUtilities.getWindowAncestor(this), phieu.getMaDatPhong()).setVisible(true);
            loadData();
        });
        btnHuy.addActionListener(e ->{
            int result = JOptionPane.showConfirmDialog(this,
                    "Hủy phiếu " + phieu.getMaDatPhong() + "?" + (phieu.getTienCoc()>0?String.format("\nXác nhận đã hoàn lại %,.0f VNĐ tiền cọc cho khách.",phieu.getTienCoc()):""),
                    "Xác nhận hủy phiếu",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (result == JOptionPane.YES_OPTION) {
                if(dao.huyPhieuDatPhong(phieu.getMaDatPhong(),true)) {
                    JOptionPane.showMessageDialog(this,
                            "Hủy phòng thành công!",
                            "Thành công",
                            JOptionPane.INFORMATION_MESSAGE);
                    loadData();
				} else {
					JOptionPane.showMessageDialog(this, dao.getThongBaoLoi(), "Không thể hủy phiếu", JOptionPane.WARNING_MESSAGE);
            	}
            }
        });

        actionPanel.add(btnXemChiTiet);
        actionPanel.add(btnNhanPhong);
        actionPanel.add(btnThemDichVu);
        actionPanel.add(btnHuy);
        actionPanel.add(btnHoaDon);

        // Layout: Status bên trái, Actions bên phải
        JPanel combinedPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        combinedPanel.setOpaque(false);
        combinedPanel.add(statusPanel);
        combinedPanel.add(actionPanel);

        rightPanel.add(combinedPanel, BorderLayout.CENTER); 
        card.add(leftPanel, BorderLayout.WEST);
        card.add(centerPanel, BorderLayout.CENTER);
        card.add(rightPanel, BorderLayout.EAST);

        return card;
    }

    private JPanel createInfoRow(String label, String value, boolean bold) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panel.setOpaque(false);

        JLabel lblLabel = new JLabel(label);
        lblLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblLabel.setForeground(new Color(80, 80, 80));
        lblLabel.setPreferredSize(new Dimension(130, 25));

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Segoe UI", bold ? Font.BOLD : Font.PLAIN, 13));
        lblValue.setForeground(bold ? new Color(41, 128, 185) : new Color(50, 50, 50));

        panel.add(lblLabel);
        panel.add(lblValue);

        return panel;
    }

    private JButton createActionButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 11));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(95, 40));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        Color hoverColor = bgColor.darker();
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }
    private void xemChiTiet(PhieuDatPhong phieu) {
        JDialog dialog = taoDialogChiTiet(phieu);
        dialog.setVisible(true);
        dialog.dispose();
    }

    public JDialog taoDialogChiTiet(PhieuDatPhong phieu) {
        // Tạo dialog chi tiết
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Chi tiết phiếu đặt phòng", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setSize(900, 700);
        dialog.setLocationRelativeTo(this);

        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBorder(new EmptyBorder(20, 20, 20, 20));
        content.setBackground(Color.WHITE);

        // Title
        JLabel title = new JLabel("Chi tiết phiếu: " + phieu.getMaDatPhong(), JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(41, 128, 185));
        title.setBorder(new EmptyBorder(0, 0, 15, 0));
        content.add(title, BorderLayout.NORTH);

        // Main content panel with scroll
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);

        // Thông tin phiếu đặt (gộp cả danh sách phòng)
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(0, 2, 15, 10));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(41, 128, 185), 2),
                "Thông tin phiếu đặt",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 16),
                new Color(41, 128, 185)));

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        addDetailRow(infoPanel, "Mã phiếu:", phieu.getMaDatPhong());
        addDetailRow(infoPanel, "Ngày lập:", phieu.getNgayXuatPhieu().format(dtf));
        addDetailRow(infoPanel, "Khách hàng:", phieu.getKhachHang().getHoTen());
        addDetailRow(infoPanel, "CCCD:", phieu.getKhachHang().getSoCCCD());
        addDetailRow(infoPanel, "Số điện thoại:", phieu.getKhachHang().getSoDienThoai());
        addDetailRow(infoPanel, "Nhân viên:", phieu.getNhanVien().getHoTen());
        addDetailRow(infoPanel, "Trạng thái:",
                phieu.getTrangThai() != null ? phieu.getTrangThai().getTenTrangThai() : "Chưa xác định");
        
        // Danh sách phòng (gộp vào thông tin phiếu)
        List<String> dsPhong = dao.getDanhSachPhongDat(phieu.getMaDatPhong());
        String phongStr = String.join(", ", dsPhong);
        addDetailRow(infoPanel, "Danh sách phòng:", phongStr);

        if (phieu.getGhiChu() != null && !phieu.getGhiChu().isEmpty()) {
            addDetailRow(infoPanel, "Ghi chú:", phieu.getGhiChu());
        }

        mainPanel.add(infoPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Thông tin dịch vụ
        JPanel servicePanel = new JPanel(new BorderLayout(10, 10));
        servicePanel.setBackground(Color.WHITE);
        servicePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(41, 128, 185), 2),
                "Danh sách dịch vụ",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 16),
                new Color(41, 128, 185)));

        // Tạo bảng dịch vụ với các cột mới
        String[] columnNames = { "Tên dịch vụ", "Loại dịch vụ", "Số lượng", "Đơn vị tính", "Giá", "Thời gian đặt" };
        String[][] data = getDichVuData(phieu.getMaDatPhong());

        JTable serviceTable = new JTable(data, columnNames);
        serviceTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        serviceTable.setRowHeight(30);
        serviceTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        serviceTable.getTableHeader().setBackground(new Color(41, 128, 185));
        serviceTable.getTableHeader().setForeground(Color.WHITE);
        serviceTable.setEnabled(false);

        JScrollPane serviceScroll = new JScrollPane(serviceTable);
        serviceScroll.setPreferredSize(new Dimension(0, 150));
        servicePanel.add(serviceScroll, BorderLayout.CENTER);

        if (data.length == 0) {
            JLabel lblNoService = new JLabel("Chưa có dịch vụ nào", JLabel.CENTER);
            lblNoService.setFont(new Font("Segoe UI", Font.ITALIC, 14));
            lblNoService.setForeground(new Color(150, 150, 150));
            servicePanel.add(lblNoService, BorderLayout.CENTER);
        }

        mainPanel.add(servicePanel);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        content.add(scrollPane, BorderLayout.CENTER);

        // Button panel
        JButton btnClose = new JButton("Đóng");
        btnClose.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnClose.setPreferredSize(new Dimension(120, 40));
        btnClose.setBackground(new Color(231, 76, 60));
        btnClose.setForeground(Color.WHITE);
        btnClose.setFocusPainted(false);
        btnClose.setBorderPainted(false);
        btnClose.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnClose.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(btnClose);
        content.add(btnPanel, BorderLayout.SOUTH);

        dialog.add(content);
        return dialog;
    }

    private void addDetailRow(JPanel panel, String label, String value) {
        JLabel lblLabel = new JLabel(label);
        lblLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblLabel.setForeground(new Color(80, 80, 80));

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblValue.setForeground(new Color(50, 50, 50));

        panel.add(lblLabel);
        panel.add(lblValue);
    }

    private String[][] getDichVuData(String maDatPhong) {
        java.util.List<String[]> dataList = new java.util.ArrayList<>();

        try {
            java.sql.Connection con = connectDB.ConnectDB.getConnection();
            String sql = "SELECT dv.tenDV,ldv.tenLoaiDV,ct.soLuong,dvt.tenDVT,ct.gia,ct.ngayDat FROM ("
                    + "SELECT maDV,soLuong,gia,ngayDat FROM ChiTietPhieuDatDichVu WHERE maDatPhong=? "
                    + "AND NOT EXISTS(SELECT 1 FROM HoaDon WHERE maDatPhong=?) UNION ALL "
                    + "SELECT c.maDV,c.soLuong,c.gia,c.ngayDat FROM ChiTietHoaDonDichVu c "
                    + "JOIN HoaDon h ON h.maHoaDon=c.maHD WHERE h.maDatPhong=?) ct "
                    + "JOIN DichVu dv ON ct.maDV=dv.maDV JOIN LoaiDichVu ldv ON dv.maLoaiDV=ldv.maLoaiDV "
                    + "JOIN DonViTinh dvt ON dv.maDVT=dvt.maDVT";

            java.sql.PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, maDatPhong);
            stmt.setString(2, maDatPhong);
            stmt.setString(3, maDatPhong);
            java.sql.ResultSet rs = stmt.executeQuery();

            java.time.format.DateTimeFormatter dtf = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            while (rs.next()) {
                String tenDV = rs.getString("tenDV");
                String tenLoaiDV = rs.getString("tenLoaiDV");
                int soLuong = rs.getInt("soLuong");
                String tenDonVi = rs.getString("tenDVT");
                double gia = rs.getDouble("gia");
                java.sql.Timestamp thoiGianDat = rs.getTimestamp("ngayDat");
                String thoiGianStr = thoiGianDat != null ? thoiGianDat.toLocalDateTime().format(dtf) : "";

                dataList.add(new String[] {
                        tenDV,
                        tenLoaiDV,
                        String.valueOf(soLuong),
                        tenDonVi,
                        String.format("%,.0f VNĐ", gia),
                        thoiGianStr
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return dataList.toArray(new String[0][]);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        Object o = e.getSource();
        if (o.equals(btnLamMoi)) {
            txtTimKiem.setText("");
            loadData();
        } else if (o.equals(btnTimKiem)) {
            String tuKhoa = txtTimKiem.getText().trim();

            if (tuKhoa.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập từ khóa tìm kiếm!");
                return;
            }

            pnlCards.removeAll();
            currentList = dao.timKiemPhieuDatPhong(tuKhoa);

            if (currentList.isEmpty()) {
                JLabel lblEmpty = new JLabel("Không tìm thấy phiếu đặt phòng nào", JLabel.CENTER);
                lblEmpty.setFont(new Font("Segoe UI", Font.ITALIC, 16));
                lblEmpty.setForeground(new Color(150, 150, 150));
                pnlCards.add(lblEmpty);
            } else {
                for (PhieuDatPhong phieu : currentList) {
                    pnlCards.add(createPhieuCard(phieu));
                    pnlCards.add(Box.createRigidArea(new Dimension(0, 15)));
                }
            }

            pnlCards.revalidate();
            pnlCards.repaint();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Quản Lý Phiếu Đặt Phòng");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frame.add(new timKiemPhieuDatPhong());
            frame.setVisible(true);
        });
    }
}
