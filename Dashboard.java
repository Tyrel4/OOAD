import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

public class Dashboard {

    private Stage window;
    private String username;

    public Dashboard(Stage window, String username) {
        this.window = window;
        this.username = username;
    }

    public void showDashboard() {

        Label welcome = new Label(
            "WELCOME TO YOUR BANKING SYSTEM, " + username
        );

        welcome.setStyle(
            "-fx-font-size: 22px; -fx-font-weight: bold;"
        );

        Button openAccount = new Button("OPEN ACCOUNT");
        Button deposit = new Button("DEPOSIT");
        Button withdraw = new Button("WITHDRAW");
        Button interest = new Button("CALCULATE INTEREST");
        Button logout = new Button("LOGOUT");

        openAccount.setOnAction(e -> {
            OpenAccount screen =
                new OpenAccount(window, username);
            screen.showOpenAccount();
        });

        deposit.setOnAction(e -> {
            new AccountOperation(
                window, username, "DEPOSIT"
            ).showScreen();
        });

        withdraw.setOnAction(e -> {
            new AccountOperation(
                window, username, "WITHDRAWAL"
            ).showScreen();
        });

        interest.setOnAction(e -> {
            new AccountOperation(
                window, username, "INTEREST"
            ).showScreen();
        });

        logout.setOnAction(e -> {
            Login login = new Login(window);
            login.showLogin();
        });

        VBox layout = new VBox(20,
            welcome,
            openAccount,
            deposit,
            withdraw,
            interest,
            logout
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));

        window.setScene(new Scene(layout, 700, 550));
        window.setTitle("Banking System - Dashboard");
        window.show();
    }
}
