package dental.clinic.management.system;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Login extends Application {

    @Override
    public void start(Stage stage) {
        // Main container with gradient background
        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom right, #b8d2de, #ffffff);");

        // Top header with logo
        HBox header = new HBox();
        header.setStyle("-fx-background-color: #1e3a5f; -fx-padding: 15px 30px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 0, 2, 0, 2);");
        header.setAlignment(Pos.CENTER_LEFT);

        ImageView logo = new ImageView(new Image("file:ClinicLogo.png"));
        logo.setFitHeight(30);
        logo.setPreserveRatio(true);

        Label clinicName = new Label("ToothHaven Dental Clinic");
        clinicName.setTextFill(Color.WHITE);
        clinicName.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        header.getChildren().addAll(logo, clinicName);
        HBox.setMargin(clinicName, new Insets(0, 0, 0, 10));

        VBox loginBox = new VBox(20);
        loginBox.setAlignment(Pos.CENTER);
        loginBox.setPadding(new Insets(40, 60, 40, 60));
        loginBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        Label loginTitle = new Label("Welcome Back");
        loginTitle.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        loginTitle.setTextFill(Color.web("#1e3a5f"));

        VBox formBox = new VBox(15);
        formBox.setAlignment(Pos.CENTER);

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        styleTextField(usernameField);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        styleTextField(passwordField);

        Button signInBtn = new Button("Sign In");
        stylePrimaryButton(signInBtn);

        formBox.getChildren().addAll(createFormLabel("Username"), usernameField, createFormLabel("Password"), passwordField, signInBtn);


        loginBox.getChildren().addAll(loginTitle, formBox);

        mainLayout.setTop(header);
        mainLayout.setCenter(loginBox);

        Scene scene = new Scene(mainLayout, 1200, 800); // Set the scene size to match Patients page
        stage.setScene(scene);
        stage.setTitle("Dental Clinic - Login");
        stage.show();

        // Sign-in button action - Redirect to Homepage
        signInBtn.setOnAction(e -> {
            Homepage homepage = new Homepage();
            try {
                homepage.start(new Stage()); // Open Homepage
                stage.close(); // Close Login window
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }

    private Label createFormLabel(String text) {
        Label label = new Label(text);
        label.setTextFill(Color.web("#475569"));
        label.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        return label;
    }

    private void styleTextField(TextField field) {
        field.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #c7f2e8; -fx-border-radius: 5px; -fx-padding: 10px; -fx-font-size: 14px;");
        field.setMinHeight(40);
        field.setMaxWidth(300);
    }

    private void stylePrimaryButton(Button button) {
        button.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 12px 25px; -fx-background-radius: 5px;");
        button.setOnMouseEntered(e -> button.setStyle(button.getStyle() + "-fx-background-color: #475569;"));
        button.setOnMouseExited(e -> button.setStyle(button.getStyle() + "-fx-background-color: #1e3a5f;"));
    }

    public static void main(String[] args) {
        launch(args);
    }
}