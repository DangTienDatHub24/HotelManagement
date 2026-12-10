package DAO;

import java.sql.*;
import java.util.*;
import connectDB.ConnectDB;
import entity.LoaiPhong;
import entity.Phong;

public class QuanLyPhong_DAO {
    public boolean donPhongXong(String maPhong) {
        String sql = "UPDATE Phong SET maTrangThai='TT001' WHERE maPhong=? AND maTrangThai='TT003' "
                + "AND NOT EXISTS(SELECT 1 FROM ChiTietPhieuDatPhong ct JOIN PhieuDatPhong d ON d.maDatPhong=ct.maDatPhong "
                + "WHERE ct.maPhong=Phong.maPhong AND d.maTrangThai='TTP002')";
        try (PreparedStatement ps=ConnectDB.getConnection().prepareStatement(sql)) {
            ps.setString(1,maPhong); return ps.executeUpdate()==1;
        } catch(SQLException e) { e.printStackTrace(); return false; }
    }

    private LoaiPhong_DAO loaiDAO = new LoaiPhong_DAO();

    // LẤY TẤT CẢ PHÒNG
    public List<Phong> getAllPhong() {
        List<Phong> list = new ArrayList<>();
        try {
            Connection con = ConnectDB.getConnection();
            String sql =
                "SELECT p.maPhong, p.soPhong, p.tang, p.hoatDong, " +
                "lp.maLoaiPhong, lp.tenLoaiPhong, lp.moTa, lp.giaPhong " +
                "FROM Phong p " +
                "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong " +
                "ORDER BY p.maPhong ASC";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                LoaiPhong lp = new LoaiPhong(
                    rs.getString("maLoaiPhong"),
                    rs.getString("tenLoaiPhong"),
                    rs.getString("moTa"),
                    rs.getDouble("giaPhong")
                );
                Phong p = new Phong(
                    rs.getString("maPhong"),
                    rs.getString("soPhong"),
                    lp,
                    rs.getInt("tang"),
                    rs.getBoolean("hoatDong")
                );
                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // THÊM PHÒNG
    public boolean themPhong(Phong p) {
        try {
            Connection con = ConnectDB.getConnection();
            String sql =
                "INSERT INTO Phong (maPhong, soPhong, maLoaiPhong, tang, hoatDong) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getMaPhong());
            ps.setString(2, p.getSoPhong());
            ps.setString(3, p.getLoaiPhong().getMaLoaiPhong());
            ps.setInt(4, p.getTang());
            ps.setBoolean(5, p.isHoatDong());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ❗ FIX QUAN TRỌNG – CẬP NHẬT TRẠNG THÁI + THÔNG TIN PHÒNG
    public boolean suaPhong(Phong p) {
        try {
            Connection con = ConnectDB.getConnection();
            String sql =
                "UPDATE Phong SET soPhong=?, maLoaiPhong=?, tang=?, hoatDong=? WHERE maPhong=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getSoPhong());
            ps.setString(2, p.getLoaiPhong().getMaLoaiPhong());
            ps.setInt(3, p.getTang());
            ps.setBoolean(4, p.isHoatDong());
            ps.setString(5, p.getMaPhong());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // LẤY PHÒNG THEO MÃ
    public Phong getPhongTheoMa(String maPhong) {
        try {
            Connection con = ConnectDB.getConnection();
            String sql =
                "SELECT p.maPhong, p.soPhong, p.tang, p.hoatDong, " +
                "lp.maLoaiPhong, lp.tenLoaiPhong, lp.moTa, lp.giaPhong " +
                "FROM Phong p " +
                "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong " +
                "WHERE p.maPhong = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maPhong);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                LoaiPhong lp = new LoaiPhong(
                    rs.getString("maLoaiPhong"),
                    rs.getString("tenLoaiPhong"),
                    rs.getString("moTa"),
                    rs.getDouble("giaPhong")
                );

                return new Phong(
                    rs.getString("maPhong"),
                    rs.getString("soPhong"),
                    lp,
                    rs.getInt("tang"),
                    rs.getBoolean("hoatDong")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // TÌM PHÒNG
    public List<Phong> timPhongTheoSo(String soPhong) {
        List<Phong> list = new ArrayList<>();
        try {
            Connection con = ConnectDB.getConnection();
            String sql =
                "SELECT p.maPhong, p.soPhong, p.tang, p.hoatDong, " +
                "lp.maLoaiPhong, lp.tenLoaiPhong, lp.moTa, lp.giaPhong " +
                "FROM Phong p " +
                "JOIN LoaiPhong lp ON p.maLoaiPhong = lp.maLoaiPhong " +
                "WHERE p.soPhong = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, soPhong);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LoaiPhong lp = new LoaiPhong(
                    rs.getString("maLoaiPhong"),
                    rs.getString("tenLoaiPhong"),
                    rs.getString("moTa"),
                    rs.getDouble("giaPhong")
                );

                Phong p = new Phong(
                    rs.getString("maPhong"),
                    rs.getString("soPhong"),
                    lp,
                    rs.getInt("tang"),
                    rs.getBoolean("hoatDong")
                );
                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

 // ======================================================
 // TỰ SINH MÃ PHÒNG — P001 → P002 → P003
 // ======================================================
 public String taoMaPhong() {
     try {
         Connection con = ConnectDB.getConnection();
         String sql = "SELECT TOP 1 maPhong FROM Phong ORDER BY maPhong DESC";
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery();

         if (rs.next()) {
             String last = rs.getString("maPhong"); // Ví dụ: P012
             int number = Integer.parseInt(last.substring(1)); // lấy 12
             number++;
             return String.format("P%03d", number); // P013
         }

     } catch (Exception e) {
         e.printStackTrace();
     }

     return "P001"; // nếu chưa có phòng nào
 }

    // KIỂM TRA SỐ PHÒNG TỒN TẠI
    public boolean isSoPhongTonTai(String soPhong) {
        try {
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT COUNT(*) FROM Phong WHERE soPhong = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, soPhong);

            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // KIỂM TRA SỐ PHÒNG TỒN TẠI KHI SỬA
    public boolean isSoPhongTonTai_KhacMa(String soPhong, String maPhong) {
        try {
            Connection con = ConnectDB.getConnection();
            String sql =
                "SELECT COUNT(*) FROM Phong WHERE soPhong = ? AND maPhong <> ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, soPhong);
            ps.setString(2, maPhong);

            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
