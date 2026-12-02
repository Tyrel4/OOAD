import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

public class Login {

    private Stage window;

    public Login(Stage window) {
        this.window = window;
    }

    public void showLogin() {

        Label title = new Label("BANKING SYSTEM");
        title.setStyle(
            "-fx-font-size: 26px; -fx-font-weight: bold;"
        );

        Label usernameLabel = new Label("Username:");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");

        Label passwordLabel = new Label("Password:");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");

        Button loginButton = new Button("LOGIN");
        Button registerButton = new Button("REGISTER");

        Label message = new Label();

        // LOGIN BUTTON
        loginButton.setOnAction(e -> {

            String username = usernameField.getText().trim();
            String password = passwordField.getText();

            if (username.isEmpty() || password.isEmpty()) {

                message.setText(
                    "Please enter your username and password."
                );

            } else {

                LoginController controller =
                    new LoginController();

                boolean success =
                    controller.login(username, password);

                if (success) {

                    // Open Dashboard after successful login
                    Dashboard dashboard =
                        new Dashboard(window, username);

                    dashboard.showDashboard();

                } else {

                    message.setText(
                        "ERROR: Incorrect username or password."
                    );
                }
            }
        });

        // REGISTRATION BUTTON
        registerButton.setOnAction(e -> {

            Registration registration =
                new Registration(window);

            registration.showRegistration();
        });

        VBox layout = new VBox(15,
            title,
            usernameLabel,
            usernameField,
            passwordLabel,
            passwordField,
            loginButton,
            registerButton,
            message
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));

        window.setScene(new Scene(layout, 600, 450));
        window.setTitle("Banking System - Login");
        window.show();
    }
}
