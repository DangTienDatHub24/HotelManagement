package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;

import DAO.HoaDon_DAO;
// Không cần import DichVu_DAO, Login_DAO nếu không dùng

public class thongKe extends JPanel {
    private HoaDon_DAO hoaDonDAO = new HoaDon_DAO();
    private JComboBox<Integer> cboNamNgay, cboThangNgay; // Đổi tên để dễ quản lý
    private JComboBox<Integer> cboNamThang;
    private JPanel pnlBieuDoNgay;
    private JPanel pnlBieuDoThang;
    private JPanel pnlBieuDoNam;
    private JTabbedPane tabPane;

    // --- XÓA HẾT CÁC KHAI BÁO BIẾN JMENU/JMENUITEM/ICON VÌ ĐÃ CÓ Ở TRANG CHỦ ---
    // private JMenuBar menubar; ...

    public thongKe() {
        // Cấu hình Panel chính
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 248, 252));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        // Tiêu đề
        JLabel lblTitle = new JLabel("📊 BÁO CÁO DOANH THU KHÁCH SẠN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new Color(25, 25, 112));
        lblTitle.setBorder(new EmptyBorder(0, 0, 10, 0));
        add(lblTitle, BorderLayout.NORTH);

        // === Tabs thống kê ===
        tabPane = new JTabbedPane();
        tabPane.setFont(new Font("Arial", Font.BOLD, 16));
        tabPane.setBackground(Color.WHITE);
        tabPane.setForeground(new Color(50, 50, 50));
        
        tabPane.addTab("📈 Theo Ngày", taoTabNgay());
        tabPane.addTab("📅 Theo Tháng", taoTabThang());
        
        // Tab Năm: Thực hiện thống kê và tạo biểu đồ ngay
        tabPane.addTab("⭐ Theo Năm", taoTabNam());

        add(tabPane, BorderLayout.CENTER);
    }

    // ================== TAB NGÀY ==================
    private JPanel taoTabNgay() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        
        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        top.setBackground(new Color(230, 240, 250));
        top.setBorder(new EmptyBorder(10, 10, 10, 10));

        cboNamNgay = new JComboBox<>(danhSachNam());
        cboNamNgay.setSelectedItem(java.time.LocalDate.now().getYear());
        cboThangNgay = new JComboBox<>();
        for (int i = 1; i <= 12; i++) cboThangNgay.addItem(i);
        cboThangNgay.setSelectedItem(java.time.LocalDate.now().getMonthValue());
        
        cboNamNgay.setFont(new Font("Arial", Font.PLAIN, 14));
        cboThangNgay.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton btnThongKe = createStyledButton("Thống kê theo ngày");
        
        top.add(createStyledLabel("Chọn Năm:"));
        top.add(cboNamNgay);
        top.add(createStyledLabel("Chọn Tháng:"));
        top.add(cboThangNgay);
        top.add(btnThongKe);

        pnlBieuDoNgay = new JPanel(new BorderLayout());
        pnlBieuDoNgay.setBackground(Color.WHITE);
        pnlBieuDoNgay.setBorder(new LineBorder(new Color(200, 200, 200), 1));
        
        panel.add(top, BorderLayout.NORTH);
        panel.add(pnlBieuDoNgay, BorderLayout.CENTER);

        // Khởi tạo biểu đồ rỗng hoặc mặc định
        updateBieuDoNgay();

        btnThongKe.addActionListener(e -> updateBieuDoNgay());
        
        return panel;
    }

    private void updateBieuDoNgay() {
        int nam = (int) cboNamNgay.getSelectedItem();
        int thang = (int) cboThangNgay.getSelectedItem();
        Map<Integer, Double> data = hoaDonDAO.thongKeTheoNgay(thang, nam);
        
        // DAO da bo sung dung so ngay cua thang, ke ca thang 2 nam nhuan.
        
        pnlBieuDoNgay.removeAll();
        pnlBieuDoNgay.add(new BieuDoPanel(data, "Doanh thu theo ngày tháng " + thang + "/" + nam, "Ngày"), BorderLayout.CENTER);
        pnlBieuDoNgay.revalidate();
        pnlBieuDoNgay.repaint();
    }


    // ================== TAB THÁNG ==================
    private JPanel taoTabThang() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        
        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        top.setBackground(new Color(230, 240, 250));
        top.setBorder(new EmptyBorder(10, 10, 10, 10));

        cboNamThang = new JComboBox<>(danhSachNam());
        cboNamThang.setSelectedItem(java.time.LocalDate.now().getYear());
        cboNamThang.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JButton btnThongKeThang = createStyledButton("Thống kê theo tháng");
        
        top.add(createStyledLabel("Chọn Năm:"));
        top.add(cboNamThang);
        top.add(btnThongKeThang);

        pnlBieuDoThang = new JPanel(new BorderLayout());
        pnlBieuDoThang.setBackground(Color.WHITE);
        pnlBieuDoThang.setBorder(new LineBorder(new Color(200, 200, 200), 1));
        
        panel.add(top, BorderLayout.NORTH);
        panel.add(pnlBieuDoThang, BorderLayout.CENTER);
        
        updateBieuDoThang();

        btnThongKeThang.addActionListener(e -> updateBieuDoThang());
        
        return panel;
    }
    
    private void updateBieuDoThang() {
        int nam = (int) cboNamThang.getSelectedItem();
        Map<Integer, Double> data = hoaDonDAO.thongKeTheoThang(nam);
        
        for (int i = 1; i <= 12; i++) data.putIfAbsent(i, 0.0);
        
        pnlBieuDoThang.removeAll();
        pnlBieuDoThang.add(new BieuDoPanel(data, "Doanh thu các tháng trong năm " + nam, "Tháng"), BorderLayout.CENTER);
        pnlBieuDoThang.revalidate();
        pnlBieuDoThang.repaint();
    }
    
    // ================== TAB NĂM ==================
    private JPanel taoTabNam() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        pnlBieuDoNam = panel;
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(new Color(200, 200, 200), 1));

        Map<Integer, Double> data = hoaDonDAO.thongKeTheoNam();
        panel.add(new BieuDoPanel(data, "Thống kê doanh thu theo năm", "Năm"), BorderLayout.CENTER);
        return panel;
    }

    private Integer[] danhSachNam() {
        TreeSet<Integer> nam = new TreeSet<>(hoaDonDAO.thongKeTheoNam().keySet());
        nam.add(java.time.LocalDate.now().getYear());
        return nam.toArray(new Integer[0]);
    }

    public void loadData() {
        updateBieuDoNgay(); updateBieuDoThang();
        pnlBieuDoNam.removeAll();
        pnlBieuDoNam.add(new BieuDoPanel(hoaDonDAO.thongKeTheoNam(), "Thống kê doanh thu theo năm", "Năm"), BorderLayout.CENTER);
        pnlBieuDoNam.revalidate(); pnlBieuDoNam.repaint();
    }

    // ================== STYLED COMPONENTS ==================
    private JLabel createStyledLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Arial", Font.BOLD, 14));
        lbl.setForeground(new Color(50, 50, 50));
        return lbl;
    }
    
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(new Color(0, 123, 255)); // Primary Blue
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        
        // Hover effect
        Color original = new Color(0, 123, 255);
        Color hover = original.darker();
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { btn.setBackground(hover); }
            @Override
            public void mouseExited(MouseEvent e) { btn.setBackground(original); }
        });
        return btn;
    }


    // ================== BIỂU ĐỒ ==================
    class BieuDoPanel extends JPanel {
        private Map<Integer, Double> data;
        private String title;
        private String xLabel;

        public BieuDoPanel(Map<Integer, Double> data, String title, String xLabel) {
            this.data = new TreeMap<>(data);
            this.title = title;
            this.xLabel = xLabel;
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (data == null || data.isEmpty()) {
                g.drawString("Không có dữ liệu thống kê.", 100, 100);
                return;
            }

            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth(), height = getHeight();
            int margin = 80;
            int baseY = height - margin;
            int startX = margin;
            int graphHeight = height - 2 * margin;

            // === Cấu hình cột ===
            int dataSize = data.size();
            int availableWidth = Math.max(dataSize, width - 2 * margin);
            double khoangCot = availableWidth / (double)dataSize;
            int barWidth = Math.max(1, (int)(khoangCot * 0.65));
            double max = Collections.max(data.values());
            if (max == 0) {
                g2.setColor(new Color(100,100,100));
                g2.setFont(new Font("Arial",Font.PLAIN,16));
                g2.drawString("Chưa có hóa đơn đã thanh toán trong kỳ này.",margin,100);
                return;
            }

            // === Vẽ tiêu đề ===
            g2.setFont(new Font("Segoe UI", Font.BOLD, 22));
            g2.setColor(new Color(50, 50, 50));
            FontMetrics fm = g2.getFontMetrics();
            int titleWidth = fm.stringWidth(title);
            g2.drawString(title, (width - titleWidth) / 2, 40);

            // === Vẽ trục X và Y ===
            g2.setColor(new Color(150, 150, 150));
            g2.setStroke(new BasicStroke(2));
            g2.drawLine(margin - 5, baseY, width - margin, baseY); // Trục X
            g2.drawLine(margin - 5, margin, margin - 5, baseY); // Trục Y

            // === Vẽ các mức giá trị trục Y (Tối đa 4 mức) ===
            g2.setFont(new Font("Arial", Font.PLAIN, 12));
            for (int j = 0; j <= 4; j++) {
                double value = max * j / 4;
                int y = baseY - (int) (graphHeight * j / 4.0);
                
                // Vẽ đường lưới mờ
                g2.setColor(new Color(230, 230, 230));
                if (j > 0) g2.drawLine(margin, y, width - margin, y);
                
                // Vẽ nhãn giá trị
                g2.setColor(Color.BLACK);
                String label = String.format("%,.0f", value);
                g2.drawString(label, 5, y + 5);
            }
            
            // === Vẽ từng cột ===
            int i = 0;
            g2.setStroke(new BasicStroke(1));
            for (var entry : data.entrySet()) {
                double value = entry.getValue();
                int barHeight = (int) (value / max * graphHeight);
                int x = startX + (int)(i * khoangCot + (khoangCot - barWidth)/2);
                int y = baseY - barHeight;

                // Màu cột
                g2.setColor(new Color(100, 150, 250)); // Màu xanh nhẹ nhàng
                g2.fillRoundRect(x, y, barWidth, barHeight, 8, 8);
                
                // Viền cột
                g2.setColor(new Color(50, 100, 200));
                g2.drawRoundRect(x, y, barWidth, barHeight, 8, 8);

                // Giá trị doanh thu trên cột
                g2.setFont(new Font("Arial", Font.BOLD, 12));
                String textValue = String.format("%,.0f", value);
                if (value > 0 || khoangCot > 60)
                    g2.drawString(textValue, x + (barWidth - g2.getFontMetrics().stringWidth(textValue)) / 2, y - 10);

                // Nhãn ngày/tháng/năm
                g2.setFont(new Font("Arial", Font.BOLD, 13));
                String label = entry.getKey().toString();
                g2.drawString(label, x + (barWidth - g2.getFontMetrics().stringWidth(label)) / 2, baseY + 20);

                i++;
            }
        }
    }
}
