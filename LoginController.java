import java.sql.*;

class LoginController {

    public boolean login(String username, String password) {

        String sql =
            "SELECT 1 FROM dbo.customers " +
            "WHERE username = ? AND [password] = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
            return false;
        }
    }
}
