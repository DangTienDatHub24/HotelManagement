package DAO;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import connectDB.ConnectDB;
import entity.*;

/** Luu toan bo mot lan dat phong trong cung transaction. */
public class DatPhong_DAO {
    private String thongBaoLoi="";
    public String getThongBaoLoi() { return thongBaoLoi; }

    public double getTienCocDuKien(List<ChiTietPhieuDatPhong> dsPhong) {
        double tong=0;
        for(ChiTietPhieuDatPhong ct:dsPhong) {
            try(PreparedStatement ps=ConnectDB.getConnection().prepareStatement("SELECT l.giaPhong FROM Phong p JOIN LoaiPhong l ON l.maLoaiPhong=p.maLoaiPhong WHERE p.maPhong=? AND p.hoatDong=1")) {
                ps.setString(1,ct.getPhong().getMaPhong());
                try(ResultSet rs=ps.executeQuery()) {
                    if(!rs.next()) throw new SQLException("Phòng không còn hoạt động.");
                    tong+=rs.getDouble(1)*Math.max(1,ChronoUnit.DAYS.between(ct.getNgayNhanPhong().toLocalDate(),ct.getNgayTraPhong().toLocalDate()));
                }
            } catch(SQLException e) { throw new IllegalStateException("Không tính được tiền cọc.",e); }
        }
        return Math.round(tong*0.7*100)/100.0;
    }

    public String taoPhieu(KhachHang kh,String maNV,List<ChiTietPhieuDatPhong> dsPhong,
            List<ChitietPhieuDatDichVu> dsDichVu,boolean nhanNgay,double tienCoc) {
        thongBaoLoi="";
        if(kh==null || kh.getSoCCCD()==null || dsPhong==null || dsPhong.isEmpty() || !Double.isFinite(tienCoc) || tienCoc<0) {
            thongBaoLoi="Kiểm tra khách hàng, phòng và tiền cọc."; return null;
        }
        Connection con=ConnectDB.getConnection();
        try {
            con.setAutoCommit(false);
            try(PreparedStatement ps=con.prepareStatement("SELECT maNV FROM NhanVien WHERE maNV=? AND trangThai=1")) {
                ps.setString(1,maNV); try(ResultSet rs=ps.executeQuery()) { if(!rs.next()) throw new SQLException("Nhân viên không còn hoạt động."); }
            }
            List<ChiTietPhieuDatPhong> phongChon=new ArrayList<>(dsPhong);
            phongChon.sort(Comparator.comparing(ct -> ct.getPhong().getMaPhong()));
            Map<String,Double> giaPhong=new LinkedHashMap<>(); double tongTienPhong=0;
            for(ChiTietPhieuDatPhong ct:phongChon) {
                String maPhong=ct.getPhong().getMaPhong(); LocalDateTime from=ct.getNgayNhanPhong(),to=ct.getNgayTraPhong();
                if(from==null || to==null || !from.isBefore(to) || !to.isAfter(LocalDateTime.now())
                        || (nhanNgay && from.isAfter(LocalDateTime.now().plusMinutes(1))) || (!nhanNgay && !from.isAfter(LocalDateTime.now())))
                    throw new SQLException("Khoảng nhận/trả phòng không hợp lệ.");
                if(giaPhong.containsKey(maPhong)) throw new SQLException("Không chọn trùng một phòng.");
                double gia;
                try(PreparedStatement ps=con.prepareStatement("SELECT l.giaPhong,p.maTrangThai FROM Phong p WITH(UPDLOCK,HOLDLOCK) "
                        + "JOIN LoaiPhong l ON l.maLoaiPhong=p.maLoaiPhong WHERE p.maPhong=? AND p.hoatDong=1")) {
                    ps.setString(1,maPhong);
                    try(ResultSet rs=ps.executeQuery()) {
                        if(!rs.next()) throw new SQLException("Phòng không tồn tại hoặc ngừng hoạt động.");
                        if(nhanNgay && "TT003".equals(rs.getString(2))) throw new SQLException("Phòng chưa dọn xong.");
                        gia=rs.getDouble(1);
                    }
                }
                String sql="SELECT COUNT(*) FROM ChiTietPhieuDatPhong c JOIN PhieuDatPhong p ON p.maDatPhong=c.maDatPhong "
                        + "WHERE c.maPhong=? AND p.maTrangThai IN ('TTP001','TTP002') AND ((c.ngayNhanPhong<? AND c.ngayTraPhong>?) "
                        + (nhanNgay?"OR p.maTrangThai='TTP002'":"") + ")";
                try(PreparedStatement ps=con.prepareStatement(sql)) {
                    ps.setString(1,maPhong); ps.setTimestamp(2,Timestamp.valueOf(to)); ps.setTimestamp(3,Timestamp.valueOf(from));
                    try(ResultSet rs=ps.executeQuery()) { rs.next(); if(rs.getInt(1)>0) throw new SQLException("Phòng đã có người đặt trong khoảng này. Vui lòng tải lại."); }
                }
                giaPhong.put(maPhong,gia);
                tongTienPhong+=gia*Math.max(1,ChronoUnit.DAYS.between(from.toLocalDate(),to.toLocalDate()));
            }
            double cocCanThu=nhanNgay?0:Math.round(tongTienPhong*0.7*100)/100.0;
            if(Math.abs(cocCanThu-tienCoc)>0.009) throw new SQLException("Giá phòng đã thay đổi. Vui lòng tải lại và xác nhận tiền cọc 70%.");

            String maKH=null;
            try(PreparedStatement ps=con.prepareStatement("SELECT maKH FROM KhachHang WITH(UPDLOCK,HOLDLOCK) WHERE soCCCD=?")) {
                ps.setString(1,kh.getSoCCCD());
                try(ResultSet rs=ps.executeQuery()) {
                    if(rs.next()) maKH=rs.getString(1);
                    if(rs.next()) throw new SQLException("Có nhiều khách trùng CCCD, cần kiểm tra lại.");
                }
            }
            if(maKH==null) {
                if(kh.getNgaySinh()==null) throw new SQLException("Nhập ngày sinh của khách mới.");
                maKH=taoMa(con,"KhachHang","maKH","KH"); kh.setMaKH(maKH);
                if(!new QuanLyKhachHang_DAO().taoKhachHang(kh)) throw new SQLException("Không lưu được khách mới.");
            }
            String maPhieu=taoMa(con,"PhieuDatPhong","maDatPhong","DP");
            try(PreparedStatement ps=con.prepareStatement("INSERT PhieuDatPhong(maDatPhong,maKH,maNV,ngayXuatPhieu,maTrangThai,ghiChu,tienCoc) VALUES(?,?,?,GETDATE(),?,N'',?)")) {
                ps.setString(1,maPhieu); ps.setString(2,maKH); ps.setString(3,maNV); ps.setString(4,nhanNgay?"TTP002":"TTP001"); ps.setDouble(5,tienCoc); ps.executeUpdate();
            }
            for(ChiTietPhieuDatPhong ct:phongChon) {
                try(PreparedStatement ps=con.prepareStatement("INSERT ChiTietPhieuDatPhong(maDatPhong,maPhong,ngayNhanPhong,ngayTraPhong,donGia) VALUES(?,?,?,?,?)")) {
                    ps.setString(1,maPhieu); ps.setString(2,ct.getPhong().getMaPhong()); ps.setTimestamp(3,Timestamp.valueOf(ct.getNgayNhanPhong()));
                    ps.setTimestamp(4,Timestamp.valueOf(ct.getNgayTraPhong())); ps.setDouble(5,giaPhong.get(ct.getPhong().getMaPhong())); ps.executeUpdate();
                }
            }
            if(dsDichVu!=null) for(ChitietPhieuDatDichVu ct:dsDichVu) {
                if(ct.getPhong()==null || !giaPhong.containsKey(ct.getPhong().getMaPhong()) || ct.getDichVu()==null || ct.getSoLuong()<1 || ct.getSoLuong()>1000)
                    throw new SQLException("Kiểm tra phòng và số lượng của dịch vụ.");
                double gia;
                try(PreparedStatement ps=con.prepareStatement("SELECT giaDV FROM DichVu WHERE maDV=?")) {
                    ps.setString(1,ct.getDichVu().getMaDV()); try(ResultSet rs=ps.executeQuery()) {
                        if(!rs.next()) throw new SQLException("Không tìm thấy dịch vụ."); gia=rs.getDouble(1);
                    }
                }
                int soDong;
                try(PreparedStatement ps=con.prepareStatement("UPDATE ChiTietPhieuDatDichVu SET soLuong=soLuong+? WHERE maDatPhong=? AND maPhong=? AND maDV=? AND soLuong<=1000-?")) {
                    ps.setInt(1,ct.getSoLuong()); ps.setString(2,maPhieu); ps.setString(3,ct.getPhong().getMaPhong()); ps.setString(4,ct.getDichVu().getMaDV()); ps.setInt(5,ct.getSoLuong()); soDong=ps.executeUpdate();
                }
                if(soDong==0) try(PreparedStatement ps=con.prepareStatement("INSERT ChiTietPhieuDatDichVu(maDatPhong,maPhong,maDV,soLuong,gia,ngayDat) VALUES(?,?,?,?,?,GETDATE())")) {
                    ps.setString(1,maPhieu); ps.setString(2,ct.getPhong().getMaPhong()); ps.setString(3,ct.getDichVu().getMaDV()); ps.setInt(4,ct.getSoLuong()); ps.setDouble(5,gia); ps.executeUpdate();
                }
            }
            if(nhanNgay) {
                new PhieuDatPhong_DAO().lapHoaDonKhiNhanPhong(con,maPhieu);
                try(PreparedStatement ps=con.prepareStatement("UPDATE p SET maTrangThai='TT002' FROM Phong p JOIN ChiTietPhieuDatPhong ct ON ct.maPhong=p.maPhong WHERE ct.maDatPhong=?")) {
                    ps.setString(1,maPhieu); ps.executeUpdate();
                }
            }
            con.commit(); return maPhieu;
        } catch(SQLException | RuntimeException e) {
            thongBaoLoi=e.getMessage(); try { con.rollback(); } catch(SQLException ex) { ex.printStackTrace(); } return null;
        } finally { try { con.setAutoCommit(true); } catch(SQLException e) { e.printStackTrace(); } }
    }

    private String taoMa(Connection con,String bang,String cot,String tienTo) throws SQLException {
        // Cac ten bang/cot la hang noi bo, khong nhan tu du lieu nguoi dung.
        try(Statement st=con.createStatement();ResultSet rs=st.executeQuery("SELECT ISNULL(MAX(TRY_CONVERT(int,SUBSTRING("+cot+",3,18))),0)+1 FROM "+bang+" WITH(UPDLOCK,HOLDLOCK)")) {
            rs.next(); return String.format(tienTo+"%03d",rs.getInt(1));
        }
    }
}
