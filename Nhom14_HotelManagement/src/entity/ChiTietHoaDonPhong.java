package entity;

import java.time.LocalDateTime;

public class ChiTietHoaDonPhong {
    private HoaDon hoaDon;          
    private Phong phong;            
    private int soLuong;           
    private LocalDateTime thoiGianNhan;
    private LocalDateTime thoiGianTra;
    private double donGia;         

    public ChiTietHoaDonPhong() {
        this(null, null, 1, LocalDateTime.now(), LocalDateTime.now().plusDays(1), 0.0);
    }

    public ChiTietHoaDonPhong(HoaDon hoaDon, Phong phong, int soLuong,
                              LocalDateTime thoiGianNhan, LocalDateTime thoiGianTra,
                              double donGia) {
        this.hoaDon = hoaDon;
        this.phong = phong;
        this.soLuong = soLuong;
        this.thoiGianNhan = thoiGianNhan;
        this.thoiGianTra = thoiGianTra;
        this.donGia = donGia;
    }

    public HoaDon getHoaDon() {
        return hoaDon;
    }

    public void setHoaDon(HoaDon hoaDon) {
        this.hoaDon = hoaDon;
    }

    public Phong getPhong() {
        return phong;
    }

    public void setPhong(Phong phong) {
        this.phong = phong;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public LocalDateTime getThoiGianNhan() {
        return thoiGianNhan;
    }

    public void setThoiGianNhan(LocalDateTime thoiGianNhan) {
        this.thoiGianNhan = thoiGianNhan;
    }

    public LocalDateTime getThoiGianTra() {
        return thoiGianTra;
    }

    public void setThoiGianTra(LocalDateTime thoiGianTra) {
        this.thoiGianTra = thoiGianTra;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    @Override
    public String toString() {
        return "ChiTietHoaDonPhong [hoaDon=" + hoaDon 
                + ", phong=" + phong 
                + ", soLuong=" + soLuong 
                + ", thoiGianNhan=" + thoiGianNhan 
                + ", thoiGianTra=" + thoiGianTra 
                + ", donGia=" + donGia + "]";
    }
}
