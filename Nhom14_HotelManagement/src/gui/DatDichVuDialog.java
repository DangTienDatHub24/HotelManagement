package gui;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import DAO.DatDichVu_DAO;
import DAO.DichVu_DAO;
import entity.*;

public class DatDichVuDialog extends JDialog {
    private DatDichVu_DAO dao = new DatDichVu_DAO();
    private String maPhieu;
    private List<Phong> dsPhong;
    private List<DichVu> dsDichVu;
    private JComboBox<String> cboPhong = new JComboBox<>(), cboDichVu = new JComboBox<>();
    private JSpinner spSoLuong = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
    private DefaultTableModel model;
    private JTable table;

    public DatDichVuDialog(Window owner, String maPhieu) {
        super(owner, "Đặt dịch vụ - " + maPhieu, ModalityType.APPLICATION_MODAL);
        this.maPhieu = maPhieu;
        setSize(950, 500); setLocationRelativeTo(owner); setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15)); setContentPane(panel);
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dsPhong = dao.getPhongCuaPhieu(maPhieu);
        dsDichVu = new DichVu_DAO().getAllDichVu();
        for (Phong p : dsPhong) cboPhong.addItem("Phòng " + p.getSoPhong());
        for (DichVu dv : dsDichVu) cboDichVu.addItem(dv.getTenDV() + " - " + String.format("%,.0f VNĐ", dv.getGiaDV()));
        form.add(new JLabel("Phòng:")); form.add(cboPhong);
        form.add(new JLabel("Dịch vụ:")); form.add(cboDichVu);
        form.add(new JLabel("Số lượng:")); form.add(spSoLuong);
        JButton btnThem = new JButton("Thêm dịch vụ"); form.add(btnThem); panel.add(form, BorderLayout.NORTH);
        model = new DefaultTableModel(new String[]{"Mã phòng", "Phòng", "Mã DV", "Dịch vụ", "Số lượng", "Đơn giá", "Thành tiền", "Ngày đặt"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model); table.setRowHeight(28); panel.add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(new JLabel("Chỉ được xóa dịch vụ trong 2 phút sau khi đặt."));
        JButton btnXoa = new JButton("Xóa dịch vụ"), btnDong = new JButton("Đóng");
        bottom.add(btnXoa); bottom.add(btnDong); panel.add(bottom, BorderLayout.SOUTH);
        btnThem.addActionListener(e -> themDichVu());
        btnXoa.addActionListener(e -> xoaDichVu());
        btnDong.addActionListener(e -> dispose());
        loadData();
    }

    private void loadData() {
        model.setRowCount(0);
        for (ChitietPhieuDatDichVu ct : dao.getDichVuCuaPhieu(maPhieu)) {
            model.addRow(new Object[]{ct.getPhong().getMaPhong(), ct.getPhong().getSoPhong(), ct.getDichVu().getMaDV(),
                    ct.getDichVu().getTenDV(), ct.getSoLuong(), ct.getGia(), ct.getSoLuong()*ct.getGia(), ct.getNgayDat()});
        }
    }

    private void themDichVu() {
        if (cboPhong.getSelectedIndex() < 0 || cboDichVu.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng và dịch vụ."); return;
        }
        try { spSoLuong.commitEdit(); } catch (java.text.ParseException e) {
            JOptionPane.showMessageDialog(this, "Số lượng không hợp lệ."); return;
        }
        boolean ok = dao.themDichVu(maPhieu, dsPhong.get(cboPhong.getSelectedIndex()).getMaPhong(),
                dsDichVu.get(cboDichVu.getSelectedIndex()).getMaDV(), (Integer)spSoLuong.getValue());
        if (ok) loadData(); else JOptionPane.showMessageDialog(this, dao.getThongBaoLoi());
    }

    private void xoaDichVu() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Chọn dịch vụ cần xóa."); return; }
        if (JOptionPane.showConfirmDialog(this, "Xóa dịch vụ đã chọn?", "Xác nhận", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        boolean ok = dao.xoaDichVu(maPhieu, model.getValueAt(row, 0).toString(), model.getValueAt(row, 2).toString());
        if (ok) loadData(); else JOptionPane.showMessageDialog(this, dao.getThongBaoLoi());
    }
}
