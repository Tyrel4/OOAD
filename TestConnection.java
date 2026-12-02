import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        try (Connection connection =
                 DatabaseConnection.getConnection()) {

            System.out.println(
                "PASS: Connected to SQL Server!"
            );

            System.out.println(
                "Database: " +
                connection.getCatalog()
            );

        } catch (Exception e) {

            System.out.println(
                "FAIL: Database connection unsuccessful."
            );

            e.printStackTrace();
        }
    }
}