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

public class EditMyAccount extends Application {

    @Override
    public void start(Stage stage) {
        // Top bar with title and edit button
        HBox topBar = new HBox();
        topBar.setStyle("-fx-background-color: #94b6d2;");
        topBar.setPadding(new Insets(10, 20, 10, 20));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setSpacing(10);

        Label title = new Label("My Account");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Arial", 20));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button editButton = new Button("Edit");
        editButton.setStyle("-fx-background-color: white; -fx-font-weight: bold;");

        topBar.getChildren().addAll(title, spacer, editButton);

        // Profile photo
        ImageView profileImage = new ImageView(new Image(
            "https://cdn-icons-png.flaticon.com/512/3135/3135715.png", 120, 120, true, true));
        profileImage.setStyle("-fx-background-radius: 50%;");
        
        // Account info labels
        Label name = new Label("Admin Name");
        name.setFont(Font.font("Arial", 18));
        name.setStyle("-fx-font-weight: bold;");

        VBox infoBox = new VBox(
            new Label("Birthday"),
            new Label("Role"),
            new Label("Username"),
            new Label("Email")
        );
        infoBox.setSpacing(5);
        infoBox.setStyle("-fx-text-fill: #4a90e2;");
        infoBox.getChildren().forEach(label -> ((Label) label).setTextFill(Color.web("#4a90e2")));

        // Main profile card
        HBox profileCard = new HBox(20, profileImage, new VBox(5, name, infoBox));
        profileCard.setPadding(new Insets(20));
        profileCard.setStyle("-fx-background-color: #f0f6fc; -fx-background-radius: 10;");
        profileCard.setAlignment(Pos.CENTER_LEFT);

        VBox cardContainer = new VBox(profileCard);
        cardContainer.setPadding(new Insets(30));
        cardContainer.setAlignment(Pos.CENTER);

        // Main layout
        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setCenter(cardContainer);

        Scene scene = new Scene(root, 1000, 600);
        stage.setScene(scene);
        stage.setTitle("Edit My Account");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}