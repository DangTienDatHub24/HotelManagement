package entity;

public class TrangThaiPhong {
    private String maTrangThai;
    private String tenTrangThai;
    private String moTa;

    public TrangThaiPhong(String maTrangThai, String tenTrangThai, String moTa) {
        this.maTrangThai = maTrangThai;
        this.tenTrangThai = tenTrangThai;
        this.moTa = moTa;
    }

    public TrangThaiPhong(String maTrangThai) {
        this.maTrangThai = maTrangThai;
    }

    public String getMaTrangThai() { return maTrangThai; }
    public String getTenTrangThai() { return tenTrangThai; }
    public String getMoTa() { return moTa; }

    public void setMaTrangThai(String maTrangThai) { this.maTrangThai = maTrangThai; }
    public void setTenTrangThai(String tenTrangThai) { this.tenTrangThai = tenTrangThai; }
    public void setMoTa(String moTa) { this.moTa = moTa; }

    @Override
    public String toString() {
        return tenTrangThai;
    }
}
