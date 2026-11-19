import java.sql.*;

class CustomerDAO {

    public void addCustomer(Customer customer,
                            String username, String password)
                            throws SQLException {

        String sql = "INSERT INTO customers " +
                     "(firstname,surname,address,username,password) " +
                     "VALUES(?,?,?,?,?)";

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
}