import java.sql.*;

class CustomerDAO {

    // Register a customer
    public void addCustomer(Customer customer,
                            String username,
                            String password)
                            throws SQLException {

        String sql =
            "INSERT INTO dbo.customers " +
            "(firstname, surname, address, username, [password]) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getFirstName());
            ps.setString(2, customer.getSurname());
            ps.setString(3, customer.getAddress());
            ps.setString(4, username);
            ps.setString(5, password);

            ps.executeUpdate();
        }
    }

    // Find customer ID using username
    public int findCustomerIdByUsername(String username)
            throws SQLException {

        String sql =
            "SELECT customer_id FROM dbo.customers WHERE username = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("customer_id");
                }
            }
        }

        return -1;
    }
}
