import java.sql.*;
import java.math.BigDecimal;

class DAODemoTest {

    public static void main(String[] args) {

        System.out.println("===== BANKING SYSTEM DAO TEST =====");

        // 1. Test database connection
        try (Connection con = DatabaseConnection.getConnection()) {
            System.out.println("PASS: Database connection");
        } catch (Exception e) {
            System.out.println("FAIL: Database connection");
            e.printStackTrace();
            return;
        }

        // 2. Create database tables
        DatabaseSetup.createTables();

        // 3. Test CustomerDAO
        int customerId = -1;
        String username = "testcustomer" + System.currentTimeMillis();

        try {
            Customer customer = new Customer(
                "TEST001",
                "John",
                "Smith",
                "Gaborone"
            );

            CustomerDAO customerDAO = new CustomerDAO();

            customerDAO.addCustomer(
                customer, username, "Test123"
            );
            
               String sql =
                      "SELECT customer_id FROM dbo.customers WHERE username=?";
                      

            try (Connection con = DatabaseConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, username);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                       customerId = rs.getInt("customer_id");
                        System.out.println("PASS: Customer registration");
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("FAIL: CustomerDAO");
            e.printStackTrace();
        }

        // 4. Test AccountDAO
        String accountNumber =
            "TEST" + System.currentTimeMillis();

        if (customerId != -1) {
            try {
                BankAccount account = new InvestmentAccount(
                    accountNumber,
                    new BigDecimal("1000.00"),
                    "Gaborone"
                );

                AccountDAO accountDAO = new AccountDAO();

                accountDAO.addAccount(customerId, account);

                System.out.println("PASS: Account creation");

                accountDAO.updateBalance(
                    accountNumber,
                    new BigDecimal("1250.00")
                );

                System.out.println("PASS: Account balance update");

            } catch (Exception e) {
                System.out.println("FAIL: AccountDAO");
                e.printStackTrace();
            }
        } else {
            System.out.println("SKIP: AccountDAO - no customer ID");
        }

        // 5. Test TransactionDAO
        if (customerId != -1) {
            try {
                TransactionDAO transactionDAO =
                    new TransactionDAO();

                transactionDAO.addTransaction(
                    accountNumber,
                    "DEPOSIT",
                    new BigDecimal("250.00")
                );

                System.out.println("PASS: Record transaction");

                try (ResultSet rs =
                    transactionDAO.getTransactions(accountNumber)) {

                    if (rs.next()) {
                        System.out.println(
                            "PASS: Retrieve transaction"
                        );
                    } else {
                        System.out.println(
                            "FAIL: Retrieve transaction"
                        );
                    }
                }

            } catch (Exception e) {
                System.out.println("FAIL: TransactionDAO");
                e.printStackTrace();
            }
        } else {
            System.out.println("SKIP: TransactionDAO");
        }

        System.out.println("===== DAO TEST COMPLETED =====");
    }
}