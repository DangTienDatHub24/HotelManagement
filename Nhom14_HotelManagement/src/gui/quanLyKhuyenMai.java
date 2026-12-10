package gui;

import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.github.lgooddatepicker.components.DatePicker;
import DAO.KhuyenMai_DAO;
import entity.*;

public class quanLyKhuyenMai extends JPanel {
    private KhuyenMai_DAO dao=new KhuyenMai_DAO();
    private JTextField txtMa=new JTextField(),txtTen=new JTextField(),txtGiaTri=new JTextField(),txtTim=new JTextField(22);
    private JComboBox<String> cboLoai=new JComboBox<>();
    private JComboBox<String> cboKieu=new JComboBox<>(new String[]{"Phần trăm (%)","Số tiền (VNĐ)"});
    private DatePicker ngayBatDau=new DatePicker(),ngayKetThuc=new DatePicker();
    private List<LoaiKhuyenMai> dsLoai;
    private List<KhuyenMai> dsKhuyenMai;
    private DefaultTableModel model;
    private JTable table;

    public quanLyKhuyenMai() {
        setLayout(new BorderLayout(10,10)); setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel form=new JPanel(new GridLayout(3,3,12,8));
        txtMa.setEditable(false);
        dsLoai=dao.getLoaiKhuyenMai(); for(LoaiKhuyenMai l:dsLoai) cboLoai.addItem(l.getTenLoaiKM());
        themTruong(form,"Mã khuyến mãi",txtMa); themTruong(form,"Tên khuyến mãi",txtTen); themTruong(form,"Loại khuyến mãi",cboLoai);
        themTruong(form,"Kiểu giảm",cboKieu); themTruong(form,"Giá trị giảm",txtGiaTri); themTruong(form,"Ngày bắt đầu",ngayBatDau); themTruong(form,"Ngày kết thúc",ngayKetThuc);
        JPanel top=new JPanel(new BorderLayout(10,10)); top.add(form,BorderLayout.CENTER);
        JPanel buttons=new JPanel();
        JButton btnThem=new JButton("Thêm"),btnSua=new JButton("Sửa"),btnXoa=new JButton("Xóa"),btnMoi=new JButton("Làm mới"),btnTim=new JButton("Tìm kiếm");
        buttons.add(btnThem); buttons.add(btnSua); buttons.add(btnXoa); buttons.add(btnMoi); buttons.add(txtTim); buttons.add(btnTim);
        top.add(buttons,BorderLayout.SOUTH); add(top,BorderLayout.NORTH);
        model=new DefaultTableModel(new String[]{"Mã KM","Tên khuyến mãi","Loại","Kiểu giảm","Giá trị","Bắt đầu","Kết thúc"},0) {
            public boolean isCellEditable(int row,int col) { return false; }
        };
        table=new JTable(model); table.setRowHeight(30); add(new JScrollPane(table),BorderLayout.CENTER);
        table.getSelectionModel().addListSelectionListener(e -> { if(!e.getValueIsAdjusting()) chonDong(); });
        btnThem.addActionListener(e -> luu(true)); btnSua.addActionListener(e -> luu(false)); btnXoa.addActionListener(e -> xoa());
        btnMoi.addActionListener(e -> { txtTim.setText(""); loadData(); lamMoiForm(); });
        btnTim.addActionListener(e -> loadData()); txtTim.addActionListener(e -> loadData());
        loadData(); lamMoiForm();
    }
    private void themTruong(JPanel form,String label,JComponent input) {
        JPanel p=new JPanel(new BorderLayout(0,5)); p.add(new JLabel(label),BorderLayout.NORTH); p.add(input,BorderLayout.CENTER); form.add(p);
    }
    public void loadData() {
        dsKhuyenMai=dao.getDanhSach(txtTim.getText().trim()); model.setRowCount(0);
        for(KhuyenMai k:dsKhuyenMai) model.addRow(new Object[]{k.getMaKM(),k.getTenKM(),k.getLoaiKhuyenMai().getTenLoaiKM(),"SO_TIEN".equals(k.getKieuGiam())?"VNĐ":"%",k.getGiaTri(),k.getNgayBatDau(),k.getNgayKetThuc()});
    }
    private void lamMoiForm() {
        table.clearSelection(); txtMa.setText(dao.taoMaMoi()); txtTen.setText(""); txtGiaTri.setText("");
        if(cboLoai.getItemCount()>0) cboLoai.setSelectedIndex(0);
        cboKieu.setSelectedIndex(0);
        ngayBatDau.setDate(LocalDate.now()); ngayKetThuc.setDate(LocalDate.now().plusMonths(1));
    }
    private void chonDong() {
        int row=table.getSelectedRow(); if(row<0 || row>=dsKhuyenMai.size()) return;
        KhuyenMai k=dsKhuyenMai.get(row); txtMa.setText(k.getMaKM()); txtTen.setText(k.getTenKM()); txtGiaTri.setText(String.valueOf(k.getGiaTri()));
        ngayBatDau.setDate(k.getNgayBatDau()); ngayKetThuc.setDate(k.getNgayKetThuc());
        cboKieu.setSelectedIndex("SO_TIEN".equals(k.getKieuGiam())?1:0);
        for(int i=0;i<dsLoai.size();i++) if(dsLoai.get(i).getMaLoaiKM().equals(k.getLoaiKhuyenMai().getMaLoaiKM())) cboLoai.setSelectedIndex(i);
    }
    private void luu(boolean them) {
        if(!them && table.getSelectedRow()<0) { JOptionPane.showMessageDialog(this,"Chọn khuyến mãi cần sửa."); return; }
        if(them && table.getSelectedRow()>=0) { JOptionPane.showMessageDialog(this,"Bấm Làm mới trước khi thêm mã khác."); return; }
        if(cboLoai.getSelectedIndex()<0) { JOptionPane.showMessageDialog(this,"Chưa có loại khuyến mãi."); return; }
        try {
            KhuyenMai k=new KhuyenMai(txtMa.getText(),txtTen.getText(),dsLoai.get(cboLoai.getSelectedIndex()),Double.parseDouble(txtGiaTri.getText().trim()),ngayBatDau.getDate(),ngayKetThuc.getDate());
            k.setKieuGiam(cboKieu.getSelectedIndex()==0?"PHAN_TRAM":"SO_TIEN");
            if(dao.luu(k,them)) { loadData(); lamMoiForm(); }
            else JOptionPane.showMessageDialog(this,dao.getThongBaoLoi());
        } catch(NumberFormatException e) { JOptionPane.showMessageDialog(this,"Nhập giá trị giảm bằng số."); }
    }
    private void xoa() {
        if(table.getSelectedRow()<0) { JOptionPane.showMessageDialog(this,"Chọn mã cần xóa."); return; }
        if(JOptionPane.showConfirmDialog(this,"Xóa mã khuyến mãi này?","Xác nhận",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION) return;
        if(dao.xoa(txtMa.getText())) { loadData(); lamMoiForm(); } else JOptionPane.showMessageDialog(this,dao.getThongBaoLoi());
    }
}
