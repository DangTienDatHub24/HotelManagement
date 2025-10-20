package entity;

public class TrangThaiPhong {
    private String maTrangThai;
    private String tenTrangThai;
    private String moTa;

    public TrangThaiPhong() {
    	this("","","");
    	
    }

    public TrangThaiPhong(String maTrangThai, String tenTrangThai, String moTa) {
        this.maTrangThai = maTrangThai;
        this.tenTrangThai = tenTrangThai;
        this.moTa = moTa;
    }

    public String getMaTrangThai() {
        return maTrangThai;
    }

    public void setMaTrangThai(String maTrangThai) {
        this.maTrangThai = maTrangThai;
    }

    public String getTenTrangThai() {
        return tenTrangThai;
    }

    public void setTenTrangThai(String tenTrangThai) {
        this.tenTrangThai = tenTrangThai;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

	@Override
	public String toString() {
		return "TrangThaiPhong [maTrangThai=" + maTrangThai + ", tenTrangThai=" + tenTrangThai + ", moTa=" + moTa + "]";
	}

   
}
