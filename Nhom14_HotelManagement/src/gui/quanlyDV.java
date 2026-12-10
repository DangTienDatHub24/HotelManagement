package gui;

import DAO.DichVu_DAO;
import DAO.LoaiDichVu_DAO;
import DAO.DonViTinh_DAO;
import connectDB.ConnectDB; 
import entity.DichVu;
import entity.LoaiDichVu;
import entity.DonViTinh;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.*;
import javax.swing.text.NumberFormatter;
import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.*;
import java.util.regex.Pattern;

public class quanlyDV extends JPanel {
    // ===== DAO =====
    private final DichVu_DAO dichVuDAO;
    private final LoaiDichVu_DAO ldvDAO;
    private final DonViTinh_DAO dvtDAO;

    // ===== Tìm & lọc =====
    private JTextField txtTim;
    private JComboBox<String> cboLocLoai;
    private JComboBox<String> cboLocDVT;

    // ===== Form =====
    private JTextField txtMaDV;
    private JTextField txtTenDV;
    private JFormattedTextField txtGiaDV;
    private JComboBox<LoaiDichVu> cboLoaiDV;
    private JComboBox<DonViTinh> cboDVT;
    private JButton btnThem, btnSua, btnXoa, btnMoi;

    // ===== Bảng =====
    private JTable tblDichVu;
    private DefaultTableModel model;
    private TableRowSorter<TableModel> sorter;

    public quanlyDV(DichVu_DAO dvDAO) {
        this.dichVuDAO = Objects.requireNonNull(dvDAO);
        this.ldvDAO = new LoaiDichVu_DAO();
        this.dvtDAO = new DonViTinh_DAO();

        ConnectDB.getInstance().connect();

        JPanel content = new JPanel(new BorderLayout(15, 15)); // Tăng khoảng cách chung
        content.setBackground(new Color(245, 245, 250));
        content.setBorder(new EmptyBorder(20, 20, 20, 20)); // Tăng padding tổng thể

        content.add(taoHeader(), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(15, 15)); // Tăng khoảng cách trong center
        center.setOpaque(false);
        center.add(taoForm(), BorderLayout.NORTH);
        center.add(taoBang(), BorderLayout.CENTER);
        content.add(center, BorderLayout.CENTER);

        content.add(taoThanhNut(), BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(content, BorderLayout.CENTER);

        ganSuKien();
        napNguonCombo();
        napDuLieuBang();
    }
    
    // --- KHÔNG CẦN CÁC HÀM TRUY CẬP TRANG KHÁC NỮA VÌ ĐÂY LÀ PANEL ---
    // ================== UI CẢI TIẾN ==================
    private JComponent taoHeader() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setOpaque(false);

        JLabel lblTitle = new JLabel("🛒 QUẢN LÝ DỊCH VỤ", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 30)); // Cỡ chữ lớn, thu hút
        lblTitle.setForeground(new Color(25, 25, 112)); 
        p.add(lblTitle, BorderLayout.NORTH);
        
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5)); // Tăng khoảng cách giữa các control
        filterPanel.setOpaque(false);
        filterPanel.setBorder(new EmptyBorder(10, 0, 0, 0)); 

        txtTim = oText(30); // Tăng kích thước ô tìm kiếm
        txtTim.putClientProperty("JTextField.placeholderText", "Tìm theo tên, mã loại, ĐVT...");
        
        cboLocLoai = createStyledComboBox(new String[]{"Tất cả"});
        cboLocDVT  = createStyledComboBox(new String[]{"Tất cả"});
        
        JLabel lblTim = nhan("Tìm kiếm:");
        lblTim.setFont(new Font("Arial", Font.PLAIN, 15));
        
        filterPanel.add(lblTim); filterPanel.add(txtTim);
        filterPanel.add(nhan("Loại DV:")); filterPanel.add(cboLocLoai);
        filterPanel.add(nhan("ĐVT:")); filterPanel.add(cboLocDVT);
        
        p.add(filterPanel, BorderLayout.CENTER);
        
        return trangTri(p); 
    }

    private JComponent taoForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        
        // Sử dụng màu border nhạt hơn, tiêu đề nổi bật
        form.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 250), 2, true), 
                "THÔNG TIN DỊCH VỤ", TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 18), new Color(0, 70, 190))); 

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(12, 15, 12, 15); 
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1.0;

        txtMaDV  = oText(18);
        txtTenDV = oText(18);
        
        NumberFormatter nf = new NumberFormatter(NumberFormat.getNumberInstance());
        nf.setAllowsInvalid(false);
        nf.setMinimum(0.0);
        txtGiaDV = createStyledFormattedText(nf);
        txtGiaDV.setValue(0.0); 

        cboLoaiDV = createStyledComboBox();
        cboDVT    = createStyledComboBox();
        
        // Gán Label cho các ComboBox (cần dùng `chonComboTheoMa` và `docForm` chính xác)
        ((JLabel)cboLoaiDV.getRenderer()).setHorizontalAlignment(SwingConstants.LEFT);
        ((JLabel)cboDVT.getRenderer()).setHorizontalAlignment(SwingConstants.LEFT);

        int y = 0;
        addRow(form, g, y++, "Mã DV (*)", txtMaDV, "Tên dịch vụ (*)", txtTenDV);
        addRow(form, g, y++, "Giá (VND) (*)", txtGiaDV, "Loại dịch vụ (*)", cboLoaiDV);
        addRow(form, g, y++, "Đơn vị tính (*)", cboDVT, "", new JLabel());

        return trangTri(form);
    }
    
    private JComponent taoBang() {
        String[] cols = {"Mã DV", "Tên dịch vụ", "Giá (VND)", "Mã loại DV", "Mã ĐVT"};
        model = new DefaultTableModel(cols, 0) { 
            @Override public boolean isCellEditable(int r, int c) { return false; } 
            @Override public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 2) return Double.class;
                return super.getColumnClass(columnIndex);
            }
        };
        tblDichVu = new JTable(model);

        // --- Cải tiến Table Header và Renderer ---
        JTableHeader hd = tblDichVu.getTableHeader();
        hd.setFont(new Font("Segoe UI", Font.BOLD, 15));
        hd.setBackground(new Color(0, 123, 255)); // Màu xanh sáng hơn
        hd.setForeground(Color.WHITE);
        hd.setReorderingAllowed(false);
        hd.setOpaque(false);
        
        tblDichVu.setRowHeight(32); // Chiều cao dòng lớn hơn
        tblDichVu.setGridColor(new Color(220, 220, 220));
        tblDichVu.setFont(new Font("Arial", Font.PLAIN, 14));
        tblDichVu.setSelectionBackground(new Color(193, 227, 255)); // Màu chọn rõ ràng
        tblDichVu.setSelectionForeground(Color.BLACK);

        // Renderer cho căn lề
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        
        // Áp dụng Renderer
        tblDichVu.getColumnModel().getColumn(2).setCellRenderer(rightRenderer); 
        tblDichVu.getColumnModel().getColumn(0).setCellRenderer(center);
        tblDichVu.getColumnModel().getColumn(3).setCellRenderer(center);
        tblDichVu.getColumnModel().getColumn(4).setCellRenderer(center);

        sorter = new TableRowSorter<>(tblDichVu.getModel());
        tblDichVu.setRowSorter(sorter);

        // Click dòng -> đổ form (Giữ nguyên logic)
        tblDichVu.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblDichVu.getSelectedRow() >= 0) {
                int r = tblDichVu.convertRowIndexToModel(tblDichVu.getSelectedRow());
                txtMaDV.setText(val(r,0));
                txtTenDV.setText(val(r,1));
                
                try {
                    NumberFormat nf = NumberFormat.getNumberInstance();
                    double gia = (double) model.getValueAt(r, 2);
                    txtGiaDV.setText(nf.format(gia));
                } catch (Exception ex) {
                    txtGiaDV.setText(val(r, 2));
                }
                
                chonComboTheoMa(cboLoaiDV, val(r,3));
                chonComboTheoMa(cboDVT,    val(r,4));
                txtMaDV.setEnabled(false);
            }
        });

        JScrollPane sp = new JScrollPane(tblDichVu);
        sp.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1, true)); // Border nhạt hơn
        return trangTri(sp);
    }

    private JComponent taoThanhNut() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 15)); // Tăng khoảng cách nút và padding
        bar.setOpaque(false);

        btnThem = btn("➕ THÊM",  new Color(40, 167, 69), Color.WHITE);
        btnSua  = btn("✏️ SỬA",   new Color(255, 193, 7),  Color.BLACK);
        btnXoa  = btn("🗑️ XÓA",   new Color(220, 53, 69),  Color.WHITE);
        btnMoi  = btn("🔄 LÀM MỚI",   new Color(108, 117, 125), Color.WHITE); // Đổi tên nút

        bar.add(btnThem); bar.add(btnSua); bar.add(btnXoa); bar.add(btnMoi);
        return trangTri(bar);
    }
    
    // --- CÁC HÀM HỖ TRỢ UI ĐƯỢC CẬP NHẬT ---
    private JComboBox createStyledComboBox() {
        JComboBox combo = new JComboBox();
        combo.setFont(new Font("Arial", Font.PLAIN, 14));
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(combo.getPreferredSize().width, 34)); // Chiều cao cố định
        return combo;
    }
    
    private JComboBox<String> createStyledComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(new Font("Arial", Font.PLAIN, 14));
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(combo.getPreferredSize().width, 34));
        return combo;
    }
    
    private JFormattedTextField createStyledFormattedText(NumberFormatter nf) {
        JFormattedTextField t = new JFormattedTextField(nf);
        t.setColumns(18);
        t.setFont(new Font("Arial", Font.PLAIN, 14));
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(6, 8, 6, 8)
        ));
        t.setBackground(new Color(250,250,255));
        return t;
    }

    private void addRow(JPanel p, GridBagConstraints g, int row,
                        String lb1, JComponent c1, String lb2, JComponent c2) {
        g.gridy = row;
        g.gridx = 0; g.weightx = 0; p.add(nhan(lb1), g);
        g.gridx = 1; g.weightx = 1; p.add(c1, g);
        g.gridx = 2; g.weightx = 0; p.add(nhan(lb2), g);
        g.gridx = 3; g.weightx = 1; p.add(c2, g);
    }

    private JPanel trangTri(JComponent inner) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.white);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210,210,210),1,true), // Border nhẹ hơn
                new EmptyBorder(15,15,15,15) // Tăng padding nội dung
        ));
        card.add(inner, BorderLayout.CENTER);
        return card;
    }

    private JTextField oText(int cols) {
        JTextField t = new JTextField(cols);
        t.setFont(new Font("Arial", Font.PLAIN, 14));
        t.setBackground(new Color(250,250,255));
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200,200,200),1,true),
                new EmptyBorder(6,8,6,8)
        ));
        return t;
    }
    private JLabel nhan(String s){ JLabel l=new JLabel(s); l.setFont(new Font("Segoe UI", Font.BOLD, 15)); return l; } // Font Label lớn hơn
    private JButton btn(String text, Color bg, Color fg){
        JButton b=new JButton(text); b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 16)); // Font nút lớn và rõ ràng
        b.setBackground(bg); b.setForeground(fg);
        b.setBorder(new EmptyBorder(12,25,12,25)); // Padding lớn hơn nhiều
        b.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Thêm con trỏ tay
        
        Color hover = bg.darker();
        Color original = bg;
        b.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { b.setBackground(hover); }
            @Override
            public void mouseExited(MouseEvent e) { b.setBackground(original); }
        });
        
        return b;
    }

    // ================== SỰ KIỆN & DATA (GIỮ NGUYÊN LOGIC) ==================
    // ... (Giữ nguyên các hàm ganSuKien, apLoc, napNguonCombo, napDuLieuBang, 
    //      CRUD: xuLyThem, xuLySua, xuLyXoa, 
    //      Hỗ trợ: kiemTraNhap, docForm, lamMoiForm, chonComboTheoMa, val, baoLoi, thongBao)
    
    private void ganSuKien() {
        // Tìm & lọc realtime
        DocumentListener dl = new DocumentListener() {
            private void apply(){ apLoc(); }
            @Override public void insertUpdate(DocumentEvent e) { apply(); }
            @Override public void removeUpdate(DocumentEvent e) { apply(); }
            @Override public void changedUpdate(DocumentEvent e) { apply(); }
        };
        txtTim.getDocument().addDocumentListener(dl);
        cboLocLoai.addActionListener(e -> apLoc());
        cboLocDVT.addActionListener(e -> apLoc());

        // CRUD
        btnMoi.addActionListener(e -> lamMoiForm());
        btnThem.addActionListener(e -> xuLyThem());
        btnSua.addActionListener(e -> xuLySua());
        btnXoa.addActionListener(e -> xuLyXoa());

        // Enter -> như Tab
        KeyAdapter enterAsTab = new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    KeyboardFocusManager.getCurrentKeyboardFocusManager().focusNextComponent();
                    e.consume();
                }
            }
        };
        txtMaDV.addKeyListener(enterAsTab);
        txtTenDV.addKeyListener(enterAsTab);
        txtGiaDV.addKeyListener(enterAsTab);
        cboLoaiDV.addKeyListener(enterAsTab); 
        cboDVT.addKeyListener(enterAsTab); 
    }

    private void apLoc() {
        String kw = txtTim.getText().trim();
        int idxLoai = cboLocLoai.getSelectedIndex(); 
        int idxDVT  = cboLocDVT.getSelectedIndex();

        List<RowFilter<Object, Object>> filters = new ArrayList<>();

        if (!kw.isEmpty()) {
            RowFilter<Object, Object> fTen  = RowFilter.regexFilter("(?i)" + Pattern.quote(kw), 1);
            RowFilter<Object, Object> fMaLoai = RowFilter.regexFilter("(?i)" + Pattern.quote(kw), 3);
            RowFilter<Object, Object> fMaDVT  = RowFilter.regexFilter("(?i)" + Pattern.quote(kw), 4);
            filters.add(RowFilter.orFilter(Arrays.asList(fTen, fMaLoai, fMaDVT)));
        }
        if (idxLoai > 0) {
            String maloai = Objects.toString(cboLocLoai.getSelectedItem(), "");
            filters.add(RowFilter.regexFilter("^" + Pattern.quote(maloai) + "$", 3));
        }
        if (idxDVT > 0) {
            String madvt = Objects.toString(cboLocDVT.getSelectedItem(), "");
            filters.add(RowFilter.regexFilter("^" + Pattern.quote(madvt) + "$", 4));
        }
        sorter.setRowFilter(filters.isEmpty() ? null : RowFilter.andFilter(filters));
    }

    private void napNguonCombo() {
        DefaultComboBoxModel<LoaiDichVu> mLoai = new DefaultComboBoxModel<>();
        ldvDAO.getAll().forEach(mLoai::addElement);
        cboLoaiDV.setModel(mLoai);

        DefaultComboBoxModel<DonViTinh> mDVT = new DefaultComboBoxModel<>();
        dvtDAO.getAll().forEach(mDVT::addElement);
        cboDVT.setModel(mDVT);

        cboLocLoai.removeAllItems(); cboLocLoai.addItem("Tất cả");
        ldvDAO.getAll().forEach(ldv -> cboLocLoai.addItem(ldv.getMaLoaiDV()));

        cboLocDVT.removeAllItems();  cboLocDVT.addItem("Tất cả");
        dvtDAO.getAll().forEach(dvt -> cboLocDVT.addItem(dvt.getMaDVT()));
    }

    private void napDuLieuBang() {
        model.setRowCount(0);
        List<DichVu> ds = dichVuDAO.getAllDichVu();
        for (DichVu dv : ds) {
            model.addRow(new Object[] {
                    dv.getMaDV(),
                    dv.getTenDV(),
                    dv.getGiaDV(), 
                    dv.getLoaiDichVu() != null ? dv.getLoaiDichVu().getMaLoaiDV() : "",
                    dv.getDonViTinh()  != null ? dv.getDonViTinh().getMaDVT()      : ""
            });
        }
        lamMoiForm();
        if (sorter == null) sorter = new TableRowSorter<>(tblDichVu.getModel());
        tblDichVu.setRowSorter(sorter);
    }

    private void xuLyThem() {
        Optional<String> loi = kiemTraNhap(true);
        if (loi.isPresent()) { baoLoi(loi.get()); return; }

        DichVu dv = docForm();
        if (dichVuDAO.themDichVu(dv)) {
            model.addRow(new Object[]{
                    dv.getMaDV(), dv.getTenDV(), dv.getGiaDV(), 
                    dv.getLoaiDichVu().getMaLoaiDV(), dv.getDonViTinh().getMaDVT()
            });
            if (((DefaultComboBoxModel<String>) cboLocLoai.getModel()).getIndexOf(dv.getLoaiDichVu().getMaLoaiDV()) == -1)
                cboLocLoai.addItem(dv.getLoaiDichVu().getMaLoaiDV());
            if (((DefaultComboBoxModel<String>) cboLocDVT.getModel()).getIndexOf(dv.getDonViTinh().getMaDVT()) == -1)
                cboLocDVT.addItem(dv.getDonViTinh().getMaDVT());

            lamMoiForm();
            thongBao("Đã thêm dịch vụ!");
        } else {
            baoLoi("Không thêm được. Kiểm tra mã trùng hoặc kết nối CSDL.");
        }
    }

    private void xuLySua() {
        int viewRow = tblDichVu.getSelectedRow();
        if (viewRow < 0) { thongBao("Hãy chọn một dòng để sửa."); return; }

        Optional<String> loi = kiemTraNhap(false);
        if (loi.isPresent()) { baoLoi(loi.get()); return; }

        DichVu dv = docForm();
        if (dichVuDAO.suaDichVu(dv)) {
            int r = tblDichVu.convertRowIndexToModel(viewRow);
            model.setValueAt(dv.getTenDV(), r, 1);
            model.setValueAt(dv.getGiaDV(), r, 2); 
            model.setValueAt(dv.getLoaiDichVu().getMaLoaiDV(), r, 3);
            model.setValueAt(dv.getDonViTinh().getMaDVT(), r, 4);
            thongBao("Đã cập nhật dịch vụ!");
        } else {
            baoLoi("Cập nhật không thành công.");
        }
    }

    private void xuLyXoa() {
        int viewRow = tblDichVu.getSelectedRow();
        if (viewRow < 0) { thongBao("Hãy chọn một dòng để xóa."); return; }

        int r = tblDichVu.convertRowIndexToModel(viewRow);
        String ma = val(r, 0);
        if (JOptionPane.showConfirmDialog(this, "Xóa dịch vụ " + ma + "?", "Xác nhận",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (dichVuDAO.xoaDichVu(ma)) {
                model.removeRow(r);
                lamMoiForm();
                thongBao("Đã xóa dịch vụ!");
            } else {
                baoLoi("Xóa không thành công. Dịch vụ có thể đã được sử dụng.");
            }
        }
    }

    private Optional<String> kiemTraNhap(boolean checkMaTrung) {
        String ma    = txtMaDV.getText().trim();
        String ten   = txtTenDV.getText().trim();
        Object giaO = txtGiaDV.getValue(); 
        
        LoaiDichVu ldv = (LoaiDichVu) cboLoaiDV.getSelectedItem();
        DonViTinh  dvt = (DonViTinh)  cboDVT.getSelectedItem();

        if (ma.isEmpty() || ten.isEmpty() || giaO == null || ldv == null || dvt == null)
            return Optional.of("Vui lòng nhập đầy đủ Mã, Tên, Giá, Loại và ĐVT.");

        if (giaO instanceof Long) { 
             if ((long)giaO <= 0) return Optional.of("Giá phải lớn hơn 0.");
        } else if (giaO instanceof Double) {
             if ((double)giaO <= 0) return Optional.of("Giá phải lớn hơn 0.");
        } else {
            return Optional.of("Giá không hợp lệ.");
        }

        if (!ma.matches("DV\\d{3}"))
             return Optional.of("Mã dịch vụ phải theo định dạng DVxxx (ví dụ: DV001).");
        
        if (checkMaTrung) {
            if (dichVuDAO.timDichVuTheoMa(ma) != null)
                 return Optional.of("Mã dịch vụ đã tồn tại trong CSDL.");
        }
        return Optional.empty();
    }

    private DichVu docForm() {
        double gia = ((Number) txtGiaDV.getValue()).doubleValue();
        
        LoaiDichVu ldv = (LoaiDichVu) cboLoaiDV.getSelectedItem();
        DonViTinh  dvt = (DonViTinh)  cboDVT.getSelectedItem();
        return new DichVu(
                txtMaDV.getText().trim(),
                txtTenDV.getText().trim(),
                gia,
                ldv, dvt
        );
    }

    private void lamMoiForm() {
        txtMaDV.setText(""); txtTenDV.setText(""); 
        txtGiaDV.setValue(0.0); 
        
        if (cboLoaiDV.getItemCount() > 0) cboLoaiDV.setSelectedIndex(0);
        if (cboDVT.getItemCount() > 0)    cboDVT.setSelectedIndex(0);
        txtMaDV.setEnabled(true);
        tblDichVu.clearSelection();
        txtMaDV.requestFocus();
    }

    private void chonComboTheoMa(JComboBox<?> combo, String ma) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            Object it = combo.getItemAt(i);
            if (it instanceof LoaiDichVu ldv && ldv.getMaLoaiDV().equalsIgnoreCase(ma)) {
                combo.setSelectedIndex(i); return;
            }
            if (it instanceof DonViTinh dvt && dvt.getMaDVT().equalsIgnoreCase(ma)) {
                combo.setSelectedIndex(i); return;
            }
        }
    }

    private String val(int r, int c) {
        Object v = model.getValueAt(r, c);
        if (c == 2 && v instanceof Double) {
             return String.format("%,.0f", (Double)v);
        }
        return v == null ? "" : v.toString();
    }

    private void baoLoi(String m){ JOptionPane.showMessageDialog(this, m, "Lỗi", JOptionPane.ERROR_MESSAGE); }
    private void thongBao(String m){ JOptionPane.showMessageDialog(this, m, "Thông báo", JOptionPane.INFORMATION_MESSAGE); }
}