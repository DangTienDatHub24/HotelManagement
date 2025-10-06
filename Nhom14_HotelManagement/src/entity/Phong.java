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
	
	
	
	
	
}
