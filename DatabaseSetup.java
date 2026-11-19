import java.sql.*;

class DatabaseSetup {

    public static void createTables() {

        String customerTable =
            "CREATE TABLE IF NOT EXISTS customers (" +
            "customerId INT AUTO_INCREMENT PRIMARY KEY," +
            "firstname VARCHAR(50)," +
            "surname VARCHAR(50)," +
            "address VARCHAR(150)," +
            "username VARCHAR(50) UNIQUE," +
            "password VARCHAR(100))";

        String accountTable =
            "CREATE TABLE IF NOT EXISTS accounts (" +
            "accountNumber VARCHAR(30) PRIMARY KEY," +
            "customerId INT NOT NULL," +
            "balance DECIMAL(15,2)," +
            "branch VARCHAR(100)," +
            "accountType VARCHAR(30)," +
            "employer VARCHAR(100)," +
            "employerAddress VARCHAR(150)," +
            "FOREIGN KEY(customerId) REFERENCES customers(customerId))";

        String transactionTable =
            "CREATE TABLE IF NOT EXISTS transactions (" +
            "transactionId INT AUTO_INCREMENT PRIMARY KEY," +
            "accountNumber VARCHAR(30)," +
            "transactionType VARCHAR(30)," +
            "amount DECIMAL(15,2)," +
            "transactionDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
            "FOREIGN KEY(accountNumber) REFERENCES accounts(accountNumber))";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement()) {

            st.execute(customerTable);
            st.execute(accountTable);
            st.execute(transactionTable);

            System.out.println("Database tables created successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
