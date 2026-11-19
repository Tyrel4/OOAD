import java.math.*;
import java.sql.*;

class TransactionDAO {

    public void addTransaction(String accountNumber,
                               String type,
                               BigDecimal amount)
                               throws SQLException {

        String sql = "INSERT INTO transactions " +
                     "(accountNumber,transactionType,amount) " +
                     "VALUES(?,?,?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, accountNumber);
            ps.setString(2, type);
            ps.setBigDecimal(3, amount);

            ps.executeUpdate();
        }
    }

    public ResultSet getTransactions(String accountNumber)
                                      throws SQLException {

        Connection con = DatabaseConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM transactions WHERE accountNumber=?");

        ps.setString(1, accountNumber);

        return ps.executeQuery();
    }
}