package gui;

import java.awt.*;
import java.time.LocalDate;
import java.util.TreeSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import DAO.HoaDon_DAO;

public class thongKeKhachHang extends JPanel {
    private HoaDon_DAO dao=new HoaDon_DAO();
    private JComboBox<String> cboNam=new JComboBox<>();
    private JTextField txtTuKhoa=new JTextField(22);
    private JLabel lblTong=new JLabel();
    private DefaultTableModel model;

    public thongKeKhachHang() {
        setLayout(new BorderLayout(10,10)); setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel top=new JPanel(); top.add(new JLabel("KHÁCH HÀNG ĐÃ THANH TOÁN — Năm:"));
        cboNam.addItem("Tất cả"); TreeSet<Integer> nam=new TreeSet<>(dao.thongKeTheoNam().keySet()); nam.add(LocalDate.now().getYear());
        for(Integer n:nam.descendingSet()) cboNam.addItem(n.toString()); top.add(cboNam);
        top.add(new JLabel("Mã / tên khách:")); top.add(txtTuKhoa); JButton btnThongKe=new JButton("Thống kê / Làm mới"); top.add(btnThongKe);
        add(top,BorderLayout.NORTH);
        model=new DefaultTableModel(new String[]{"Mã KH","Họ tên","Số hóa đơn","Tổng chi tiêu (VNĐ)","Thanh toán gần nhất"},0) {
            public boolean isCellEditable(int row,int col) { return false; }
            public Class<?> getColumnClass(int col) { return col==2 ? Long.class : col==3 ? Double.class : Object.class; }
        };
        JTable table=new JTable(model); table.setRowHeight(30); table.setAutoCreateRowSorter(true); add(new JScrollPane(table),BorderLayout.CENTER);
        lblTong.setFont(new Font("Arial",Font.BOLD,16)); add(lblTong,BorderLayout.SOUTH);
        btnThongKe.addActionListener(e -> loadData()); txtTuKhoa.addActionListener(e -> loadData());
        loadData();
    }
    public void loadData() {
        model.setRowCount(0); long soHoaDon=0; double tongTien=0;
        Integer nam=cboNam.getSelectedIndex()==0?null:Integer.valueOf(cboNam.getSelectedItem().toString());
        String key=txtTuKhoa.getText().trim().toLowerCase(java.util.Locale.ROOT);
        for(Object[] row:dao.thongKeKhachHang(nam)) {
            if(!row[0].toString().toLowerCase(java.util.Locale.ROOT).contains(key) && !row[1].toString().toLowerCase(java.util.Locale.ROOT).contains(key)) continue;
            model.addRow(row); soHoaDon+=(long)row[2]; tongTien+=(double)row[3];
        }
        lblTong.setText(String.format("%d khách hàng  |  %d hóa đơn đã thanh toán  |  Tổng chi tiêu: %,.0f VNĐ",model.getRowCount(),soHoaDon,tongTien));
    }
}
