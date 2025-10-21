package entity;

import java.time.LocalDateTime;

public class ChiTietHoaDonDichVu {
	private HoaDon hoaDon;
	private Phong phong;
	private DichVu dichVu;
	private int soLuong;
	private double gia;
	private LocalDateTime ngayDat;

	public ChiTietHoaDonDichVu() {
		this(null, null, null, 0, 0.0, LocalDateTime.now());
	}

	public ChiTietHoaDonDichVu(HoaDon hoaDon, Phong phong, DichVu dichVu, int soLuong, double gia, LocalDateTime ngayDat) {
		this.hoaDon = hoaDon;
		this.phong = phong;
		this.dichVu = dichVu;
		this.soLuong = soLuong;
		this.gia = gia;
		this.ngayDat = ngayDat;
	}

	public HoaDon getHoaDon() {
		return hoaDon;
	}

	public void setHoaDon(HoaDon hoaDon) {
		this.hoaDon = hoaDon;
	}

	public Phong getPhong() {
		return phong;
	}

	public void setPhong(Phong phong) {
		this.phong = phong;
	}

	public DichVu getDichVu() {
		return dichVu;
	}

	public void setDichVu(DichVu dichVu) {
		this.dichVu = dichVu;
	}

	public int getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(int soLuong) {
		this.soLuong = soLuong;
	}

	public double getGia() {
		return gia;
	}

	public void setGia(double gia) {
		this.gia = gia;
	}

	public LocalDateTime getNgayDat() {
		return ngayDat;
	}

	public void setNgayDat(LocalDateTime ngayDat) {
		this.ngayDat = ngayDat;
	}

	@Override
	public String toString() {
		return "ChiTietHoaDonDichVu [hoaDon=" + hoaDon + ", phong=" + phong + ", dichVu=" + dichVu + ", soLuong="
				+ soLuong + ", gia=" + gia + ", ngayDat=" + ngayDat + "]";
	}
}
