package gui;

import DAO.DichVu_DAO;
import connectDB.ConnectDB;
import entity.DichVu;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import java.util.regex.Pattern;

public class quanlyDV extends JPanel {
    // ===== DAO =====
    private final DichVu_DAO dichVuDAO;

    // ===== Thanh tiêu đề / công cụ =====
    private JTextField txtTim;
    private JComboBox<String> cboLocLoai;

    // ===== Form nhập =====
    private JTextField txtMaDV, txtTenDV, txtGiaDV;
    private JComboBox<String> cboLoaiDV;

    // ===== Nút hành động =====
    private JButton btnThem, btnSua, btnXoa, btnMoi;

    // ===== Bảng =====
    private JTable tblDichVu;
    private DefaultTableModel model;
    private TableRowSorter<TableModel> sorter;

    public quanlyDV(DichVu_DAO dao) {
        this.dichVuDAO = Objects.requireNonNull(dao, "DAO không được null");

        setLayout(new BorderLayout(12, 12));
        setBackground(new Color(245, 245, 250));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        add(khoiTaoHeader(), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setOpaque(false);
        center.add(khoiTaoForm(), BorderLayout.NORTH);
        center.add(khoiTaoBang(), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        add(khoiTaoThanhNut(), BorderLayout.SOUTH);

        ganSuKien();
        napDuLieu(); // nạp dữ liệu khi mở
    }

    // ================== UI ==================
    private JComponent khoiTaoHeader() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setOpaque(false);

        JLabel lblTieuDe = new JLabel("QUẢN LÝ DỊCH VỤ");
        lblTieuDe.setFont(new Font("Arial", Font.BOLD, 22));
        lblTieuDe.setForeground(new Color(52, 58, 64));
        p.add(trangTri(lblTieuDe), BorderLayout.WEST);

        JPanel tools = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        tools.setOpaque(false);

        txtTim = truongNhap(22);
        txtTim.putClientProperty("JTextField.placeholderText", "Tìm theo tên dịch vụ / loại...");

        cboLocLoai = new JComboBox<>(new String[]{"Tất cả"}); // sẽ đổ từ DB

        tools.add(new JLabel("Tìm:"));
        tools.add(txtTim);
        tools.add(new JLabel("Loại:"));
        tools.add(cboLocLoai);

        p.add(trangTri(tools), BorderLayout.EAST);
        return p;
    }

    private JComponent khoiTaoForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210), 1, true),
                "Thông tin dịch vụ",
                TitledBorder.DEFAULT_JUSTIFICATION,
                TitledBorder.DEFAULT_POSITION,
                new Font("Arial", Font.BOLD, 16)
        ));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 10, 8, 10);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1.0;

        txtMaDV  = truongNhap(16);
        txtTenDV = truongNhap(16);
        txtGiaDV = truongNhap(16);
        cboLoaiDV = new JComboBox<>(new String[]{}); // sẽ đổ từ DB

        int y = 0;
        themDongForm(form, g, y++, "Mã DV", txtMaDV, "Tên dịch vụ", txtTenDV);
        themDongForm(form, g, y++, "Giá (VND)", txtGiaDV, "Loại", cboLoaiDV);

        return trangTri(form);
    }

    private JComponent khoiTaoBang() {
        String[] cols = {"Mã DV", "Tên dịch vụ", "Giá (VND)", "Loại"};
        model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tblDichVu = new JTable(model) {
            @Override public String getToolTipText(MouseEvent e) {
                Point p = e.getPoint();
                int row = rowAtPoint(p), col = columnAtPoint(p);
                if (row > -1 && col > -1) return String.valueOf(getValueAt(row, col));
                return super.getToolTipText(e);
            }
        };

        // Căn giữa TẤT CẢ các cột
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        tblDichVu.setDefaultRenderer(Object.class, center);

        tblDichVu.setRowHeight(28);
        tblDichVu.setFillsViewportHeight(true);
        tblDichVu.setShowVerticalLines(false);
        tblDichVu.setGridColor(new Color(235, 235, 235));
        tblDichVu.setIntercellSpacing(new Dimension(0, 1));
        tblDichVu.setFont(new Font("Arial", Font.PLAIN, 14));

        JTableHeader hd = tblDichVu.getTableHeader();
        hd.setFont(new Font("Arial", Font.BOLD, 14));
        hd.setBackground(new Color(52, 58, 64));
        hd.setForeground(Color.WHITE);
        hd.setReorderingAllowed(false);

        sorter = new TableRowSorter<>(tblDichVu.getModel());
        tblDichVu.setRowSorter(sorter);

        // Chọn dòng -> đổ form
        tblDichVu.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblDichVu.getSelectedRow() >= 0) {
                int r = tblDichVu.convertRowIndexToModel(tblDichVu.getSelectedRow());
                txtMaDV.setText(String.valueOf(model.getValueAt(r, 0)));
                txtTenDV.setText(String.valueOf(model.getValueAt(r, 1)));
                txtGiaDV.setText(String.valueOf(model.getValueAt(r, 2)));
                cboLoaiDV.setSelectedItem(String.valueOf(model.getValueAt(r, 3)));
                txtMaDV.setEnabled(false);
            }
        });

        JScrollPane sp = new JScrollPane(tblDichVu);
        sp.setBorder(BorderFactory.createLineBorder(new Color(225, 225, 225), 1, true));
        return trangTri(sp);
    }

    private JComponent khoiTaoThanhNut() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 6));
        bar.setOpaque(false);

        btnThem = nutChinh("Thêm");
        btnSua  = nutCanhBao(" Sửa");
        btnXoa  = nutNguyHiem("Xóa");
        btnMoi  = nutThuong("Mới");

        bar.add(btnThem);
        bar.add(btnSua);
        bar.add(btnXoa);
        bar.add(btnMoi);
        return trangTri(bar);
    }

    private void themDongForm(JPanel p, GridBagConstraints g, int row, String lb1, JComponent c1, String lb2, JComponent c2) {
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
                BorderFactory.createLineBorder(new Color(230, 230, 230), 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));
        card.add(inner, BorderLayout.CENTER);
        return card;
    }

    private JTextField truongNhap(int columns) {
        JTextField t = new JTextField(columns);
        t.setFont(new Font("Arial", Font.PLAIN, 14));
        t.setBackground(new Color(250, 250, 255));
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(6, 8, 6, 8)
        ));
        return t;
    }
    private JLabel nhan(String s) {
        JLabel l = new JLabel(s);
        l.setFont(new Font("Arial", Font.BOLD, 13));
        return l;
    }

    // ================== SỰ KIỆN ==================
    private void ganSuKien() {
        // Tìm kiếm + lọc theo loại (realtime)
        DocumentListener dl = new DocumentListener() {
            void apply(){ apLoc(); }
            @Override public void insertUpdate(DocumentEvent e) { apply(); }
            @Override public void removeUpdate(DocumentEvent e) { apply(); }
            @Override public void changedUpdate(DocumentEvent e) { apply(); }
        };
        txtTim.getDocument().addDocumentListener(dl);
        cboLocLoai.addActionListener(e -> apLoc());

        // CRUD
        btnMoi.addActionListener(e -> lamMoiForm());
        btnThem.addActionListener(e -> xuLyThem());
        btnSua.addActionListener(e -> xuLySua());
        btnXoa.addActionListener(e -> xuLyXoa());

        // Enter -> chuyển focus như Tab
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
    }

    private void apLoc() {
        String kw = txtTim.getText().trim();
        int idxLoai = cboLocLoai.getSelectedIndex(); // 0 = Tất cả

        List<RowFilter<Object, Object>> filters = new ArrayList<>();
        if (!kw.isEmpty()) {
            // tìm theo tên (col 1) OR loại (col 3)
            RowFilter<Object, Object> theoTen  = RowFilter.regexFilter("(?i)" + Pattern.quote(kw), 1);
            RowFilter<Object, Object> theoLoai = RowFilter.regexFilter("(?i)" + Pattern.quote(kw), 3);
            filters.add(RowFilter.orFilter(Arrays.asList(theoTen, theoLoai)));
        }
        if (idxLoai > 0) {
            String loai = Objects.toString(cboLocLoai.getSelectedItem(), "");
            filters.add(RowFilter.regexFilter("^" + Pattern.quote(loai) + "$", 3));
        }
        sorter.setRowFilter(filters.isEmpty() ? null : RowFilter.andFilter(filters));
    }

    // ================== DỮ LIỆU ==================
    public void napDuLieu() {
        List<DichVu> ds = dichVuDAO.getAllDichVu();
        model.setRowCount(0);
        Set<String> tapLoai = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

        for (DichVu d : ds) {
            model.addRow(new Object[]{ d.getMaDV(), d.getTenDV(), d.getGiaDV(), d.getLoaiDV() });
            if (d.getLoaiDV() != null && !d.getLoaiDV().isBlank()) tapLoai.add(d.getLoaiDV().trim());
        }

        // đổ loại vào combobox (lọc + form)
        String locDangChon = cboLocLoai.getSelectedItem() == null ? "Tất cả" : cboLocLoai.getSelectedItem().toString();
        String loaiDangChon = cboLoaiDV.getSelectedItem() == null ? null : cboLoaiDV.getSelectedItem().toString();

        cboLocLoai.removeAllItems();
        cboLocLoai.addItem("Tất cả");
        for (String s : tapLoai) cboLocLoai.addItem(s);
        cboLocLoai.setSelectedItem(locDangChon);

        cboLoaiDV.removeAllItems();
        for (String s : tapLoai) cboLoaiDV.addItem(s);
        if (loaiDangChon != null) cboLoaiDV.setSelectedItem(loaiDangChon);

        lamMoiForm();
        if (sorter == null) sorter = new TableRowSorter<>(tblDichVu.getModel());
        tblDichVu.setRowSorter(sorter);
    }

    private void xuLyThem() {
        Optional<String> loi = kiemTraNhap(true);
        if (loi.isPresent()) { baoLoi(loi.get()); return; }

        DichVu dv = docForm();
        if (dichVuDAO.themDichVu(dv)) {
            model.addRow(new Object[]{ dv.getMaDV(), dv.getTenDV(), dv.getGiaDV(), dv.getLoaiDV() });

            // Nếu loại mới chưa có trong combobox thì thêm vào
            boolean tonTai = false;
            for (int i = 0; i < cboLoaiDV.getItemCount(); i++)
                if (Objects.equals(cboLoaiDV.getItemAt(i), dv.getLoaiDV())) { tonTai = true; break; }
            if (!tonTai) { cboLoaiDV.addItem(dv.getLoaiDV()); cboLocLoai.addItem(dv.getLoaiDV()); }

            lamMoiForm();
            thongBao("Đã thêm dịch vụ!");
        } else {
            baoLoi("Không thêm được dịch vụ. Kiểm tra mã trùng hoặc kết nối cơ sở dữ liệu.");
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
            model.setValueAt(dv.getLoaiDV(), r, 3);
            thongBao("Đã cập nhật dịch vụ!");
        } else {
            baoLoi("Cập nhật không thành công.");
        }
    }

    private void xuLyXoa() {
        int viewRow = tblDichVu.getSelectedRow();
        if (viewRow < 0) { thongBao("Hãy chọn một dòng để xóa."); return; }

        int r = tblDichVu.convertRowIndexToModel(viewRow);
        String ma = String.valueOf(model.getValueAt(r, 0));

        if (JOptionPane.showConfirmDialog(this, "Xóa dịch vụ " + ma + "?", "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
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
    private Optional<String> kiemTraNhap(boolean kiemTrungMa) {
        String ma   = txtMaDV.getText().trim();
        String ten  = txtTenDV.getText().trim();
        String giaS = txtGiaDV.getText().trim();
        String loai = cboLoaiDV.getSelectedItem() == null ? "" : cboLoaiDV.getSelectedItem().toString().trim();

        if (ma.isEmpty() || ten.isEmpty() || giaS.isEmpty() || loai.isEmpty())
            return Optional.of("Vui lòng nhập đầy đủ Mã, Tên, Giá và Loại.");

        double gia;
        try { gia = Double.parseDouble(giaS); }
        catch (Exception e) { return Optional.of("Giá phải là số."); }
        if (gia <= 0) return Optional.of("Giá phải lớn hơn 0.");

        if (kiemTrungMa) {
            for (int i = 0; i < model.getRowCount(); i++)
                if (ma.equals(model.getValueAt(i, 0))) return Optional.of("Mã dịch vụ đã tồn tại trong bảng.");
        }
        return Optional.empty();
    }

    private DichVu docForm() {
        return new DichVu(
                txtMaDV.getText().trim(),
                txtTenDV.getText().trim(),
                Double.parseDouble(txtGiaDV.getText().trim()),
                Objects.toString(cboLoaiDV.getSelectedItem(), "")
        );
    }

    private void lamMoiForm() {
        txtMaDV.setText("");
        txtTenDV.setText("");
        txtGiaDV.setText("");
        if (cboLoaiDV.getItemCount() > 0) cboLoaiDV.setSelectedIndex(0);
        txtMaDV.setEnabled(true);
        tblDichVu.clearSelection();
        txtMaDV.requestFocus();
    }

    private void baoLoi(String msg) { JOptionPane.showMessageDialog(this, msg, "Lỗi", JOptionPane.ERROR_MESSAGE); }
    private void thongBao(String msg) { JOptionPane.showMessageDialog(this, msg, "Thông báo", JOptionPane.INFORMATION_MESSAGE); }

    // ===== Nút style =====
    private JButton nutCoBan(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setBackground(bg);
        b.setForeground(fg);
        b.setBorder(new EmptyBorder(8, 16, 8, 16));
        return b;
    }
    private JButton nutChinh(String text)     { return nutCoBan(text, new Color(32,120,255), Color.WHITE); }
    private JButton nutCanhBao(String text)   { return nutCoBan(text, new Color(255,193,7), Color.BLACK); }
    private JButton nutNguyHiem(String text)  { return nutCoBan(text, new Color(230,78,78), Color.WHITE); }
    private JButton nutThuong(String text)    { return nutCoBan(text, new Color(240,240,240), Color.BLACK); }

    // ===== Demo nhanh (chạy độc lập để test) =====
    public static void main(String[] args) {
        ConnectDB.getInstance().connect();
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Quản lý Dịch vụ");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setContentPane(new quanlyDV(new DichVu_DAO()));
            f.setSize(1200, 700);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
