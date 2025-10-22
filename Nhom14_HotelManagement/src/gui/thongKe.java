package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import DAO.HoaDon_DAO;

public class thongKe extends JFrame {
    private HoaDon_DAO hoaDonDAO = new HoaDon_DAO();
    private JComboBox<Integer> cboNam, cboThang;
    private JPanel pnlBieuDo;
    private JTabbedPane tabPane;

    // ===== Hình ảnh =====
    private ImageIcon imghethong, imgdanhmuc, imgtimkiem, imgthongke, imgxuly;
    private ImageIcon imgTrangChu, imgTaiKhoan, imgTroGiup, imgDangXuat, imgThoat;
    private ImageIcon imgPhong, imgKhachHang, imgNhanVien, imgDichVu, imgKhuyenMai;
    private ImageIcon imgPhieuDatPhong, imgDatPhong, imgHoaDon, imgDoanhThu, imgThongKeKH;

    public thongKe() {
        setTitle("📊 Thống kê doanh thu - Khách sạn Minh Tâm");
        setSize(1300, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // === Tạo Menu có icon ===
        taoMenuBar();

        // === Tabs thống kê ===
        tabPane = new JTabbedPane();
        tabPane.setFont(new Font("Arial", Font.BOLD, 16));
        tabPane.addTab("Theo ngày", taoTabNgay());
        tabPane.addTab("Theo tháng", taoTabThang());
        tabPane.addTab("Theo năm", new BieuDoPanel(hoaDonDAO.thongKeTheoNam(), "Thống kê doanh thu theo năm"));
        add(tabPane, BorderLayout.CENTER);
    }

    // ================== TẠO MENU ==================
    private void taoMenuBar() {
        // === Icon menu chính ===
        imghethong = new ImageIcon(getClass().getResource("/icon/hethong.png"));
        imgdanhmuc = new ImageIcon(getClass().getResource("/icon/danhmuc.png"));
        imgtimkiem = new ImageIcon(getClass().getResource("/icon/timkiem.png"));
        imgthongke = new ImageIcon(getClass().getResource("/icon/thongke.png"));
        imgxuly = new ImageIcon(getClass().getResource("/icon/xuly.png"));

        // === Icon menu con ===
        imgTrangChu = new ImageIcon(getClass().getResource("/icon/trangchu.png"));
        imgTaiKhoan = new ImageIcon(getClass().getResource("/icon/taikhoan.png"));
        imgTroGiup = new ImageIcon(getClass().getResource("/icon/trogiup.png"));
        imgDangXuat = new ImageIcon(getClass().getResource("/icon/dangxuat.png"));
        imgThoat = new ImageIcon(getClass().getResource("/icon/thoat.png"));
        imgPhong = new ImageIcon(getClass().getResource("/icon/phong.png"));
        imgKhachHang = new ImageIcon(getClass().getResource("/icon/khachhang.png"));
        imgNhanVien = new ImageIcon(getClass().getResource("/icon/nhanvien.png"));
        imgDichVu = new ImageIcon(getClass().getResource("/icon/dichvu.png"));
        imgKhuyenMai = new ImageIcon(getClass().getResource("/icon/khuyenmai.png"));
        imgPhieuDatPhong = new ImageIcon(getClass().getResource("/icon/phieudatphong.png"));
        imgDatPhong = new ImageIcon(getClass().getResource("/icon/datphong.png"));
        imgHoaDon = new ImageIcon(getClass().getResource("/icon/hoadon.png"));
        imgDoanhThu = new ImageIcon(getClass().getResource("/icon/doanhthu.png"));
        imgThongKeKH = new ImageIcon(getClass().getResource("/icon/tkkhachhang.png"));

        JMenu hethong = new JMenu("Hệ thống");
        hethong.setIcon(resizeIcon(imghethong, 20, 20));
        JMenu danhmuc = new JMenu("Danh mục");
        danhmuc.setIcon(resizeIcon(imgdanhmuc, 20, 20));
        JMenu timkiem = new JMenu("Tìm kiếm");
        timkiem.setIcon(resizeIcon(imgtimkiem, 20, 20));
        JMenu thongke = new JMenu("Thống kê");
        thongke.setIcon(resizeIcon(imgthongke, 20, 20));
        JMenu xuly = new JMenu("Xử lý");
        xuly.setIcon(resizeIcon(imgxuly, 20, 20));

        JMenu doanhthu = new JMenu("Doanh thu");
        doanhthu.setIcon(resizeIcon(imgDoanhThu, 20, 20));
        doanhthu.add(new JMenuItem("Theo ngày"));
        doanhthu.add(new JMenuItem("Theo tháng"));
        doanhthu.add(new JMenuItem("Theo năm"));
        thongke.add(doanhthu);

        JMenuItem itemKhachHang = new JMenuItem("Khách hàng", resizeIcon(imgThongKeKH, 20, 20));
        thongke.add(itemKhachHang);

        JMenuBar menubar = new JMenuBar();
        menubar.add(hethong);
        menubar.add(danhmuc);
        menubar.add(timkiem);
        menubar.add(xuly);
        menubar.add(thongke);
        menubar.add(Box.createHorizontalGlue());

        setJMenuBar(menubar);
    }

    private ImageIcon resizeIcon(ImageIcon icon, int w, int h) {
        return new ImageIcon(icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH));
    }

    // ================== TAB NGÀY ==================
    private JPanel taoTabNgay() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel top = new JPanel();

        cboNam = new JComboBox<>(new Integer[]{2023, 2024, 2025});
        cboThang = new JComboBox<>();
        for (int i = 1; i <= 12; i++) cboThang.addItem(i);

        JButton btnThongKe = new JButton("Thống kê");
        top.add(new JLabel("Năm:"));
        top.add(cboNam);
        top.add(new JLabel("Tháng:"));
        top.add(cboThang);
        top.add(btnThongKe);

        pnlBieuDo = new JPanel(new BorderLayout());
        panel.add(top, BorderLayout.NORTH);
        panel.add(pnlBieuDo, BorderLayout.CENTER);

        btnThongKe.addActionListener(e -> {
            int nam = (int) cboNam.getSelectedItem();
            int thang = (int) cboThang.getSelectedItem();
            Map<Integer, Double> data = hoaDonDAO.thongKeTheoNgay(thang, nam);
            // Bổ sung ngày trống = 0 để hiển thị đủ 30 ngày
            for (int i = 1; i <= 31; i++) data.putIfAbsent(i, 0.0);
            pnlBieuDo.removeAll();
            pnlBieuDo.add(new BieuDoPanel(data, "Doanh thu theo ngày tháng " + thang + "/" + nam), BorderLayout.CENTER);
            pnlBieuDo.revalidate();
            pnlBieuDo.repaint();
        });
        return panel;
    }

    // ================== TAB THÁNG ==================
    private JPanel taoTabThang() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel top = new JPanel();

        JComboBox<Integer> cboNamThang = new JComboBox<>(new Integer[]{2023, 2024, 2025});
        JButton btnThongKeThang = new JButton("Thống kê");
        top.add(new JLabel("Năm:"));
        top.add(cboNamThang);
        top.add(btnThongKeThang);

        JPanel pnlBieuDoThang = new JPanel(new BorderLayout());
        panel.add(top, BorderLayout.NORTH);
        panel.add(pnlBieuDoThang, BorderLayout.CENTER);

        btnThongKeThang.addActionListener(e -> {
            int nam = (int) cboNamThang.getSelectedItem();
            Map<Integer, Double> data = hoaDonDAO.thongKeTheoThang(nam);
            for (int i = 1; i <= 12; i++) data.putIfAbsent(i, 0.0);
            pnlBieuDoThang.removeAll();
            pnlBieuDoThang.add(new BieuDoPanel(data, "Doanh thu các tháng trong năm " + nam), BorderLayout.CENTER);
            pnlBieuDoThang.revalidate();
            pnlBieuDoThang.repaint();
        });
        return panel;
    }

 // ================== BIỂU ĐỒ ==================
    class BieuDoPanel extends JPanel {
        private Map<Integer, Double> data;
        private String title;

        public BieuDoPanel(Map<Integer, Double> data, String title) {
            this.data = new TreeMap<>(data);
            this.title = title;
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
            int baseY = height - 100;
            int startX = 100;

            // === tăng khoảng cách giữa các cột ===
            int spacing = 25; // khoảng trống giữa các cột
            int barWidth = Math.max(15, (width - 200) / (data.size() * 2)); // cột hẹp hơn
            double max = Collections.max(data.values());

            // === Vẽ tiêu đề ===
            g2.setFont(new Font("Arial", Font.BOLD, 18));
            FontMetrics fm = g2.getFontMetrics();
            int titleWidth = fm.stringWidth(title);
            g2.drawString(title, (width - titleWidth) / 2, 40);

            // === Vẽ trục X và Y ===
            g2.setColor(Color.BLACK);
            g2.drawLine(80, baseY, width - 80, baseY);
            g2.drawLine(80, 80, 80, baseY);

            // === Vẽ từng cột ===
            int i = 0;
            for (var entry : data.entrySet()) {
                double value = entry.getValue();
                int barHeight = (int) (value / (max == 0 ? 1 : max) * (height - 200));
                int x = startX + i * (barWidth + spacing);
                int y = baseY - barHeight;

                // màu cột
                g2.setColor(new Color(72, 118, 255));
                g2.fillRoundRect(x, y, barWidth, barHeight, 5, 5);
                g2.setColor(Color.BLACK);
                g2.drawRoundRect(x, y, barWidth, barHeight, 5, 5);

                // giá trị doanh thu
                g2.setFont(new Font("Arial", Font.PLAIN, 11));
                String textValue = String.format("%.0f", value);
                g2.drawString(textValue, x + barWidth / 4, y - 5);

                // nhãn ngày/tháng
                g2.drawString(entry.getKey().toString(), x + barWidth / 4, baseY + 15);

                i++;
            }
        }
    }


    public static void main(String[] args) {
        new thongKe().setVisible(true);
    }
}
