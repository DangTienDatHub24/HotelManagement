package gui;

import java.awt.*;
import java.time.LocalDateTime;
import javax.swing.*;
import DAO.HoaDon_DAO;
import entity.ThongTinHoaDon;

public class HoaDonDialog extends JDialog {
    private HoaDon_DAO dao=new HoaDon_DAO();
    private String maHD;
    private JTextArea txtHoaDon=new JTextArea();
    private JButton btnThanhToan=new JButton("Thanh toán & Trả phòng");
    private DAO.KhuyenMai_DAO kmDAO=new DAO.KhuyenMai_DAO();
    private JComboBox<String> cboKhuyenMai=new JComboBox<>();
    private java.util.List<String> dsMa=new java.util.ArrayList<>();
    private JButton btnApDung=new JButton("Áp dụng / Bỏ mã");

    public HoaDonDialog(Window owner,String maHD) {
        super(owner,"Chi tiết hóa đơn - "+maHD,ModalityType.APPLICATION_MODAL);
        this.maHD=maHD;
        setSize(760,650); setLocationRelativeTo(owner); setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        txtHoaDon.setEditable(false); txtHoaDon.setFont(new Font("Monospaced",Font.PLAIN,14));
        txtHoaDon.setMargin(new Insets(15,15,15,15)); add(new JScrollPane(txtHoaDon),BorderLayout.CENTER);
        JPanel khuyenMai=new JPanel(); khuyenMai.add(new JLabel("Khuyến mãi:")); khuyenMai.add(cboKhuyenMai); khuyenMai.add(btnApDung); add(khuyenMai,BorderLayout.NORTH);
        dsMa.add(""); cboKhuyenMai.addItem("Không áp dụng");
        for(entity.KhuyenMai k:kmDAO.getDanhSach("")) {
            java.time.LocalDate now=java.time.LocalDate.now();
            if(!now.isBefore(k.getNgayBatDau()) && !now.isAfter(k.getNgayKetThuc())) {
                dsMa.add(k.getMaKM()); cboKhuyenMai.addItem(k.getMaKM()+" - "+k.getTenKM()+" ("+k.getGiaTri()+("SO_TIEN".equals(k.getKieuGiam())?" VNĐ)":"%)"));
            }
        }
        btnApDung.addActionListener(e -> {
            if(kmDAO.apDung(maHD,dsMa.get(cboKhuyenMai.getSelectedIndex()))) loadData();
            else JOptionPane.showMessageDialog(this,kmDAO.getThongBaoLoi());
        });
        JPanel bottom=new JPanel(); JButton btnIn=new JButton("In hóa đơn"),btnDong=new JButton("Đóng");
        bottom.add(btnThanhToan); bottom.add(btnIn); bottom.add(btnDong); add(bottom,BorderLayout.SOUTH);
        btnThanhToan.addActionListener(e -> thanhToan()); btnDong.addActionListener(e -> dispose());
        btnIn.addActionListener(e -> {
            try { txtHoaDon.print(); } catch(java.awt.print.PrinterException ex) { JOptionPane.showMessageDialog(this,"Không in được hóa đơn: "+ex.getMessage()); }
        });
        loadData();
    }
    private void loadData() {
        ThongTinHoaDon tt=dao.getThongTinHoaDon(maHD);
        if(tt==null) throw new IllegalStateException("Không tìm thấy hóa đơn.");
        StringBuilder s=new StringBuilder("                 HÓA ĐƠN KHÁCH SẠN\n\n");
        s.append("Mã hóa đơn: ").append(maHD).append("\nMã phiếu: ").append(tt.getHoaDon().getPhieuDatPhong().getMaDatPhong());
        s.append("\nKhách hàng: ").append(tt.getHoaDon().getKhachHang().getHoTen());
        s.append("\nNhân viên: ").append(tt.getHoaDon().getNhanVien().getHoTen());
        s.append("\nTrạng thái: ").append(tt.getHoaDon().getTrangThai()).append("\n\nPHÒNG\n");
        java.time.format.DateTimeFormatter fmt=java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        for(Object[] row:dao.getChiTietPhong(maHD)) {
            s.append(String.format("Phòng %s: %,.0f VNĐ/ngày x %s\n",row[0],row[4],row[3]));
            s.append("  Nhận: ").append(((LocalDateTime)row[1]).format(fmt)).append("\n  Hẹn trả: ").append(((LocalDateTime)row[2]).format(fmt));
            if(row[6]!=null) s.append("\n  Trả thực tế: ").append(((java.sql.Timestamp)row[6]).toLocalDateTime().format(fmt));
            s.append("\n");
        }
        s.append("\nDỊCH VỤ\n");
        for(Object[] row:dao.getChiTietDichVu(maHD))
            s.append(String.format("Phòng %s - %s: %s x %,.0f = %,.0f VNĐ\n",row[0],row[1],row[2],row[3],row[4]));
        s.append("\n").append(tongKet(tt));
        if("Chưa thanh toán".equals(tt.getHoaDon().getTrangThai()))
            s.append("\nPhụ thu trả muộn sẽ được tính lại và hiển thị trước khi xác nhận.\n");
        txtHoaDon.setText(s.toString()); txtHoaDon.setCaretPosition(0);
        btnThanhToan.setEnabled("Chưa thanh toán".equals(tt.getHoaDon().getTrangThai()));
        btnApDung.setEnabled(btnThanhToan.isEnabled()); cboKhuyenMai.setEnabled(btnThanhToan.isEnabled());
        cboKhuyenMai.setSelectedIndex(0);
        String maKM=kmDAO.getMaCuaHoaDon(maHD);
        for(int i=0;i<dsMa.size();i++) if(dsMa.get(i).equals(maKM)) cboKhuyenMai.setSelectedIndex(i);
    }
    private String tongKet(ThongTinHoaDon tt) {
        boolean daThanhToan="Đã thanh toán".equals(tt.getHoaDon().getTrangThai());
        String nhan=tt.getConLai()<0?(daThanhToan?"Đã hoàn lại":"Cần hoàn lại"):(daThanhToan?"Đã thu thêm":"Còn phải thu");
        return String.format("Tiền phòng:  %,.0f VNĐ\nTiền dịch vụ: %,.0f VNĐ\nPhụ thu:      %,.0f VNĐ\nGiảm giá:     %,.0f VNĐ\nThuế (%.0f%%): %,.0f VNĐ\nTỔNG CỘNG:    %,.0f VNĐ\n",
                tt.getTienPhong(),tt.getTienDichVu(),tt.getPhuThu(),tt.getGiamGia(),tt.getHoaDon().getThue()*100,tt.getTienThue(),tt.getTongTien())
                + String.format("Đã đặt cọc:   %,.0f VNĐ\n%s: %,.0f VNĐ\n",tt.getTienCoc(),nhan,Math.abs(tt.getConLai()));
    }
    private void thanhToan() {
        try {
            LocalDateTime gioTra=LocalDateTime.now();
            ThongTinHoaDon tt=dao.xemTruocThanhToan(maHD,gioTra);
            if(tt==null) { JOptionPane.showMessageDialog(this,"Hóa đơn không còn tồn tại."); return; }
            if(JOptionPane.showConfirmDialog(this,tongKet(tt)+"\nXác nhận đã thu đủ tiền còn lại / hoàn tiền dư và trả toàn bộ phòng của phiếu?","Xác nhận thanh toán",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION) return;
            if(dao.thanhToan(maHD,gioTra,tt.getTongTien())) JOptionPane.showMessageDialog(this,"Thanh toán thành công. Các phòng chuyển sang chờ dọn dẹp.");
            else JOptionPane.showMessageDialog(this,dao.getThongBaoLoi());
            loadData();
        } catch(IllegalStateException e) { JOptionPane.showMessageDialog(this,e.getMessage()); }
    }
}
