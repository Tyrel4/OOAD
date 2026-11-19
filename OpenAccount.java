import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

public class OpenAccount {

    private Stage window;
    private String username;

    public OpenAccount(Stage window, String username) {
        this.window = window;
        this.username = username;
    }

    public void showOpenAccount() {

        Label title = new Label("OPEN BANK ACCOUNT");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label typeLabel = new Label("Select Account Type:");

        ComboBox<String> accountType = new ComboBox<>();

        accountType.getItems().addAll(
            "Savings Account",
            "Investment Account",
            "Cheque Account"
        );

        accountType.setValue("Savings Account");

        Label numberLabel = new Label("Account Number:");
        TextField accountNumber = new TextField();
        accountNumber.setPromptText("Enter account number");

        Label depositLabel = new Label("Initial Deposit:");
        TextField initialDeposit = new TextField();
        initialDeposit.setPromptText("Enter amount in BWP");

        Label companyLabel = new Label("Company Name (Cheque Account):");
        TextField companyName = new TextField();

        Label addressLabel = new Label("Company Address:");
        TextField companyAddress = new TextField();

        Label message = new Label();

        Button create = new Button("CREATE ACCOUNT");
        Button back = new Button("BACK");

        create.setOnAction(e -> {

            try {

                String type = accountType.getValue();
                String number = accountNumber.getText();
                double amount = Double.parseDouble(initialDeposit.getText());

                if (number.isEmpty() || amount <= 0) {
                    message.setText("Enter valid account details.");
                    return;
                }

                if (type.equals("Investment Account") && amount < 500) {
                    message.setText(
                        "Investment account requires at least BWP 500."
                    );
                    return;
                }

                if (type.equals("Cheque Account")
                        && (companyName.getText().isEmpty()
                        || companyAddress.getText().isEmpty())) {

                    message.setText(
                        "Enter company name and company address."
                    );
                    return;
                }

                message.setText(
                    type + " details accepted for " + username
                );

            } catch (NumberFormatException ex) {

                message.setText("Enter a valid deposit amount.");
            }
        });

        back.setOnAction(e -> {
            Dashboard dashboard = new Dashboard(window, username);
            dashboard.showDashboard();
        });

        VBox layout = new VBox(12,
            title,
            typeLabel,
            accountType,
            numberLabel,
            accountNumber,
            depositLabel,
            initialDeposit,
            companyLabel,
            companyName,
            addressLabel,
            companyAddress,
            create,
            back,
            message
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(25));

        window.setScene(new Scene(layout, 600, 650));
        window.setTitle("Banking System - Open Account");
    }
}
