package gui;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import DAO.*;
import entity.*;

import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class quanlyhoadon extends JPanel implements ActionListener {

    private JTextField txtTimKiem;
    private JButton btnTimKiem, btnLamMoi;
    private JButton btnDaThanhToan, btnChuaThanhToan, btnDaHuy;
    private JPanel pnlCards;
    private HoaDon_DAO hoaDonDao;
    private PhieuDatPhong_DAO phieuDao;
    private ChiTietHoaDonDichVu_DAO cthdDVDao;
    private PhieuDatPhong_DAO dao;
    private List<HoaDon> currentList;

    public quanlyhoadon() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 245, 250));

        hoaDonDao = new HoaDon_DAO();
        phieuDao = new PhieuDatPhong_DAO();
        cthdDVDao = new ChiTietHoaDonDichVu_DAO();
        dao = new PhieuDatPhong_DAO();

        JPanel pnlHeader = createHeaderPanel();
        add(pnlHeader, BorderLayout.NORTH);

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

        JLabel lblTitle = new JLabel("QUẢN LÝ HÓA ĐƠN", JLabel.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(Color.WHITE);
        titlePanel.add(lblTitle, BorderLayout.CENTER);

        headerPanel.add(titlePanel, BorderLayout.NORTH);

        JPanel mainControlPanel = new JPanel();
        mainControlPanel.setLayout(new BoxLayout(mainControlPanel, BoxLayout.Y_AXIS));
        mainControlPanel.setBackground(Color.WHITE);

        JPanel pnlSearchTitle = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        pnlSearchTitle.setBackground(Color.WHITE);
        JLabel lblSearch = new JLabel("TRA CỨU HÓA ĐƠN");
        lblSearch.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 14));
        lblSearch.setForeground(new Color(100, 100, 100));
        pnlSearchTitle.add(lblSearch);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        searchPanel.setBackground(Color.WHITE);

        txtTimKiem = new JTextField(40);
        txtTimKiem.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtTimKiem.setPreferredSize(new Dimension(500, 45));
        txtTimKiem.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(10, 15, 10, 15)));

        String placeholder = "Nhập mã hóa đơn, tên khách, CCCD hoặc SĐT...";
        txtTimKiem.setText(placeholder);
        txtTimKiem.setForeground(Color.GRAY);

        txtTimKiem.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (txtTimKiem.getText().equals(placeholder)) {
                    txtTimKiem.setText("");
                    txtTimKiem.setForeground(Color.BLACK);
                }
            }

            public void focusLost(java.awt.event.FocusEvent evt) {
                if (txtTimKiem.getText().isEmpty()) {
                    txtTimKiem.setForeground(Color.GRAY);
                    txtTimKiem.setText(placeholder);
                }
            }
        });

        btnTimKiem = createModernButton("Tìm kiếm", new Color(52, 152, 219), new Color(41, 128, 185));
        btnLamMoi = createModernButton("Làm mới", new Color(46, 204, 113), new Color(39, 174, 96));

        btnTimKiem.addActionListener(this);
        btnLamMoi.addActionListener(this);

        searchPanel.add(txtTimKiem);
        searchPanel.add(btnTimKiem);
        searchPanel.add(btnLamMoi);

        JSeparator sep = new JSeparator(SwingConstants.HORIZONTAL);
        sep.setForeground(new Color(230, 230, 230));
        sep.setMaximumSize(new Dimension(2000, 1));

        JPanel pnlFilterTitle = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        pnlFilterTitle.setBackground(Color.WHITE);
        JLabel lblFilter = new JLabel("LỌC THEO TRẠNG THÁI");
        lblFilter.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 14));
        lblFilter.setForeground(new Color(100, 100, 100));
        pnlFilterTitle.add(lblFilter);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        filterPanel.setBackground(Color.WHITE);

        btnDaThanhToan = createModernButton("Đã thanh toán", new Color(40, 167, 69), new Color(34, 139, 34));
        btnChuaThanhToan = createModernButton("Chưa thanh toán", new Color(255, 193, 7), new Color(255, 152, 0));
        btnDaHuy = createModernButton("Đã hủy", new Color(220, 53, 69), new Color(179, 43, 56));

        btnDaThanhToan.addActionListener(e -> loadHoaDonDaThanhToan());
        btnChuaThanhToan.addActionListener(e -> loadHoaDonChuaThanhToan());
        btnDaHuy.addActionListener(e -> loadHoaDonDaHuy());

        filterPanel.add(btnDaThanhToan);
        filterPanel.add(btnChuaThanhToan);
        filterPanel.add(btnDaHuy);

        mainControlPanel.add(pnlSearchTitle);
        mainControlPanel.add(Box.createVerticalStrut(5));
        mainControlPanel.add(searchPanel);
        mainControlPanel.add(Box.createVerticalStrut(15));
        mainControlPanel.add(sep);
        mainControlPanel.add(Box.createVerticalStrut(15));
        mainControlPanel.add(pnlFilterTitle);
        mainControlPanel.add(Box.createVerticalStrut(5));
        mainControlPanel.add(filterPanel);
        mainControlPanel.add(Box.createVerticalStrut(10));

        headerPanel.add(mainControlPanel, BorderLayout.CENTER);
        return headerPanel;
    }

    private JButton createModernButton(String text, Color bg, Color hover) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(160, 45));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (btn.isEnabled()) btn.setBackground(hover);
            }

            public void mouseExited(MouseEvent e) {
                if (btn.isEnabled()) btn.setBackground(bg);
            }
        });
        return btn;
    }

    private void loadData() {
        pnlCards.removeAll();
        currentList = hoaDonDao.getAllHoaDon();
        renderCards(currentList);
    }

    private void loadHoaDonDaThanhToan() {
        pnlCards.removeAll();
        currentList = hoaDonDao.getHoaDonTheoTrangThai("Đã thanh toán");
        renderCards(currentList);
    }

    private void loadHoaDonChuaThanhToan() {
        pnlCards.removeAll();
        currentList = hoaDonDao.getHoaDonTheoTrangThai("Chưa thanh toán");
        renderCards(currentList);
    }

    private void loadHoaDonDaHuy() {
        pnlCards.removeAll();
        currentList = hoaDonDao.getHoaDonTheoTrangThai("Đã hủy");
        renderCards(currentList);
    }

    private void renderCards(List<HoaDon> list) {
        pnlCards.removeAll();
        if (list.isEmpty()) {
            JLabel lbl = new JLabel("Không có hóa đơn nào", JLabel.CENTER);
            lbl.setFont(new Font("Segoe UI", Font.ITALIC, 18));
            lbl.setForeground(new Color(150, 150, 150));
            pnlCards.add(lbl);
        } else {
            for (HoaDon hd : list) {
                pnlCards.add(createHoaDonCard(hd));
                pnlCards.add(Box.createRigidArea(new Dimension(0, 15)));
            }
        }
        pnlCards.revalidate();
        pnlCards.repaint();
    }

    private JPanel createHoaDonCard(HoaDon hd) {
        JPanel card = new JPanel(new BorderLayout(15, 15));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(20, 25, 20, 25)));

        card.setPreferredSize(new Dimension(1200, 220));
        card.setMaximumSize(new Dimension(1200, 220));
        card.setMinimumSize(new Dimension(1200, 220));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(52, 152, 219), 2, true),
                        new EmptyBorder(20, 25, 20, 25)));
            }

            public void mouseExited(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(220, 220, 220), 1, true),
                        new EmptyBorder(20, 25, 20, 25)));
            }
        });

        JPanel left = new JPanel(new GridLayout(5, 1, 5, 8));
        left.setOpaque(false);
        left.setPreferredSize(new Dimension(350, 0));

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        left.add(createInfoRow("Mã hóa đơn:", hd.getMaHoaDon(), true));
        left.add(createInfoRow("Ngày lập:", hd.getNgayLap().format(dtf), false));
        left.add(createInfoRow("Khách hàng:", hd.getKhachHang().getHoTen(), false));
        left.add(createInfoRow("SĐT:", hd.getKhachHang().getSoDienThoai(), false));
        left.add(createInfoRow("Nhân viên:", hd.getNhanVien().getHoTen(), false));

        JPanel center = new JPanel(new GridLayout(4, 1, 5, 8));
        center.setOpaque(false);

        List<String> dsPhong = hoaDonDao.getDanhSachPhongTheoHoaDon(hd.getMaHoaDon());
        center.add(createInfoRow("Phòng:", String.join(", ", dsPhong), false));
        center.add(createInfoRow("Trạng thái:", hd.getTrangThai(), false));

        JPanel right = new JPanel(new BorderLayout(15, 0));
        right.setOpaque(false);
        right.setPreferredSize(new Dimension(300, 0));

        JPanel statusPanel = new JPanel(new GridBagLayout());
        statusPanel.setOpaque(false);

        String trangThai = hd.getTrangThai();
        Color bg = trangThai.equals("Đã thanh toán") ? new Color(40, 167, 69) :
                trangThai.equals("Chưa thanh toán") ? new Color(255, 193, 7) :
                        new Color(220, 53, 69);

        JLabel lblStatus = new JLabel(trangThai);
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblStatus.setForeground(Color.WHITE);
        lblStatus.setBackground(bg);
        lblStatus.setOpaque(true);
        lblStatus.setHorizontalAlignment(SwingConstants.CENTER);
        lblStatus.setPreferredSize(new Dimension(160, 40));
        lblStatus.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        statusPanel.add(lblStatus, gbc);

        JPanel action = new JPanel();
        action.setLayout(new BoxLayout(action, BoxLayout.Y_AXIS));
        action.setOpaque(false);
        action.setBorder(new EmptyBorder(5, 15, 5, 0));

        JButton btnXem = createActionButton("Xem chi tiết", new Color(13, 110, 253));
        JButton btnPDF = createActionButton("Xuất PDF", new Color(23, 162, 184));

        btnXem.addActionListener(e -> xemChiTietHoaDon(hd));
        btnPDF.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setSelectedFile(new java.io.File("HoaDon_" + hd.getMaHoaDon() + ".pdf"));
            int returnVal = fileChooser.showSaveDialog(this);
            if (returnVal == JFileChooser.APPROVE_OPTION) {
                String path = fileChooser.getSelectedFile().getAbsolutePath();
                if (!path.toLowerCase().endsWith(".pdf")) path += ".pdf";

                List<String> dsPhongg = hoaDonDao.getDanhSachPhongTheoHoaDon(hd.getMaHoaDon());
                List<ChiTietHoaDonDichVu> dsDV = cthdDVDao.getChiTietDichVuTheoHoaDon(hd.getMaHoaDon());

                PDFExporter.xuatHoaDonPDF(hd, dsPhongg, dsDV, path);
            }
        });

        action.add(btnXem);
        action.add(Box.createRigidArea(new Dimension(0, 10)));
        action.add(btnPDF);

        right.add(statusPanel, BorderLayout.WEST);
        right.add(action, BorderLayout.CENTER);

        card.add(left, BorderLayout.WEST);
        card.add(center, BorderLayout.CENTER);
        card.add(right, BorderLayout.EAST);
        return card;
    }

    private JPanel createInfoRow(String label, String value, boolean bold) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        p.setOpaque(false);

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setForeground(new Color(80, 80, 80));
        lbl.setPreferredSize(new Dimension(130, 25));

        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", bold ? Font.BOLD : Font.PLAIN, 14));
        val.setForeground(bold ? new Color(41, 128, 185) : new Color(50, 50, 50));

        p.add(lbl);
        p.add(val);
        return p;
    }

    private JButton createActionButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(220, 45));
        btn.setMaximumSize(new Dimension(220, 45));

        Color hover = bg.darker();
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (btn.isEnabled()) btn.setBackground(hover);
            }

            public void mouseExited(MouseEvent e) {
                if (btn.isEnabled()) btn.setBackground(bg);
            }
        });
        return btn;
    }

    // ================== XEM CHI TIẾT HÓA ĐƠN (ĐÃ ĐỒNG BỘ VỚI PHIẾU) ==================
    private void xemChiTietHoaDon(HoaDon hd) {

        JDialog dialog = new JDialog(
                (Frame) SwingUtilities.getWindowAncestor(this),
                "Chi tiết hóa đơn - " + hd.getMaHoaDon(),
                true
        );
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(new Color(245, 246, 250));

        DecimalFormat df = new DecimalFormat("#,### VNĐ");

        // ================= HEADER =================
        JPanel pnlHeader = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(40, 167, 69),
                        getWidth(), getHeight(), new Color(22, 160, 133));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        pnlHeader.setPreferredSize(new Dimension(0, 90));
        pnlHeader.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 25));

        JLabel lblHeader = new JLabel("HÓA ĐƠN THANH TOÁN");
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblHeader.setForeground(Color.WHITE);
        pnlHeader.add(lblHeader);

        // ================= CARD =================
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(30, 40, 30, 40));

        // ================= THÔNG TIN HÓA ĐƠN =================
        JLabel lblTitleTT = new JLabel("Thông tin hóa đơn");
        lblTitleTT.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitleTT.setBorder(new EmptyBorder(0, 0, 15, 0));
        card.add(lblTitleTT);

        JPanel infoPanel = new JPanel(new GridLayout(8, 2, 15, 12));
        infoPanel.setBackground(Color.WHITE);

        infoPanel.add(createInfoLabel("Mã hóa đơn:"));
        infoPanel.add(createInfoValue(hd.getMaHoaDon()));

        infoPanel.add(createInfoLabel("Ngày lập:"));
        infoPanel.add(createInfoValue(hd.getNgayLap().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))));

        infoPanel.add(createInfoLabel("Khách hàng:"));
        infoPanel.add(createInfoValue(hd.getKhachHang().getHoTen()));

        infoPanel.add(createInfoLabel("SĐT:"));
        infoPanel.add(createInfoValue(hd.getKhachHang().getSoDienThoai()));

        infoPanel.add(createInfoLabel("CCCD:"));
        infoPanel.add(createInfoValue(hd.getKhachHang().getSoCCCD()));

        infoPanel.add(createInfoLabel("Nhân viên lập:"));
        infoPanel.add(createInfoValue(hd.getNhanVien().getHoTen()));

        infoPanel.add(createInfoLabel("Trạng thái:"));
        infoPanel.add(createInfoValue(hd.getTrangThai()));

        // ✅ TIỀN ĐẶT CỌC
        double tienCoc = dao.getTongTienCocTheoMaDatPhong(hd.getPhieuDatPhong().getMaDatPhong());
        infoPanel.add(createInfoLabel("Tiền đặt cọc:"));
        infoPanel.add(createInfoValue(df.format(tienCoc)));

        card.add(infoPanel);
        card.add(Box.createVerticalStrut(25));
        addDivider(card);

        // ================= DANH SÁCH PHÒNG =================
        JLabel lblPhong = new JLabel("Danh sách phòng");
        lblPhong.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblPhong.setBorder(new EmptyBorder(20, 0, 10, 0));
        card.add(lblPhong);

        List<ChiTietHoaDonPhong> listPhong = hoaDonDao.getChiTietPhongTheoHoaDon(hd.getMaHoaDon());

        if (listPhong.isEmpty()) {
            JLabel lblNo = new JLabel("Không có phòng nào", JLabel.CENTER);
            lblNo.setForeground(Color.GRAY);
            lblNo.setFont(new Font("Segoe UI", Font.ITALIC, 15));
            card.add(lblNo);
        } else {
            JPanel roomPanel = new JPanel(new GridLayout(listPhong.size() + 1, 3, 15, 10));
            roomPanel.setBackground(Color.WHITE);

            roomPanel.add(createInfoLabel("Phòng"));
            roomPanel.add(createInfoLabel("Nhận phòng"));
            roomPanel.add(createInfoLabel("Trả phòng"));

            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            for (ChiTietHoaDonPhong ct : listPhong) {
                String soPhong = phieuDao.getSoPhongByMaPhong(ct.getPhong().getMaPhong());
                roomPanel.add(createInfoValue(soPhong));
                roomPanel.add(createInfoValue(ct.getThoiGianNhan().format(fmt)));
                roomPanel.add(createInfoValue(ct.getThoiGianTra().format(fmt)));
            }
            card.add(roomPanel);
        }

        card.add(Box.createVerticalStrut(25));
        addDivider(card);

        // ================= DỊCH VỤ =================
        JLabel lblDV = new JLabel("Danh sách dịch vụ sử dụng");
        lblDV.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblDV.setBorder(new EmptyBorder(20, 0, 10, 0));
        card.add(lblDV);

        List<ChiTietHoaDonDichVu> listDV = cthdDVDao.getChiTietDichVuTheoHoaDon(hd.getMaHoaDon());
        String[] columns = {"Tên dịch vụ", "Số lượng", "Đơn giá", "Thành tiền"};

        Object[][] dataDV = new Object[listDV.size()][4];
        for (int i = 0; i < listDV.size(); i++) {
            ChiTietHoaDonDichVu dv = listDV.get(i);
            double thanhTien = dv.getSoLuong() * dv.getGia();
            dataDV[i][0] = dv.getDichVu().getTenDV();
            dataDV[i][1] = dv.getSoLuong();
            dataDV[i][2] = df.format(dv.getGia());
            dataDV[i][3] = df.format(thanhTien);
        }

        JTable tableDV = new JTable(dataDV, columns);
        tableDV.setRowHeight(35);
        tableDV.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tableDV.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        for (int i = 1; i < 4; i++) {
            tableDV.getColumnModel().getColumn(i).setCellRenderer(rightRenderer);
        }

        JScrollPane scrollTable = new JScrollPane(tableDV);
        scrollTable.setPreferredSize(new Dimension(0, Math.min(200, listDV.size() * 40 + 40)));
        card.add(scrollTable);

        card.add(Box.createVerticalStrut(30));
        addDivider(card);

        // ================= TIỀN =================
        JPanel moneyPanel = new JPanel(new GridLayout(6, 2, 15, 15));
        moneyPanel.setBackground(Color.WHITE);

        JLabel lblTienPhongVal = new JLabel();
        JLabel lblTienDVVal = new JLabel();
        JLabel lblPhuThuVal = new JLabel();
        JLabel lblVATVal = new JLabel();
        JLabel lblTienCocVal = new JLabel();
        JLabel lblTongTienVal = new JLabel();
        lblTongTienVal.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTongTienVal.setForeground(new Color(220, 53, 69));

        moneyPanel.add(createInfoLabel("Tiền phòng:"));
        moneyPanel.add(lblTienPhongVal);

        moneyPanel.add(createInfoLabel("Tiền dịch vụ:"));
        moneyPanel.add(lblTienDVVal);

        moneyPanel.add(createInfoLabel("Phụ thu (nếu có):"));
        moneyPanel.add(lblPhuThuVal);

        moneyPanel.add(createInfoLabel("Thuế VAT (10%):"));
        moneyPanel.add(lblVATVal);

        moneyPanel.add(createInfoLabel("Tiền đặt cọc:"));
        moneyPanel.add(lblTienCocVal);

        moneyPanel.add(createInfoLabel("TỔNG CỘNG:"));
        moneyPanel.add(lblTongTienVal);

        card.add(moneyPanel);

        // ✅ GỌI ĐÚNG HÀM CẬP NHẬT TIỀN DÀNH CHO HÓA ĐƠN
        capNhatThongTinHoaDon(
                hd,
                lblTienPhongVal,
                lblTienDVVal,
                lblPhuThuVal,
                lblVATVal,
                lblTienCocVal,
                lblTongTienVal,
                df
        );

        // ================= FOOTER =================
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 25));
        footer.setBackground(new Color(245, 246, 250));

        JButton btnClose = new JButton("Đóng");
        styleButton(btnClose, new Color(149, 165, 166));
        btnClose.setPreferredSize(new Dimension(200, 50));
        btnClose.addActionListener(e -> dialog.dispose());
        footer.add(btnClose);

        JScrollPane scrollContent = new JScrollPane(card);
        scrollContent.setBorder(null);
        scrollContent.getVerticalScrollBar().setUnitIncrement(16);

        dialog.add(pnlHeader, BorderLayout.NORTH);
        dialog.add(scrollContent, BorderLayout.CENTER);
        dialog.add(footer, BorderLayout.SOUTH);

        dialog.setSize(900, 800);
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }

    private JLabel createInfoLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        return lbl;
    }

    private JLabel createInfoValue(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lbl.setHorizontalAlignment(SwingConstants.RIGHT);
        return lbl;
    }

    private void addDivider(JPanel panel) {
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(220, 220, 220));
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        panel.add(sep);
        panel.add(Box.createVerticalStrut(10));
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(200, 50));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }

    private void capNhatThongTinHoaDon(
            HoaDon hd,
            JLabel lblTienPhongVal,
            JLabel lblTienDVVal,
            JLabel lblPhuThuVal,
            JLabel lblVATVal,
            JLabel lblTienCocVal,
            JLabel lblTongTienVal,
            DecimalFormat df) {

        // ============================
        // ✅ 1. TIỀN PHÒNG (đã lưu trong DB)
        // ============================
        double tongTienPhong = hoaDonDao.tinhTongTienPhong(hd.getMaHoaDon());

        // ============================
        // ✅ 2. TIỀN DỊCH VỤ (đã lưu trong DB)
        // ============================
        double tongTienDV = 0;
        List<ChiTietHoaDonDichVu> listDV = cthdDVDao.getChiTietDichVuTheoHoaDon(hd.getMaHoaDon());
        for (ChiTietHoaDonDichVu dv : listDV) {
            tongTienDV += dv.getGia() * dv.getSoLuong();
        }

        // ============================
        // ✅ 3. PHỤ THU (KHÔNG LƯU DB → tính lại)
        // ============================
        double tienPhuThu = hoaDonDao.getTongPhuThuTheoMaHoaDon(hd.getMaHoaDon());

        List<ChiTietHoaDonPhong> listPhong = hoaDonDao.getChiTietPhongTheoHoaDon(hd.getMaHoaDon());
        for (ChiTietHoaDonPhong ct : listPhong) {

            LocalDateTime nhan = ct.getThoiGianNhan();
            LocalDateTime tra = ct.getThoiGianTra();

            // ✅ Phụ thu check-in sớm
            tienPhuThu += kiemtracheckin(nhan);

            // ✅ Phụ thu check-out trễ
            double phuThuCheckout = kiemtracheckout(
                    nhan.toLocalDate(),
                    tra
            );

            if (phuThuCheckout == 0.3) {
                tienPhuThu += ct.getDonGia() * 0.3;
            }
        }

        // ============================
        // ✅ 4. TIỀN ĐẶT CỌC (lấy từ phiếu đặt phòng)
        // ============================
        double tienCoc = dao.getTongTienCocTheoMaDatPhong(hd.getPhieuDatPhong().getMaDatPhong());

        // ============================
        // ✅ 5. VAT (đã lưu trong hóa đơn)
        // ============================
        double thueVAT = (tongTienPhong + tongTienDV + tienPhuThu) * 0.10;

        // ============================
        // ✅ 6. TÍNH TỔNG TIỀN (KHÔNG LƯU DB → phải tính lại)
        // ============================
        double tongThanhTien = tongTienPhong + tongTienDV + tienPhuThu + thueVAT - tienCoc;

        if (tongThanhTien < 0) tongThanhTien = 0;

        // ============================
        // ✅ 7. CẬP NHẬT UI
        // ============================
        lblTienPhongVal.setText(df.format(tongTienPhong));
        lblTienDVVal.setText(df.format(tongTienDV));
        lblPhuThuVal.setText(df.format(tienPhuThu));
        lblVATVal.setText(df.format(thueVAT));
        lblTienCocVal.setText(df.format(tienCoc));
        lblTongTienVal.setText(df.format(tongThanhTien));
    }
    public Double kiemtracheckout(LocalDate ngayCheckoutDuKien, LocalDateTime thoiDiemTraPhong) {
        // Giờ chuẩn check-out: 12:00 trưa của ngày khách đã chọn
        LocalDateTime gioCheckoutChuan = LocalDateTime.of(ngayCheckoutDuKien, LocalTime.of(12, 0));

        // Nếu khách trả trước hoặc đúng 12:00 → không phụ thu
        if (!thoiDiemTraPhong.isAfter(gioCheckoutChuan)) {
            return 0.0;
        }

        // Tính số phút trễ
        long soPhutTre = java.time.Duration.between(gioCheckoutChuan, thoiDiemTraPhong).toMinutes();

        if (soPhutTre <= 30) {
            return 0.3; // phụ thu 30% nếu trễ ≤ 30 phút
        } else {
            return 1.0; // trễ > 30 phút → coi như thêm 1 ngày ở
        }
    }


	public Double kiemtracheckin(LocalDateTime thoiDiemCheckIn) {
		// Các mốc giờ chuẩn
		LocalTime gio06h = LocalTime.of(6, 0);
		LocalTime gio12h = LocalTime.of(12, 0);
		LocalTime gio14h = LocalTime.of(14, 0);

		LocalTime gioKhachNhan = thoiDiemCheckIn.toLocalTime();

		// Nếu nhận phòng trước 06:00 → tính như thêm 1 đêm (100%)
		if (gioKhachNhan.isBefore(gio06h)) {
			return 1.0;
		}

		// Nếu nhận phòng từ 06:00 – 12:00 → phụ thu 30%
		if (!gioKhachNhan.isBefore(gio06h) && gioKhachNhan.isBefore(gio12h)) {
			return 0.3;
		}

		// Nếu nhận phòng từ 12:00 – 14:00 → miễn phí phụ thu
		if (!gioKhachNhan.isBefore(gio12h) && gioKhachNhan.isBefore(gio14h)) {
			return 0.0;
		}

		// Từ 14:00 trở đi → giờ chuẩn, không phụ thu
		return 0.0;
	}
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLamMoi) {
            txtTimKiem.setText("");
            loadData();
        } else if (e.getSource() == btnTimKiem) {
            String tuKhoa = txtTimKiem.getText().trim();
            String placeholder = "Nhập mã hóa đơn, tên khách, CCCD hoặc SĐT...";
            if (tuKhoa.isEmpty() || tuKhoa.equals(placeholder)) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập từ khóa!");
                return;
            }
            currentList = hoaDonDao.timKiemHoaDon(tuKhoa);
            renderCards(currentList);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Quản Lý Hóa Đơn");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frame.add(new quanlyhoadon());
            frame.setVisible(true);
        });
    }
}