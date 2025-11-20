package Database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Database {
     public static Connection getConnection() {
        Connection conn = null;
        try {
            String url = "jdbc:mysql://localhost:3306/quanlysach";
            String user = "root";
            String pass = "congkhoa2006dz";

            conn = DriverManager.getConnection(url, user, pass);
            System.out.println("Kết nối MySQL thành công!");
            } catch (SQLException e) {
            System.err.println("Kết nối thất bại!" + e.getMessage());
        }
        return conn;
    }
}
