import java.math.BigDecimal;
import java.sql.*;

class ControllerDemoTest {

    public static void main(String[] args) {

        System.out.println("===== CONTROLLER TESTING =====");

        // 1. Database connection
        try (Connection con = DatabaseConnection.getConnection()) {
            System.out.println("PASS: Database connection");
        } catch (Exception e) {
            System.out.println("FAIL: Database connection");
            e.printStackTrace();
            return;
        }

        DatabaseSetup.createTables();

        // 2. Register customer
        String username = "ctrl" + System.currentTimeMillis();

        RegistrationController registration =
            new RegistrationController();

        boolean registered = registration.register(
            "John", "Smith", "Gaborone", username, "Test123"
        );

        System.out.println(
            registered ? "PASS: Customer registration"
                       : "FAIL: Customer registration"
        );

        if (!registered) return;

        // 3. Retrieve customer ID
        int customerId = -1;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT customer_id FROM dbo.customers WHERE username=?")) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    customerId = rs.getInt("customer_id");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }

        // 4. Login tests
        LoginController login = new LoginController();

        System.out.println(
            login.login(username, "Test123")
                ? "PASS: Correct login"
                : "FAIL: Correct login"
        );

        System.out.println(
            !login.login(username, "Wrong123")
                ? "PASS: Incorrect password rejected"
                : "FAIL: Incorrect password validation"
        );

        // 5. Create account in SQL Server
        String accountNumber =
            "CTRL" + System.currentTimeMillis();

        BankAccount investment = new InvestmentAccount(
            accountNumber,
            new BigDecimal("1000.00"),
            "Gaborone"
        );

        AccountDAO accountDAO = new AccountDAO();

        try {

            accountDAO.addAccount(customerId, investment);

            System.out.println("PASS: Account creation");

        } catch (Exception e) {

            System.out.println("FAIL: Account creation");
            e.printStackTrace();
            return;
        }

        // 6. Test controller deposit
        AccountController controller = new AccountController();

        boolean deposited = controller.deposit(
            investment, new BigDecimal("500.00")
        );

        System.out.println(
            deposited ? "PASS: Deposit"
                      : "FAIL: Deposit"
        );

        // 7. Test controller withdrawal
        boolean withdrawn = controller.withdraw(
            investment, new BigDecimal("200.00")
        );

        System.out.println(
            withdrawn ? "PASS: Withdrawal"
                      : "FAIL: Withdrawal"
        );

        // 8. Verify SQL Server balance
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT balance FROM dbo.accounts WHERE accountNumber=?")) {

            ps.setString(1, accountNumber);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    BigDecimal balance = rs.getBigDecimal("balance");

                    System.out.println("Database balance: " + balance);

                    System.out.println(
                        balance.compareTo(new BigDecimal("1300.00")) == 0
                            ? "PASS: Database balance verification"
                            : "FAIL: Database balance verification"
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        // 9. Verify transaction records
        try (ResultSet rs =
                 new TransactionDAO().getTransactions(accountNumber)) {

            int count = 0;

            while (rs.next()) {
                count++;
            }

            System.out.println("Transactions recorded: " + count);

            System.out.println(
                count == 2
                    ? "PASS: Transaction history"
                    : "FAIL: Transaction history"
            );

        } catch (SQLException e) {
            e.printStackTrace();
        }

        // 10. Interest calculation
        System.out.println(
            "Monthly interest: " + controller.getInterest(investment)
        );

        System.out.println("===== CONTROLLER TESTING COMPLETED =====");
    }
}