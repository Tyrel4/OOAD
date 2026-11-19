import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

class SampleData {

    public static void insertSamples() {

        String[][] customers = {
            {"Kabelo", "Molefe", "Gaborone", "customer1", "pass123"},
            {"Amantle", "Dube", "Francistown", "customer2", "pass123"},
            {"Neo", "Motsumi", "Maun", "customer3", "pass123"},
            {"Kagiso", "Kgosi", "Lobatse", "customer4", "pass123"},
            {"Boitumelo", "Mooketsi", "Gaborone", "customer5", "pass123"},
            {"Thato", "Banda", "Palapye", "customer6", "pass123"},
            {"Lesego", "Moyo", "Molepolole", "customer7", "pass123"},
            {"Masego", "Sebego", "Gaborone", "customer8", "pass123"},
            {"Tshepo", "Tau", "Serowe", "customer9", "pass123"},
            {"Onalenna", "Kelebeng", "Maun", "customer10", "pass123"}
        };

        String sql = "INSERT IGNORE INTO customers " +
            "(firstname,surname,address,username,password) " +
            "VALUES(?,?,?,?,?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (String[] customer : customers) {
                for (int i = 0; i < customer.length; i++) {
                    ps.setString(i + 1, customer[i]);
                }
                ps.executeUpdate();
            }

            System.out.println("10 sample records processed.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
