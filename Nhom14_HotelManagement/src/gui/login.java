package gui;

import javax.swing.JFrame;

public class login extends JFrame{
	public login() {
		setTitle("HỆ THỐNG QUẢN LÝ KHÁCH SẠN MINH TÂM MASSAGE");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1000,700);  
		setLocationRelativeTo(null);
	}
	public static void main(String[] args) {
		new login().setVisible(true);
	}
}
