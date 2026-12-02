import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class BankingApp extends Application {

    private Stage window;

    @Override
    public void start(Stage stage) {import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class BankingApp extends Application {

    private Stage window;

    @Override
    public void start(Stage stage) {

        window = stage;

        showLogin();

        window.setTitle("Banking System");
        window.show();
    }

    private void showLogin() {

        Label title = new Label("BANKING SYSTEM");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label usernameLabel = new Label("Username:");
        TextField usernameField = new TextField();

        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();

        Button loginButton = new Button("Login");
        Button registerButton = new Button("Register");

        loginButton.setOnAction(event -> {

            String username = usernameField.getText();
            String password = passwordField.getText();

if (username.isEmpty() || password.isEmpty()) {

    showMessage("Please enter your username and password.");

      } else if (!username.equals("admin") || !password.equals("1234")) {

         showMessage("ERROR: Incorrect username or password.");

            } else {

               showMessage("Login successful!");

}
        });
                
            registerButton.setOnAction(e -> {
              Registration registration = new Registration(window);
                registration.showRegistration();
               });

        VBox layout = new VBox(12);

        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
            title,
            usernameLabel,
            usernameField,
            passwordLabel,
            passwordField,
            loginButton,
            registerButton
        );

        Scene scene = new Scene(layout, 400, 350);

        window.setScene(scene);
    }

    private void showMessage(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Banking System");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    public static void main(String[] args) {

        launch(args);
    }
}

        window = stage;

        showLogin();

        window.setTitle("Banking System");
        window.show();
    }

    private void showLogin() {

        Label title = new Label("BANKING SYSTEM");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label usernameLabel = new Label("Username:");
        TextField usernameField = new TextField();

        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();

        Button loginButton = new Button("Login");
        Button registerButton = new Button("Register");

        loginButton.setOnAction(event -> {

            String username = usernameField.getText();
            String password = passwordField.getText();

if (username.isEmpty() || password.isEmpty()) {

    showMessage("Please enter your username and password.");

      } else if (!username.equals("admin") || !password.equals("1234")) {

         showMessage("ERROR: Incorrect username or password.");

            } else {

               showMessage("Login successful!");

}
        });
                
            registerButton.setOnAction(e -> {
              Registration registration = new Registration(window);
                registration.showRegistration();
               });

        VBox layout = new VBox(12);

        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
            title,
            usernameLabel,
            usernameField,
            passwordLabel,
            passwordField,
            loginButton,
            registerButton
        );

        Scene scene = new Scene(layout, 400, 350);

        window.setScene(scene);
    }

    private void showMessage(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Banking System");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    public static void main(String[] args) {

        launch(args);
    }
}
