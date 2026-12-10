package gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import DAO.QuanLyKhachHang_DAO;
import entity.KhachHang;

public class timKiemKhachHang extends JPanel {
    private QuanLyKhachHang_DAO dao=new QuanLyKhachHang_DAO();
    private JTextField txtTuKhoa=new JTextField(30);
    private JLabel lblSoLuong=new JLabel();
    private DefaultTableModel model;

    public timKiemKhachHang() {
        setLayout(new BorderLayout(10,10)); setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel top=new JPanel(); top.add(new JLabel("Mã / tên / số điện thoại / CCCD:")); top.add(txtTuKhoa);
        JButton btnTim=new JButton("Tìm kiếm"),btnMoi=new JButton("Làm mới"); top.add(btnTim); top.add(btnMoi); add(top,BorderLayout.NORTH);
        model=new DefaultTableModel(new String[]{"Mã KH","Họ tên","Ngày sinh","Giới tính","Số điện thoại","CCCD","Email","Quốc tịch","Địa chỉ"},0) {
            public boolean isCellEditable(int row,int col) { return false; }
        };
        JTable table=new JTable(model); table.setRowHeight(30); table.setAutoCreateRowSorter(true);
        add(new JScrollPane(table),BorderLayout.CENTER); add(lblSoLuong,BorderLayout.SOUTH);
        btnTim.addActionListener(e -> loadData()); txtTuKhoa.addActionListener(e -> loadData());
        btnMoi.addActionListener(e -> { txtTuKhoa.setText(""); loadData(); });
        loadData();
    }
    public void loadData() {
        model.setRowCount(0);
        for(KhachHang k:dao.search(txtTuKhoa.getText().trim()))
            model.addRow(new Object[]{k.getMaKH(),k.getHoTen(),k.getNgaySinh(),k.getGioiTinh(),k.getSoDienThoai(),k.getSoCCCD(),k.getEmail(),k.getQuocTich(),k.getDiaChi()});
        lblSoLuong.setText("Tìm thấy "+model.getRowCount()+" khách hàng.");
    }
}
