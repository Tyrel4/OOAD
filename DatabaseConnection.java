import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

   private static final String URL =
      "jdbc:sqlserver://localhost:1433;"
      + "databaseName=bankingsystem;"
      + "encrypt=true;"
      + "trustServerCertificate=true;";

   private static final String USER = "bankapp";

   private static final String PASSWORD =
      "BankingApp#2026Secure";

   public static Connection getConnection()
           throws SQLException {
   
      try {
         Class.forName(
            "com.microsoft.sqlserver.jdbc.SQLServerDriver"
            );
      
         System.out.println(
            "SQL Server JDBC Driver loaded successfully!"
            );
      
      } catch (ClassNotFoundException e) {
      
         throw new SQLException(
            "SQL Server JDBC Driver not found.", e
            );
      }
   
      return DriverManager.getConnection(
         URL, USER, PASSWORD
         );
   }
}
