package gui;


import DAO.ChiTietPhieuDatPhong_DAO;
import DAO.PhieuDatPhong_DAO;
import DAO.QuanLyDatPhong_DAO;
import entity.ChiTietHoaDonDichVu;
import entity.ChiTietPhieuDatPhong;
import entity.ChitietPhieuDatDichVu;
import entity.DichVu;
import entity.HoaDon;
import entity.PhieuDatPhong;
import entity.Phong;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.JTextComponent;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class timKiemPhieuDatPhong extends JPanel implements ActionListener {
    private JTextField txtTimKiem;
    private JButton btnTimKiem, btnLamMoi;
    private JPanel pnlCards;
    private PhieuDatPhong_DAO dao;
    private List<PhieuDatPhong> currentList;

    private JButton btnXemChiTiet;
    private JButton btnNhanPhong;
    private JButton btnThemDichVu;
    private JButton btnHuy;
    private JButton btncheckout;
	private ChiTietPhieuDatPhong_DAO dao2;
	private JButton btnChoNhan;
	private JButton btnTraPhong;
	private JButton btnDaHuy;
	private JButton btnDaNhan;
	
	private QuanLyDatPhong_DAO qlDatPhong_dao;
	private JTextComponent txtGiaPhong;
	private DefaultTableModel mdlDichVu;
	private String strNgayNhan;
	private String strNgayTra;

    public timKiemPhieuDatPhong() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 245, 250));

        dao = new PhieuDatPhong_DAO();
        dao2  = new ChiTietPhieuDatPhong_DAO();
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

        // --- 1. TITLE PANEL (Giữ nguyên hiệu ứng Gradient đẹp mắt của bạn) ---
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

        // --- 2. MAIN CONTROL AREA (Sử dụng BoxLayout để xếp dọc linh hoạt) ---
        JPanel mainControlPanel = new JPanel();
        mainControlPanel.setLayout(new BoxLayout(mainControlPanel, BoxLayout.Y_AXIS));
        mainControlPanel.setBackground(Color.WHITE);
        
        // --- SECTION A: TÌM KIẾM ---
        // A1. Tiêu đề mục Tìm kiếm
        JPanel pnlSearchTitle = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        pnlSearchTitle.setBackground(Color.WHITE);
        JLabel lblSearchHeader = new JLabel("TRA CỨU THÔNG TIN");
        lblSearchHeader.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 14));
        lblSearchHeader.setForeground(new Color(100, 100, 100)); // Màu xám nhẹ tinh tế
        pnlSearchTitle.add(lblSearchHeader);
        
        // A2. Khu vực nhập liệu và nút tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        searchPanel.setBackground(Color.WHITE);

        txtTimKiem = new JTextField(35);
        txtTimKiem.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtTimKiem.setPreferredSize(new Dimension(400, 40)); // Tăng chiều dài ô nhập một chút
        txtTimKiem.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(8, 15, 8, 15)));
        txtTimKiem.putClientProperty("JTextField.placeholderText", "Nhập mã phiếu, CCCD, SĐT hoặc tên khách hàng...");

        btnTimKiem = createModernButton("Tìm kiếm", new Color(52, 152, 219), new Color(41, 128, 185));
        btnLamMoi = createModernButton("Làm mới", new Color(46, 204, 113), new Color(39, 174, 96));

        // Đăng ký sự kiện
        btnTimKiem.addActionListener(this); 
        btnLamMoi.addActionListener(this);

        searchPanel.add(txtTimKiem);
        searchPanel.add(btnTimKiem);
        searchPanel.add(btnLamMoi);

        // --- SEPARATOR (Đường kẻ phân chia) ---
        JSeparator separator = new JSeparator(SwingConstants.HORIZONTAL);
        separator.setForeground(new Color(230, 230, 230));
        separator.setMaximumSize(new Dimension(2000, 1)); // Giới hạn chiều cao đường kẻ

        // --- SECTION B: BỘ LỌC ---
        // B1. Tiêu đề mục Lọc
        JPanel pnlFilterTitle = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        pnlFilterTitle.setBackground(Color.WHITE);
        JLabel lblFilterHeader = new JLabel("LỌC THEO TRẠNG THÁI");
        lblFilterHeader.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 14));
        lblFilterHeader.setForeground(new Color(100, 100, 100));
        pnlFilterTitle.add(lblFilterHeader);

        // B2. Khu vực các nút lọc
        JPanel statusFilterPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        statusFilterPanel.setBackground(Color.WHITE);

        btnChoNhan = createModernButton("Phiếu chờ nhận", new Color(255, 165, 0), new Color(210, 138, 0));
        btnDaNhan = createModernButton("Phiếu đã nhận", new Color(0, 123, 255), new Color(0, 99, 204));
        btnTraPhong = createModernButton("Phiếu đã trả", new Color(108, 117, 125), new Color(86, 95, 103));
        btnDaHuy = createModernButton("Phiếu đã hủy", new Color(220, 53, 69), new Color(179, 43, 56));

        // Đăng ký sự kiện lọc
        btnChoNhan.addActionListener(e -> loadPhieuChoNhan());
        btnDaNhan.addActionListener(e -> loadPhieuDaNhan());
        btnTraPhong.addActionListener(e -> loadPhieuCheckout());
        btnDaHuy.addActionListener(e -> loadPhieuDaHuy());

        statusFilterPanel.add(btnChoNhan);
        statusFilterPanel.add(btnDaNhan);
        statusFilterPanel.add(btnTraPhong);
        statusFilterPanel.add(btnDaHuy);

        // --- LẮP RÁP CÁC PHẦN VÀO MAIN CONTROL PANEL ---
        // Sử dụng Box.createVerticalStrut để tạo khoảng cách (padding dọc)
        
        mainControlPanel.add(pnlSearchTitle);                // Tiêu đề tìm kiếm
        mainControlPanel.add(Box.createVerticalStrut(5));    // Khoảng cách nhỏ
        mainControlPanel.add(searchPanel);                   // Ô nhập + Nút tìm
        mainControlPanel.add(Box.createVerticalStrut(15));   // Khoảng cách lớn hơn
        
        mainControlPanel.add(separator);                     // Đường kẻ ngang
        
        mainControlPanel.add(Box.createVerticalStrut(15));   // Khoảng cách sau đường kẻ
        mainControlPanel.add(pnlFilterTitle);                // Tiêu đề lọc
        mainControlPanel.add(Box.createVerticalStrut(5));    // Khoảng cách nhỏ
        mainControlPanel.add(statusFilterPanel);             // Các nút lọc
        mainControlPanel.add(Box.createVerticalStrut(10));   // Padding dưới cùng

        headerPanel.add(mainControlPanel, BorderLayout.CENTER);

        return headerPanel;
    }

    private JButton createModernButton(String text, Color bgColor, Color hoverColor) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(150, 40));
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
        return button;
    }

    private void loadData() {
        pnlCards.removeAll();
        currentList = dao.getAllPhieuDatPhong();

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
    private void loadPhieuChoNhan() {
    	 pnlCards.removeAll();
         if(txtTimKiem.getText().isEmpty()) {
        	 currentList = dao.getPhieuChoNhanPhong2();
         }else {
        	 currentList = dao.getPhieuChoNhanPhong1(txtTimKiem.getText());
         }
         
         if (currentList.isEmpty()) {
             JLabel lblEmpty = new JLabel("Không có phiếu chờ nhận phòng nào", JLabel.CENTER);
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
    private void loadPhieuDaNhan() {
    	 pnlCards.removeAll();
         if(txtTimKiem.getText().isEmpty()) {
        	 currentList = dao.getPhieuDaNhanPhong2();
         }else {
        	 currentList = dao.getPhieuDaNhanPhong1(txtTimKiem.getText());
         }
         
         if (currentList.isEmpty()) {
             JLabel lblEmpty = new JLabel("Không có phiếu chờ nhận phòng nào", JLabel.CENTER);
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
    private void loadPhieuCheckout() {
    	 pnlCards.removeAll();
         if(txtTimKiem.getText().isEmpty()) {
        	 currentList = dao.getPhieuDaTraPhong2();
         }else {
        	 currentList = dao.getPhieuDaTraPhong1(txtTimKiem.getText());
         }
         
         if (currentList.isEmpty()) {
             JLabel lblEmpty = new JLabel("Không có phiếu chờ nhận phòng nào", JLabel.CENTER);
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
    private void loadPhieuDaHuy() {
    	 pnlCards.removeAll();
         if(txtTimKiem.getText().isEmpty()) {
        	 currentList = dao.getPhieuDaHuyPhong2();
         }else {
        	 currentList = dao.getPhieuDaHuyPhong1(txtTimKiem.getText());
         }
         
         if (currentList.isEmpty()) {
             JLabel lblEmpty = new JLabel("Không có phiếu chờ nhận phòng nào", JLabel.CENTER);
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
    private JPanel createPhieuCard(PhieuDatPhong phieu) {
        JPanel card = new JPanel(new BorderLayout(15, 15));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(15, 25, 15, 25)));
     // 1. ĐIỀU CHỈNH: Tăng chiều cao của card để chứa các nút cao hơn (5 nút * 45px + khoảng cách)
        final int CARD_WIDTH = 1500; 
        final int CARD_HEIGHT = 200; // Tăng lên 280
        Dimension fixedSize = new Dimension(CARD_WIDTH, CARD_HEIGHT);

        // BƯỚC KHẮC PHỤC: Cố định kích thước và căn giữa
        card.setPreferredSize(fixedSize);
        card.setMaximumSize(fixedSize);
        card.setMinimumSize(fixedSize); // Đảm bảo không bị nhỏ hơn
        card.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(52, 152, 219), 2, true),
                        new EmptyBorder(15, 25, 15, 25)));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(220, 220, 220), 1, true),
                        new EmptyBorder(15, 25, 15, 25)));
            }
        });


        // --- 1. Left Panel - Thông tin chính --- (Giữ nguyên)
        JPanel leftPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        leftPanel.setOpaque(false);
        leftPanel.setPreferredSize(new Dimension(300, 0)); // Tăng kích thước Left Panel để chia đều 1500px

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        leftPanel.add(createInfoRow("Mã phiếu:", phieu.getMaDatPhong(), true));
        leftPanel.add(createInfoRow("Ngày lập:", phieu.getNgayXuatPhieu().format(dtf), false));
        leftPanel.add(createInfoRow("Khách hàng:", phieu.getKhachHang().getHoTen(), false));
        leftPanel.add(createInfoRow("SĐT:", phieu.getKhachHang().getSoDienThoai(), false));
        

 
        // --- 2. Center Panel - Thông tin chi tiết --- (Giữ nguyên)
        JPanel centerPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        centerPanel.setOpaque(false);
        // ... (Code lấy ctpdp, strNgayNhan, strNgayTra giữ nguyên)
        ChiTietPhieuDatPhong ctpdp = dao2.getChiTietDatPhong(phieu.getMaDatPhong());
        String strNgayNhan = "Chưa cập nhật";
        String strNgayTra = "Chưa cập nhật";
        
        if (ctpdp != null) {
            if (ctpdp.getNgayNhanPhong() != null) strNgayNhan = ctpdp.getNgayNhanPhong().format(dtf);
            if (ctpdp.getNgayTraPhong() != null) strNgayTra = ctpdp.getNgayTraPhong().format(dtf);
        }
        
        List<String> dsPhong = dao.getDanhSachPhongDat(phieu.getMaDatPhong());
        // Hiển thị thông tin mới
        centerPanel.add(createInfoRow("Phòng:", String.join(", ", dsPhong), false));
        centerPanel.add(createInfoRow("Ngày nhận:", strNgayNhan, false));
        centerPanel.add(createInfoRow("Ngày trả:", strNgayTra, false));
        centerPanel.add(createInfoRow("Nhân viên:", phieu.getNhanVien().getHoTen(), false));

        // --- 3. Right Panel - Status & Actions ---
        JPanel rightPanel = new JPanel(new BorderLayout(15, 0));
        rightPanel.setOpaque(false);
        // Cần điều chỉnh rightPanel để dành chỗ cho nút dọc
        // Tổng (1500) - Left (300) - Padding (15*2) = 1170. Chia Center/Right
        rightPanel.setPreferredSize(new Dimension(300, 0)); // Giảm Right Panel xuống 500

        // --- A. Status Area (Giữ nguyên) ---
        JPanel statusContainer = new JPanel(new GridBagLayout());
        statusContainer.setOpaque(false);
        statusContainer.setPreferredSize(new Dimension(160, 0)); // Giữ 160px cho Status

        // ... (Code xác định trạng thái và tạo lblStatusTitle/lblStatusBadge giữ nguyên)
        String trangThaiText = (phieu.getTrangThai() != null) ? phieu.getTrangThai().getTenTrangThai() : "Chờ xử lý";
        Color statusBgColor = new Color(241, 196, 15); // Vàng
        Color statusFgColor = Color.WHITE;
        String lowerCaseTrangThai = trangThaiText.toLowerCase().trim();
        
        // Khởi tạo các nút (Giữ nguyên)
        btnXemChiTiet = createActionButton("Xem chi tiết", new Color(13, 110, 253));
        btnNhanPhong = createActionButton("Nhận phòng", new Color(40, 167, 69));
        btnThemDichVu = createActionButton("Thêm DV", new Color(111, 66, 193));
        btncheckout = createActionButton("Trả phòng", new Color(52, 73, 94));
        btnHuy = createActionButton("Hủy phiếu", new Color(220, 53, 69));
        // ... (Logic xác định màu trạng thái giữ nguyên)
        if (lowerCaseTrangThai.contains("chờ nhận phòng (đã cọc)")) 
        { 
        	statusBgColor = new Color(40, 167, 69);
        	
        }else if (lowerCaseTrangThai.contains("đã nhận phòng")) {
        	statusBgColor = new Color(40, 167, 69);
        	 btnNhanPhong.setEnabled(false);
             btnNhanPhong.setBackground(new Color(179, 179, 179));
             
         	btnHuy.setEnabled(false);
         	btnHuy.setBackground(new Color(179, 179, 179));
        }else if (lowerCaseTrangThai.contains("đã hủy")) 
        { 
        	statusBgColor = new Color(220, 53, 69); 
        	btnHuy.setEnabled(false);
        	btnHuy.setBackground(new Color(179, 179, 179));
        	
            btnNhanPhong.setEnabled(false);
            btnNhanPhong.setBackground(new Color(179, 179, 179));
        	
            btncheckout.setEnabled(false);
            btncheckout.setBackground(new Color(179, 179, 179));
        	
            btnThemDichVu.setEnabled(false);
            btnThemDichVu.setBackground(new Color(179, 179, 179));
        	
        	btnHuy.setEnabled(false);
        	btnHuy.setBackground(new Color(179, 179, 179));
        	
        	
        } else if (lowerCaseTrangThai.contains("đã trả phòng")) 
        { 
        	statusBgColor = new Color(108, 117, 125); statusFgColor = Color.WHITE;
        	btnHuy.setEnabled(false);
        	btnHuy.setBackground(new Color(179, 179, 179));
        	
            btnNhanPhong.setEnabled(false);
            btnNhanPhong.setBackground(new Color(179, 179, 179));
        	
            btncheckout.setEnabled(false);
            btncheckout.setBackground(new Color(179, 179, 179));
        	
            btnThemDichVu.setEnabled(false);
            btnThemDichVu.setBackground(new Color(179, 179, 179));
        	
        	btnHuy.setEnabled(false);
        	btnHuy.setBackground(new Color(179, 179, 179));
        	
        } else if (lowerCaseTrangThai.contains("chờ nhận phòng")) 
        { 
        	statusBgColor = new Color(255, 193, 7); statusFgColor = new Color(50, 50, 50); 
        
        }

        JLabel lblStatusTitle = new JLabel("TRẠNG THÁI");
        lblStatusTitle.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lblStatusTitle.setForeground(new Color(150, 150, 150));
        JLabel lblStatusBadge = new JLabel(trangThaiText);
        lblStatusBadge.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblStatusBadge.setForeground(statusFgColor);
        lblStatusBadge.setBackground(statusBgColor);
        lblStatusBadge.setOpaque(true);
        lblStatusBadge.setHorizontalAlignment(SwingConstants.CENTER);
        lblStatusBadge.setPreferredSize(new Dimension(140, 35));
        lblStatusBadge.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 5, 0);
        statusContainer.add(lblStatusTitle, gbc);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 0, 0);
        statusContainer.add(lblStatusBadge, gbc);
        

        // --- C. Action Buttons Area ---
        // Thay đổi GridLayout sang BoxLayout.Y_AXIS để xếp dọc
        JPanel actionPanel = new JPanel();
        actionPanel.setLayout(new BoxLayout(actionPanel, BoxLayout.Y_AXIS)); 
        actionPanel.setOpaque(false);
        actionPanel.setBorder(new EmptyBorder(5, 15, 5, 0));
        

        btncheckout.addActionListener(e -> showHoaDonThanhToan(phieu));
        
        // Gán sự kiện (Giữ nguyên)
        btnXemChiTiet.addActionListener(e -> xemChiTiet(phieu));
        btnNhanPhong.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(this, "Xác nhận nhận phòng cho phiếu " + phieu.getMaDatPhong() + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.YES_OPTION && dao.nhanPhong(phieu.getMaDatPhong())) {
                JOptionPane.showMessageDialog(this, "Thành công!");
                loadData();
            }
        });
        btnHuy.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(this, "Xác nhận hủy phiếu " + phieu.getMaDatPhong() + "?", "Xác nhận", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (result == JOptionPane.YES_OPTION && dao.huyPhieuDatPhong(phieu.getMaDatPhong())) {
                JOptionPane.showMessageDialog(this, "Đã hủy phiếu!");
                loadData();
            }
        });
        btnThemDichVu.addActionListener(e -> {
            // 1. Cấu hình Dialog
            JDialog dialog = new JDialog((Frame) null, "Thêm Dịch Vụ Mới", true);
            dialog.setSize(500, 400); // Kích thước vừa vặn
            dialog.setLocationRelativeTo(null);
            dialog.setLayout(new BorderLayout());
            dialog.getContentPane().setBackground(Color.WHITE);

            // Font chữ chuẩn UI hiện đại
            Font fontLabel = new Font("Segoe UI", Font.BOLD, 14);
            Font fontInput = new Font("Segoe UI", Font.PLAIN, 14);

            // 2. Header (Tiêu đề)
            JPanel pnlHeader = new JPanel();
            pnlHeader.setBackground(new Color(52, 152, 219)); // Xanh dương
            pnlHeader.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
            JLabel lblHeader = new JLabel("NHẬP THÔNG TIN DỊCH VỤ");
            lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 16));
            lblHeader.setForeground(Color.WHITE);
            pnlHeader.add(lblHeader);

            // 3. Form nhập liệu (Căn lề trái)
            JPanel panelForm = new JPanel(new GridBagLayout());
            panelForm.setBackground(Color.WHITE);
            panelForm.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30)); // Padding 2 bên lề
            gbc.insets = new Insets(10, 0, 10, 20); // Khoảng cách: Trên, Trái, Dưới, Phải (Phải 20 để tách label và input)
            gbc.fill = GridBagConstraints.BOTH; 

            // --- Chọn phòng ---
            JLabel lblPhong = new JLabel("Phòng:");
            lblPhong.setFont(fontLabel);
            lblPhong.setHorizontalAlignment(SwingConstants.LEFT); // Căn trái text

            JComboBox<String> cmbPhong = new JComboBox<>();
            cmbPhong.setFont(fontInput);
            cmbPhong.setBackground(Color.WHITE);
            List<String> dsP = dao.getDanhSachPhongDat(phieu.getMaDatPhong());
            for (String tenPhong : dsP) cmbPhong.addItem(tenPhong);

            // Vị trí Label Phòng
            gbc.gridx = 0; gbc.gridy = 0; 
            gbc.weightx = 0; // Không giãn cột label
            gbc.anchor = GridBagConstraints.WEST; // Neo về phía Tây (Trái)
            panelForm.add(lblPhong, gbc);

            // Vị trí Combo Phòng
            gbc.gridx = 1; gbc.gridy = 0; 
            gbc.weightx = 1.0; // Giãn cột input hết mức
            panelForm.add(cmbPhong, gbc);

            // --- Loại dịch vụ ---
            JLabel lblLoaiDV = new JLabel("Loại dịch vụ:");
            lblLoaiDV.setFont(fontLabel);
            lblLoaiDV.setHorizontalAlignment(SwingConstants.LEFT);

            JComboBox<String> cmbLoaiDV = new JComboBox<>();
            cmbLoaiDV.setFont(fontInput);
            cmbLoaiDV.setBackground(Color.WHITE);
            List<String> dsLoaiDV = dao.getDsLoaiDichVu();
            for (String loai : dsLoaiDV) cmbLoaiDV.addItem(loai);

            gbc.gridx = 0; gbc.gridy = 1; 
            gbc.weightx = 0; 
            gbc.anchor = GridBagConstraints.WEST;
            panelForm.add(lblLoaiDV, gbc);

            gbc.gridx = 1; gbc.gridy = 1; 
            gbc.weightx = 1.0;
            panelForm.add(cmbLoaiDV, gbc);

            // --- Tên dịch vụ ---
            JLabel lblTenDV = new JLabel("Tên dịch vụ:");
            lblTenDV.setFont(fontLabel);
            lblTenDV.setHorizontalAlignment(SwingConstants.LEFT);

            JComboBox<String> cmbTenDV = new JComboBox<>();
            cmbTenDV.setFont(fontInput);
            cmbTenDV.setBackground(Color.WHITE);
            ArrayList<DichVu> dsDv = dao.getAllDichVu();
            for (DichVu dsdv : dsDv) cmbTenDV.addItem(dsdv.getTenDV());

            gbc.gridx = 0; gbc.gridy = 2; 
            gbc.weightx = 0; 
            gbc.anchor = GridBagConstraints.WEST;
            panelForm.add(lblTenDV, gbc);

            gbc.gridx = 1; gbc.gridy = 2; 
            gbc.weightx = 1.0;
            panelForm.add(cmbTenDV, gbc);

            // --- Số lượng ---
            JLabel lblSoLuong = new JLabel("Số lượng:");
            lblSoLuong.setFont(fontLabel);
            lblSoLuong.setHorizontalAlignment(SwingConstants.LEFT);

            JSpinner spnSoLuong = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
            spnSoLuong.setFont(fontInput);
            ((JSpinner.DefaultEditor) spnSoLuong.getEditor()).getTextField().setHorizontalAlignment(JTextField.LEFT); // Số căn trái luôn cho đồng bộ

            gbc.gridx = 0; gbc.gridy = 3; 
            gbc.weightx = 0; 
            gbc.anchor = GridBagConstraints.WEST;
            panelForm.add(lblSoLuong, gbc);

            gbc.gridx = 1; gbc.gridy = 3; 
            gbc.weightx = 1.0;
            panelForm.add(spnSoLuong, gbc);

            // Xử lý sự kiện lọc
            cmbLoaiDV.addActionListener(ev -> {
                cmbTenDV.removeAllItems();
                String loaiChon = cmbLoaiDV.getSelectedItem() != null ? cmbLoaiDV.getSelectedItem().toString() : "";
                List<DichVu> dsDVLoc = loaiChon.equalsIgnoreCase("Tất cả")
                        ? dao.getAllDichVu()
                        : dao.getDichVuTheoLoai(loaiChon);
                for (DichVu dv : dsDVLoc) cmbTenDV.addItem(dv.getTenDV());
            });

            // 4. Panel Buttons
            JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
            panelButtons.setBackground(new Color(245, 245, 245));
            panelButtons.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));

            JButton btnHuy = new JButton("Hủy bỏ");
            btnHuy.setFont(fontLabel);
            btnHuy.setBackground(new Color(231, 76, 60)); 
            btnHuy.setForeground(Color.WHITE);
            btnHuy.setFocusPainted(false);
            btnHuy.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

            JButton btnLuu = new JButton("Thêm Dịch Vụ");
            btnLuu.setFont(fontLabel);
            btnLuu.setBackground(new Color(46, 204, 113)); 
            btnLuu.setForeground(Color.WHITE);
            btnLuu.setFocusPainted(false);
            btnLuu.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

            panelButtons.add(btnHuy);
            panelButtons.add(btnLuu);

            dialog.add(pnlHeader, BorderLayout.NORTH);
            dialog.add(panelForm, BorderLayout.CENTER);
            dialog.add(panelButtons, BorderLayout.SOUTH);

            // 5. Logic Nút
            btnHuy.addActionListener(ev -> dialog.dispose());

            btnLuu.addActionListener(ev -> {
                if (cmbPhong.getSelectedItem() == null) {
                    JOptionPane.showMessageDialog(dialog, "Vui lòng chọn phòng!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (cmbTenDV.getSelectedItem() == null) {
                    JOptionPane.showMessageDialog(dialog, "Vui lòng chọn dịch vụ!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String phongChon = cmbPhong.getSelectedItem().toString();
                String tenDV = cmbTenDV.getSelectedItem().toString();
                int soLuongDV = (int) spnSoLuong.getValue();

                int confirm = JOptionPane.showConfirmDialog(dialog, 
                    "Xác nhận thêm dịch vụ: " + tenDV + "\nSố lượng: " + soLuongDV + "\nCho phòng: " + phongChon + "?",
                    "Xác nhận", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        String maphong = dao.getMaPhongtheosoPhong(phongChon);
                        Phong ph = new Phong(); ph.setMaPhong(maphong);
                        String maHoaDon = dao.getMaHoaDonTheoMaPhong(maphong);
                        HoaDon hd = new HoaDon(); hd.setMaHoaDon(maHoaDon);
                        DichVu dv = new DichVu(); dv.setMaDV(dao.getMaDVtheotenDV(tenDV));
                        Double giaDV = dao.getGiaDVtheotenDV(tenDV) * soLuongDV;

                        ChiTietHoaDonDichVu cthddv = new ChiTietHoaDonDichVu(hd, ph, dv, soLuongDV, giaDV, LocalDateTime.now());

                        if (dao.themDichVuVaoChiTietHoaDon(cthddv)) {
                            JOptionPane.showMessageDialog(dialog, "Thêm thành công!");
                            loadData();
                        } else {
                            JOptionPane.showMessageDialog(dialog, "Thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(dialog, "Lỗi hệ thống!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            dialog.setVisible(true);
        });
        

        // Thêm nút vào Panel theo chiều dọc và thêm khoảng cách
        actionPanel.add(btnXemChiTiet);
        actionPanel.add(Box.createRigidArea(new Dimension(0, 8))); // Khoảng cách
        actionPanel.add(btnNhanPhong);
        actionPanel.add(Box.createRigidArea(new Dimension(0, 8))); 
        actionPanel.add(btnThemDichVu);
        actionPanel.add(Box.createRigidArea(new Dimension(0, 8))); 
        actionPanel.add(btncheckout);
        actionPanel.add(Box.createRigidArea(new Dimension(0, 8))); 
        actionPanel.add(btnHuy);
        
        // Căn chỉnh các nút nằm ở giữa theo chiều ngang của actionPanel
        btnXemChiTiet.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnNhanPhong.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnThemDichVu.setAlignmentX(Component.CENTER_ALIGNMENT);
        btncheckout.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnHuy.setAlignmentX(Component.CENTER_ALIGNMENT);


        // Lắp ráp Right Panel
        JPanel rightContent = new JPanel(new BorderLayout());
        rightContent.setOpaque(false);
        rightContent.add(new JSeparator(SwingConstants.VERTICAL), BorderLayout.WEST);
        
        // Căn actionPanel vào giữa theo chiều dọc của rightContent
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        centerWrapper.add(actionPanel);
        
        rightContent.add(centerWrapper, BorderLayout.CENTER);

        rightPanel.add(statusContainer, BorderLayout.WEST);
        rightPanel.add(rightContent, BorderLayout.CENTER);

        // Add to main card
        card.add(leftPanel, BorderLayout.WEST);
        card.add(centerPanel, BorderLayout.CENTER);
        card.add(rightPanel, BorderLayout.EAST);

        return card;
    }
    private void showHoaDonThanhToan(PhieuDatPhong phieu) {
        // 1. Khởi tạo Dialog
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Thanh Toán & Trả Phòng", true);
        dialog.setSize(500, 600);
        dialog.setLocationRelativeTo(null);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(Color.WHITE);

        // Font & Format
        Font fontLabel = new Font("Segoe UI", Font.PLAIN, 14);
        Font fontValue = new Font("Segoe UI", Font.BOLD, 14);
        DecimalFormat df = new DecimalFormat("#,### VNĐ");

        // --- LOGIC TÍNH TOÁN ---
        ChiTietPhieuDatPhong ctpdp = dao2.getChiTietDatPhong(phieu.getMaDatPhong());
        
        // A. Tiền Dịch Vụ
        double tongTienDV = 0;
        List<ChitietPhieuDatDichVu> listDV = dao.getDanhSachDichVuTheoDatPhong(phieu.getMaDatPhong());
        for (ChitietPhieuDatDichVu dv : listDV) {
            tongTienDV += dv.getSoLuong() * dv.getGia();
        }

        // B. Tiền Phòng (Giả định lấy giá từ phòng đầu tiên trong danh sách hoặc tính theo ngày)
        // Lưu ý: Bạn cần method lấy giá phòng cụ thể. Ở đây tôi tính tạm dựa trên giá định mức * số ngày
        double giaPhongCoBan = 500000; // Ví dụ: Giá fix hoặc lấy từ DB: dao.getGiaPhong(phieu...)
        // Thực tế nên lấy: double giaPhongCoBan = dao.getGiaPhongTheoMa(dsPhong.get(0)); 
        
        double tongTienPhong = giaPhongCoBan; // Cần nhân với số ngày ở thực tế

        // C. Phụ Thu (Sử dụng hàm có sẵn của bạn: kiemtracheckin, kiemtracheckout)
        double tiLePhuThu = 0.0;
        
        // C1. Check-in
        if (ctpdp != null && ctpdp.getNgayNhanPhong() != null) {
            tiLePhuThu += kiemtracheckin(ctpdp.getNgayNhanPhong());
        }
        
        // C2. Check-out (So với ngày dự kiến trả)
        LocalDateTime ngayTraThucTe = LocalDateTime.now();
        LocalDate ngayTraDuKien = (ctpdp != null && ctpdp.getNgayTraPhong() != null) 
                ? ctpdp.getNgayTraPhong().toLocalDate() 
                : LocalDate.now();
                
        tiLePhuThu += kiemtracheckout(ngayTraDuKien, ngayTraThucTe);

        double tienPhuThu = tongTienPhong * tiLePhuThu;

        // D. Tổng & Thuế
        double thueVAT = (tongTienPhong + tongTienDV + tienPhuThu) * 0.10; // 10%
        double tongThanhTien = tongTienPhong + tongTienDV + tienPhuThu + thueVAT;

        // --- GIAO DIỆN ---
        
        // Header
        JPanel pnlHeader = new JPanel();
        pnlHeader.setBackground(new Color(46, 204, 113)); // Màu xanh lá thanh toán
        pnlHeader.setBorder(new EmptyBorder(15, 0, 15, 0));
        JLabel lblHeader = new JLabel("HÓA ĐƠN THANH TOÁN");
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblHeader.setForeground(Color.WHITE);
        pnlHeader.add(lblHeader);

        // Content (Bảng tính tiền)
        JPanel pnlContent = new JPanel(new GridLayout(0, 2, 10, 15));
        pnlContent.setBackground(Color.WHITE);
        pnlContent.setBorder(new EmptyBorder(20, 30, 20, 30));

        // Helper để add dòng nhanh
        addBillRow(pnlContent, "Khách hàng:", phieu.getKhachHang().getHoTen(), fontLabel, fontValue, false);
        addBillRow(pnlContent, "Phòng:", String.join(", ", dao.getDanhSachPhongDat(phieu.getMaDatPhong())), fontLabel, fontValue, false);
        pnlContent.add(new JSeparator()); pnlContent.add(new JSeparator()); // Kẻ ngang
        
        addBillRow(pnlContent, "Tiền phòng:", df.format(tongTienPhong), fontLabel, fontValue, false);
        addBillRow(pnlContent, "Tiền dịch vụ:", df.format(tongTienDV), fontLabel, fontValue, false);
        addBillRow(pnlContent, "Phụ thu (" + (tiLePhuThu * 100) + "%):", df.format(tienPhuThu), fontLabel, fontValue, false);
        addBillRow(pnlContent, "Thuế VAT (10%):", df.format(thueVAT), fontLabel, fontValue, false);
        
        // Tổng tiền (Chữ to đỏ)
        JLabel lblTongTien = new JLabel("TỔNG CỘNG:");
        lblTongTien.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JLabel lblTongTienVal = new JLabel(df.format(tongThanhTien));
        lblTongTienVal.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTongTienVal.setForeground(new Color(231, 76, 60)); // Màu đỏ
        lblTongTienVal.setHorizontalAlignment(SwingConstants.RIGHT);
        
        pnlContent.add(lblTongTien);
        pnlContent.add(lblTongTienVal);

        // Footer (Nút xác nhận)
        JPanel pnlFooter = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        pnlFooter.setBackground(new Color(245, 245, 250));

        JButton btnHuy = new JButton("Hủy bỏ");
        btnHuy.setPreferredSize(new Dimension(120, 45));
        btnHuy.setBackground(new Color(149, 165, 166));
        btnHuy.setForeground(Color.WHITE);
        btnHuy.setFocusPainted(false);
        
        JButton btnXacNhan = new JButton("Xác nhận thanh toán");
        btnXacNhan.setPreferredSize(new Dimension(200, 45));
        btnXacNhan.setBackground(new Color(46, 204, 113));
        btnXacNhan.setForeground(Color.WHITE);
        btnXacNhan.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnXacNhan.setFocusPainted(false);

        pnlFooter.add(btnHuy);
        pnlFooter.add(btnXacNhan);

        // --- EVENTS ---
        btnHuy.addActionListener(e -> dialog.dispose());

        btnXacNhan.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(dialog, 
                "Xác nhận thanh toán và trả phòng cho phiếu " + phieu.getMaDatPhong() + "?", 
                "Xác nhận", JOptionPane.YES_NO_OPTION);
                
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    // 1. Cập nhật hóa đơn
                    qlDatPhong_dao = new QuanLyDatPhong_DAO(); // Khởi tạo DAO nếu chưa có
                    String maHoaDon = qlDatPhong_dao.getHoaDonMoiNhatTheoMaPhong(dao.getDanhSachPhongDat(phieu.getMaDatPhong()).get(0));
                    
                    qlDatPhong_dao.capNhatTrangThaiHoaDon(maHoaDon, "Đã thanh toán");
                    qlDatPhong_dao.capNhatPhuThuTheoMaHoaDon(tienPhuThu, maHoaDon);
                    
                    // 2. Cập nhật trạng thái phòng (Về trống)
                    List<String> listMaPhong = dao.getMaPhongTuPhieuDat(phieu.getMaDatPhong()); // Cần hàm lấy mã phòng
                    for(String maP : listMaPhong) {
                         qlDatPhong_dao.capNhatTrangThaiPhong("TT001", maP); // TT001 là Trống
                    }
                    
                    // 3. Cập nhật trạng thái Phiếu đặt phòng (Đã trả)
                     dao.capNhatTrangThaiPhieu(phieu.getMaDatPhong(), "Đã trả phòng"); // Cần thêm hàm này trong DAO nếu chưa có

                    JOptionPane.showMessageDialog(dialog, "Thanh toán thành công!");
                    dialog.dispose();
                    loadData(); // Tải lại danh sách
                    
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(dialog, "Lỗi khi cập nhật dữ liệu: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        dialog.add(pnlHeader, BorderLayout.NORTH);
        dialog.add(pnlContent, BorderLayout.CENTER);
        dialog.add(pnlFooter, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    // Helper method để code gọn hơn
    private void addBillRow(JPanel panel, String label, String value, Font fLabel, Font fValue, boolean isBold) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(fLabel);
        
        JLabel val = new JLabel(value);
        val.setFont(fValue);
        val.setHorizontalAlignment(SwingConstants.RIGHT); // Số tiền căn phải
        
        panel.add(lbl);
        panel.add(val);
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
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // ĐIỀU CHỈNH: Tăng chiều rộng lên 250px, nhưng giữ chiều cao hợp lý (45px)
        final int NEW_WIDTH = 250; 
        final int HEIGHT = 45;    // Chiều cao hợp lý

        // Áp dụng kích thước mới: Nút rộng 250px, cao 45px
        button.setPreferredSize(new Dimension(NEW_WIDTH, HEIGHT)); 
        button.setMaximumSize(new Dimension(NEW_WIDTH, HEIGHT)); 
        // -----------------------------

        Color hoverColor = bgColor.darker();
        button.addMouseListener(new MouseAdapter() {
            
            @Override
            public void mouseEntered(MouseEvent e) {
                // RẤT QUAN TRỌNG: Chỉ thay đổi màu khi nút đang được kích hoạt (enabled)
                if (button.isEnabled()) { 
                     button.setBackground(hoverColor);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // RẤT QUAN TRỌNG: Chỉ thay đổi màu khi nút đang được kích hoạt (enabled)
                if (button.isEnabled()) {
                    button.setBackground(bgColor);
                }
            }
        });

        return button;
    }

    private void xemChiTiet(PhieuDatPhong phieu) {
        // Tạo dialog chi tiết
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Chi tiết phiếu đặt phòng", true);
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

        // --- KHỐI 1: THÔNG TIN PHIẾU ---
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
        infoPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));
        
        
        
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        
        ChiTietPhieuDatPhong ctpdp = dao2.getChiTietDatPhong(phieu.getMaDatPhong());
        strNgayNhan = "Chưa cập nhật";
        strNgayTra = "Chưa cập nhật";
        
        if (ctpdp != null) {
            if (ctpdp.getNgayNhanPhong() != null) strNgayNhan = ctpdp.getNgayNhanPhong().format(dtf);
            if (ctpdp.getNgayTraPhong() != null) strNgayTra = ctpdp.getNgayTraPhong().format(dtf);
        }
        addDetailRow(infoPanel, "Mã phiếu:", phieu.getMaDatPhong());
        addDetailRow(infoPanel, "Ngày lập:", phieu.getNgayXuatPhieu().format(dtf));
        addDetailRow(infoPanel, "Khách hàng:", phieu.getKhachHang().getHoTen());
        addDetailRow(infoPanel, "CCCD:", phieu.getKhachHang().getSoCCCD());
        addDetailRow(infoPanel, "Số điện thoại:", phieu.getKhachHang().getSoDienThoai());
        addDetailRow(infoPanel, "Ngày nhận:", strNgayNhan);
        addDetailRow(infoPanel, "Ngày trả:", strNgayTra);
        addDetailRow(infoPanel, "Nhân viên:", phieu.getNhanVien().getHoTen());
        addDetailRow(infoPanel, "Trạng thái:",
                phieu.getTrangThai() != null ? phieu.getTrangThai().getTenTrangThai() : "Chưa xác định");

        List<String> dsPhong = dao.getDanhSachPhongDat(phieu.getMaDatPhong());
        String phongStr = String.join(", ", dsPhong);
        addDetailRow(infoPanel, "Danh sách phòng:", phongStr);

        if (phieu.getGhiChu() != null && !phieu.getGhiChu().isEmpty()) {
            addDetailRow(infoPanel, "Ghi chú:", phieu.getGhiChu());
        }

        mainPanel.add(infoPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // --- KHỐI 2: THÔNG TIN DỊCH VỤ ---
        JPanel servicePanel = new JPanel(new BorderLayout(10, 10));
        servicePanel.setBackground(Color.WHITE);
        servicePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(41, 128, 185), 2),
                "Danh sách dịch vụ",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 16),
                new Color(41, 128, 185)));

        servicePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));

        String[] columnNames = {"Phòng","Tên dịch vụ", "Loại dịch vụ", "Số lượng", "Đơn vị tính", "Giá", "Thời gian đặt"};
        String[][] data = getDichVuData(phieu.getMaDatPhong());

        if (data.length == 0) {
            JLabel lblNoService = new JLabel("Chưa có dịch vụ nào", JLabel.CENTER);
            lblNoService.setFont(new Font("Segoe UI", Font.ITALIC, 14));
            lblNoService.setForeground(new Color(150, 150, 150));
            lblNoService.setPreferredSize(new Dimension(800, 50));
            servicePanel.add(lblNoService, BorderLayout.CENTER);
        } else {
            JTable serviceTable = new JTable(data, columnNames);
            serviceTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            serviceTable.setRowHeight(30);
            serviceTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
            serviceTable.getTableHeader().setBackground(new Color(41, 128, 185));
            serviceTable.getTableHeader().setForeground(Color.WHITE);
            serviceTable.setEnabled(false);

            serviceTable.getColumnModel().getColumn(0).setPreferredWidth(60);
            serviceTable.getColumnModel().getColumn(1).setPreferredWidth(180);
            serviceTable.getColumnModel().getColumn(2).setPreferredWidth(110);
            serviceTable.getColumnModel().getColumn(3).setPreferredWidth(50);
            serviceTable.getColumnModel().getColumn(4).setPreferredWidth(50);
            serviceTable.getColumnModel().getColumn(5).setPreferredWidth(50);
            serviceTable.getColumnModel().getColumn(6).setPreferredWidth(110);

            JScrollPane serviceScroll = new JScrollPane(serviceTable);
            serviceScroll.setPreferredSize(new Dimension(800, 200));
            servicePanel.add(serviceScroll, BorderLayout.CENTER);
        }

        mainPanel.add(servicePanel);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        content.add(scrollPane, BorderLayout.CENTER);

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
        dialog.setVisible(true);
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
        List<ChitietPhieuDatDichVu> dsDichVu = dao.getDanhSachDichVuTheoDatPhong(maDatPhong);
        String[][] data = new String[dsDichVu.size()][7];

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (int i = 0; i < dsDichVu.size(); i++) {
            ChitietPhieuDatDichVu ct = dsDichVu.get(i);
            data[i][0] = ct.getPhong().getSoPhong();
            data[i][1] = ct.getDichVu().getTenDV();
            data[i][2] = ct.getDichVu().getLoaiDichVu().getTenLoaiDV();
            data[i][3] = String.valueOf(ct.getSoLuong());
            data[i][4] = ct.getDichVu().getDonViTinh().getTenDVT();
            data[i][5] = String.format("%,.0f VNĐ", ct.getGia());
            data[i][6] = ct.getNgayDat() != null ? ct.getNgayDat().format(dtf) : "N/A";
        }

        return data;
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
        }
    }
    public Double kiemtracheckout(LocalDate ngayCheckoutDaChon, LocalDateTime thoiDiemTraPhong) {
		// Giờ chuẩn check-out: 12:00 trưa của ngày khách đã chọn
		LocalDateTime gioCheckoutChuan = LocalDateTime.of(ngayCheckoutDaChon, LocalTime.of(12, 0));

		// Nếu khách trả trước hoặc đúng 12:00 → không phụ thu
		if (!thoiDiemTraPhong.isAfter(gioCheckoutChuan)) {
			return 0.0;
		}

		LocalDateTime gio15h = LocalDateTime.of(ngayCheckoutDaChon, LocalTime.of(15, 0));
		LocalDateTime gio18h = LocalDateTime.of(ngayCheckoutDaChon, LocalTime.of(18, 0));

		if (thoiDiemTraPhong.isAfter(gioCheckoutChuan) && !thoiDiemTraPhong.isAfter(gio15h)) {
			return 0.3; // phụ thu 30%
		} else if (thoiDiemTraPhong.isAfter(gio15h) && !thoiDiemTraPhong.isAfter(gio18h)) {
			return 0.5; // phụ thu 50%
		} else {
			return 1.0; // sau 18h → phụ thu 100%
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