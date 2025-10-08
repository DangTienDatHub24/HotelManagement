package entity;

public class Phong {
	private String maPhong;
	private String soPhong;
	private String loaiPhong;
	private String trangThai;
	private double giaPhong;
	private int tang;
	
	public Phong( ) {
		this("","","","",0.0,1);
	}

	public Phong(String maPhong, String soPhong, String loaiPhong, String trangThai, double giaPhong, int tang) {
		super();
		this.maPhong = maPhong;
		this.soPhong = soPhong;
		this.loaiPhong = loaiPhong;
		this.trangThai = trangThai;
		this.giaPhong = giaPhong;
		this.tang = tang;
	}

	public String getMaPhong() {
		return maPhong;
	}

	public void setMaPhong(String maPhong) {
		if (maPhong == null || !maPhong.matches("^P\\d{3}$")) {
			throw new IllegalArgumentException("Mã phòng không hợp lệ. Chữ cái đầu phải là P và theo sau là 3 kí tự số");
		}
		this.maPhong = maPhong;
	}

	public String getSoPhong() {
		return soPhong;
	}

	public void setSoPhong(String soPhong) {
		if (soPhong == null || !soPhong.matches("^\\d+$")) {
			throw new IllegalArgumentException("Số phòng không hợp lệ. Số phòng phải là kí số");
		}
		this.soPhong = soPhong;
	}

	public String getLoaiPhong() {
		return loaiPhong;
	}

	public void setLoaiPhong(String loaiPhong) {
		this.loaiPhong = loaiPhong;
	}

	public String getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}

	public double getGiaPhong() {
		return giaPhong;
	}

	public void setGiaPhong(double giaPhong) {
		this.giaPhong = giaPhong;
	}

	public int getTang() {
		return tang;
	}

	public void setTang(int tang) {
		this.tang = tang;
	}

	@Override
	public String toString() {
		return "Phong [maPhong=" + maPhong + ", soPhong=" + soPhong + ", loaiPhong=" + loaiPhong + ", trangThai="
				+ trangThai + ", giaPhong=" + giaPhong + ", tang=" + tang + "]";
	}
	
	
	
	
	
}
