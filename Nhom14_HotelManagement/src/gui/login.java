package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import DAO.Login_DAO;
import connectDB.ConnectDB;
import entity.NhanVien;

public class login extends JFrame implements ActionListener, KeyListener {
	private JTextField txtUsername;
	private JPasswordField txtPassword;
	private JButton btnLogin, btnExit;
	private Login_DAO login_dao;
	public static String tenNhanVien;
	public static String chucVu;
	public static String maNhanVien;
	
	public login() {
		setTitle("HỆ THỐNG QUẢN LÝ KHÁCH SẠN MINH TÂM MASSAGE");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1000, 700);
		setLocationRelativeTo(null);
		setLayout(new GridLayout(1, 2)); // chia đôi màn hình
		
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

		// ===== PANEL PHẢI: FORM ĐĂNG NHẬP =====
		JPanel pnlRight = new JPanel();
		pnlRight.setBackground(Color.decode("#3f3052")); // Nền đen
		pnlRight.setBorder(new EmptyBorder(80, 100, 80, 100));
		pnlRight.setLayout(new BoxLayout(pnlRight, BoxLayout.Y_AXIS));

		
		// Tiêu đề
		JLabel lblTitle = new JLabel("ĐĂNG NHẬP");
		lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
		lblTitle.setForeground(Color.WHITE); // Đổi sang trắng
		lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

		pnlRight.add(Box.createVerticalStrut(40));
		pnlRight.add(lblTitle);
		pnlRight.add(Box.createVerticalStrut(60));

		// ===== HÀNG NHẬP TÊN & MẬT KHẨU =====
		Font fontLbl = new Font("Segoe UI", Font.PLAIN, 17);
		Font fontTxt = new Font("Segoe UI", Font.PLAIN, 16);

		// Username row
		JPanel pnlUser = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		pnlUser.setOpaque(false);
		JLabel lblUser = new JLabel("Tên đăng nhập:");
		lblUser.setFont(fontLbl);
		lblUser.setForeground(Color.WHITE); // chữ trắng
		txtUsername = new JTextField(18);
		txtUsername.setFont(fontTxt);
		txtUsername.setPreferredSize(new Dimension(250, 35));
		pnlUser.add(lblUser);
		pnlUser.add(txtUsername);

		// Password row
		JPanel pnlPass = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		pnlPass.setOpaque(false);
		JLabel lblPass = new JLabel("Mật khẩu:");
		lblPass.setFont(fontLbl);
		lblPass.setForeground(Color.WHITE); // chữ trắng
		txtPassword = new JPasswordField(18);
		txtPassword.setFont(fontTxt);
		txtPassword.setPreferredSize(new Dimension(250, 35));
		pnlPass.add(lblPass);
		pnlPass.add(txtPassword);
		
		txtUsername.addKeyListener(this);
		txtPassword.addKeyListener(this);
		
		txtUsername.setText("quanly1");
		txtPassword.setText("pass001");


		// ===== NÚT CHỨC NĂNG =====
		JPanel pnlButtons = new JPanel();
		pnlButtons.setOpaque(false);
		pnlButtons.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 20));

		btnLogin = new JButton("Đăng nhập");
		btnExit = new JButton("Thoát");

		btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 16));
		btnExit.setFont(new Font("Segoe UI", Font.BOLD, 16));

		btnLogin.setBackground(new Color(82, 171, 152));
		btnExit.setBackground(new Color(200, 60, 60));

		btnLogin.setForeground(Color.WHITE);
		btnExit.setForeground(Color.WHITE);

		btnLogin.setFocusPainted(false);
		btnExit.setFocusPainted(false);

		btnLogin.setPreferredSize(new Dimension(140, 40));
		btnExit.setPreferredSize(new Dimension(140, 40));

		// Hover effect
		btnLogin.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btnLogin.setBackground(new Color(70, 150, 135));
			}
			public void mouseExited(MouseEvent e) {
				btnLogin.setBackground(new Color(82, 171, 152));
			}
		});

		btnExit.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btnExit.setBackground(new Color(170, 40, 40));
			}
			public void mouseExited(MouseEvent e) {
				btnExit.setBackground(new Color(200, 60, 60));
			}
		});

		pnlButtons.add(btnLogin);
		pnlButtons.add(btnExit);

		// ===== ADD COMPONENTS =====
		pnlRight.add(pnlUser);
		pnlRight.add(pnlPass);
		pnlRight.add(Box.createVerticalStrut(40));
		pnlRight.add(pnlButtons);
		pnlRight.add(Box.createVerticalGlue());

		// ===== GẮN SỰ KIỆN =====
		btnLogin.addActionListener(this);
		btnExit.addActionListener(this);

		add(pnlLeft);
		add(pnlRight);
	}

	private boolean checkAccount(String username,String password) {
		NhanVien nv = login_dao.checkNhanVien(username, password);
		if (nv!= null) {
			tenNhanVien = nv.getHoTen();
			chucVu = nv.getChucVu().getTenChucVu();
			maNhanVien = nv.getMaNV();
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
		if (e.getKeyCode()==KeyEvent.VK_ENTER) {
			btnLogin.doClick();
		}
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
}
