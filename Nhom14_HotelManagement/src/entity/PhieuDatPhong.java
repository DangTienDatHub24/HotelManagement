package entity;

import java.time.LocalDateTime;

public class PhieuDatPhong {
    private String maDatPhong;
    private KhachHang khachHang;
    private NhanVien nhanVien;
    private LocalDateTime ngayXuatPhieu;

    public PhieuDatPhong() {
        this("", null, null, LocalDateTime.now());
    }

    public PhieuDatPhong(String maDatPhong, KhachHang khachHang, NhanVien nhanVien, LocalDateTime ngayXuatPhieu) {
        this.maDatPhong = maDatPhong;
        this.khachHang = khachHang;
        this.nhanVien = nhanVien;
        this.ngayXuatPhieu = ngayXuatPhieu;
    }

    public String getMaDatPhong() {
        return maDatPhong;
    }

    public void setMaDatPhong(String maDatPhong) {
        this.maDatPhong = maDatPhong;
    }

    public KhachHang getKhachHang() {
        return khachHang;
    }

    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }

    public LocalDateTime getNgayXuatPhieu() {
        return ngayXuatPhieu;
    }

    public void setNgayXuatPhieu(LocalDateTime ngayXuatPhieu) {
        this.ngayXuatPhieu = ngayXuatPhieu;
    }

    @Override
    public String toString() {
        return "PhieuDatPhong [maDatPhong=" + maDatPhong + ", khachHang=" + khachHang
                + ", nhanVien=" + nhanVien + ", ngayXuatPhieu=" + ngayXuatPhieu + "]";
    }
}