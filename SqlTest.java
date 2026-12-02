import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SqlTest {
    public static void main(String[] args) {
        // Change this URL if using MySQL, PostgreSQL, or SQL Server
        String url = "jdbc:sqlite:test.db"; 

        try (Connection conn = DriverManager.getConnection(url)) {
            if (conn != null) {
                System.out.println("Connected to the SQL database!");
            }
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}
