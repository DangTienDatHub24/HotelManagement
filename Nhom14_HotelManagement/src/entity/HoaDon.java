package entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class HoaDon {
	private String maHoaDon;
	private NhanVien nhanVien;
	private KhachHang khachHang;
	private PhieuDatPhong phieuDatPhong;
	private LocalDateTime ngayLap;
	private double thue;
	private String trangThai;
	
	public HoaDon() {
		this("",null,null,null,LocalDateTime.now(),0.0,"");
	}

	

	public HoaDon(String maHoaDon, NhanVien nhanVien, KhachHang khachHang, PhieuDatPhong phieuDatPhong,
			LocalDateTime ngayLap, double thue, String trangThai) {	
		this.maHoaDon = maHoaDon;
		this.nhanVien = nhanVien;
		this.khachHang = khachHang;
		this.phieuDatPhong = phieuDatPhong;
		this.ngayLap = ngayLap;
		this.thue = thue;
		this.trangThai = trangThai;
	}



	public String getMaHoaDon() {
		return maHoaDon;
	}

	public void setMaHoaDon(String maHoaDon) {
		this.maHoaDon = maHoaDon;
	}

	public NhanVien getNhanVien() {
		return nhanVien;
	}

	public void setNhanVien(NhanVien nhanVien) {
		this.nhanVien = nhanVien;
	}

	public KhachHang getKhachHang() {
		return khachHang;
	}

	public void setKhachHang(KhachHang khachHang) {
		this.khachHang = khachHang;
	}

	public PhieuDatPhong getPhieuDatPhong() {
		return phieuDatPhong;
	}

	public void setPhieuDatPhong(PhieuDatPhong phieuDatPhong) {
		this.phieuDatPhong = phieuDatPhong;
	}

	public LocalDateTime getNgayLap() {
		return ngayLap;
	}

	public void setNgayLap(LocalDateTime ngayLap) {
		this.ngayLap = ngayLap;
	}

	public double getThue() {
		return thue;
	}

	public void setThue(double thue) {
		this.thue = thue;
	}
	
	

	public String getTrangThai() {
		return trangThai;
	}



	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}



	@Override
	public String toString() {
		return "HoaDon [maHoaDon=" + maHoaDon + ", nhanVien=" + nhanVien + ", khachHang=" + khachHang
				+ ", phieuDatPhong=" + phieuDatPhong + ", ngayLap=" + ngayLap + ", thue=" + thue + ", trangThai="
				+ trangThai + "]";
	}



	
	
	
	
}
