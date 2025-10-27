package dental.clinic.management.system;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class StaffProfile extends Application {

    @Override
    public void start(Stage stage) {
        // Top bar with Back button
        Label title = new Label("Dentist Profile");
        title.setFont(Font.font("Arial", 20));
        title.setTextFill(Color.WHITE);

        Button backButton = new Button("Back");
        backButton.setFont(new Font("Arial", 14));
        backButton.setStyle(
            "-fx-background-color: #7fbfff;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 10;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 5 15 5 15;" +
            "-fx-border-color: #cce0ff;" +
            "-fx-border-radius: 10;"
        );

        // Back button action: Go back to Staff page
        backButton.setOnAction(e -> {
            Staff staffPage = new Staff();
            try {
                staffPage.start(stage);  // Reload Staff page
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox topBar = new HBox(10, title, spacer, backButton);
        topBar.setStyle("-fx-background-color: #94b6d2;");
        topBar.setPadding(new Insets(15, 20, 15, 20));
        topBar.setAlignment(Pos.CENTER_LEFT);

        // Left side: Profile info
        Label dentistName = new Label("Dentist Name");
        dentistName.setFont(Font.font("Arial", 26));
        dentistName.setTextFill(Color.web("#0a2f4a"));

        VBox profileDetails = new VBox(
                new Label("Specialization"),
                new Label("Contact No."),
                new Label("Email")
        );
        profileDetails.setSpacing(10);
        profileDetails.setPadding(new Insets(20));
        profileDetails.setStyle("-fx-background-color: #ecf3fa; -fx-background-radius: 15;");
        profileDetails.setMaxWidth(400);

        profileDetails.getChildren().forEach(node ->
                ((Label) node).setTextFill(Color.web("#90a4ae")));

        Button editButton = new Button("Edit");
        editButton.setStyle("-fx-background-color: #f2faff; -fx-font-weight: bold;");
        editButton.setPrefWidth(60);

        // Navigate to EditStaff page when Edit is clicked
        editButton.setOnAction(e -> {
            EditStaff editStaffPage = new EditStaff();
            try {
                editStaffPage.start(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox leftPane = new VBox(10, dentistName, editButton, profileDetails);
        leftPane.setAlignment(Pos.TOP_LEFT);
        leftPane.setPadding(new Insets(30));
        VBox.setMargin(editButton, new Insets(0, 0, 10, 0));

        // Right side: Appointments & Schedules
        Button appointmentsBtn = new Button("Appointments");
        appointmentsBtn.setStyle("-fx-background-color: #90cdf4; -fx-font-weight: bold; -fx-text-fill: white; -fx-background-radius: 15;");
        appointmentsBtn.setMinSize(150, 80);
        appointmentsBtn.setFont(Font.font(14));

        Button schedulesBtn = new Button("Schedules");
        schedulesBtn.setStyle("-fx-background-color: #0a2f4a; -fx-font-weight: bold; -fx-text-fill: white; -fx-background-radius: 15;");
        schedulesBtn.setMinSize(150, 80);
        schedulesBtn.setFont(Font.font(14));

        VBox rightPane = new VBox(20, appointmentsBtn, schedulesBtn);
        rightPane.setAlignment(Pos.TOP_CENTER);
        rightPane.setPadding(new Insets(30, 50, 30, 30));

        // Main content layout
        HBox content = new HBox(50, leftPane, rightPane);
        content.setPadding(new Insets(20));

        VBox mainLayout = new VBox(topBar, content);
        Scene scene = new Scene(mainLayout, 1000, 600);
        stage.setScene(scene);
        stage.setTitle("Dentist Profile");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}