
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

public class Registration {

    private Stage window;

    public Registration(Stage window) {
        this.window = window;
    }

    public void showRegistration() {

        Label title = new Label("CUSTOMER REGISTRATION");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label firstNameLabel = new Label("First Name:");
        TextField firstName = new TextField();

        Label surnameLabel = new Label("Surname:");
        TextField surname = new TextField();

        Label addressLabel = new Label("Address:");
        TextField address = new TextField();

        Label usernameLabel = new Label("Username:");
        TextField username = new TextField();

        Label passwordLabel = new Label("Password:");
        PasswordField password = new PasswordField();

        Label message = new Label();

        Button submit = new Button("CREATE ACCOUNT");
        Button back = new Button("BACK");

        submit.setOnAction(e -> {

            if (firstName.getText().isEmpty()
                    || surname.getText().isEmpty()
                    || address.getText().isEmpty()
                    || username.getText().isEmpty()
                    || password.getText().isEmpty()) {

                message.setText("Complete all fields.");

            } else {

                RegistrationController controller =
                    new RegistrationController();

                boolean success = controller.register(
                    firstName.getText(),
                    surname.getText(),
                    address.getText(),
                    username.getText(),
                    password.getText()
                );

                if (success) {
                    message.setText("Registration successful.");
                } else {
                    message.setText("Registration failed.");
                }
            }
        });

        back.setOnAction(e -> {
            Login login = new Login(window);
            login.showLogin();
        });

        VBox layout = new VBox(12,
            title,
            firstNameLabel,
            firstName,
            surnameLabel,
            surname,
            addressLabel,
            address,
            usernameLabel,
            username,
            passwordLabel,
            password,
            submit,
            back,
            message
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));

        window.setScene(new Scene(layout, 600, 550));
        window.setTitle("Banking System - Registration");
    }
}
