package gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import DAO.HoaDon_DAO;
import entity.*;

public class quanLyHoaDon extends JPanel {
    private HoaDon_DAO dao = new HoaDon_DAO();
    private JTextField txtTuKhoa = new JTextField(25);
    private JComboBox<String> cboTrangThai = new JComboBox<>(new String[]{"Tất cả","Chưa thanh toán","Đã thanh toán"});
    private DefaultTableModel model;
    private JTable table;

    public quanLyHoaDon() {
        setLayout(new BorderLayout(10,10)); setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Mã hóa đơn / mã phiếu / tên khách:")); top.add(txtTuKhoa); top.add(cboTrangThai);
        JButton btnTim = new JButton("Tìm kiếm"), btnLamMoi = new JButton("Làm mới");
        top.add(btnTim); top.add(btnLamMoi); add(top,BorderLayout.NORTH);
        model = new DefaultTableModel(new String[]{"Mã hóa đơn","Mã phiếu","Khách hàng","Ngày lập","Trạng thái","Tổng tiền (VNĐ)"},0) {
            public boolean isCellEditable(int row,int col) { return false; }
            public Class<?> getColumnClass(int col) { return col==5 ? Double.class : Object.class; }
        };
        table = new JTable(model); table.setRowHeight(30); table.setAutoCreateRowSorter(true);
        add(new JScrollPane(table),BorderLayout.CENTER);
        JButton btnChiTiet = new JButton("Xem chi tiết / Thanh toán trả phòng");
        JPanel bottom = new JPanel(); bottom.add(btnChiTiet); add(bottom,BorderLayout.SOUTH);
        btnTim.addActionListener(e -> loadData()); txtTuKhoa.addActionListener(e -> loadData());
        btnLamMoi.addActionListener(e -> { txtTuKhoa.setText(""); cboTrangThai.setSelectedIndex(0); loadData(); });
        btnChiTiet.addActionListener(e -> xemChiTiet());
        loadData();
    }
    public void loadData() {
        try {
            model.setRowCount(0);
            String trangThai = cboTrangThai.getSelectedIndex()==0 ? "" : cboTrangThai.getSelectedItem().toString();
            for (ThongTinHoaDon tt : dao.timHoaDon(txtTuKhoa.getText(),trangThai)) {
                HoaDon h=tt.getHoaDon();
                model.addRow(new Object[]{h.getMaHoaDon(),h.getPhieuDatPhong().getMaDatPhong(),h.getKhachHang().getHoTen(),h.getNgayLap(),h.getTrangThai(),tt.getTongTien()});
            }
        } catch (IllegalStateException e) { JOptionPane.showMessageDialog(this,e.getMessage()); }
    }
    private void xemChiTiet() {
        int row=table.getSelectedRow();
        if (row<0) { JOptionPane.showMessageDialog(this,"Chọn hóa đơn cần xem."); return; }
        row=table.convertRowIndexToModel(row);
        try {
            new HoaDonDialog(SwingUtilities.getWindowAncestor(this),model.getValueAt(row,0).toString()).setVisible(true);
            loadData();
        } catch (IllegalStateException e) { JOptionPane.showMessageDialog(this,e.getMessage()); }
    }
}
