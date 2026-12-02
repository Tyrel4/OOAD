import java.math.BigDecimal;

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
        title.setStyle(
            "-fx-font-size: 24px; -fx-font-weight: bold;"
        );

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

        Label branchLabel = new Label("Branch:");

        TextField branch = new TextField();
        branch.setText("Gaborone");

        Label depositLabel = new Label("Initial Deposit:");

        TextField initialDeposit = new TextField();
        initialDeposit.setPromptText("Enter amount in BWP");

        Label companyLabel =
            new Label("Company Name (Cheque Account):");

        TextField companyName = new TextField();

        Label addressLabel =
            new Label("Company Address:");

        TextField companyAddress = new TextField();

        Label message = new Label();

        Button create = new Button("CREATE ACCOUNT");
        Button back = new Button("BACK");

        create.setOnAction(e -> {

            try {

                String type = accountType.getValue();
                String number = accountNumber.getText().trim();
                String branchName = branch.getText().trim();

                if (type == null ||
                    number.isEmpty() ||
                    branchName.isEmpty() ||
                    initialDeposit.getText().trim().isEmpty()) {

                    message.setText(
                        "Please complete all required fields."
                    );

                    return;
                }

                BigDecimal amount =
                    new BigDecimal(initialDeposit.getText().trim());

                if (amount.compareTo(BigDecimal.ZERO) <= 0) {

                    message.setText(
                        "Deposit must be greater than zero."
                    );

                    return;
                }

                BankAccount account;

                if (type.equals("Savings Account")) {

                    account = new SavingsAccount(
                        number,
                        amount,
                        branchName
                    );

                } else if (type.equals("Investment Account")) {

                    account = new InvestmentAccount(
                        number,
                        amount,
                        branchName
                    );

                } else {

                    String employer = companyName.getText().trim();
                    String employerAddress =
                        companyAddress.getText().trim();

                    account = new ChequeAccount(
                        number,
                        amount,
                        branchName,
                        employer,
                        employerAddress
                    );
                }

                AccountController controller =
                    new AccountController();

                boolean success =
                    controller.openAccount(username, account);

                if (success) {

                    message.setText(
                        "SUCCESS: " + type +
                        " created and saved to database."
                    );

                    accountNumber.clear();
                    initialDeposit.clear();
                    companyName.clear();
                    companyAddress.clear();

                } else {

                    message.setText(
                        "ERROR: Account could not be created."
                    );
                }

            } catch (NumberFormatException ex) {

                message.setText(
                    "Enter a valid deposit amount."
                );

            } catch (IllegalArgumentException ex) {

                message.setText(ex.getMessage());
            }
        });

        back.setOnAction(e -> {

            Dashboard dashboard =
                new Dashboard(window, username);

            dashboard.showDashboard();
        });

        VBox layout = new VBox(12,
            title,
            typeLabel,
            accountType,
            numberLabel,
            accountNumber,
            branchLabel,
            branch,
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

        window.setScene(new Scene(layout, 600, 700));
        window.setTitle("Banking System - Open Account");
        window.show();
    }
}
