import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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

        String checkSql =
            "SELECT COUNT(*) FROM dbo.customers WHERE username = ?";

        String insertSql =
            "INSERT INTO dbo.customers " +
            "(firstname, surname, address, username, [password]) " +
            "VALUES (?, ?, ?, ?, ?)";

        int inserted = 0;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement check = con.prepareStatement(checkSql);
             PreparedStatement insert = con.prepareStatement(insertSql)) {

            for (String[] customer : customers) {

                check.setString(1, customer[3]);

                boolean exists;

                try (ResultSet rs = check.executeQuery()) {
                    rs.next();
                    exists = rs.getInt(1) > 0;
                }

                if (!exists) {

                    insert.setString(1, customer[0]);
                    insert.setString(2, customer[1]);
                    insert.setString(3, customer[2]);
                    insert.setString(4, customer[3]);
                    insert.setString(5, customer[4]);

                    insert.executeUpdate();
                    inserted++;
                }
            }

            System.out.println(
                "Sample records successfully inserted: " + inserted
            );

        } catch (SQLException e) {

            System.out.println("Sample data insertion failed:");
            e.printStackTrace();
        }
    }
}
