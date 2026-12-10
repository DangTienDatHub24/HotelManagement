package entity;

/** Cac khoan tien de hien thi hoa don, khong phai bang du lieu moi. */
public class ThongTinHoaDon {
    private HoaDon hoaDon;
    private double tienPhong, tienDichVu, phuThu, giamGia;

    public ThongTinHoaDon(HoaDon hoaDon, double tienPhong, double tienDichVu, double phuThu, double giamGia) {
        this.hoaDon = hoaDon; this.tienPhong = tienPhong; this.tienDichVu = tienDichVu;
        this.phuThu = phuThu; this.giamGia = giamGia;
    }
    public HoaDon getHoaDon() { return hoaDon; }
    public double getTienPhong() { return tienPhong; }
    public double getTienDichVu() { return tienDichVu; }
    public double getPhuThu() { return phuThu; }
    public double getGiamGia() { return Math.min(tienPhong + tienDichVu + phuThu, giamGia); }
    public double getTienTruocThue() { return lamTron(Math.max(0, tienPhong + tienDichVu + phuThu - getGiamGia())); }
    public double getTienThue() { return lamTron(getTienTruocThue() * hoaDon.getThue()); }
    public double getTongTien() { return lamTron(getTienTruocThue() + getTienThue()); }
    public double getTienCoc() { return hoaDon.getPhieuDatPhong().getTienCoc(); }
    public double getConLai() { return lamTron(getTongTien()-getTienCoc()); }
    private double lamTron(double value) { return Math.round(value * 100) / 100.0; }
}
