package gui;

import DAO.DichVu_DAO;
import connectDB.ConnectDB;
import entity.DichVu;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.*;
import java.util.regex.Pattern;


public class quanlyDV extends JPanel {
    private final DichVu_DAO dao;

    // Header & Toolbar
    private JLabel lbTitle;
    private JTextField txtSearch;
    private JComboBox<String> cboFilterLoai;
    private JButton btnReload;

    // Table
    private JTable tbl;
    private DefaultTableModel model;
    private TableRowSorter<TableModel> sorter;

    // Form
    private JTextField txtMa, txtTen, txtGia;
    private JComboBox<String> cboLoai;
    private JButton btnThem, btnSua, btnXoa, btnMoi;

    // Utils
    private final NumberFormat vndFmt = NumberFormat.getCurrencyInstance(new Locale("vi","VN"));

    public quanlyDV(DichVu_DAO dao) {
        this.dao = Objects.requireNonNull(dao, "DAO không được null");
        setLayout(new BorderLayout(12,12));
        setBorder(new EmptyBorder(12,12,12,12));
        setBackground(Color.white);

        add(buildHeader(), BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);
        add(buildForm(), BorderLayout.EAST);

        initActions();
        loadData();
    }

    // ================== UI Builders ==================
    private JComponent buildHeader() {
        JPanel p = new JPanel(new BorderLayout(10,10));
        p.setOpaque(false);

        lbTitle = new JLabel("QUẢN LÝ DỊCH VỤ");
        lbTitle.setFont(lbTitle.getFont().deriveFont(Font.BOLD, 22f));
        p.add(lbTitle, BorderLayout.WEST);

        JPanel tools = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        tools.setOpaque(false);
        txtSearch = new JTextField(18);
        txtSearch.putClientProperty("JTextField.placeholderText", "Tìm theo tên dịch vụ...");
        cboFilterLoai = new JComboBox<>(new String[]{"Tất cả", "Ăn uống", "Giặt ủi", "Spa"});
        btnReload = primaryButton("⟳ Tải lại");
        tools.add(new JLabel("Tìm: ")); tools.add(txtSearch);
        tools.add(new JLabel("Loại: ")); tools.add(cboFilterLoai);
        tools.add(btnReload);
        p.add(tools, BorderLayout.EAST);
        return p;
    }

    private JComponent buildCenter() {
        String[] cols = {"Mã DV", "Tên dịch vụ", "Giá (VND)", "Loại"};
        model = new DefaultTableModel(cols, 0){ @Override public boolean isCellEditable(int r,int c){ return false; }};
        tbl = new JTable(model){
            // tooltip từng ô
            @Override public String getToolTipText(MouseEvent e){
                java.awt.Point p = e.getPoint();
                int row = rowAtPoint(p), col = columnAtPoint(p);
                if(row>-1 && col>-1) return String.valueOf(getValueAt(row, col));
                return super.getToolTipText(e);
            }
        };
        tbl.setRowHeight(28);
        tbl.setFillsViewportHeight(true);
        tbl.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tbl.getTableHeader().setReorderingAllowed(false);
        tbl.getTableHeader().setFont(tbl.getTableHeader().getFont().deriveFont(Font.BOLD));

        // Renderer căn phải cột giá và format VND
        TableCellRenderer priceRenderer = new DefaultTableCellRenderer(){
            @Override public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column){
                if(value instanceof Number) value = vndFmt.format(((Number)value).doubleValue());
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(SwingConstants.RIGHT);
                return c;
            }
        };
        tbl.getColumnModel().getColumn(2).setCellRenderer(priceRenderer);

        sorter = new TableRowSorter<>(tbl.getModel());
        tbl.setRowSorter(sorter);

        JScrollPane sp = new JScrollPane(tbl);
        sp.setPreferredSize(new Dimension(720, 520));
        return card(sp);
    }

    private JComponent buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(BorderFactory.createTitledBorder("Thông tin dịch vụ"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6,6,6,6); g.anchor = GridBagConstraints.WEST; g.fill = GridBagConstraints.HORIZONTAL;

        txtMa = new JTextField(14);
        txtTen = new JTextField(14);
        txtGia = new JTextField(14);
        cboLoai = new JComboBox<>(new String[]{"Ăn uống","Giặt ủi","Spa"});

        int y=0;
        g.gridx=0; g.gridy=y; form.add(new JLabel("Mã DV"), g); g.gridx=1; form.add(txtMa, g); y++;
        g.gridx=0; g.gridy=y; form.add(new JLabel("Tên dịch vụ"), g); g.gridx=1; form.add(txtTen, g); y++;
        g.gridx=0; g.gridy=y; form.add(new JLabel("Giá (VND)"), g); g.gridx=1; form.add(txtGia, g); y++;
        g.gridx=0; g.gridy=y; form.add(new JLabel("Loại"), g); g.gridx=1; form.add(cboLoai, g); y++;

        JPanel actions = new JPanel(new GridLayout(2,2,8,8));
        actions.setOpaque(false);
        btnThem = primaryButton("＋ Thêm");
        btnSua  = secondaryButton("✎ Sửa");
        btnXoa  = dangerButton("🗑 Xóa");
        btnMoi  = button("↺ Mới");
        actions.add(btnThem); actions.add(btnSua); actions.add(btnXoa); actions.add(btnMoi);

        g.gridx=0; g.gridy=y; g.gridwidth=2; form.add(actions, g);

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        wrap.add(form, BorderLayout.NORTH);
        wrap.setPreferredSize(new Dimension(340, 520));
        return card(wrap);
    }

    // ================== Actions ==================
    private void initActions() {
        // Search & filter realtime
        DocumentListener dl = new DocumentListener() {
            void apply(){ applyFilters(); }
            public void insertUpdate(DocumentEvent e){ apply(); }
            public void removeUpdate(DocumentEvent e){ apply(); }
            public void changedUpdate(DocumentEvent e){ apply(); }
        };
        txtSearch.getDocument().addDocumentListener(dl);
        cboFilterLoai.addActionListener(e -> applyFilters());

        btnReload.addActionListener(e -> loadData());
        btnMoi.addActionListener(e -> clearForm());
        btnThem.addActionListener(e -> onAdd());
        btnSua.addActionListener(e -> onEdit());
        btnXoa.addActionListener(e -> onDelete());

        // Click bảng -> đổ form
        tbl.getSelectionModel().addListSelectionListener(e -> {
            if(!e.getValueIsAdjusting() && tbl.getSelectedRow() >= 0){
                int r = tbl.convertRowIndexToModel(tbl.getSelectedRow());
                txtMa.setText(String.valueOf(model.getValueAt(r,0)));
                txtTen.setText(String.valueOf(model.getValueAt(r,1)));
                txtGia.setText(String.valueOf(model.getValueAt(r,2)));
                cboLoai.setSelectedItem(String.valueOf(model.getValueAt(r,3)));
                txtMa.setEnabled(false);
            }
        });

        // Enter trên textfield = Tab tự nhiên
        KeyAdapter enterAsTab = new KeyAdapter(){
            @Override public void keyPressed(KeyEvent e){ if(e.getKeyCode()==KeyEvent.VK_ENTER) e.setKeyCode(KeyEvent.VK_TAB); }
        };
        txtMa.addKeyListener(enterAsTab);
        txtTen.addKeyListener(enterAsTab);
        txtGia.addKeyListener(enterAsTab);
    }

    private void applyFilters(){
        List<RowFilter<Object,Object>> filters = new ArrayList<>();
        String kw = txtSearch.getText().trim();
        if(!kw.isEmpty()) filters.add(RowFilter.regexFilter("(?i)"+ Pattern.quote(kw), 1)); // theo tên
        int idx = cboFilterLoai.getSelectedIndex();
        if(idx > 0){
            String loai = Objects.toString(cboFilterLoai.getSelectedItem(), "");
            filters.add(RowFilter.regexFilter("^"+Pattern.quote(loai)+"$", 3));
        }
        sorter.setRowFilter(filters.isEmpty()? null : RowFilter.andFilter(filters));
    }

    // ================== Data Ops ==================
    private void loadData(){
        List<DichVu> ds = dao.getAllDichVu();
        model.setRowCount(0);
        for(DichVu d : ds){
            model.addRow(new Object[]{ d.getMaDV(), d.getTenDV(), d.getGiaDV(), d.getLoaiDV() });
        }
        clearForm();
        if(sorter==null) sorter = new TableRowSorter<>(tbl.getModel());
        tbl.setRowSorter(sorter);
    }

    private void onAdd(){
        Optional<String> err = validateInput(true);
        if(err.isPresent()){ showError(err.get()); return; }
        DichVu dv = readForm();
        if(dao.themDichVu(dv)){
            model.addRow(new Object[]{ dv.getMaDV(), dv.getTenDV(), dv.getGiaDV(), dv.getLoaiDV() });
            clearForm();
        } else showError("Không thêm được dịch vụ. Kiểm tra mã trùng hoặc kết nối DB.");
    }

    private void onEdit(){
        if(tbl.getSelectedRow() < 0){ showInfo("Chọn một dòng để sửa"); return; }
        Optional<String> err = validateInput(false);
        if(err.isPresent()){ showError(err.get()); return; }
        DichVu dv = readForm();
        if(dao.suaDichVu(dv)){
            int r = tbl.convertRowIndexToModel(tbl.getSelectedRow());
            model.setValueAt(dv.getTenDV(), r, 1);
            model.setValueAt(dv.getGiaDV(), r, 2);
            model.setValueAt(dv.getLoaiDV(), r, 3);
        } else showError("Cập nhật không thành công.");
    }

    private void onDelete(){
        if(tbl.getSelectedRow() < 0){ showInfo("Chọn một dòng để xóa"); return; }
        int r = tbl.convertRowIndexToModel(tbl.getSelectedRow());
        String ma = String.valueOf(model.getValueAt(r,0));
        if(JOptionPane.showConfirmDialog(this, "Xóa dịch vụ "+ma+"?", "Xác nhận", JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            if(dao.xoaDichVu(ma)){
                model.removeRow(r); clearForm();
            } else showError("Xóa không thành công.");
        }
    }

    // ================== Helpers ==================
    private Optional<String> validateInput(boolean checkUnique){
        String ma = txtMa.getText().trim();
        String ten = txtTen.getText().trim();
        String giaStr = txtGia.getText().trim();
        if(ma.isEmpty()||ten.isEmpty()||giaStr.isEmpty()) return Optional.of("Vui lòng nhập đầy đủ Mã, Tên, Giá");
        double gia;
        try { gia = Double.parseDouble(giaStr); } catch (Exception e){ return Optional.of("Giá phải là số"); }
        if(gia <= 0) return Optional.of("Giá phải > 0");
        if(checkUnique){
            for(int i=0;i<model.getRowCount();i++){
                if(ma.equals(model.getValueAt(i,0))) return Optional.of("Mã dịch vụ đã tồn tại trong bảng");
            }
        }
        return Optional.empty();
    }

    private DichVu readForm(){
        return new DichVu(
                txtMa.getText().trim(),
                txtTen.getText().trim(),
                Double.parseDouble(txtGia.getText().trim()),
                Objects.toString(cboLoai.getSelectedItem(), "")
        );
    }

    private void clearForm(){
        txtMa.setText(""); txtTen.setText(""); txtGia.setText(""); cboLoai.setSelectedIndex(0);
        txtMa.setEnabled(true);
        tbl.clearSelection();
        txtMa.requestFocus();
    }

    private JPanel card(JComponent inner){
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.white);
        card.setBorder(new EmptyBorder(8,8,8,8));
        card.add(inner, BorderLayout.CENTER);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230,230,230)),
                new EmptyBorder(10,10,10,10)
        ));
        return card;
    }

    // Button styles (không dùng icon file ngoài, chỉ text/emoji)
    private JButton button(String text){
        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
        return b;
    }
    private JButton primaryButton(String text){ JButton b = button(text); b.setBackground(new Color(32,120,255)); b.setForeground(Color.white); return b; }
    private JButton secondaryButton(String text){ JButton b = button(text); b.setBackground(new Color(240,240,240)); return b; }
    private JButton dangerButton(String text){ JButton b = button(text); b.setBackground(new Color(230, 78, 78)); b.setForeground(Color.white); return b; }

    // Dialog helpers
    private void showError(String m){ JOptionPane.showMessageDialog(this, m, "Lỗi", JOptionPane.ERROR_MESSAGE); }
    private void showInfo(String m){ JOptionPane.showMessageDialog(this, m, "Thông báo", JOptionPane.INFORMATION_MESSAGE); }

    // ================== Demo Frame ==================
    public static void main(String[] args) {
    	ConnectDB.getInstance().connect();
        SwingUtilities.invokeLater(() -> {
            // Yêu cầu: đã cấu hình ConnectDB.getConnection() ok
            DichVu_DAO dao = new DichVu_DAO();
            JFrame f = new JFrame("Quản lý Dịch vụ");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setContentPane(new quanlyDV(dao));
            f.pack();
            f.setSize(1120, 620);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
