package entity;

public class DichVu {
    private String maDV;
    private String tenDV;
    private double giaDV;
    private LoaiDichVu loaiDichVu;
    private DonViTinh donViTinh;

    public DichVu() {
        this("", "", 0.0, null, null);
    }

    public DichVu(String maDV, String tenDV, double giaDV, LoaiDichVu loaiDichVu, DonViTinh donViTinh) {
        this.maDV = maDV;
        this.tenDV = tenDV;
        this.giaDV = giaDV;
        this.loaiDichVu = loaiDichVu;
        this.donViTinh = donViTinh;
    }

    public String getMaDV() {
        return maDV;
    }

    public void setMaDV(String maDV) {
        this.maDV = maDV;
    }

    public String getTenDV() {
        return tenDV;
    }

    public void setTenDV(String tenDV) {
        this.tenDV = tenDV;
    }

    public double getGiaDV() {
        return giaDV;
    }

    public void setGiaDV(double giaDV) {
        this.giaDV = giaDV;
    }

    public LoaiDichVu getLoaiDichVu() {
        return loaiDichVu;
    }

    public void setLoaiDichVu(LoaiDichVu loaiDichVu) {
        this.loaiDichVu = loaiDichVu;
    }

    public DonViTinh getDonViTinh() {
        return donViTinh;
    }

    public void setDonViTinh(DonViTinh donViTinh) {
        this.donViTinh = donViTinh;
    }

    @Override
    public String toString() {
        return "DichVu [maDV=" + maDV + ", tenDV=" + tenDV + ", giaDV=" + giaDV
                + ", loaiDichVu=" + loaiDichVu + ", donViTinh=" + donViTinh + "]";
    }
}