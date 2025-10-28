package entity;

import java.time.LocalDateTime;

public class ChitietPhieuDatDichVu {
    private PhieuDatPhong phieuDatPhong;   // Quan hệ tới phiếu đặt phòng
    private DichVu dichVu;                 // Quan hệ tới dịch vụ
    private Phong phong;                   // Quan hệ tới phòng (đổi tên biến thành phong)
    private int soLuong;                   // Số lượng dịch vụ đặt
    private double gia;                    // Giá tại thời điểm đặt
    private LocalDateTime ngayDat;         // Ngày đặt dịch vụ

    // Constructor không tham số
    public ChitietPhieuDatDichVu() {
        this(null, null, null, 0, 0.0, LocalDateTime.now());
    }

    // Constructor đầy đủ
    public ChitietPhieuDatDichVu(PhieuDatPhong phieuDatPhong, DichVu dichVu, Phong phong,
                                 int soLuong, double gia, LocalDateTime ngayDat) {
        this.phieuDatPhong = phieuDatPhong;
        this.dichVu = dichVu;
        this.phong = phong;
        this.soLuong = soLuong;
        this.gia = gia;
        this.ngayDat = ngayDat;
    }

    // Getter và Setter
    public PhieuDatPhong getPhieuDatPhong() {
        return phieuDatPhong;
    }

    public void setPhieuDatPhong(PhieuDatPhong phieuDatPhong) {
        this.phieuDatPhong = phieuDatPhong;
    }

    public DichVu getDichVu() {
        return dichVu;
    }

    public void setDichVu(DichVu dichVu) {
        this.dichVu = dichVu;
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

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public LocalDateTime getNgayDat() {
        return ngayDat;
    }

    public void setNgayDat(LocalDateTime ngayDat) {
        this.ngayDat = ngayDat;
    }

    @Override
    public String toString() {
        return "ChitietPhieuDatDichVu{" +
                "phieuDatPhong=" + (phieuDatPhong != null ? phieuDatPhong.getMaDatPhong() : "null") +
                ", dichVu=" + (dichVu != null ? dichVu.getMaDV() : "null") +
                ", phong=" + (phong != null ? phong.getMaPhong() : "null") +
                ", soLuong=" + soLuong +
                ", gia=" + gia +
                ", ngayDat=" + ngayDat +
                '}';
    }
}
