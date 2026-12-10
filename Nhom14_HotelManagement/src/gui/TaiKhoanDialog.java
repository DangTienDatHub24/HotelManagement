package gui;

import java.awt.*;
import javax.swing.*;
import DAO.Login_DAO;
import entity.NhanVien;

public class TaiKhoanDialog extends JDialog {
    private Login_DAO dao=new Login_DAO();
    private JPasswordField txtCu=new JPasswordField(),txtMoi=new JPasswordField(),txtXacNhan=new JPasswordField();

    public TaiKhoanDialog(Window owner) {
        super(owner,"Tài khoản của tôi",ModalityType.APPLICATION_MODAL);
        setSize(500,430); setLocationRelativeTo(owner); setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        NhanVien nv=dao.getTaiKhoan(login.maNhanVien);
        if(nv==null) throw new IllegalStateException("Tài khoản không còn hoạt động. Vui lòng đăng nhập lại.");
        JPanel form=new JPanel(new GridLayout(7,2,10,10));
        form.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        form.add(new JLabel("Mã nhân viên:")); form.add(new JLabel(nv.getMaNV()));
        form.add(new JLabel("Họ tên:")); form.add(new JLabel(nv.getHoTen()));
        form.add(new JLabel("Tên đăng nhập:")); form.add(new JLabel(nv.getTenDangNhap()));
        form.add(new JLabel("Chức vụ:")); form.add(new JLabel(nv.getChucVu().getTenChucVu()));
        form.add(new JLabel("Mật khẩu hiện tại:")); form.add(txtCu);
        form.add(new JLabel("Mật khẩu mới (6–50 ký tự):")); form.add(txtMoi);
        form.add(new JLabel("Nhập lại mật khẩu mới:")); form.add(txtXacNhan);
        add(form,BorderLayout.CENTER);
        JPanel buttons=new JPanel(); JButton btnLuu=new JButton("Đổi mật khẩu"),btnDong=new JButton("Đóng");
        buttons.add(btnLuu); buttons.add(btnDong); add(buttons,BorderLayout.SOUTH);
        btnDong.addActionListener(e -> dispose());
        btnLuu.addActionListener(e -> doiMatKhau());
    }
    private void doiMatKhau() {
        String cu=new String(txtCu.getPassword()),moi=new String(txtMoi.getPassword()),xacNhan=new String(txtXacNhan.getPassword());
        if(!moi.equals(xacNhan)) { JOptionPane.showMessageDialog(this,"Hai lần nhập mật khẩu mới không khớp."); return; }
        try {
            if(dao.doiMatKhau(login.maNhanVien,cu,moi)) {
                txtCu.setText(""); txtMoi.setText(""); txtXacNhan.setText("");
                JOptionPane.showMessageDialog(this,"Đổi mật khẩu thành công.");
            } else JOptionPane.showMessageDialog(this,"Kiểm tra mật khẩu hiện tại. Mật khẩu mới phải khác mật khẩu cũ, có 6–50 ký tự và không có khoảng trắng đầu/cuối.");
        } catch(IllegalStateException e) { JOptionPane.showMessageDialog(this,e.getMessage()); }
    }
}
