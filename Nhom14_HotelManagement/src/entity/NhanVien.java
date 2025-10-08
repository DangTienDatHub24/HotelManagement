package entity;

import java.time.LocalDate;

public class NhanVien {
	private String maNV;
	private String hoTen;
	private LocalDate ngaySinh;
	private String gioiTinh;
	private String soCCCD;
	private String soDienThoai;
	private String quocTich;
	private String email;
	private String diaChi;
	private String queQuan;
	
	public NhanVien() {
		this("","",LocalDate.now(),"","","","","","","");
	}

	public NhanVien(String maNV, String hoTen, LocalDate ngaySinh, String gioiTinh, String soCCCD, String soDienThoai,
			String quocTich, String email, String diaChi, String queQuan) {
		super();
		this.maNV = maNV;
		this.hoTen = hoTen;
		this.ngaySinh = ngaySinh;
		this.gioiTinh = gioiTinh;
		this.soCCCD = soCCCD;
		this.soDienThoai = soDienThoai;
		this.quocTich = quocTich;
		this.email = email;
		this.diaChi = diaChi;
		this.queQuan = queQuan;
	}
	
	
}
