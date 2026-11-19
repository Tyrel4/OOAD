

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
            "-fx-font-size: 28px; -fx-font-weight: bold;"
        );

        Label usernameLabel = new Label("Username:");
        TextField username = new TextField();

        Label passwordLabel = new Label("Password:");
        PasswordField password = new PasswordField();

        Label message = new Label();

        Button login = new Button("LOGIN");
        Button register = new Button("REGISTER");

        login.setOnAction(e -> {
            String user = username.getText();
            String pass = password.getText();

            if (user.isEmpty() || pass.isEmpty()) {
                message.setText("Enter your login details.");
            } else {
                LoginController controller = new LoginController();

                if (controller.login(user, pass)) {
                    message.setText("Login successful.");
                } else {
                    message.setText("Invalid username or password.");
                }
            }
        });

        register.setOnAction(e -> {
            message.setText("Registration screen is not connected yet.");
        });

        VBox layout = new VBox(15,
            title,
            usernameLabel,
            username,
            passwordLabel,
            password,
            login,
            register,
            message
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));

        window.setScene(new Scene(layout, 600, 450));
        window.setTitle("Banking System - Login");
    }
}
