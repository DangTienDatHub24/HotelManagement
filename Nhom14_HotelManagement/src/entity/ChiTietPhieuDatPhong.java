package entity;


import java.time.LocalDateTime;

public class ChiTietPhieuDatPhong {
	private PhieuDatPhong phieuDatPhong;
	private Phong phong;
	private LocalDateTime ngayNhanPhong;
	private LocalDateTime ngayTraPhong;
	private double tienCoc;
	
	public ChiTietPhieuDatPhong() {
		this(null,null,LocalDateTime.now().minusDays(1),LocalDateTime.now(),0.0);
	}

	public ChiTietPhieuDatPhong(PhieuDatPhong phieuDatPhong,Phong phong, LocalDateTime ngayNhanPhong,
			LocalDateTime ngayTraPhong,double tienCoc) {
		super();
		this.phieuDatPhong = phieuDatPhong;
		this.phong = phong;
		this.ngayNhanPhong = ngayNhanPhong;
		this.ngayTraPhong = ngayTraPhong;
		this.tienCoc = tienCoc;
	}

	public PhieuDatPhong getPhieuDatPhong() {
		return phieuDatPhong;
	}

	public void setPhieuDatPhong(PhieuDatPhong phieuDatPhong) {
		this.phieuDatPhong = phieuDatPhong;
	}
	
	public Phong getPhong() {
		return phong;
	}

	public void setPhong(Phong phong) {
		this.phong = phong;
	}

	

	public LocalDateTime getNgayNhanPhong() {
		return ngayNhanPhong;
	}

	public void setNgayNhanPhong(LocalDateTime ngayNhanPhong) {
		this.ngayNhanPhong = ngayNhanPhong;
	}

	public LocalDateTime getNgayTraPhong() {
		return ngayTraPhong;
	}

	public void setNgayTraPhong(LocalDateTime ngayTraPhong) {
		this.ngayTraPhong = ngayTraPhong;
	}

	public double getTienCoc() {
		return tienCoc;
	}

	public void setTienCoc(double tienCoc) {
		this.tienCoc = tienCoc;
	}
	@Override
	public String toString() {
		return "ChiTietPhieuDatPhong [phieuDatPhong=" + phieuDatPhong + ", phong=" + phong + ", ngayNhanPhong="
				+ ngayNhanPhong + ", ngayTraPhong=" + ngayTraPhong + ", tienCoc=" + tienCoc + "]";
	}
	
	
	
	
}
