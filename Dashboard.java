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

        Label message = new Label();

        openAccount.setOnAction(e -> {
            OpenAccount accountScreen = new OpenAccount(window, username);
            accountScreen.showOpenAccount();
        });

        deposit.setOnAction(e -> {
            message.setText("Deposit screen will be connected next.");
        });

        withdraw.setOnAction(e -> {
            message.setText("Withdrawal screen will be connected next.");
        });

        interest.setOnAction(e -> {
            message.setText("Interest calculation will be connected next.");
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
            logout,
            message
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));

        window.setScene(new Scene(layout, 700, 550));
        window.setTitle("Banking System - Dashboard");
    }
}
