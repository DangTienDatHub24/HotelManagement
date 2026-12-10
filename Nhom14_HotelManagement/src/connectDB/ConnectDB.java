package connectDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectDB {
	private static Connection con  = null;
	private static ConnectDB instace = new ConnectDB();
	
	public static ConnectDB getInstance() {
		return instace;
	}
	
	public synchronized void connect() {
		try {
			if (con != null && !con.isClosed()) return;
			String url = cauHinh("hotel.db.url", "HOTEL_DB_URL",
					"jdbc:sqlserver://localhost:1433;databaseName=QuanLyKhachSan;encrypt=true;trustServerCertificate=true");
			String user = cauHinh("hotel.db.user", "HOTEL_DB_USER", "sa");
			String password = cauHinh("hotel.db.password", "HOTEL_DB_PASSWORD", "sapassword");
			con = DriverManager.getConnection(url,user,password);
		}catch (SQLException e) {
			throw new IllegalStateException("Không kết nối được SQL Server. Kiểm tra database và tài khoản.", e);
		}
	}

	private static String cauHinh(String property, String bienMoiTruong, String macDinh) {
		String value = System.getProperty(property);
		if (value == null) value = System.getenv(bienMoiTruong);
		return value == null ? macDinh : value;
	}
	
	public static void disconnect() {
		if (con!=null) {
			try {
				con.close();
				con = null;
			}catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
	
	public static Connection getConnection() {
		getInstance().connect();
		return con;
	}
}
