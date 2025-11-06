package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

import DAO.DichVu_DAO;
import DAO.HoaDon_DAO;
import DAO.Login_DAO;

public class thongKe extends JFrame {
    private HoaDon_DAO hoaDonDAO = new HoaDon_DAO();
    private JComboBox<Integer> cboNam, cboThang;
    private JPanel pnlBieuDo;
    private JTabbedPane tabPane;

    // ===== Hình ảnh =====
	private JMenuBar menubar;
	private JMenu hethong;
	private JMenu danhmuc;
	private JMenu timkiem;
	private JMenu thongke;
	private JMenu xuly;
	private JMenuItem itemtrangchu;
	private JMenuItem itemtaikhoan;
	private JMenuItem itemtrogiup;
	private JMenuItem itemdangxuat;
	private JMenuItem itemthoat;
	private JMenuItem itemqlphong;
	private JMenuItem itemqlkhachhang;
	private JMenuItem itemqlnhanvien;
	private JMenuItem itemqldichvu;
	private JMenuItem itemkhuyenmai;
	private JMenuItem itemphieudatphong;
	private JMenuItem itemdatphong;
	private JMenuItem itemhoadon;
	private JMenuItem itemkhachhang;
	private JMenuItem itemDoanhThu;

	private ImageIcon imghethong;
	private ImageIcon imgdanhmuc;
	private ImageIcon imgtimkiem;
	private ImageIcon imgthongke;
	private ImageIcon imgxuly;
	private ImageIcon imgPhong;
	private ImageIcon imgKhachHang;
	private ImageIcon imgNhanVien;
	private ImageIcon imgDichVu;
	private ImageIcon imgKhuyenMai;
	private ImageIcon imgDatPhong;
	private ImageIcon imgHoaDon;
	private ImageIcon imgDoanhThu;
	private ImageIcon imgThongKeKH;
	private ImageIcon imgPhieuDatPhong;
	private ImageIcon imgTrangChu;
	private ImageIcon imgTaiKhoan;
	private ImageIcon imgTroGiup;
	private ImageIcon imgDangXuat;
	private ImageIcon imgThoat;
	private JMenuItem itemtimkiemkhachhang;
	private JMenuItem itemtimkiemnhanvien;
	private JMenuItem itemdatdichvu;
	private Login_DAO login_dao;
	 private DichVu_DAO dv_dao;

    public thongKe() {
        setTitle("📊 Thống kê doanh thu - Khách sạn Minh Tâm");
        setSize(1300, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    	setExtendedState(JFrame.MAXIMIZED_BOTH);

        // === Tạo Menu có icon ===
    	dv_dao = new DichVu_DAO();
        taoMenuBar();

        // === Tabs thống kê ===
        tabPane = new JTabbedPane();
        tabPane.setFont(new Font("Arial", Font.BOLD, 16));
        tabPane.addTab("Theo ngày", taoTabNgay());
        tabPane.addTab("Theo tháng", taoTabThang());
        tabPane.addTab("Theo năm", new BieuDoPanel(hoaDonDAO.thongKeTheoNam(), "Thống kê doanh thu theo năm"));
        add(tabPane, BorderLayout.CENTER);
        
        itemtrangchu.addActionListener(e->{
			dispose();
			new trangChu().setVisible(true);
		});
		itemqlphong.addActionListener(e->{
			dispose();
			new quanLyPhong().setVisible(true);
		});
		itemqlkhachhang.addActionListener(e->{
			dispose();
			new quanLyKhachHang().setVisible(true);
		});
		itemdatphong.addActionListener(e->{
			dispose();
	        new quanLyDatPhong().setVisible(true);
		});
		itemtrangchu.addActionListener(e->{
			dispose();
			new trangChu().setVisible(true);
		});
		
		itemkhachhang.addActionListener(e->{
			dispose();
			new quanLyKhachHang().setVisible(true);
		});
		thongke.addActionListener(e->{
			dispose();
			new thongKe().setVisible(true);
		});
    }

    // ================== TẠO MENU ==================
    private void taoMenuBar() {
    	// ===== Khai báo hình ảnh cho menu chính =====
    			imghethong = new ImageIcon(getClass().getResource("/icon/hethong.png"));
    			imgdanhmuc = new ImageIcon(getClass().getResource("/icon/danhmuc.png"));
    			imgtimkiem = new ImageIcon(getClass().getResource("/icon/timkiem.png"));
    			imgthongke = new ImageIcon(getClass().getResource("/icon/thongke.png"));
    			imgxuly    = new ImageIcon(getClass().getResource("/icon/xuly.png"));

    			// ===== Khai báo hình ảnh cho menu con =====
    			// Hệ thống
    			imgTrangChu = new ImageIcon(getClass().getResource("/icon/trangchu.png"));
    			imgTaiKhoan = new ImageIcon(getClass().getResource("/icon/taikhoan.png"));
    			imgTroGiup  = new ImageIcon(getClass().getResource("/icon/trogiup.png"));
    			imgDangXuat = new ImageIcon(getClass().getResource("/icon/dangxuat.png"));
    			imgThoat    = new ImageIcon(getClass().getResource("/icon/thoat.png"));

    			// Danh mục
    			imgPhong     = new ImageIcon(getClass().getResource("/icon/phong.png"));
    			imgKhachHang = new ImageIcon(getClass().getResource("/icon/khachhang.png"));
    			imgNhanVien  = new ImageIcon(getClass().getResource("/icon/nhanvien.png"));
    			imgDichVu    = new ImageIcon(getClass().getResource("/icon/dichvu.png"));
    			imgKhuyenMai = new ImageIcon(getClass().getResource("/icon/khuyenmai.png"));

    			// Tìm kiếm
    			imgPhieuDatPhong = new ImageIcon(getClass().getResource("/icon/phieudatphong.png"));

    			// Xử lý
    			imgDatPhong = new ImageIcon(getClass().getResource("/icon/datphong.png"));
    			imgHoaDon   = new ImageIcon(getClass().getResource("/icon/hoadon.png"));

    			// Thống kê
    			imgDoanhThu  = new ImageIcon(getClass().getResource("/icon/doanhthu.png"));
    			imgThongKeKH = new ImageIcon(getClass().getResource("/icon/tkkhachhang.png"));

    			
    			

    			//menu
    			hethong = new JMenu("Hệ thống");
    			hethong.setIcon(resizeIcon(imghethong, 20, 20));
    			danhmuc = new JMenu("Danh mục");
    			danhmuc.setIcon(resizeIcon(imgdanhmuc,20, 20));
    			timkiem = new JMenu("Tìm kiếm");
    			timkiem.setIcon(resizeIcon(imgtimkiem,20, 20));
    			thongke = new JMenu("Thống kê");
    			thongke.setIcon(resizeIcon(imgthongke,20, 20));
    			xuly = new JMenu("Xử lý");
    			xuly.setIcon(resizeIcon(imgxuly,20, 20));
    			//menuItem
    			//hethong
    			itemtrangchu = new JMenuItem("Trang chủ", resizeIcon(imgTrangChu, 20, 20));
    			itemtaikhoan = new JMenuItem("Tài khoản", resizeIcon(imgTaiKhoan, 20, 20));
    			itemtrogiup = new JMenuItem("Trợ giúp", resizeIcon(imgTroGiup, 20, 20));
    			itemdangxuat = new JMenuItem("Đăng xuất", resizeIcon(imgDangXuat, 20, 20));
    			itemthoat = new JMenuItem("Thoát", resizeIcon(imgThoat, 16, 16));
    			//danhmuc
    			itemqlphong = new JMenuItem("Quản lý phòng", resizeIcon(imgPhong, 20, 20));
    			itemqlkhachhang = new JMenuItem("Quản lý khách hàng", resizeIcon(imgKhachHang, 20, 20));
    			itemqlnhanvien = new JMenuItem("Quản lý nhân viên", resizeIcon(imgNhanVien, 20, 20));
    			itemqldichvu = new JMenuItem("Quản lý dịch vụ", resizeIcon(imgDichVu, 20, 20));
    			itemkhuyenmai = new JMenuItem("Khuyến mãi", resizeIcon(imgKhuyenMai, 20, 20));
    			//timkiem
    			itemphieudatphong = new JMenuItem("phiếu đặt phòng", resizeIcon(imgPhieuDatPhong, 20, 20));
    			itemtimkiemkhachhang = new JMenuItem("Khách hàng",resizeIcon(imgKhachHang, 20, 20));		
    			itemtimkiemnhanvien = new JMenuItem("Nhân viên",resizeIcon(imgNhanVien, 20, 20));
    			//xuly
    			itemdatphong = new JMenuItem("Đặt phòng", resizeIcon(imgDatPhong, 20, 20));
    			itemhoadon = new JMenuItem("Hóa đơn", resizeIcon(imgHoaDon, 20, 20));
    			itemdatdichvu = new JMenuItem("Đặt dịch vụ",resizeIcon(imgDichVu, 20, 20));
    			//thongke
    			itemDoanhThu = new JMenuItem("Doanh thu",resizeIcon(imgDatPhong, 20, 20));
    			
    		
    			itemkhachhang = new JMenuItem("Khách hàng");
    			itemkhachhang = new JMenuItem("Khách hàng",resizeIcon(imgThongKeKH , 20, 20));
    		
    			
    			
    			hethong.add(itemtrangchu);
    			hethong.add(itemtaikhoan);
    			hethong.add(itemtrogiup);
    			hethong.add(itemdangxuat);
    			hethong.add(itemthoat);
    			
    			danhmuc.add(itemqlphong);
    			danhmuc.add(itemqlkhachhang);
    			danhmuc.add(itemqlnhanvien);
    			danhmuc.add(itemqldichvu);
    			danhmuc.add(itemkhuyenmai);
    			
    			timkiem.add(itemphieudatphong);
    			timkiem.add(itemtimkiemkhachhang);
    			timkiem.add(itemtimkiemnhanvien);
    			
    			xuly.add(itemdatphong);
    			xuly.add(itemhoadon);
    			xuly.add(itemdatdichvu);
    			
    			
    			thongke.add(itemDoanhThu);
    			thongke.add(itemkhachhang);
    			
    			//menubar
    			menubar = new JMenuBar();
    			menubar.setPreferredSize(new Dimension(0, 35));
    			menubar.add(hethong);
    			menubar.add(danhmuc);
    			menubar.add(timkiem);
    			menubar.add(xuly);
    			menubar.add(thongke);
    			menubar.add(Box.createRigidArea(new Dimension(1100, 0)));

    			Image imgnhanvien = imgNhanVien.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
    			ImageIcon iconNhanVien = new ImageIcon(imgnhanvien);
    			
    			
    			String tenNV = login.tenNhanVien;
    			String chucVu = login.chucVu;
    			if (!chucVu.equalsIgnoreCase("Quản lý")) {
    				itemtimkiemnhanvien.hide();
    				itemqlnhanvien.hide();
    			}
    			JLabel lblNhanVien = new JLabel(chucVu+": "+ tenNV, iconNhanVien, JLabel.LEFT);
    			lblNhanVien.setFont(new Font("Arial", Font.BOLD, 18));

    			menubar.add(lblNhanVien);
    			setJMenuBar(menubar);

    			
    			
    			
    			// Tạo font chữ to hơn
    			Font menuFont = new Font("Arial", Font.BOLD, 16);
    			Font itemFont = new Font("Arial", Font.PLAIN, 16);

    			// Áp dụng cho menu chính
    			hethong.setFont(menuFont);
    			danhmuc.setFont(menuFont);
    			timkiem.setFont(menuFont);
    			thongke.setFont(menuFont);
    			xuly.setFont(menuFont);

    			// Áp dụng cho menu item
    			itemtrangchu.setFont(itemFont);
    			itemtaikhoan.setFont(itemFont);
    			itemtrogiup.setFont(itemFont);
    			itemdangxuat.setFont(itemFont);
    			itemthoat.setFont(itemFont);

    			itemqlphong.setFont(itemFont);
    			itemqlkhachhang.setFont(itemFont);
    			itemqlnhanvien.setFont(itemFont);
    			itemqldichvu.setFont(itemFont);
    			itemkhuyenmai.setFont(itemFont);

    			itemphieudatphong.setFont(itemFont);
    			itemtimkiemkhachhang.setFont(itemFont);
    			itemtimkiemnhanvien.setFont(itemFont);
    			
    			itemdatphong.setFont(itemFont);
    			itemhoadon.setFont(itemFont);
    			itemdatdichvu.setFont(itemFont);

    			itemDoanhThu.setFont(itemFont);

    			itemkhachhang.setFont(itemFont);
    			
    			itemdangxuat.addActionListener(e->{
    				dispose();
    				new login().setVisible(true);
    				
    			});
    			
    			itemthoat.addActionListener(e->{
    				if (JOptionPane.showConfirmDialog(null, "Bạn chắc chắn muốn thoát?", "ĐÓNG CHƯƠNG TRÌNH",
    				        JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
    					System.exit(0);
    				}
    			});

    			itemtrangchu.addActionListener(e->{
    				dispose();
    				new trangChu().setVisible(true);
    			});
    			itemqlphong.addActionListener(e->{
    				dispose();
    				new quanLyPhong().setVisible(true);
    			});
    			itemqlkhachhang.addActionListener(e->{
    				dispose();
    				new quanLyKhachHang().setVisible(true);
    			});
    			itemdatphong.addActionListener(e->{
    				dispose();
    		        new quanLyDatPhong().setVisible(true);
    			});
    			itemtrangchu.addActionListener(e->{
    				dispose();
    				new trangChu().setVisible(true);
    			});
    			
    			itemkhachhang.addActionListener(e->{
    				dispose();
    				new quanLyKhachHang().setVisible(true);
    			});
    			itemDoanhThu.addActionListener(e->{
    				dispose();
    				new thongKe().setVisible(true);
    			});
    			itemtimkiemkhachhang.addActionListener(e->{
    				dispose();
    				new timKiemKhachHang().setVisible(true);
    			});
    			itemqlnhanvien.addActionListener(e->{
    				dispose();
    				new quanlyNhanVien().setVisible(true);
    			});
    			itemqldichvu.addActionListener(e->{
    				dispose();
    				new quanlyDV(dv_dao).setVisible(true);
    			});
        
        
        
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