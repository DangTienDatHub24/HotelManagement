package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.LoaiPhong;

public class LoaiPhong_DAO {

    public List<LoaiPhong> getAllLoaiPhong() {
        List<LoaiPhong> list = new ArrayList<>();
        try {
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT * FROM LoaiPhong";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(new LoaiPhong(
                    rs.getString("maLoaiPhong"),
                    rs.getString("tenLoaiPhong"),
                    rs.getString("moTa"),
                    rs.getDouble("giaPhong")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public LoaiPhong getLoaiPhongTheoMa(String ma) {
        try {
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT * FROM LoaiPhong WHERE maLoaiPhong = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, ma);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new LoaiPhong(
                        rs.getString("maLoaiPhong"),
                        rs.getString("tenLoaiPhong"),
                        rs.getString("moTa"),
                        rs.getDouble("giaPhong")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String getMaLoaiPhongTheoTen(String tenLoai) {
        try {
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT maLoaiPhong FROM LoaiPhong WHERE tenLoaiPhong = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tenLoai);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("maLoaiPhong");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
