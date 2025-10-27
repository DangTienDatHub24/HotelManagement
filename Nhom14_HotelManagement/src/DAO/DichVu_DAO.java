package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.DichVu;
import entity.DonViTinh;
import entity.LoaiDichVu;

public class DichVu_DAO {

    // ===== 1) Thêm dịch vụ =====
    public boolean themDichVu(DichVu dv) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return false;

        String sql = "INSERT INTO DICHVU (maDV, tenDV, giaDV, maLoaiDV, maDVT) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dv.getMaDV());
            ps.setString(2, dv.getTenDV());
            ps.setDouble(3, dv.getGiaDV());
            ps.setString(4, dv.getLoaiDichVu() != null ? dv.getLoaiDichVu().getMaLoaiDV() : null);
            ps.setString(5, dv.getDonViTinh() != null ? dv.getDonViTinh().getMaDVT() : null);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); 
            return false;
        }
    }

    // ===== 2) Sửa dịch vụ =====
    public boolean suaDichVu(DichVu dv) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return false;

        String sql = "UPDATE DICHVU SET tenDV=?, giaDV=?, maLoaiDV=?, maDVT=? WHERE maDV=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dv.getTenDV());
            ps.setDouble(2, dv.getGiaDV());
            ps.setString(3, dv.getLoaiDichVu() != null ? dv.getLoaiDichVu().getMaLoaiDV() : null);
            ps.setString(4, dv.getDonViTinh() != null ? dv.getDonViTinh().getMaDVT() : null);
            ps.setString(5, dv.getMaDV());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); 
            return false;
        }
    }

    // ===== 3) Xóa dịch vụ =====
    public boolean xoaDichVu(String maDV) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return false;

        String sql = "DELETE FROM DICHVU WHERE maDV=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maDV);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); 
            return false;
        }
    }

    // ===== 4) Tìm theo mã (basic) =====
    public DichVu timDichVuTheoMa(String maDV) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return null;

        String sql = "SELECT maDV, tenDV, giaDV, maLoaiDV, maDVT FROM DICHVU WHERE maDV=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maDV);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRowBasic(rs);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    // ===== 5) Lấy tất cả (basic) =====
    public List<DichVu> getAllDichVu() {
        List<DichVu> ds = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        if (con == null) return ds;

        String sql = """
            SELECT d.maDV, d.tenDV, d.giaDV,
                   l.maLoaiDV, l.tenLoaiDV,
                   t.maDVT, t.tenDVT
            FROM DICHVU d
            JOIN LoaiDichVu l ON d.maLoaiDV = l.maLoaiDV
            JOIN DonViTinh t  ON d.maDVT = t.maDVT
            ORDER BY d.maDV
        """;

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String maDV = rs.getString("maDV");
                String tenDV = rs.getString("tenDV");
                double giaDV = rs.getDouble("giaDV");

                // --- tạo đối tượng phụ ---
                LoaiDichVu loaiDV = new LoaiDichVu(
                    rs.getString("maLoaiDV"),
                    rs.getString("tenLoaiDV")
                );

                DonViTinh donViTinh = new DonViTinh(
                    rs.getString("maDVT"),
                    rs.getString("tenDVT")
                );

                // --- tạo đối tượng chính ---
                DichVu dv = new DichVu(maDV, tenDV, giaDV, loaiDV, donViTinh);

                ds.add(dv);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ds;
    }


    // ===== 6) Tìm kiếm theo tên / mã loại / mã ĐVT =====
    public List<DichVu> timKiemDichVu(String keyword) {
        List<DichVu> ds = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        if (con == null) return ds;

        String sql = """
            SELECT maDV, tenDV, giaDV, maLoaiDV, maDVT
            FROM DICHVU
            WHERE tenDV LIKE ? OR maLoaiDV LIKE ? OR maDVT LIKE ?
            ORDER BY maDV
        """;
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ps.setString(3, kw);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(mapRowBasic(rs));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return ds;
    }

    // ===== 7) Lọc theo mã loại =====
    public List<DichVu> getByMaLoai(String maLoaiDV) {
        List<DichVu> ds = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        if (con == null) return ds;

        String sql = "SELECT maDV, tenDV, giaDV, maLoaiDV, maDVT FROM DICHVU WHERE maLoaiDV = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maLoaiDV);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(mapRowBasic(rs));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return ds;
    }

    // ===== 8) Cập nhật giá nhanh =====
    public boolean capNhatGia(String maDV, double giaMoi) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return false;

        String sql = "UPDATE DICHVU SET giaDV=? WHERE maDV=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, giaMoi);
            ps.setString(2, maDV);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); 
            return false;
        }
    }

    // ================== MAP ROW ==================
    /** Map khi chỉ đọc từ bảng DICHVU (không join). */
    private static DichVu mapRowBasic(ResultSet rs) throws SQLException {
        String maDV     = rs.getString("maDV");
        String tenDV    = rs.getString("tenDV");
        double giaDV    = rs.getDouble("giaDV");
        String maLoaiDV = rs.getString("maLoaiDV");
        String maDVT    = rs.getString("maDVT");

        LoaiDichVu loai = new LoaiDichVu(maLoaiDV, ""); // tên loại có thể bổ sung bằng join
        DonViTinh dvt   = new DonViTinh(maDVT, "");

        return new DichVu(maDV, tenDV, giaDV, loai, dvt);
    }

    /**
     * Nếu bạn có bảng LOAIDICHVU(maLoaiDV, tenLoai) và DONVITINH(maDVT, tenDVT),
     * có thể dùng query join và map bằng hàm này:
     *
     * SELECT dv.maDV, dv.tenDV, dv.giaDV, dv.maLoaiDV, ldv.tenLoai, dv.maDVT, dvt.tenDVT
     * FROM DICHVU dv
     * LEFT JOIN LOAIDICHVU ldv ON dv.maLoaiDV = ldv.maLoaiDV
     * LEFT JOIN DONVITINH  dvt ON dv.maDVT    = dvt.maDVT
     */
    @SuppressWarnings("unused")
    private static DichVu mapRowJoin(ResultSet rs) throws SQLException {
        String maDV     = rs.getString("maDV");
        String tenDV    = rs.getString("tenDV");
        double giaDV    = rs.getDouble("giaDV");
        String maLoaiDV = rs.getString("maLoaiDV");
        String tenLoai  = safe(rs, "tenLoai");  // cột từ bảng LOAIDICHVU (nếu join)
        String maDVT    = rs.getString("maDVT");
        String tenDVT   = safe(rs, "tenDVT");   // cột từ bảng DONVITINH (nếu join)

        LoaiDichVu loai = new LoaiDichVu(maLoaiDV, tenLoai == null ? "" : tenLoai);
        DonViTinh dvt   = new DonViTinh(maDVT,   tenDVT  == null ? "" : tenDVT);

        return new DichVu(maDV, tenDV, giaDV, loai, dvt);
    }

    private static String safe(ResultSet rs, String col) {
        try { return rs.getString(col); } catch (SQLException ignored) { return null; }
    }
}
