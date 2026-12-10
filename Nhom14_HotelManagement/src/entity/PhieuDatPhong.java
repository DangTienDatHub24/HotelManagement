package entity;

import java.time.LocalDateTime;

public class PhieuDatPhong {
    private String maDatPhong;
    private KhachHang khachHang;
    private NhanVien nhanVien;
    private LocalDateTime ngayXuatPhieu;
    private TrangThaiPhieuDat trangThai;
    private String ghiChu;
    private double tienCoc;
    private boolean daHoanCoc;

    public double getTienCoc() { return tienCoc; }
    public void setTienCoc(double tienCoc) { this.tienCoc = tienCoc; }
    public boolean isDaHoanCoc() { return daHoanCoc; }
    public void setDaHoanCoc(boolean daHoanCoc) { this.daHoanCoc = daHoanCoc; }

    public PhieuDatPhong() {
        this("", null, null, LocalDateTime.now(), null, "");
    }

    public PhieuDatPhong(String maDatPhong, KhachHang khachHang, NhanVien nhanVien, LocalDateTime ngayXuatPhieu) {
        this(maDatPhong, khachHang, nhanVien, ngayXuatPhieu, null, "");
    }

    public PhieuDatPhong(String maDatPhong, KhachHang khachHang, NhanVien nhanVien, LocalDateTime ngayXuatPhieu,
            TrangThaiPhieuDat trangThai, String ghiChu) {
        this.maDatPhong = maDatPhong;
        this.khachHang = khachHang;
        this.nhanVien = nhanVien;
        this.ngayXuatPhieu = ngayXuatPhieu;
        this.trangThai = trangThai;
        this.ghiChu = ghiChu;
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

    public TrangThaiPhieuDat getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(TrangThaiPhieuDat trangThai) {
        this.trangThai = trangThai;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    @Override
    public String toString() {
        return "PhieuDatPhong [maDatPhong=" + maDatPhong + ", khachHang=" + khachHang
                + ", nhanVien=" + nhanVien + ", ngayXuatPhieu=" + ngayXuatPhieu
                + ", trangThai=" + trangThai + ", ghiChu=" + ghiChu + "]";
    }
}
