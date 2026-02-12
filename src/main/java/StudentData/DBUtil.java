package StudentData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

	// Database credentials
    private String jdbcURL = "jdbc:mysql://localhost:3306/StudentDatabase";
    private String jdbcUsername = "root";
    private String jdbcPassword = "ankit@02";  // change if needed

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

 // Database connection method
    public static Connection getConnection() {
        Connection connection = null;
        String jdbcURL = "jdbc:mysql://localhost:3306/StudentDatabase?useSSL=false&serverTimezone=UTC";
        String jdbcUsername = "root";
        String jdbcPassword = "ankit@02";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL Driver not found! Make sure mysql-connector-j is in WEB-INF/lib");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Database connection failed. Check: URL, user, password, DB exists?");
            e.printStackTrace();
        }
        
        return connection;
    }
}
