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
    private final DonViTinh_DAO  dvtDAO;

    // ===== Tìm & lọc =====
    private JTextField txtTim;
    private JComboBox<String> cboLocLoai;  // lọc theo mã loại
    private JComboBox<String> cboLocDVT;   // lọc theo mã đơn vị tính

    // ===== Form =====
    private JTextField txtMaDV;
    private JTextField txtTenDV;
    private JFormattedTextField txtGiaDV;
    private JComboBox<LoaiDichVu> cboLoaiDV; // chọn đối tượng LoaiDichVu
    private JComboBox<DonViTinh>  cboDVT;    // chọn đối tượng DonViTinh

    private JButton btnThem, btnSua, btnXoa, btnMoi;

    // ===== Bảng =====
    private JTable tblDichVu;
    private DefaultTableModel model;
    private TableRowSorter<TableModel> sorter;

    public quanlyDV(DichVu_DAO dvDAO) {
        this.dichVuDAO = Objects.requireNonNull(dvDAO);
        this.ldvDAO    = new LoaiDichVu_DAO();
        this.dvtDAO    = new DonViTinh_DAO();

        setLayout(new BorderLayout(12, 12));
        setBackground(new Color(245, 245, 250));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        add(taoHeader(), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setOpaque(false);
        center.add(taoForm(), BorderLayout.NORTH);
        center.add(taoBang(), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        add(taoThanhNut(), BorderLayout.SOUTH);

        ganSuKien();
        napNguonCombo(); // đổ dữ liệu Loại DV & ĐVT
        napDuLieuBang(); // đổ dữ liệu DV
    }

    // ================== UI ==================
    private JComponent taoHeader() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setOpaque(false);

        JLabel lblTitle = new JLabel("QUẢN LÝ DỊCH VỤ");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(52, 58, 64));
        p.add(trangTri(lblTitle), BorderLayout.WEST);

        JPanel tools = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        tools.setOpaque(false);

        txtTim = oText(24);
        txtTim.putClientProperty("JTextField.placeholderText", "Tìm theo tên / mã loại / mã ĐVT...");

        cboLocLoai = new JComboBox<>(new String[]{"Tất cả"});
        cboLocDVT  = new JComboBox<>(new String[]{"Tất cả"});

        tools.add(new JLabel("Tìm:")); tools.add(txtTim);
        tools.add(new JLabel("Mã loại:")); tools.add(cboLocLoai);
        tools.add(new JLabel("Mã ĐVT:"));  tools.add(cboLocDVT);

        p.add(trangTri(tools), BorderLayout.EAST);
        return p;
    }

    private JComponent taoForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(210,210,210),1,true),
                "Thông tin dịch vụ", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION,
                new Font("Arial", Font.BOLD, 16)));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 10, 8, 10);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1.0;

        txtMaDV  = oText(16);
        txtTenDV = oText(16);

        // Giá dùng NumberFormatter để chặn ký tự không hợp lệ
        NumberFormatter nf = new NumberFormatter(NumberFormat.getNumberInstance());
        nf.setAllowsInvalid(false);
        nf.setMinimum(0.0);
        txtGiaDV = new JFormattedTextField(nf);
        txtGiaDV.setColumns(16);
        txtGiaDV.setFont(new Font("Arial", Font.PLAIN, 14));
        txtGiaDV.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(6, 8, 6, 8)
        ));

        cboLoaiDV = new JComboBox<>();
        cboDVT    = new JComboBox<>();

        int y = 0;
        addRow(form, g, y++, "Mã DV", txtMaDV, "Tên dịch vụ", txtTenDV);
        addRow(form, g, y++, "Giá (VND)", txtGiaDV, "Loại dịch vụ", cboLoaiDV);
        addRow(form, g, y++, "Đơn vị tính", cboDVT, "", new JLabel());

        return trangTri(form);
    }

    private JComponent taoBang() {
        String[] cols = {"Mã DV", "Tên dịch vụ", "Giá (VND)", "Mã loại DV", "Mã ĐVT"};
        model = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        tblDichVu = new JTable(model);

        // Căn giữa toàn bộ cột
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        tblDichVu.setDefaultRenderer(Object.class, center);

        // Đầu bảng
        JTableHeader hd = tblDichVu.getTableHeader();
        hd.setFont(new Font("Arial", Font.BOLD, 14));
        hd.setBackground(new Color(52, 58, 64));
        hd.setForeground(Color.WHITE);
        hd.setReorderingAllowed(false);

        tblDichVu.setRowHeight(28);
        tblDichVu.setFillsViewportHeight(true);

        sorter = new TableRowSorter<>(tblDichVu.getModel());
        tblDichVu.setRowSorter(sorter);

        // Click dòng -> đổ form
        tblDichVu.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblDichVu.getSelectedRow() >= 0) {
                int r = tblDichVu.convertRowIndexToModel(tblDichVu.getSelectedRow());
                txtMaDV.setText(val(r,0));
                txtTenDV.setText(val(r,1));
                txtGiaDV.setText(val(r,2));
                // set chọn theo mã
                chonComboTheoMa(cboLoaiDV, val(r,3));
                chonComboTheoMa(cboDVT,    val(r,4));
                txtMaDV.setEnabled(false);
            }
        });

        JScrollPane sp = new JScrollPane(tblDichVu);
        sp.setBorder(BorderFactory.createLineBorder(new Color(225,225,225),1,true));
        return trangTri(sp);
    }

    private JComponent taoThanhNut() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 6));
        bar.setOpaque(false);

        btnThem = btn("Thêm",  new Color(32,120,255), Color.WHITE);
        btnSua  = btn("Sửa",    new Color(255,193,7),  Color.BLACK);
        btnXoa  = btn("Xóa",    new Color(230,78,78),  Color.WHITE);
        btnMoi  = btn("Mới",    new Color(240,240,240),Color.BLACK);

        bar.add(btnThem); bar.add(btnSua); bar.add(btnXoa); bar.add(btnMoi);
        return trangTri(bar);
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
                BorderFactory.createLineBorder(new Color(230,230,230),1,true),
                new EmptyBorder(10,12,10,12)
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
    private JLabel nhan(String s){ JLabel l=new JLabel(s); l.setFont(new Font("Arial", Font.BOLD, 13)); return l; }
    private JButton btn(String text, Color bg, Color fg){
        JButton b=new JButton(text); b.setFocusPainted(false);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setBackground(bg); b.setForeground(fg);
        b.setBorder(new EmptyBorder(8,16,8,16));
        return b;
    }

    // ================== SỰ KIỆN ==================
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
        cboLoaiDV.getEditor().getEditorComponent().addKeyListener(enterAsTab);
        cboDVT.getEditor().getEditorComponent().addKeyListener(enterAsTab);
    }

    private void apLoc() {
        String kw = txtTim.getText().trim();
        int idxLoai = cboLocLoai.getSelectedIndex(); // 0: tất cả
        int idxDVT  = cboLocDVT.getSelectedIndex();

        List<RowFilter<Object, Object>> filters = new ArrayList<>();

        if (!kw.isEmpty()) {
            RowFilter<Object, Object> fTen  = RowFilter.regexFilter("(?i)" + Pattern.quote(kw), 1);
            RowFilter<Object, Object> fLoai = RowFilter.regexFilter("(?i)" + Pattern.quote(kw), 3);
            RowFilter<Object, Object> fDVT  = RowFilter.regexFilter("(?i)" + Pattern.quote(kw), 4);
            filters.add(RowFilter.orFilter(Arrays.asList(fTen, fLoai, fDVT)));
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

    // ================== DỮ LIỆU ==================
    private void napNguonCombo() {
        // Loại DV
        DefaultComboBoxModel<LoaiDichVu> mLoai = new DefaultComboBoxModel<>();
        for (LoaiDichVu ldv : ldvDAO.getAll()) mLoai.addElement(ldv);
        cboLoaiDV.setModel(mLoai);

        // DVT
        DefaultComboBoxModel<DonViTinh> mDVT = new DefaultComboBoxModel<>();
        for (DonViTinh dvt : dvtDAO.getAll()) mDVT.addElement(dvt);
        cboDVT.setModel(mDVT);

        // Lọc theo mã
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
                    dv.getDonViTinh()  != null ? dv.getDonViTinh().getMaDVT()     : ""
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
            // cập nhật combo lọc nếu có mã mới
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
                baoLoi("Xóa không thành công.");
            }
        }
    }

    // ================== HỖ TRỢ ==================
    private Optional<String> kiemTraNhap(boolean checkMaTrung) {
        String ma    = txtMaDV.getText().trim();
        String ten   = txtTenDV.getText().trim();
        String giaS  = txtGiaDV.getText().trim();
        LoaiDichVu ldv = (LoaiDichVu) cboLoaiDV.getSelectedItem();
        DonViTinh  dvt = (DonViTinh)  cboDVT.getSelectedItem();

        if (ma.isEmpty() || ten.isEmpty() || giaS.isEmpty() || ldv == null || dvt == null)
            return Optional.of("Vui lòng nhập đầy đủ Mã, Tên, Giá, Loại và ĐVT.");

        double gia;
        try { gia = Double.parseDouble(giaS.replace(",", "")); }
        catch (Exception e) { return Optional.of("Giá phải là số."); }
        if (gia <= 0) return Optional.of("Giá phải lớn hơn 0.");

        if (checkMaTrung) {
            for (int i = 0; i < model.getRowCount(); i++)
                if (ma.equals(model.getValueAt(i, 0))) return Optional.of("Mã dịch vụ đã tồn tại trong bảng.");
        }
        return Optional.empty();
    }

    private DichVu docForm() {
        double gia = Double.parseDouble(txtGiaDV.getText().toString().replace(",", ""));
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
        txtMaDV.setText(""); txtTenDV.setText(""); txtGiaDV.setValue(null);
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
        return v == null ? "" : v.toString();
    }

    private void baoLoi(String m){ JOptionPane.showMessageDialog(this, m, "Lỗi", JOptionPane.ERROR_MESSAGE); }
    private void thongBao(String m){ JOptionPane.showMessageDialog(this, m, "Thông báo", JOptionPane.INFORMATION_MESSAGE); }

    // ===== Demo chạy lẻ =====
    public static void main(String[] args) {
        ConnectDB.getInstance().connect();
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Quản lý Dịch vụ");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setContentPane(new quanlyDV(new DichVu_DAO()));
            f.setSize(1200, 720);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
