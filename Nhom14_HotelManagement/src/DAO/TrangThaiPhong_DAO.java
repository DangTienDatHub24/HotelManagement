package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.TrangThaiPhong;

public class TrangThaiPhong_DAO {
    public List<TrangThaiPhong> getAllTrangThaiPhong() {
        List<TrangThaiPhong> list = new ArrayList<>();
        try {
            Connection con = ConnectDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM TrangThaiPhong");
            while (rs.next()) {
                list.add(new TrangThaiPhong(
                    rs.getString("maTrangThai"),
                    rs.getString("tenTrangThai"),
                    rs.getString("moTa")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
