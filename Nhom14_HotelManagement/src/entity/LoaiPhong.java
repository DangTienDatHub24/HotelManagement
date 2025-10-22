package entity;

public class LoaiPhong {
    private String maLoaiPhong;
    private String tenLoaiPhong;
    private String moTa;
    private double giaPhong;

    public LoaiPhong(String maLoaiPhong, String tenLoaiPhong, String moTa, double giaPhong) {
        this.maLoaiPhong = maLoaiPhong;
        this.tenLoaiPhong = tenLoaiPhong;
        this.moTa = moTa;
        this.giaPhong = giaPhong;
    }

    public LoaiPhong(String maLoaiPhong) {
        this.maLoaiPhong = maLoaiPhong;
    }

    public String getMaLoaiPhong() { return maLoaiPhong; }
    public String getTenLoaiPhong() { return tenLoaiPhong; }
    public String getMoTa() { return moTa; }
    public double getGiaPhong() { return giaPhong; }

    public void setMaLoaiPhong(String maLoaiPhong) { this.maLoaiPhong = maLoaiPhong; }
    public void setTenLoaiPhong(String tenLoaiPhong) { this.tenLoaiPhong = tenLoaiPhong; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
    public void setGiaPhong(double giaPhong) { this.giaPhong = giaPhong; }

    @Override
    public String toString() {
        return tenLoaiPhong;
    }
}
