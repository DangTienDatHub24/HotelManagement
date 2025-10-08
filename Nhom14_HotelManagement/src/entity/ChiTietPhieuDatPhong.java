package entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ChiTietPhieuDatPhong {
	private Phong phong;
	private PhieuDatPhong phieuDatPhong;
	private LocalDate ngayNhanPhong;
	private LocalDate ngayTraPhong;
	
	public ChiTietPhieuDatPhong() {
		this(null,null,LocalDate.now().minusDays(1),LocalDate.now());
	}

	public ChiTietPhieuDatPhong(Phong phong, PhieuDatPhong phieuDatPhong, LocalDate ngayNhanPhong,
			LocalDate ngayTraPhong) {
		super();
		this.phong = phong;
		this.phieuDatPhong = phieuDatPhong;
		this.ngayNhanPhong = ngayNhanPhong;
		this.ngayTraPhong = ngayTraPhong;
	}

	public Phong getPhong() {
		return phong;
	}

	public void setPhong(Phong phong) {
		this.phong = phong;
	}

	public PhieuDatPhong getPhieuDatPhong() {
		return phieuDatPhong;
	}

	public void setPhieuDatPhong(PhieuDatPhong phieuDatPhong) {
		this.phieuDatPhong = phieuDatPhong;
	}

	public LocalDate getNgayNhanPhong() {
		return ngayNhanPhong;
	}

	public void setNgayNhanPhong(LocalDate ngayNhanPhong) {
		this.ngayNhanPhong = ngayNhanPhong;
	}

	public LocalDate getNgayTraPhong() {
		return ngayTraPhong;
	}

	public void setNgayTraPhong(LocalDate ngayTraPhong) {
		this.ngayTraPhong = ngayTraPhong;
	}

	@Override
	public String toString() {
		return "ChiTietPhieuDatPhong [phong=" + phong + ", phieuDatPhong=" + phieuDatPhong + ", ngayNhanPhong="
				+ ngayNhanPhong + ", ngayTraPhong=" + ngayTraPhong + "]";
	}
	
	
	
	
}
