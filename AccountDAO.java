import java.sql.*;
import java.math.BigDecimal;

class AccountDAO {

    // Create a new account
    public void addAccount(int customerId, BankAccount account)
            throws SQLException {

        String sql =
            "INSERT INTO dbo.accounts " +
            "(accountNumber, customerId, balance, branch, " +
            "accountType, employer, employerAddress) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, account.getAccountNumber());
            ps.setInt(2, customerId);
            ps.setBigDecimal(3, account.getBalance());
            ps.setString(4, account.getBranch());
            ps.setString(5, account.getAccountType());

            if (account instanceof ChequeAccount) {

                ChequeAccount cheque = (ChequeAccount) account;

                ps.setString(6, cheque.getEmployer());
                ps.setString(7, cheque.getEmployerAddress());

            } else {

                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.VARCHAR);
            }

            ps.executeUpdate();
        }
    }

    // Update account balance
    public void updateBalance(String accountNumber,
                              BigDecimal balance)
            throws SQLException {

        String sql =
            "UPDATE dbo.accounts SET balance = ? " +
            "WHERE accountNumber = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBigDecimal(1, balance);
            ps.setString(2, accountNumber);

            int rows = ps.executeUpdate();

            if (rows != 1) {
                throw new SQLException("Account not found.");
            }
        }
    }

    // Delete an account
    public void deleteAccount(String accountNumber)
            throws SQLException {

        String sql =
            "DELETE FROM dbo.accounts WHERE accountNumber = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, accountNumber);
            ps.executeUpdate();
        }
    }
}
