package entity;

public class HoaDon_KhuyenMai {
	private HoaDon hoaDon;
	private KhuyenMai khuyenMai;
	private String ghiChu;
	
	public HoaDon_KhuyenMai() {
		this(null,null,"");
	}

	public HoaDon_KhuyenMai(HoaDon hoaDon, KhuyenMai khuyenMai, String ghiChu) {
		super();
		this.hoaDon = hoaDon;
		this.khuyenMai = khuyenMai;
		this.ghiChu = ghiChu;
	}

	public HoaDon getHoaDon() {
		return hoaDon;
	}

	public void setHoaDon(HoaDon hoaDon) {
		this.hoaDon = hoaDon;
	}

	public KhuyenMai getKhuyenMai() {
		return khuyenMai;
	}

	public void setKhuyenMai(KhuyenMai khuyenMai) {
		this.khuyenMai = khuyenMai;
	}

	public String getGhiChu() {
		return ghiChu;
	}

	public void setGhiChu(String ghiChu) {
		this.ghiChu = ghiChu;
	}

	@Override
	public String toString() {
		return "HoaDon_KhuyenMai [hoaDon=" + hoaDon + ", khuyenMai=" + khuyenMai + ", ghiChu=" + ghiChu + "]";
	}
	
	
}
