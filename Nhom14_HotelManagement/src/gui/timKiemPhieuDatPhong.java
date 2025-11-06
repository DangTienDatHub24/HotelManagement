package gui;

import entity.KhachHang;
import entity.NhanVien;
import entity.PhieuDatPhong;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class timKiemPhieuDatPhong extends JFrame {
    private JTextField txtTuKhoa;
    private JRadioButton rdoMaPhieu, rdoCCCD;
    private JButton btnTimKiem, btnLamMoi;
    private JTable tblKetQua;
    private DefaultTableModel model;

    private List<PhieuDatPhong> danhSachMau = new ArrayList<>();


    public timKiemPhieuDatPhong() {
        setTitle("Tìm kiếm phiếu đặt phòng");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(MAXIMIZED_BOTH);
        setLayout(new BorderLayout(10, 10));

        // Panel tìm kiếm
        JPanel pnlTimKiem = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtTuKhoa = new JTextField(25);
        rdoMaPhieu = new JRadioButton("Mã phiếu", true);
        rdoCCCD = new JRadioButton("Số CCCD");
        ButtonGroup group = new ButtonGroup();
        group.add(rdoMaPhieu);
        group.add(rdoCCCD);
        btnTimKiem = new JButton("Tìm kiếm");
        btnLamMoi = new JButton("Làm mới");

        pnlTimKiem.add(new JLabel("Nhập từ khóa:"));
        pnlTimKiem.add(txtTuKhoa);
        pnlTimKiem.add(rdoMaPhieu);
        pnlTimKiem.add(rdoCCCD);
        pnlTimKiem.add(btnTimKiem);
        pnlTimKiem.add(btnLamMoi);

        // Bảng kết quả
        String[] cols = {"Mã phiếu", "Ngày xuất", "CCCD KH", "Tên KH", "SĐT", "Mã NV", "Tên NV"};
        model = new DefaultTableModel(cols, 0);
        tblKetQua = new JTable(model);
        tblKetQua.setRowHeight(28);
        tblKetQua.setFont(new Font("Arial", Font.PLAIN, 16));
        tblKetQua.setDefaultEditor(Object.class, null);

        JScrollPane scrollPane = new JScrollPane(tblKetQua);

        add(pnlTimKiem, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        taoDuLieuMau();
        btnTimKiem.addActionListener(e -> timKiem());
        btnLamMoi.addActionListener(e -> lamMoi());

        lamMoi();
    }

    private void timKiem() {
        String tuKhoa = txtTuKhoa.getText().trim();
        if (tuKhoa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập từ khóa!");
            return;
        }

        model.setRowCount(0);
        boolean timThay = false;

        for (PhieuDatPhong pdp : danhSachMau) {
            if (rdoMaPhieu.isSelected() && pdp.getMaDatPhong().equalsIgnoreCase(tuKhoa)) {
                model.addRow(toRow(pdp));
                timThay = true;
            } else if (rdoCCCD.isSelected() && pdp.getKhachHang().getSoCCCD().equals(tuKhoa)) {
                model.addRow(toRow(pdp));
                timThay = true;
            }
        }

        if (!timThay) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy phiếu đặt phòng!");
        }
    }

    private void lamMoi() {
        model.setRowCount(0);
        txtTuKhoa.setText("");
        rdoMaPhieu.setSelected(true);

        for (PhieuDatPhong pdp : danhSachMau) {
            model.addRow(toRow(pdp));
        }
    }

    private Object[] toRow(PhieuDatPhong pdp) {
        return new Object[]{
            pdp.getMaDatPhong(),
            pdp.getNgayXuatPhieu().toLocalDate(),
            pdp.getKhachHang().getSoCCCD(),
            pdp.getKhachHang().getHoTen(),
            pdp.getKhachHang().getSoDienThoai(),
            pdp.getNhanVien().getMaNV(),
            pdp.getNhanVien().getHoTen()
        };
    }
    
    private void taoDuLieuMau() {
        PhieuDatPhong pdp1 = new PhieuDatPhong();
        pdp1.setMaDatPhong("PDP001");
        pdp1.setNgayXuatPhieu(LocalDateTime.of(2025, 10, 1, 10, 0));

        KhachHang kh1 = new KhachHang();
        kh1.setMaKH("KH001");
        kh1.setHoTen("Nguyễn Văn A");
        kh1.setSoCCCD("079123456789");
        kh1.setSoDienThoai("0909123456");
        pdp1.setKhachHang(kh1);

        NhanVien nv1 = new NhanVien();
        nv1.setMaNV("NV01");
        nv1.setHoTen("Lê Thị Nhân");
        pdp1.setNhanVien(nv1);

        danhSachMau.add(pdp1);

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new timKiemPhieuDatPhong().setVisible(true));
    }
}