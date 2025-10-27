package dental.clinic.management.system;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class MyAccount extends Application {

    @Override
    public void start(Stage stage) {
        // --- Top Navigation Bar (only Home) ---
        HBox topBar = new HBox();
        topBar.setStyle("-fx-background-color: #94b6d2;");
        topBar.setPadding(new Insets(10, 20, 10, 20));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setSpacing(20);

        Label appTitle = new Label("My Account");
        appTitle.setTextFill(Color.WHITE);
        appTitle.setFont(Font.font("Arial", 20));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label home = new Label("Home");
        home.setTextFill(Color.WHITE);
        home.setFont(Font.font("Arial", 14));

        // --- Home Navigation Action ---
        home.setOnMouseClicked(e -> {
            Homepage homepagePage = new Homepage();
            try {
                homepagePage.start(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        topBar.getChildren().addAll(appTitle, spacer, home);

        // --- Profile photo ---
        ImageView profileImage = new ImageView(new Image(
                "https://cdn-icons-png.flaticon.com/512/3135/3135715.png", 120, 120, true, true));
        profileImage.setStyle("-fx-background-radius: 50%;");

        // --- Account info labels ---
        Label name = new Label("Admin Name");
        name.setFont(Font.font("Arial", 18));
        name.setStyle("-fx-font-weight: bold;");

        VBox infoBox = new VBox(
                new Label("Birthday: Jan 1, 1990"),
                new Label("Role: Admin"),
                new Label("Username: adminuser"),
                new Label("Email: admin@example.com")
        );
        infoBox.setSpacing(5);
        infoBox.getChildren().forEach(label -> ((Label) label).setTextFill(Color.web("#4a90e2")));

        // --- Edit Button (beside account info) ---
        Button editButton = new Button("Edit");
        editButton.setStyle("-fx-background-color: white; -fx-font-weight: bold;");
        editButton.setOnAction(e -> {
            try {
                new EditMyAccount().start(new Stage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox rightSide = new VBox(10, new VBox(5, name, infoBox), editButton);
        rightSide.setAlignment(Pos.TOP_LEFT);

        // --- Main profile card ---
        HBox profileCard = new HBox(20, profileImage, rightSide);
        profileCard.setPadding(new Insets(20));
        profileCard.setStyle("-fx-background-color: #f0f6fc; -fx-background-radius: 10;");
        profileCard.setAlignment(Pos.CENTER_LEFT);

        VBox cardContainer = new VBox(profileCard);
        cardContainer.setPadding(new Insets(30));
        cardContainer.setAlignment(Pos.CENTER);

        // --- Layout ---
        VBox layout = new VBox(10, topBar, cardContainer);
        layout.setStyle("-fx-background-color: white;");

        Scene scene = new Scene(layout, 1000, 600);
        stage.setScene(scene);
        stage.setTitle("My Account");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}