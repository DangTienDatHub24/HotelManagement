package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import DAO.DichVu_DAO;
import DAO.LoaiPhong_DAO;
import DAO.QuanLyPhong_DAO;
import connectDB.ConnectDB;
import entity.LoaiPhong;
import entity.Phong;

public class quanLyPhong extends JPanel implements ActionListener {
    private JTextField txtMaPhong, txtSoPhong, txtTang, txtSearch;
    private JComboBox<String> cbLoaiPhong;
    private JComboBox<String> cbTrangThai;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnTimKiem;
    private JTable table;
    private DefaultTableModel model;

    private QuanLyPhong_DAO phongDAO;
    private LoaiPhong_DAO loaiPhongDAO;
    
    // Xóa tất cả các biến liên quan đến Menu bar/Icon/LoginDAO/DichVu_DAO

    public quanLyPhong() {
        // Cấu hình Panel chính
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 248, 252)); // Nền sáng
        setBorder(new EmptyBorder(15, 15, 15, 15));

        // ====== Kết nối DB & DAO ======
        ConnectDB.getInstance().connect();
        phongDAO = new QuanLyPhong_DAO();
        loaiPhongDAO = new LoaiPhong_DAO();

        // ====== Tiêu đề ======
        JLabel lblTitle = new JLabel("QUẢN LÝ PHÒNG KHÁCH SẠN", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new Color(25, 25, 112));
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setOpaque(false);
        pnlHeader.add(lblTitle, BorderLayout.WEST);
        add(pnlHeader, BorderLayout.NORTH);

        // ====== Panel Trung tâm (Form + Table) ======
        JPanel pnlCenter = new JPanel(new GridLayout(1, 2, 15, 0));
        pnlCenter.setOpaque(false);
        
        // --- 1. Panel Thông tin phòng (Trái) ---
        JPanel pnlLeft = buildFormPanel();
        
        // --- 2. Panel Danh sách phòng (Phải) ---
        JPanel pnlRight = buildTablePanel();

        pnlCenter.add(pnlLeft);
        pnlCenter.add(pnlRight);
        
        add(pnlCenter, BorderLayout.CENTER);

        // ====== Sự kiện ======
        initActions();
        
//        loadData();
    }
    
    // ================= UI Component Builders =================
    
    private JPanel buildFormPanel() {
    	JPanel pnlLeft = new JPanel(new BorderLayout(0, 15));
        pnlLeft.setBorder(BorderFactory.createCompoundBorder(
        	    new LineBorder(new Color(150, 180, 220), 2, true),
        	    new EmptyBorder(20, 20, 20, 20)
        	));
        pnlLeft.setBackground(Color.WHITE);

        // Tiêu đề form
        JLabel lblFormTitle = new JLabel("Thông tin phòng", SwingConstants.CENTER);
        lblFormTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblFormTitle.setForeground(new Color(25, 25, 112));
        pnlLeft.add(lblFormTitle, BorderLayout.NORTH);

        // ====== Panel nhập dữ liệu (Center) ======
        JPanel pnlForm = new JPanel(new GridLayout(5, 2, 15, 15));
        pnlForm.setOpaque(false);
        Font fLabel = new Font("Segoe UI", Font.BOLD, 14);

        txtMaPhong = createTextField(false);
        txtSoPhong = createTextField(true);
        txtTang = createTextField(true);

        cbLoaiPhong = createComboBox();
        loadLoaiPhongData();
        
        cbTrangThai = createComboBox();
//        loadTrangThaiData();
        cbTrangThai.setEnabled(false); // Trạng thái thường do hệ thống thay đổi

        pnlForm.add(createLabel("Mã phòng:", fLabel));
        pnlForm.add(txtMaPhong);
        pnlForm.add(createLabel("Số phòng:", fLabel));
        pnlForm.add(txtSoPhong);
        pnlForm.add(createLabel("Loại phòng:", fLabel));
        pnlForm.add(cbLoaiPhong);
        pnlForm.add(createLabel("Trạng thái:", fLabel));
        pnlForm.add(cbTrangThai);
        pnlForm.add(createLabel("Tầng:", fLabel));
        pnlForm.add(txtTang);
        
        // Đặt mặc định trạng thái
        cbTrangThai.setSelectedItem(findTrangThai("Sẵn sàng"));


        // ====== Nút chức năng (South) ======
        JPanel pnlButtons = new JPanel(new GridLayout(1, 4, 15, 0));
        pnlButtons.setOpaque(false);
        pnlButtons.setBorder(new EmptyBorder(20, 0, 0, 0));

        btnThem = createButton("➕ Thêm", new Color(40, 167, 69)); // Success green
        btnSua = createButton("✏️ Sửa", new Color(0, 123, 255)); // Primary blue
        btnXoa = createButton("🗑️ Xóa/Ẩn", new Color(220, 53, 69)); // Danger red
        btnLamMoi = createButton("🔄 Làm mới", new Color(108, 117, 125)); // Secondary gray

        pnlButtons.add(btnThem);
        pnlButtons.add(btnSua);
        pnlButtons.add(btnXoa);
        pnlButtons.add(btnLamMoi);
        
        pnlLeft.add(pnlForm, BorderLayout.CENTER);
        pnlLeft.add(pnlButtons, BorderLayout.SOUTH);
        
        return pnlLeft;
    }
    
    private JPanel buildTablePanel() {
    	JPanel pnlRight = new JPanel(new BorderLayout(0, 10));
        pnlRight.setBorder(BorderFactory.createCompoundBorder(
        	    new LineBorder(new Color(150, 180, 220), 2, true),
        	    new EmptyBorder(20, 10, 10, 10)
        	));
        pnlRight.setBackground(Color.WHITE);

        // ====== Thanh tìm kiếm (North) ======
        JPanel pnlSearch = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        pnlSearch.setOpaque(false);
        txtSearch = new JTextField(20);
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnTimKiem = createButton("🔍 Tìm kiếm", new Color(23, 162, 184)); // Info Cyan
        
        pnlSearch.add(new JLabel("Tìm phòng:"));
        pnlSearch.add(txtSearch);
        pnlSearch.add(btnTimKiem);
        pnlRight.add(pnlSearch, BorderLayout.NORTH);
        
        // ====== Bảng (Center) ======
        String[] cols = {"Mã phòng", "Số phòng", "Loại phòng", "Trạng thái", "Tầng", "Hoạt động"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        
        // Cải thiện giao diện bảng
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setBackground(new Color(255, 255, 255));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(25, 25, 112)); // Header màu đậm
        table.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new LineBorder(new Color(200, 200, 200), 1));
        pnlRight.add(scroll, BorderLayout.CENTER);
        
        return pnlRight;
    }
    
    // ================= Helper methods for UI =================
    private JTextField createTextField(boolean editable) {
        JTextField txt = new JTextField(15);
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txt.setEditable(editable);
        txt.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(170, 170, 170), 1, true),
            new EmptyBorder(5, 8, 5, 8)
        ));
        txt.setBackground(new Color(255, 255, 255));
        return txt;
    }
    
    private JComboBox<String> createComboBox() {
    	JComboBox<String> cb = new JComboBox<>();
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        cb.setBackground(Color.WHITE);
        cb.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(170, 170, 170), 1, true),
            new EmptyBorder(5, 5, 5, 5)
        ));
        return cb;
    }

    private JLabel createLabel(String text, Font f) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(f);
        lbl.setForeground(new Color(50, 50, 50));
        return lbl;
    }

    private JButton createButton(String text, Color c) {
        JButton btn = new JButton(text);
        btn.setBackground(c);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(140, 40));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15)); // Đổi thành EmptyBorder để tránh đường viền dày
        
        // Hiệu ứng hover (Optional)
        Color hoverColor = c.darker();
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(hoverColor); }
            public void mouseExited(MouseEvent e) { btn.setBackground(c); }
        });
        return btn;
    }
    
    // ================= Data Loaders =================
    
    private void loadLoaiPhongData() {
        cbLoaiPhong.removeAllItems();
        List<LoaiPhong> list = loaiPhongDAO.getAllLoaiPhong();
        for (LoaiPhong lp : list) {
            cbLoaiPhong.addItem(lp.getTenLoaiPhong());
        }
    }
    
//    private void loadTrangThaiData() {
//    	cbTrangThai.removeAllItems();
//        List<TrangThaiPhong> list = trangThaiDAO.getAllTrangThaiPhong();
//        for (TrangThaiPhong t : list) {
//            cbTrangThai.addItem(t.getTenTrangThai());
//        }
//    }
//
//    private void loadData() {
//        model.setRowCount(0);
//        List<Phong> ds = phongDAO.getAllPhong();
//        for (Phong p : ds) {
//            if (p.isHoatDong()) { // Chỉ hiển thị phòng đang hoạt động
//                model.addRow(new Object[]{
//                        p.getMaPhong(),
//                        p.getSoPhong(),
//                        p.getLoaiPhong().getTenLoaiPhong(),
//                        p.getTrangThai().getTenTrangThai(),
//                        p.getTang(),
//                        p.isHoatDong() ? "Đang hoạt động" : "Ẩn"
//                });
//            }
//        }
//    }

    private void clearForm() {
        txtMaPhong.setText(phongDAO.taoMaPhong()); // Tạo mã mới
        txtSoPhong.setText("");
        txtTang.setText("");
        cbLoaiPhong.setSelectedIndex(0);
        cbTrangThai.setSelectedItem(findTrangThai("Sẵn sàng"));
        txtMaPhong.setEnabled(false); // Luôn giữ mã phòng không sửa được
        btnThem.setEnabled(true);
        btnSua.setEnabled(false);
        btnXoa.setEnabled(false);
        table.clearSelection();
    }

    private String findLoai(String ten) {
        for (int i = 0; i < cbLoaiPhong.getItemCount(); i++) {
            if (cbLoaiPhong.getItemAt(i).equals(ten))
                return cbLoaiPhong.getItemAt(i);
        }
        return "";
    }

    private String findTrangThai(String ten) {
        for (int i = 0; i < cbTrangThai.getItemCount(); i++) {
            if (cbTrangThai.getItemAt(i).equals(ten))
                return cbTrangThai.getItemAt(i);
        }
        return "";
    }
    
    private void initActions() {
    	btnThem.addActionListener(this);
        btnSua.addActionListener(this);
        btnXoa.addActionListener(this);
        btnLamMoi.addActionListener(this);
        btnTimKiem.addActionListener(this);
        
        // Khởi tạo trạng thái ban đầu
        txtMaPhong.setText(phongDAO.taoMaPhong());
        txtMaPhong.setEnabled(false);
        btnSua.setEnabled(false);
        btnXoa.setEnabled(false);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = table.getSelectedRow();
                if (r != -1) {
                	txtMaPhong.setText(model.getValueAt(r, 0).toString());
                    txtSoPhong.setText(model.getValueAt(r, 1).toString());
                    cbLoaiPhong.setSelectedItem(findLoai(model.getValueAt(r, 2).toString()));
                    cbTrangThai.setSelectedItem(findTrangThai(model.getValueAt(r, 3).toString()));
                    txtTang.setText(model.getValueAt(r, 4).toString());
                    
                    btnThem.setEnabled(false);
                    btnSua.setEnabled(true);
                    btnXoa.setEnabled(true);
                } else {
                	clearForm();
                }
            }
        });
    }

//    // ================= Xử lý nút =================
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        Object src = e.getSource();
//
//        if (src == btnThem) {
//        	if (!validateInput()) return;
//            String maPhong = phongDAO.taoMaPhong();
//            String soPhong = txtSoPhong.getText().trim();
//            int tang = Integer.parseInt(txtTang.getText().trim());
//            String  loai =  cbLoaiPhong.getSelectedItem().toString();
//            String tthai = cbTrangThai.getSelectedItem().toString();
////            TrangThaiPhong tt = new TrangThaiPhong();
//            String maLoaiPhong =  phongDAO.getMaLoaiPhongTheoTenLoai(loai);
//            LoaiPhong lp = new LoaiPhong();
//            lp.setTenLoaiPhong(loai);
//            lp.setMaLoaiPhong(maLoaiPhong);
//            tt.setTenTrangThai(tthai);
//            String maTrangThai = phongDAO.getMaTrangThaiTheoTenTrangThai(tthai);
//            tt.setMaTrangThai(maTrangThai);
//            Phong p = new Phong(maPhong, soPhong, lp, tt, tang, true);
//            if (phongDAO.themPhong(p)) {
//                JOptionPane.showMessageDialog(this, "✅ Thêm phòng thành công!");
//                loadData();
//                clearForm();
//            } else {
//                JOptionPane.showMessageDialog(this, "❌ Lỗi thêm phòng!");
//            }
//        }
//
//        else if (src == btnSua) {
//            if (txtMaPhong.getText().isEmpty()) {
//                JOptionPane.showMessageDialog(this, "⚠️ Chọn phòng cần sửa!");
//                return;
//            }
//            String maPhong = txtMaPhong.getText();
//            String soPhong = txtSoPhong.getText().trim();
//            int tang = Integer.parseInt(txtTang.getText().trim());
//            LoaiPhong loai = (LoaiPhong) cbLoaiPhong.getSelectedItem();
//            TrangThaiPhong tt = (TrangThaiPhong) cbTrangThai.getSelectedItem();
//
//            Phong p = new Phong(maPhong, soPhong, loai, tt, tang, true);
//            if (phongDAO.suaPhong(p)) {
//                JOptionPane.showMessageDialog(this, "✅ Cập nhật thành công!");
//                loadData();
//            } else JOptionPane.showMessageDialog(this, "❌ Lỗi cập nhật!");
//        }
//
//        else if (src == btnXoa) {
//            int row = table.getSelectedRow();
//            if (row == -1) {
//                JOptionPane.showMessageDialog(this, "⚠️ Chọn phòng cần ẩn!");
//                return;
//            }
//            String maPhong = model.getValueAt(row, 0).toString();
//            if (phongDAO.anPhong(maPhong)) {
//                JOptionPane.showMessageDialog(this, "🗑️ Phòng đã được ẩn!");
//                loadData();
//            } else JOptionPane.showMessageDialog(this, "❌ Lỗi khi ẩn phòng!");
//        }
//
//        else if (src == btnLamMoi) {
//            clearForm();
//            loadData();
//        }
//
//        else if (src == btnTimKiem) {
//            String kw = txtSearch.getText().trim();
//            if (kw.isEmpty()) {
//                loadData();
//                return;
//            }
//            List<Phong> ds = phongDAO.getAllPhong();
//            model.setRowCount(0);
//            for (Phong p : ds) {
//                if (p.getSoPhong().contains(kw))
//                    model.addRow(new Object[]{
//                            p.getMaPhong(), p.getSoPhong(),
//                            p.getLoaiPhong().getTenLoaiPhong(), p.getTrangThai().getTenTrangThai(),
//                            p.getTang(), p.isHoatDong() ? "Đang hoạt động" : "Ẩn"});
//            }
//        }
//    }
 // ... (trong phương thức validateInput)
    private boolean validateInput() {
        String soPhong = txtSoPhong.getText().trim();
        String tangStr = txtTang.getText().trim(); // Lấy giá trị chuỗi
        
        // Kiểm tra trường trống
        if (soPhong.isEmpty() || tangStr.isEmpty()) { // tangStr.isEmpty() sẽ bắt được ""
            JOptionPane.showMessageDialog(this, "Số phòng và Tầng không được để trống!", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        // ... (kiểm tra regex cho soPhong)

        // Kiểm tra NumberFormatException
        try {
            int tang = Integer.parseInt(tangStr);
            if (tang <= 0 || tang > 100) {
                // ... (báo lỗi nếu số không hợp lệ)
                return false;
            }
        } catch (NumberFormatException e) { 
            // Trường hợp này chỉ xảy ra nếu người dùng nhập ký tự (vd: "abc") 
            // vì trường hợp chuỗi rỗng đã bị bắt ở trên.
            JOptionPane.showMessageDialog(this, "Tầng phải là một số nguyên!", "Lỗi", JOptionPane.WARNING_MESSAGE);
            txtTang.requestFocus();
            return false;
        }
        
        return true;
    }
}