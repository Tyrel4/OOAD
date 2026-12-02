import java.sql.*;
import java.math.BigDecimal;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;

class TransactionDAO {

    // Record a deposit or withdrawal
    public void addTransaction(String accountNumber,
                               String type,
                               BigDecimal amount)
                               throws SQLException {

        String sql = "INSERT INTO dbo.transactions " +
                     "(accountNumber, transactionType, amount) " +
                     "VALUES (?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, accountNumber);
            ps.setString(2, type);
            ps.setBigDecimal(3, amount);

            ps.executeUpdate();

        }
    }

    // Retrieve transaction history
    public ResultSet getTransactions(String accountNumber)
                                      throws SQLException {

        String sql =
            "SELECT * FROM dbo.transactions WHERE accountNumber = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, accountNumber);

            try (ResultSet rs = ps.executeQuery()) {

                CachedRowSet cached =
                    RowSetProvider.newFactory().createCachedRowSet();

                cached.populate(rs);

                return cached;
            }
        }
    }

}
