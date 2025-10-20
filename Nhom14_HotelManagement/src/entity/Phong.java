package entity;

public class Phong {
    private String maPhong;
    private String soPhong;
    private LoaiPhong loaiPhong;
    private TrangThaiPhong trangThai;
    private int tang;
    private boolean hoatDong;

    public Phong() {
        this("", "", null, null, 1, true);
    }

    public Phong(String maPhong, String soPhong, LoaiPhong loaiPhong,
                 TrangThaiPhong trangThai, int tang, boolean hoatDong) {
        this.maPhong = maPhong;
        this.soPhong = soPhong;
        this.loaiPhong = loaiPhong;
        this.trangThai = trangThai;
        this.tang = tang;
        this.hoatDong = hoatDong;
    }

    public String getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(String maPhong) {
        if (maPhong == null || !maPhong.matches("^P\\d+$")) {
            throw new IllegalArgumentException("Mã phòng không hợp lệ. Phải bắt đầu bằng P và theo sau là số");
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

    public LoaiPhong getLoaiPhong() {
        return loaiPhong;
    }

    public void setLoaiPhong(LoaiPhong loaiPhong) {
        this.loaiPhong = loaiPhong;
    }

    public TrangThaiPhong getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(TrangThaiPhong trangThai) {
        this.trangThai = trangThai;
    }

    public int getTang() {
        return tang;
    }

    public void setTang(int tang) {
        this.tang = tang;
    }

    public boolean isHoatDong() {
        return hoatDong;
    }

    public void setHoatDong(boolean hoatDong) {
        this.hoatDong = hoatDong;
    }

    @Override
    public String toString() {
        return "Phong [maPhong=" + maPhong + ", soPhong=" + soPhong
                + ", loaiPhong=" + loaiPhong + ", trangThai=" + trangThai
                + ", tang=" + tang + ", hoatDong=" + hoatDong + "]";
    }
}