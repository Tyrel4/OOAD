import java.math.BigDecimal;
import java.sql.SQLException;

import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

public class AccountOperation {

    private Stage window;
    private String username;
    private String operation;

    public AccountOperation(Stage window,
                            String username,
                            String operation) {

        this.window = window;
        this.username = username;
        this.operation = operation;
    }

    public void showScreen() {

        Label title = new Label(operation + " ACCOUNT");
        title.setStyle(
            "-fx-font-size: 24px; -fx-font-weight: bold;"
        );

        Label accountLabel = new Label("Account Number:");

        TextField accountNumber = new TextField();
        accountNumber.setPromptText("Enter your account number");

        Label amountLabel = new Label("Amount (BWP):");

        TextField amount = new TextField();
        amount.setPromptText("Enter amount");

        boolean interestOperation =
            operation.equals("INTEREST");

        amountLabel.setVisible(!interestOperation);
        amountLabel.setManaged(!interestOperation);

        amount.setVisible(!interestOperation);
        amount.setManaged(!interestOperation);

        Label message = new Label();

        Button process = new Button("SUBMIT");
        Button back = new Button("BACK");

        process.setOnAction(e -> {

            String number = accountNumber.getText().trim();

            if (number.isEmpty()) {
                message.setText("Enter your account number.");
                return;
            }

            AccountController controller =
                new AccountController();

            try {

                if (interestOperation) {

                    BigDecimal interest =
                        controller.calculateInterestForCustomer(
                            username, number
                        );

                    message.setText(
                        "Monthly interest: BWP " + interest
                    );

                } else {

                    if (amount.getText().trim().isEmpty()) {
                        message.setText("Enter an amount.");
                        return;
                    }

                    BigDecimal value =
                        new BigDecimal(amount.getText().trim());

                    BigDecimal newBalance;

                    if (operation.equals("DEPOSIT")) {

                        newBalance =
                            controller.depositForCustomer(
                                username, number, value
                            );

                    } else {

                        newBalance =
                            controller.withdrawForCustomer(
                                username, number, value
                            );
                    }

                    message.setText(
                        "SUCCESS! New balance: BWP " +
                        newBalance
                    );
                }

            } catch (NumberFormatException ex) {

                message.setText("Enter a valid amount.");

            } catch (IllegalArgumentException ex) {

                message.setText(ex.getMessage());

            } catch (SQLException ex) {

                message.setText(
                    "Operation failed: " + ex.getMessage()
                );
            }
        });

        back.setOnAction(e -> {

            Dashboard dashboard =
                new Dashboard(window, username);

            dashboard.showDashboard();
        });

        VBox layout = new VBox(15,
            title,
            accountLabel,
            accountNumber,
            amountLabel,
            amount,
            process,
            back,
            message
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));

        window.setScene(new Scene(layout, 550, 500));
        window.setTitle("Banking System - " + operation);
        window.show();
    }
}