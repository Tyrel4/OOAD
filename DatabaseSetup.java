import java.sql.*;

class DatabaseSetup {

    public static void createTables() {

        // 1. CUSTOMER TABLE
        String customerTable =
            "IF OBJECT_ID('dbo.customers', 'U') IS NULL " +
            "BEGIN " +
            "CREATE TABLE dbo.customers (" +
            "customer_id INT IDENTITY(1,1) PRIMARY KEY," +
            "firstname VARCHAR(50)," +
            "surname VARCHAR(50)," +
            "address VARCHAR(150)," +
            "username VARCHAR(50) UNIQUE," +
            "[password] VARCHAR(100)" +
            ") " +
            "END";

        // 2. ACCOUNT TABLE
        String accountTable =
            "IF OBJECT_ID('dbo.accounts', 'U') IS NULL " +
            "BEGIN " +
            "CREATE TABLE dbo.accounts (" +
            "accountNumber VARCHAR(30) PRIMARY KEY," +
            "customerId INT NOT NULL," +
            "balance DECIMAL(15,2)," +
            "branch VARCHAR(100)," +
            "accountType VARCHAR(30)," +
            "employer VARCHAR(100)," +
            "employerAddress VARCHAR(150)," +
            "FOREIGN KEY (customerId) " +
            "REFERENCES dbo.customers(customer_id)" +
            ") " +
            "END";

        // 3. TRANSACTION TABLE
        String transactionTable =
            "IF OBJECT_ID('dbo.transactions', 'U') IS NULL " +
            "BEGIN " +
            "CREATE TABLE dbo.transactions (" +
            "transactionId INT IDENTITY(1,1) PRIMARY KEY," +
            "accountNumber VARCHAR(30) NOT NULL," +
            "transactionType VARCHAR(30)," +
            "amount DECIMAL(15,2)," +
            "transactionDate DATETIME2 DEFAULT SYSDATETIME()," +
            "FOREIGN KEY (accountNumber) " +
            "REFERENCES dbo.accounts(accountNumber)" +
            ") " +
            "END";

        // CONNECT TO DATABASE AND CREATE TABLES
        try (
            Connection con = DatabaseConnection.getConnection();
            Statement st = con.createStatement()
        ) {

            st.execute(customerTable);

            System.out.println(
                "Customer table checked successfully."
            );

            st.execute(accountTable);

            System.out.println(
                "Account table checked successfully."
            );

            st.execute(transactionTable);

            System.out.println(
                "Transaction table checked successfully."
            );

            System.out.println(
                "Database setup completed successfully."
            );

        } catch (SQLException e) {

            System.out.println("Database setup failed:");
            e.printStackTrace();
        }
    }
}
