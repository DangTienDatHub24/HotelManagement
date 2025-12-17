package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.ChucVu;

public class ChucVu_DAO {

    public List<ChucVu> getAllChucVu() {
        List<ChucVu> dscv = new ArrayList<>();
        Connection con = ConnectDB.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            String sql = "SELECT * FROM ChucVu";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                ChucVu cv = new ChucVu();
                cv.setMaChucVu(rs.getString(1));   
                cv.setTenChucVu(rs.getString(2)); 
                dscv.add(cv); // thêm vào danh sách
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dscv;
    }
}