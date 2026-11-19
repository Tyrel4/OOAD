import java.sql.*;
import java.math.*;

class AccountDAO {

    public void addAccount(int customerId, BankAccount account)
                           throws SQLException {

        String sql = "INSERT INTO accounts " +
                     "(accountNumber,customerId,balance,branch,accountType) " +
                     "VALUES(?,?,?,?,?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, account.getAccountNumber());
            ps.setInt(2, customerId);
            ps.setBigDecimal(3, account.getBalance());
            ps.setString(4, account.getBranch());
            ps.setString(5, account.getAccountType());

            ps.executeUpdate();
        }
    }

    public void updateBalance(String accountNumber,
                              BigDecimal balance)
                              throws SQLException {

        String sql = "UPDATE accounts SET balance=? " +
                     "WHERE accountNumber=?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBigDecimal(1, balance);
            ps.setString(2, accountNumber);

            ps.executeUpdate();
        }
    }

    public void deleteAccount(String accountNumber)
                              throws SQLException {

        String sql = "DELETE FROM accounts WHERE accountNumber=?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, accountNumber);
            ps.executeUpdate();
        }
    }
}