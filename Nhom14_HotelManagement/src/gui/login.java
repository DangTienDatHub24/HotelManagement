package gui;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;

import javax.swing.*;

import DAO.Login_DAO;
import connectDB.ConnectDB;
import entity.ChucVu;
import entity.NhanVien;

public class login extends JFrame implements ActionListener, KeyListener {
	private JTextField txtUsername;
	private JPasswordField txtPassword;
	private JButton btnLogin, btnExit;
	private Login_DAO login_dao;
	public static String tenNhanVien;
	public static String chucVu;
	public static String maNhanVien;
	public static LocalDate ngaySinh;
	public static String gioiTinh;
	public static String soDienThoai;
	public static String soCCCD;
	public static String tenDangNhap;
	public static String diaChi;
	public static String queQuan;

	public login() {
		setTitle("Khách Sạn Minh Tâm - Đăng Nhập");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1000, 700);
		setLocationRelativeTo(null);
		setLayout(new GridLayout(1, 2));
		setResizable(false);

		ConnectDB.getInstance().connect();
		login_dao = new Login_DAO();

		// ===== PANEL TRÁI: HÌNH ẢNH =====
		JPanel pnlLeft = new JPanel(new BorderLayout());
		pnlLeft.setBackground(Color.WHITE);
		try {
			ImageIcon imgIcon = new ImageIcon(getClass().getResource("/image/imgLogin.jpg"));
			Image img = imgIcon.getImage().getScaledInstance(500, 700, Image.SCALE_SMOOTH);
			JLabel lblImage = new JLabel(new ImageIcon(img));
			pnlLeft.add(lblImage, BorderLayout.CENTER);
		} catch (Exception e) {
			pnlLeft.add(new JLabel("Không tìm thấy ảnh", SwingConstants.CENTER), BorderLayout.CENTER);
		}

		// ===== PANEL PHẢI: FORM ĐĂNG NHẬP HIỆN ĐẠI =====
		JPanel pnlRight = new JPanel();
		pnlRight.setBackground(Color.WHITE);
		pnlRight.setLayout(null);

		// Container form
		JPanel formPanel = new JPanel();
		formPanel.setBackground(Color.WHITE);
		formPanel.setBounds(50, 120, 400, 460);
		formPanel.setLayout(null);

		// Tiêu đề chính
		JLabel lblWelcome = new JLabel("Chào mừng!");
		lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 36));
		lblWelcome.setForeground(new Color(45, 45, 45));
		lblWelcome.setBounds(0, 0, 400, 50);

		JLabel lblSubtitle = new JLabel("Đăng nhập để tiếp tục sử dụng hệ thống");
		lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblSubtitle.setForeground(new Color(120, 120, 120));
		lblSubtitle.setBounds(0, 50, 400, 25);

		// Label Tên đăng nhập
		JLabel lblUser = new JLabel("Tên đăng nhập");
		lblUser.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblUser.setForeground(new Color(60, 60, 60));
		lblUser.setBounds(0, 105, 400, 20);

		// TextField Username với style hiện đại
		txtUsername = new JTextField();
		txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		txtUsername.setBounds(0, 130, 400, 48);
		txtUsername.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
				BorderFactory.createEmptyBorder(10, 15, 10, 15)));

		// Label Mật khẩu
		JLabel lblPass = new JLabel("Mật khẩu");
		lblPass.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblPass.setForeground(new Color(60, 60, 60));
		lblPass.setBounds(0, 195, 400, 20);

		// PasswordField với style hiện đại
		txtPassword = new JPasswordField();
		txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		txtPassword.setBounds(0, 220, 400, 48);
		txtPassword.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
				BorderFactory.createEmptyBorder(10, 15, 10, 15)));

		// Focus effects cho username
		txtUsername.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				txtUsername.setBorder(BorderFactory.createCompoundBorder(
						BorderFactory.createLineBorder(new Color(66, 134, 244), 2, true),
						BorderFactory.createEmptyBorder(10, 15, 10, 15)));
			}

			@Override
			public void focusLost(FocusEvent e) {
				txtUsername.setBorder(BorderFactory.createCompoundBorder(
						BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
						BorderFactory.createEmptyBorder(10, 15, 10, 15)));
			}
		});

		// Focus effects cho password
		txtPassword.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				txtPassword.setBorder(BorderFactory.createCompoundBorder(
						BorderFactory.createLineBorder(new Color(66, 134, 244), 2, true),
						BorderFactory.createEmptyBorder(10, 15, 10, 15)));
			}

			@Override
			public void focusLost(FocusEvent e) {
				txtPassword.setBorder(BorderFactory.createCompoundBorder(
						BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
						BorderFactory.createEmptyBorder(10, 15, 10, 15)));
			}
		});

		txtUsername.addKeyListener(this);
		txtPassword.addKeyListener(this);

		txtUsername.setText("quanly1");
		txtPassword.setText("pass001");

		// Nút ĐĂNG NHẬP - Modern Style
		btnLogin = new JButton("ĐĂNG NHẬP");
		btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnLogin.setForeground(Color.WHITE);
		btnLogin.setBackground(new Color(66, 134, 244));
		btnLogin.setBounds(0, 295, 400, 50);
		btnLogin.setFocusPainted(false);
		btnLogin.setBorderPainted(false);
		btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

		btnLogin.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnLogin.setBackground(new Color(50, 120, 230));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnLogin.setBackground(new Color(66, 134, 244));
			}
		});

		// Nút THOÁT - Subtle Style
		btnExit = new JButton("Thoát");
		btnExit.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		btnExit.setForeground(new Color(120, 120, 120));
		btnExit.setBackground(Color.WHITE);
		btnExit.setBounds(0, 360, 400, 45);
		btnExit.setFocusPainted(false);
		btnExit.setBorderPainted(true);
		btnExit.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true));
		btnExit.setCursor(new Cursor(Cursor.HAND_CURSOR));

		btnExit.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnExit.setBackground(new Color(250, 250, 250));
				btnExit.setForeground(new Color(231, 76, 60));
				btnExit.setBorder(BorderFactory.createLineBorder(new Color(231, 76, 60), 1, true));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnExit.setBackground(Color.WHITE);
				btnExit.setForeground(new Color(120, 120, 120));
				btnExit.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true));
			}
		});

		// Add components to form
		formPanel.add(lblWelcome);
		formPanel.add(lblSubtitle);
		formPanel.add(lblUser);
		formPanel.add(txtUsername);
		formPanel.add(lblPass);
		formPanel.add(txtPassword);
		formPanel.add(btnLogin);
		formPanel.add(btnExit);

		pnlRight.add(formPanel);

		// Footer
		JLabel lblFooter = new JLabel("© 2024 Khách Sạn Minh Tâm");
		lblFooter.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		lblFooter.setForeground(new Color(150, 150, 150));
		lblFooter.setBounds(180, 650, 200, 20);
		pnlRight.add(lblFooter);

		// ===== GẮN SỰ KIỆN =====
		btnLogin.addActionListener(this);
		btnExit.addActionListener(this);

		add(pnlLeft);
		add(pnlRight);
	}

	private boolean checkAccount(String username, String password) {
		NhanVien nv = login_dao.checkNhanVien(username, password);
		if (nv != null) {
			tenNhanVien = nv.getHoTen();
			chucVu = nv.getChucVu().getTenChucVu();
			maNhanVien = nv.getMaNV();
			ngaySinh = nv.getNgaySinh()	;	
			gioiTinh = nv.getGioiTinh();
			soDienThoai = nv.getSoDienThoai();
			soCCCD = nv.getSoCCCD();
			tenDangNhap = nv.getTenDangNhap();
			diaChi = nv.getDiaChi();
			queQuan = nv.getQueQuan();
			return true;
		}

		return false;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object src = e.getSource();
		if (src == btnLogin) {
			String user = txtUsername.getText().trim();
			String pass = new String(txtPassword.getPassword()).trim();

			if (checkAccount(user, pass)) {
				dispose();
				new trangChu().setVisible(true);
			} else {
				JOptionPane.showMessageDialog(this, "Sai tên đăng nhập hoặc mật khẩu!");
			}
		} else if (src == btnExit) {
			int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn thoát?", "Xác nhận",
					JOptionPane.YES_NO_OPTION);
			if (confirm == JOptionPane.YES_OPTION)
				System.exit(0);
		}
	}

	public static void main(String[] args) {

		new login().setVisible(true);
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_ENTER) {
			btnLogin.doClick();
		}

	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub

	}
}
