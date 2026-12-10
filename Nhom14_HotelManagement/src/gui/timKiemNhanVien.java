package gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import DAO.QuanLyNhanVien_DAO;
import entity.NhanVien;

public class timKiemNhanVien extends JPanel {
    private QuanLyNhanVien_DAO dao=new QuanLyNhanVien_DAO();
    private JTextField txtTuKhoa=new JTextField(28);
    private JComboBox<String> cboTrangThai=new JComboBox<>(new String[]{"Tất cả","Đang làm việc","Đã nghỉ"});
    private DefaultTableModel model;
    private JLabel lblSoLuong=new JLabel();

    public timKiemNhanVien() {
        setLayout(new BorderLayout(10,10)); setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel top=new JPanel(); top.add(new JLabel("Mã / tên / điện thoại / CCCD:")); top.add(txtTuKhoa); top.add(cboTrangThai);
        JButton btnTim=new JButton("Tìm kiếm"),btnMoi=new JButton("Làm mới"); top.add(btnTim); top.add(btnMoi); add(top,BorderLayout.NORTH);
        model=new DefaultTableModel(new String[]{"Mã NV","Họ tên","Ngày sinh","Giới tính","Điện thoại","CCCD","Tên đăng nhập","Chức vụ","Trạng thái"},0) {
            public boolean isCellEditable(int row,int col) { return false; }
        };
        JTable table=new JTable(model); table.setRowHeight(30); table.setAutoCreateRowSorter(true);
        add(new JScrollPane(table),BorderLayout.CENTER); add(lblSoLuong,BorderLayout.SOUTH);
        btnTim.addActionListener(e -> loadData()); txtTuKhoa.addActionListener(e -> loadData());
        btnMoi.addActionListener(e -> { txtTuKhoa.setText(""); cboTrangThai.setSelectedIndex(0); loadData(); });
        loadData();
    }
    public void loadData() {
        model.setRowCount(0);
        Boolean trangThai=cboTrangThai.getSelectedIndex()==0?null:cboTrangThai.getSelectedIndex()==1;
        for(NhanVien n:dao.timKiem(txtTuKhoa.getText(),trangThai))
            model.addRow(new Object[]{n.getMaNV(),n.getHoTen(),n.getNgaySinh(),n.getGioiTinh(),n.getSoDienThoai(),n.getSoCCCD(),n.getTenDangNhap(),n.getChucVu().getTenChucVu(),n.isTrangThai()?"Đang làm việc":"Đã nghỉ"});
        lblSoLuong.setText("Tìm thấy "+model.getRowCount()+" nhân viên.");
    }
}
