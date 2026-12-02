import java.sql.*;

class RegistrationController {

    public boolean register(String firstName, String surname,
                            String address, String username,
                            String password) {

        String sql =
            "INSERT INTO dbo.customers " +
            "(firstname, surname, address, username, [password]) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, firstName);
            ps.setString(2, surname);
            ps.setString(3, address);
            ps.setString(4, username);
            ps.setString(5, password);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Registration error: " + e.getMessage());
            return false;
        }
    }
}
