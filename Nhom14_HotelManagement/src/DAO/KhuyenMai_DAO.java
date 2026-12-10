package DAO;

import java.sql.*;
import java.util.*;
import connectDB.ConnectDB;
import entity.KhuyenMai;
import entity.LoaiKhuyenMai;

public class KhuyenMai_DAO {
    private String thongBaoLoi="";
    public String getThongBaoLoi() { return thongBaoLoi; }

    public List<KhuyenMai> getDanhSach(String tuKhoa) {
        List<KhuyenMai> ds=new ArrayList<>();
        String sql="SELECT k.*,l.tenLoaiKM FROM KhuyenMai k JOIN LoaiKhuyenMai l ON l.maLoaiKM=k.maLoaiKM WHERE k.maKM LIKE ? OR k.tenKM LIKE ? ORDER BY k.maKM";
        try(PreparedStatement ps=ConnectDB.getConnection().prepareStatement(sql)) {
            ps.setString(1,"%"+tuKhoa+"%"); ps.setString(2,"%"+tuKhoa+"%");
            try(ResultSet rs=ps.executeQuery()) {
                while(rs.next()) {
                    LoaiKhuyenMai loai=new LoaiKhuyenMai(); loai.setMaLoaiKM(rs.getString("maLoaiKM")); loai.setTenLoaiKM(rs.getString("tenLoaiKM"));
                    KhuyenMai k=new KhuyenMai(rs.getString("maKM"),rs.getString("tenKM"),loai,rs.getDouble("giaTri"),rs.getDate("ngayBatDau").toLocalDate(),rs.getDate("ngayKetThuc").toLocalDate());
                    k.setKieuGiam(rs.getString("kieuGiam")); ds.add(k);
                }
            }
        } catch(SQLException e) { throw new IllegalStateException("Không tải được khuyến mãi.",e); }
        return ds;
    }
    public List<LoaiKhuyenMai> getLoaiKhuyenMai() {
        List<LoaiKhuyenMai> ds=new ArrayList<>();
        try(Statement st=ConnectDB.getConnection().createStatement();ResultSet rs=st.executeQuery("SELECT maLoaiKM,tenLoaiKM FROM LoaiKhuyenMai ORDER BY maLoaiKM")) {
            while(rs.next()) { LoaiKhuyenMai l=new LoaiKhuyenMai(); l.setMaLoaiKM(rs.getString(1)); l.setTenLoaiKM(rs.getString(2)); ds.add(l); }
        } catch(SQLException e) { throw new IllegalStateException("Không tải được loại khuyến mãi.",e); }
        return ds;
    }
    public String taoMaMoi() {
        try(Statement st=ConnectDB.getConnection().createStatement();ResultSet rs=st.executeQuery("SELECT ISNULL(MAX(TRY_CONVERT(int,SUBSTRING(maKM,3,18))),0)+1 FROM KhuyenMai")) {
            rs.next(); return String.format("KM%02d",rs.getInt(1));
        } catch(SQLException e) { throw new IllegalStateException("Không tạo được mã khuyến mãi.",e); }
    }
    public boolean luu(KhuyenMai k,boolean themMoi) {
        thongBaoLoi=kiemTra(k);
        if(!thongBaoLoi.isEmpty()) return false;
        String sql=themMoi ? "INSERT KhuyenMai(tenKM,maLoaiKM,giaTri,ngayBatDau,ngayKetThuc,kieuGiam,maKM) VALUES(?,?,?,?,?,?,?)"
                : "UPDATE KhuyenMai SET tenKM=?,maLoaiKM=?,giaTri=?,ngayBatDau=?,ngayKetThuc=?,kieuGiam=? WHERE maKM=? AND NOT EXISTS(SELECT 1 FROM HoaDon_KhuyenMai WHERE maKM=KhuyenMai.maKM)";
        try(PreparedStatement ps=ConnectDB.getConnection().prepareStatement(sql)) {
            ps.setString(1,k.getTenKM().trim()); ps.setString(2,k.getLoaiKhuyenMai().getMaLoaiKM()); ps.setDouble(3,k.getGiaTri());
            ps.setDate(4,java.sql.Date.valueOf(k.getNgayBatDau())); ps.setDate(5,java.sql.Date.valueOf(k.getNgayKetThuc())); ps.setString(6,k.getKieuGiam()); ps.setString(7,k.getMaKM());
            if(ps.executeUpdate()==1) return true;
            thongBaoLoi="Mã không tồn tại hoặc đã sử dụng, không được sửa để giữ đúng hóa đơn cũ.";
        } catch(SQLException e) { thongBaoLoi="Không lưu được. Kiểm tra mã trùng và loại khuyến mãi."; }
        return false;
    }
    private String kiemTra(KhuyenMai k) {
        if(k==null || k.getMaKM()==null || !k.getMaKM().matches("KM\\d{2,18}")) return "Mã khuyến mãi phải có dạng KM và các chữ số, tối đa 20 ký tự.";
        if(k.getTenKM()==null || k.getTenKM().isBlank() || k.getTenKM().trim().length()>100) return "Tên khuyến mãi phải có 1–100 ký tự.";
        if(k.getLoaiKhuyenMai()==null) return "Chọn loại khuyến mãi.";
        if(!"PHAN_TRAM".equals(k.getKieuGiam()) && !"SO_TIEN".equals(k.getKieuGiam())) return "Chọn kiểu giảm phần trăm hoặc số tiền.";
        if(!Double.isFinite(k.getGiaTri()) || k.getGiaTri()<=0 || ("PHAN_TRAM".equals(k.getKieuGiam()) && k.getGiaTri()>100)) return "Giá trị giảm phải dương; phần trăm không được quá 100%.";
        if(k.getNgayBatDau()==null || k.getNgayKetThuc()==null || k.getNgayBatDau().isAfter(k.getNgayKetThuc())) return "Ngày kết thúc không được trước ngày bắt đầu.";
        return "";
    }
    public boolean xoa(String maKM) {
        try(PreparedStatement ps=ConnectDB.getConnection().prepareStatement("DELETE KhuyenMai WHERE maKM=? AND NOT EXISTS(SELECT 1 FROM HoaDon_KhuyenMai WHERE maKM=KhuyenMai.maKM)")) {
            ps.setString(1,maKM);
            if(ps.executeUpdate()==1) return true;
            thongBaoLoi="Không tìm thấy mã hoặc mã đã được sử dụng, không được xóa.";
        } catch(SQLException e) { thongBaoLoi="Không xóa được khuyến mãi."; }
        return false;
    }
    public String getMaCuaHoaDon(String maHD) {
        try(PreparedStatement ps=ConnectDB.getConnection().prepareStatement("SELECT TOP 1 maKM FROM HoaDon_KhuyenMai WHERE maHoaDon=? ORDER BY maKM")) {
            ps.setString(1,maHD); try(ResultSet rs=ps.executeQuery()) { return rs.next()?rs.getString(1):""; }
        } catch(SQLException e) { throw new IllegalStateException("Không đọc được mã của hóa đơn.",e); }
    }

    public boolean apDung(String maHD,String maKM) {
        Connection con=ConnectDB.getConnection(); thongBaoLoi="";
        try {
            con.setAutoCommit(false);
            try(PreparedStatement ps=con.prepareStatement("SELECT p.maDatPhong FROM PhieuDatPhong p WITH(UPDLOCK,HOLDLOCK) JOIN HoaDon h ON h.maDatPhong=p.maDatPhong WHERE h.maHoaDon=? AND p.maTrangThai='TTP002'")) {
                ps.setString(1,maHD); try(ResultSet rs=ps.executeQuery()) { if(!rs.next()) throw new SQLException("Chỉ áp dụng cho phiếu đang nhận phòng."); }
            }
            try(PreparedStatement ps=con.prepareStatement("SELECT maHoaDon FROM HoaDon WITH(UPDLOCK,HOLDLOCK) WHERE maHoaDon=? AND trangThai=N'Chưa thanh toán'")) {
                ps.setString(1,maHD); try(ResultSet rs=ps.executeQuery()) { if(!rs.next()) throw new SQLException("Hóa đơn đã thanh toán, không được thay đổi."); }
            }
            if(maKM!=null && !maKM.isEmpty()) {
                try(PreparedStatement ps=con.prepareStatement("SELECT maKM FROM KhuyenMai WITH(UPDLOCK,HOLDLOCK) WHERE maKM=? AND giaTri>0 "
                        + "AND ((kieuGiam='PHAN_TRAM' AND giaTri<=100) OR kieuGiam='SO_TIEN') AND CONVERT(date,GETDATE()) BETWEEN ngayBatDau AND ngayKetThuc")) {
                    ps.setString(1,maKM); try(ResultSet rs=ps.executeQuery()) { if(!rs.next()) throw new SQLException("Mã chưa bắt đầu, hết hạn hoặc không hợp lệ."); }
                }
            }
            try(PreparedStatement ps=con.prepareStatement("DELETE HoaDon_KhuyenMai WHERE maHoaDon=?")) { ps.setString(1,maHD); ps.executeUpdate(); }
            if(maKM!=null && !maKM.isEmpty()) {
                try(PreparedStatement ps=con.prepareStatement("INSERT HoaDon_KhuyenMai(maHoaDon,maKM,ghiChu) VALUES(?,?,N'Áp dụng khi thanh toán')")) {
                    ps.setString(1,maHD); ps.setString(2,maKM); ps.executeUpdate();
                }
            }
            con.commit(); return true;
        } catch(SQLException e) {
            thongBaoLoi=e.getMessage(); try { con.rollback(); } catch(SQLException ex) { ex.printStackTrace(); } return false;
        } finally { try { con.setAutoCommit(true); } catch(SQLException e) { e.printStackTrace(); } }
    }
}
