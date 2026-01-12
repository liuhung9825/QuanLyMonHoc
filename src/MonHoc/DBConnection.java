package MonHoc;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Nạp driver kết nối MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Đường dẫn đến database quanlymonhoc bạn đã tạo
            String url = "jdbc:mysql://localhost:3306/quanlymonhoc";
            conn = DriverManager.getConnection(url, "root", "");
        } catch (Exception e) {
            System.out.println("Lỗi kết nối CSDL: " + e.getMessage());
        }
        return conn;
    }
}