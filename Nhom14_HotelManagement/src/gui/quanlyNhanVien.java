package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import com.github.lgooddatepicker.components.DatePicker;

import DAO.ChucVu_DAO;
import DAO.DichVu_DAO;
import DAO.Login_DAO;
import DAO.QuanLyNhanVien_DAO;
import connectDB.ConnectDB;
import entity.ChucVu;
import entity.NhanVien;

// 1. Đã implements MouseListener (và thêm các phương thức bắt buộc)
// 2. Không cần "implements ActionListener" vì bạn đã dùng Lambda
public class quanlyNhanVien extends JPanel implements MouseListener {
    private JTextField txtMaNV, txtHoTen, txtSoDienThoai, txtCCCD,
            txtTenDangNhap, txtMatKhau, txtDiaChi, txtQueQuan, txtLuong;
    private JComboBox<String> cboGioiTinh;
    private DatePicker datePickerNgaySinh;
    private JComboBox<String> cboChucvu;
    private JLabel lbltim;
    private JTextField txttim;
    private JButton btntim;
    private JButton btnthem;
    private JButton btnxoatrang;
    private JButton btnxoa;
    private JButton btnsua;
    private JButton btnluu;
    private JSplitPane split;
    private DefaultTableModel modeltable;
    private JTable table;

    // --- ĐÃ XÓA TẤT CẢ BIẾN CỦA MENU BAR ---

    private QuanLyNhanVien_DAO nhanVien_DAO;
    private ChucVu_DAO chucVu_DAO;

    public quanlyNhanVien() {
        setLayout(new BorderLayout());

        JPanel pnor = new JPanel(new BorderLayout());
        // 4. Thêm pnor vào JPanel này (quanlyNhanVien)
        add(pnor, BorderLayout.NORTH);

        // Kết nối DB (Nên gọi 1 lần ở ConnectDB.getInstance().connect() khi khởi động ứng dụng)
        // Tạm thời để ở đây để panel có thể chạy độc lập
        ConnectDB.getInstance().connect();
        nhanVien_DAO = new QuanLyNhanVien_DAO();
        chucVu_DAO = new ChucVu_DAO();
        

        // =============== TITLE ===============
        JPanel pnor1 = new JPanel();
        JLabel lbltitle = new JLabel("Quản lý nhân viên");
        lbltitle.setFont(new Font("Arial", Font.BOLD, 28));
        lbltitle.setForeground(Color.WHITE);
        pnor1.setBackground(new Color(82, 181, 235));
        pnor1.add(lbltitle);
        pnor.add(pnor1, BorderLayout.NORTH);

        // =============== NHẬP THÔNG TIN ===============
        JPanel pnor2 = new JPanel(new GridLayout(1, 2, 20, 0));
        TitledBorder border1 = BorderFactory.createTitledBorder("NHẬP DỮ LIỆU");
        border1.setTitleFont(new Font("Arial", Font.BOLD, 18));
        border1.setTitleColor(new Color(0, 102, 204));
        pnor2.setBorder(border1);
        pnor.add(pnor2, BorderLayout.CENTER);

        // ==== Cột trái ====
        Box boxLeft = Box.createVerticalBox();
        pnor2.add(boxLeft);
        txtMaNV = new JTextField(20);
        txtMaNV.setEditable(false);
        boxLeft.add(createInputField("Mã nhân viên:", txtMaNV));
        boxLeft.add(Box.createVerticalStrut(10));
        boxLeft.add(createInputField("Họ và tên:", txtHoTen = new JTextField(20)));
        boxLeft.add(Box.createVerticalStrut(10));
        boxLeft.add(createDateField("Ngày sinh:", datePickerNgaySinh = new DatePicker()));
        boxLeft.add(Box.createVerticalStrut(10));
        boxLeft.add(createComboGioitinh("Giới tính:", cboGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ"})));
        boxLeft.add(Box.createVerticalStrut(10));
        boxLeft.add(createInputField("Số điện thoại:", txtSoDienThoai = new JTextField(20)));
        boxLeft.add(Box.createVerticalStrut(10));
        boxLeft.add(createInputField("Số CCCD:", txtCCCD = new JTextField(20)));

        // ==== Cột phải ====
        Box boxRight = Box.createVerticalBox();
        pnor2.add(boxRight);

        cboChucvu = new JComboBox<>();
        for (ChucVu cv : chucVu_DAO.getAllChucVu()) {
            cboChucvu.addItem(cv.getTenChucVu());
        }
        boxRight.add(createComboChucVu("Chức vụ:", cboChucvu));
        boxRight.add(Box.createVerticalStrut(10));
        boxRight.add(createInputField("Tên đăng nhập:", txtTenDangNhap = new JTextField(20)));
        boxRight.add(Box.createVerticalStrut(10));
        boxRight.add(createInputField("Mật khẩu:", txtMatKhau = new JTextField(20)));
        boxRight.add(Box.createVerticalStrut(10));
        boxRight.add(createInputField("Địa chỉ:", txtDiaChi = new JTextField(20)));
        boxRight.add(Box.createVerticalStrut(10));
        boxRight.add(createInputField("Quê quán:", txtQueQuan = new JTextField(20)));
        boxRight.add(Box.createVerticalStrut(10));
        boxRight.add(createInputField("Lương:", txtLuong = new JTextField(20)));

        JPanel pcenter = new JPanel();
        pcenter.setLayout(new BorderLayout());
        TitledBorder border2 = BorderFactory.createTitledBorder("THÔNG TIN NHÂN VIÊN");
        border2.setTitleFont(new Font("Arial", Font.BOLD, 18));
        border2.setTitleColor(new Color(0, 102, 204));
        pcenter.setBorder(border2);
        // 5. Thêm pcenter vào JPanel này (quanlyNhanVien)
        add(pcenter, BorderLayout.CENTER);

        String[] headers = {
                "Mã NV", "Họ tên", "Ngày sinh", "Giới tính", "SĐT",
                "Số CCCD", "Chức vụ", "Tên đăng nhập", "Mật khẩu",
                "Địa chỉ", "Quê quán", "Lương"
        };
        modeltable = new DefaultTableModel(headers, 0);
        table = new JTable(modeltable);
        table.setRowHeight(25);
        table.setFont(new Font("Tahoma", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 14));

        JScrollPane scroll = new JScrollPane(table);
        pcenter.add(scroll, BorderLayout.CENTER);

        JPanel pleft = new JPanel();
        pleft.add(lbltim = new JLabel("Nhập mã cần tìm"));
        lbltim.setFont(new Font("Tahoma", Font.BOLD, 14));
        pleft.add(txttim = new JTextField(20));
        pleft.add(btntim = new JButton("Tìm"));
        btntim.setBackground(new Color(156, 39, 176));
        btntim.setForeground(Color.WHITE);

        JPanel prigth = new JPanel();
        prigth.add(btnthem = new JButton("Thêm"));
        btnthem.setBackground(new Color(76, 175, 80));
        btnthem.setForeground(Color.WHITE);
        prigth.add(btnxoatrang = new JButton("Xóa Trắng"));
        btnxoatrang.setBackground(new Color(255, 152, 0));
        btnxoatrang.setForeground(Color.WHITE);
        prigth.add(btnxoa = new JButton("Xóa"));
        btnxoa.setBackground(new Color(244, 67, 54));
        btnxoa.setForeground(Color.WHITE);
        prigth.add(btnsua = new JButton("Sửa"));
        btnsua.setBackground(new Color(33, 150, 243));
        btnsua.setForeground(Color.WHITE);

        split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.add(pleft);
        split.add(prigth);
        pnor.add(split, BorderLayout.SOUTH);

        table.getColumnModel().getColumn(0).setPreferredWidth(80);   // Mã NV
        table.getColumnModel().getColumn(1).setPreferredWidth(150);  // Họ tên
        table.getColumnModel().getColumn(2).setPreferredWidth(100);  // Ngày sinh
        table.getColumnModel().getColumn(3).setPreferredWidth(80);   // Giới tính
        table.getColumnModel().getColumn(4).setPreferredWidth(120);  // SĐT
        table.getColumnModel().getColumn(5).setPreferredWidth(120);  // CCCD
        table.getColumnModel().getColumn(6).setPreferredWidth(100);  // Chức vụ
        table.getColumnModel().getColumn(7).setPreferredWidth(130);  // Tên đăng nhập
        table.getColumnModel().getColumn(8).setPreferredWidth(130);  // Mật khẩu
        table.getColumnModel().getColumn(9).setPreferredWidth(200);  // Địa chỉ
        table.getColumnModel().getColumn(10).setPreferredWidth(150); // Quê quán
        table.getColumnModel().getColumn(11).setPreferredWidth(100); // Lương

        //su kien
        table.addMouseListener(this);

        //upload du lieu nhan vien
        data();

        btnxoatrang.addActionListener(e -> {
            txtMaNV.setText("");
            txtHoTen.setText("");
            txtSoDienThoai.setText("");
            txtCCCD.setText("");
            txtDiaChi.setText("");
            txtQueQuan.setText("");
            txtLuong.setText("");
            txtTenDangNhap.setText("");
            txtMatKhau.setText("");
            datePickerNgaySinh.setDate(null);
            cboChucvu.setSelectedIndex(0);
            cboGioiTinh.setSelectedIndex(0);
            txtHoTen.requestFocus(); // Focus vào Họ tên thay vì Mã NV (vì Mã NV không sửa được)
        });

        btnthem.addActionListener(e -> {
            try {
                String hoTen = txtHoTen.getText().trim();
                LocalDate ngaysinh = datePickerNgaySinh.getDate();
                String gioiTinh = cboGioiTinh.getSelectedItem().toString();
                String soDienThoai = txtSoDienThoai.getText().trim();
                String soCCCD = txtCCCD.getText().trim();
                String diaChi = txtDiaChi.getText().trim();
                String queQuan = txtQueQuan.getText().trim();
                String tendangnhap = txtTenDangNhap.getText().trim();
                String matkhau = txtMatKhau.getText().trim();
                String luongStr = txtLuong.getText().trim().replace(" VNĐ", "").replace(",", "");

                String cv = cboChucvu.getSelectedItem().toString();
                String macv = nhanVien_DAO.machucvutheotenchucvu(cv);
                ChucVu chucvu = new ChucVu();
                chucvu.setMaChucVu(macv);

                // 6. Gọi phương thức validData đã được thêm
                if (!validData(hoTen, soDienThoai, soCCCD, luongStr, tendangnhap, matkhau, diaChi, queQuan, ngaysinh)) {
                    return; 
                }

                double luong = Double.parseDouble(luongStr);

                NhanVien nv = new NhanVien();
                nv.setHoTen(hoTen);
                nv.setNgaySinh(ngaysinh);
                nv.setGioiTinh(gioiTinh);
                nv.setSoDienThoai(soDienThoai);
                nv.setSoCCCD(soCCCD);
                nv.setDiaChi(diaChi);
                nv.setQueQuan(queQuan);
                nv.setLuong(luong);
                nv.setChucVu(chucvu);
                nv.setTenDangNhap(tendangnhap);
                nv.setMatKhau(matkhau);
                nv.setTrangThai(true);

                boolean kq = nhanVien_DAO.themNhanVien(nv);

                if (kq) {
                    JOptionPane.showMessageDialog(this, "Thêm nhân viên thành công!");
                    data(); 
                } else {
                    JOptionPane.showMessageDialog(this, "Thêm nhân viên thất bại!");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        });

        btnxoa.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng cần xóa");
            } else {
                String maNV = modeltable.getValueAt(row, 0).toString();
                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Bạn có chắc muốn xóa nhân viên " + maNV + " không?",
                        "Xác nhận",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    boolean kq = nhanVien_DAO.xoaNhanVien(maNV);
                    if (kq) {
                        JOptionPane.showMessageDialog(this, "Xóa nhân viên thành công!");
                        data();
                    } else {
                        JOptionPane.showMessageDialog(this, "Xóa nhân viên thất bại!");
                    }
                }
            }
        });

        btnsua.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần sửa");
            } else {
                try {
                    String maNV = modeltable.getValueAt(row, 0).toString();
                    String hoTen = txtHoTen.getText().trim();
                    LocalDate ngaysinh = datePickerNgaySinh.getDate();
                    String gioiTinh = cboGioiTinh.getSelectedItem().toString();
                    String soDienThoai = txtSoDienThoai.getText().trim();
                    String soCCCD = txtCCCD.getText().trim();
                    String diaChi = txtDiaChi.getText().trim();
                    String queQuan = txtQueQuan.getText().trim();
                    String luongStr = txtLuong.getText().trim().replace(" VNĐ", "").replace(",", "");
                    String tendangnhap = txtTenDangNhap.getText();
                    String matkhau = txtMatKhau.getText();
                    
                    String cv = cboChucvu.getSelectedItem().toString();
                    String macv = nhanVien_DAO.machucvutheotenchucvu(cv);
                    ChucVu chucvu = new ChucVu();
                    chucvu.setMaChucVu(macv);

                    if (!validData(hoTen, soDienThoai, soCCCD, luongStr, tendangnhap, matkhau, diaChi, queQuan, ngaysinh)) {
                        return; 
                    }
                    double luong = Double.parseDouble(luongStr);

                    NhanVien nv = new NhanVien();
                    nv.setMaNV(maNV);
                    nv.setHoTen(hoTen);
                    nv.setNgaySinh(ngaysinh);
                    nv.setGioiTinh(gioiTinh);
                    nv.setSoDienThoai(soDienThoai);
                    nv.setSoCCCD(soCCCD);
                    nv.setDiaChi(diaChi);
                    nv.setQueQuan(queQuan);
                    nv.setLuong(luong);
                    nv.setChucVu(chucvu);
                    nv.setTrangThai(true);
                    nv.setTenDangNhap(txtTenDangNhap.getText().trim());
                    nv.setMatKhau(txtMatKhau.getText().trim());

                    boolean kq = nhanVien_DAO.suaNhanVien(nv);

                    if (kq) {
                        JOptionPane.showMessageDialog(this, "Cập nhật nhân viên thành công!");
                        data(); 
                    } else {
                        JOptionPane.showMessageDialog(this, "Cập nhật thất bại!");
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
                }
            }
        });

        btntim.addActionListener(e -> {
            String maNV = txttim.getText().trim();
            modeltable.setRowCount(0); 

            if (maNV.isEmpty()) {
                data(); // Nếu ô tìm kiếm trống, tải lại toàn bộ dữ liệu
            } else {
                // Nếu có nhập mã NV thì tìm theo mã
                for (NhanVien nv : nhanVien_DAO.getallNhanVien(true)) {
                    if (nv.getMaNV().equalsIgnoreCase(maNV)) {
                        modeltable.addRow(new Object[]{
                                nv.getMaNV(),
                                nv.getHoTen(),
                                nv.getNgaySinh() != null ? nv.getNgaySinh().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) : "",
                                nv.getGioiTinh(),
                                nv.getSoDienThoai(),
                                nv.getSoCCCD(),
                                nv.getChucVu().getTenChucVu(),
                                nv.getTenDangNhap(),
                                nv.getMatKhau(),
                                nv.getDiaChi(),
                                nv.getQueQuan(),
                                new DecimalFormat("#,###").format(nv.getLuong()) + " VNĐ"
                        });
                        break; // Tìm thấy thì dừng
                    }
                }
            }
        });
    }

    // ====== Các phương thức tiện ích ======
    private Box createInputField(String labelText, JTextField textField) {
        Box box = Box.createHorizontalBox();
        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(150, 30));
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        box.add(label);
        box.add(Box.createHorizontalStrut(10));
        box.add(textField);
        return box;
    }

    private Box createComboGioitinh(String labelText, JComboBox<String> comboBox) {
        Box box = Box.createHorizontalBox();
        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(150, 30));
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        box.add(label);
        box.add(Box.createHorizontalStrut(10));
        box.add(comboBox);
        return box;
    }

    private Box createComboChucVu(String labelText, JComboBox<String> comboBox) {
        Box box = Box.createHorizontalBox();
        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(150, 30));
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        box.add(label);
        box.add(Box.createHorizontalStrut(10));
        box.add(comboBox);
        return box;
    }

    private Box createDateField(String labelText, DatePicker datePicker) {
        Box box = Box.createHorizontalBox();
        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(150, 30));
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        box.add(label);
        box.add(Box.createHorizontalStrut(10));
        box.add(datePicker);
        return box;
    }

    public void data() {
        modeltable.setRowCount(0);
        Boolean trangthai = true;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DecimalFormat df = new DecimalFormat("#,###");
        for (NhanVien nv : nhanVien_DAO.getallNhanVien(trangthai)) {
            String ngaySinhFormatted = "";
            String luong = df.format(nv.getLuong()) + " VNĐ";
            if (nv.getNgaySinh() != null) {
                ngaySinhFormatted = nv.getNgaySinh().format(formatter);
            }
            modeltable.addRow(new Object[]{
                    nv.getMaNV(),
                    nv.getHoTen(),
                    ngaySinhFormatted,
                    nv.getGioiTinh(),
                    nv.getSoDienThoai(),
                    nv.getSoCCCD(),
                    nv.getChucVu().getTenChucVu(),
                    nv.getTenDangNhap(),
                    nv.getMatKhau(),
                    nv.getDiaChi(),
                    nv.getQueQuan(),
                    luong,
            });
        }
    }

    // 7. THÊM PHƯƠNG THỨC VALIDDATA BỊ THIẾU
    private boolean validData(String hoTen, String soDienThoai, String soCCCD, String luongStr,
                              String tenDangNhap, String matKhau, String diaChi, String queQuan, LocalDate ngaySinh) {

        if (hoTen.isEmpty() || soDienThoai.isEmpty() || soCCCD.isEmpty() || luongStr.isEmpty() ||
                tenDangNhap.isEmpty() || matKhau.isEmpty() || diaChi.isEmpty() || queQuan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin.");
            return false;
        }
        
        if (ngaySinh == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày sinh.");
            return false;
        }

        if (!soDienThoai.matches("^0\\d{9}$")) {
            JOptionPane.showMessageDialog(this, "Số điện thoại không hợp lệ (phải 10 số, bắt đầu bằng 0).");
            return false;
        }
        
        if (!soCCCD.matches("^\\d{12}$")) {
            JOptionPane.showMessageDialog(this, "Số CCCD không hợp lệ (phải 12 số).");
            return false;
        }

        try {
            double luong = Double.parseDouble(luongStr);
            if (luong <= 0) {
                JOptionPane.showMessageDialog(this, "Lương phải là số dương.");
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Lương phải là một con số (không chứa ký tự).");
            return false;
        }

        return true; 
    }

    // 8. THÊM CÁC PHƯƠNG THỨC BẮT BUỘC CỦA MOUSELISTENER
    @Override
    public void mouseClicked(MouseEvent e) {
        int r = table.getSelectedRow();
        if (r != -1) {
            txtMaNV.setText(modeltable.getValueAt(r, 0).toString());
            txtHoTen.setText(modeltable.getValueAt(r, 1).toString());

            String ngaySinhStr = modeltable.getValueAt(r, 2).toString();
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                LocalDate localDate = LocalDate.parse(ngaySinhStr, formatter);
                datePickerNgaySinh.setDate(localDate);
            } catch (DateTimeParseException ex) {
                datePickerNgaySinh.clear();
            }

            String gioiTinh = modeltable.getValueAt(r, 3).toString();
            cboGioiTinh.setSelectedItem(gioiTinh);

            txtSoDienThoai.setText(modeltable.getValueAt(r, 4).toString());
            txtCCCD.setText(modeltable.getValueAt(r, 5).toString());

            String chucVu = modeltable.getValueAt(r, 6).toString();
            cboChucvu.setSelectedItem(chucVu);

            txtTenDangNhap.setText(modeltable.getValueAt(r, 7).toString());
            txtMatKhau.setText(modeltable.getValueAt(r, 8).toString());
            txtDiaChi.setText(modeltable.getValueAt(r, 9).toString());
            txtQueQuan.setText(modeltable.getValueAt(r, 10).toString());
            // Lấy chuỗi lương, loại bỏ " VNĐ" và dấu phẩy
            String luongStr = modeltable.getValueAt(r, 11).toString()
                                .replace(" VNĐ", "")
                                .replace(",", "");
            txtLuong.setText(luongStr);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // Không cần dùng
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // Không cần dùng
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // Không cần dùng
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // Không cần dùng
    }
    
    // Phương thức resize icon (giữ nguyên)
    private ImageIcon resizeIcon(ImageIcon originalIcon, int width, int height) {
        if (originalIcon == null) return null;
        Image img = originalIcon.getImage();
        Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(newImg);
    }
    
    // 9. THÊM MAIN ĐỂ TEST (Bọc JPanel trong một JFrame)
    public static void main(String[] args) {
        // Cần gọi ConnectDB trước khi tạo panel
        ConnectDB.getInstance().connect();

        JFrame frame = new JFrame("Test Quản Lý Nhân Viên");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1600, 900);
        frame.setLocationRelativeTo(null);
        
        // Thêm panel quản lý nhân viên vào frame
        frame.add(new quanlyNhanVien());
        
        frame.setVisible(true);
    }
}