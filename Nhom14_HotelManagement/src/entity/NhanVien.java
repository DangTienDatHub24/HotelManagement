package entity;

import java.time.LocalDate;

public class NhanVien {
	private String maNV;
	private String hoTen;
	private LocalDate ngaySinh;
	private String gioiTinh;
	private String soDienThoai;
	private String chucVu;
	private String tenDangNhap;
	private String mauKhau;
	private double luong;
	private String dangLam;
	
	public NhanVien() {
		this("","",LocalDate.now(),"","","","","",0.0,"");
	}

	public NhanVien(String maNV, String hoTen, LocalDate ngaySinh, String gioiTinh, String soDienThoai, String chucVu,
			String tenDangNhap, String mauKhau, double luong, String dangLam) {
		super();
		this.maNV = maNV;
		this.hoTen = hoTen;
		this.ngaySinh = ngaySinh;
		this.gioiTinh = gioiTinh;
		this.soDienThoai = soDienThoai;
		this.chucVu = chucVu;
		this.tenDangNhap = tenDangNhap;
		this.mauKhau = mauKhau;
		this.luong = luong;
		this.dangLam = dangLam;
	}

	public String getDangLam() {
		return dangLam;
	}

	public void setDangLam(String dangLam) {
		this.dangLam = dangLam;
	}

	public String getMaNV() {
		return maNV;
	}

	public void setMaNV(String maNV) {
		this.maNV = maNV;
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

	public String getSoDienThoai() {
		return soDienThoai;
	}

	public void setSoDienThoai(String soDienThoai) {
		this.soDienThoai = soDienThoai;
	}

	public String getChucVu() {
		return chucVu;
	}

	public void setChucVu(String chucVu) {
		this.chucVu = chucVu;
	}

	public String getTenDangNhap() {
		return tenDangNhap;
	}

	public void setTenDangNhap(String tenDangNhap) {
		this.tenDangNhap = tenDangNhap;
	}

	public String getMauKhau() {
		return mauKhau;
	}

	public void setMauKhau(String mauKhau) {
		this.mauKhau = mauKhau;
	}

	public double getLuong() {
		return luong;
	}

	public void setLuong(double luong) {
		this.luong = luong;
	}

	@Override
	public String toString() {
		return "NhanVien [maNV=" + maNV + ", hoTen=" + hoTen + ", ngaySinh=" + ngaySinh + ", gioiTinh=" + gioiTinh
				+ ", soDienThoai=" + soDienThoai + ", chucVu=" + chucVu + ", tenDangNhap=" + tenDangNhap + ", mauKhau="
				+ mauKhau + ", luong=" + luong + "]";
	}
	
	
	
}