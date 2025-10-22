package entity;

public class Phong {
    private String maPhong;
    private String soPhong;
    private LoaiPhong loaiPhong;
    private TrangThaiPhong trangThai;
    private int tang;
    private boolean hoatDong;

    public Phong(String maPhong, String soPhong, LoaiPhong loaiPhong, TrangThaiPhong trangThai, int tang, boolean hoatDong) {
        this.maPhong = maPhong;
        this.soPhong = soPhong;
        this.loaiPhong = loaiPhong;
        this.trangThai = trangThai;
        this.tang = tang;
        this.hoatDong = hoatDong;
    }

    public String getMaPhong() { return maPhong; }
    public String getSoPhong() { return soPhong; }
    public LoaiPhong getLoaiPhong() { return loaiPhong; }
    public TrangThaiPhong getTrangThai() { return trangThai; }
    public int getTang() { return tang; }
    public boolean isHoatDong() { return hoatDong; }

    public void setMaPhong(String maPhong) { this.maPhong = maPhong; }
    public void setSoPhong(String soPhong) { this.soPhong = soPhong; }
    public void setLoaiPhong(LoaiPhong loaiPhong) { this.loaiPhong = loaiPhong; }
    public void setTrangThai(TrangThaiPhong trangThai) { this.trangThai = trangThai; }
    public void setTang(int tang) { this.tang = tang; }
    public void setHoatDong(boolean hoatDong) { this.hoatDong = hoatDong; }
}
