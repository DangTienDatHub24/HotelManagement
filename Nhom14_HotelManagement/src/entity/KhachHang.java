package entity;

import java.time.LocalDate;

public class KhachHang {
	private String maKH;
	private String hoTen;
	private LocalDate ngaySinh;
	private String gioiTinh;
	private String soCCCD;
	private String soDienThoai;
	private String quocTich;
	private String email;
	private String diaChi;
	private String queQuan;
	
	public KhachHang() {
		this("","",LocalDate.now(),"","","","","","","");
	}

	public KhachHang(String maKH, String hoTen, LocalDate ngaySinh, String gioiTinh, String soCCCD, String soDienThoai,
			String quocTich, String email, String diaChi, String queQuan) {
		super();
		this.maKH = maKH;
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

	public String getMaKH() {
		return maKH;
	}

	public void setMaKH(String maKH) {
		this.maKH = maKH;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public LocalDate getNgaySinh() {
		return ngaySinh;
	}

	public void setNgaySinh(LocalDate ngaySinh) {
		this.ngaySinh = ngaySinh;
	}

	public String getGioiTinh() {
		return gioiTinh;
	}

	public void setGioiTinh(String gioiTinh) {
		this.gioiTinh = gioiTinh;
	}

	public String getSoCCCD() {
		return soCCCD;
	}

	public void setSoCCCD(String soCCCD) {
		this.soCCCD = soCCCD;
	}

	public String getSoDienThoai() {
		return soDienThoai;
	}

	public void setSoDienThoai(String soDienThoai) {
		this.soDienThoai = soDienThoai;
	}

	public String getQuocTich() {
		return quocTich;
	}

	public void setQuocTich(String quocTich) {
		this.quocTich = quocTich;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDiaChi() {
		return diaChi;
	}

	public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}

	public String getQueQuan() {
		return queQuan;
	}

	public void setQueQuan(String queQuan) {
		this.queQuan = queQuan;
	}

	@Override
	public String toString() {
		return "KhachHang [maKH=" + maKH + ", hoTen=" + hoTen + ", ngaySinh=" + ngaySinh + ", gioiTinh=" + gioiTinh
				+ ", soCCCD=" + soCCCD + ", soDienThoai=" + soDienThoai + ", quocTich=" + quocTich + ", email=" + email
				+ ", diaChi=" + diaChi + ", queQuan=" + queQuan + "]";
	}
	
	
}
