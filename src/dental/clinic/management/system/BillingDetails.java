package dental.clinic.management.system;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class BillingDetails extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Top bar
        Label header = new Label("Billing");
        header.setFont(Font.font("Verdana", 20));
        header.setTextFill(Color.WHITE);

        // Back button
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

        // Back button action
        backButton.setOnAction(e -> {
            Billing billingPage = new Billing();
            try {
                billingPage.start(primaryStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox topBar = new HBox(header, spacer, backButton);
        topBar.setStyle("-fx-background-color: #91BBD3;");
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.CENTER_LEFT);

        // Billing Details title
        Label title = new Label("Billing Details");
        title.setFont(Font.font("Verdana", 18));
        title.setTextFill(Color.web("#59a7de"));

        // Labels for form
        Label patientLabel = new Label("Patient");
        Label amountLabel = new Label("Amount");
        Label dateLabel = new Label("Date");
        Label statusLabel = new Label("Status");

        for (Label label : new Label[]{patientLabel, amountLabel, dateLabel, statusLabel}) {
            label.setFont(Font.font("Verdana", 14));
            label.setStyle("-fx-font-weight: bold;");
        }

        VBox detailsBox = new VBox(15, patientLabel, amountLabel, dateLabel, statusLabel);
        detailsBox.setPadding(new Insets(20));
        detailsBox.setStyle("-fx-background-color: #eaf1f8; -fx-background-radius: 10;");

        // Button
        Button changeStatus = new Button("Change Status");
        changeStatus.setFont(Font.font("Verdana", 12));
        changeStatus.setStyle("-fx-background-color: #eaf1f8; -fx-text-fill: #59a7de; -fx-font-weight: bold;");
        changeStatus.setDisable(true); // Disabled look

        // Main layout
        VBox layout = new VBox(20, title, detailsBox, changeStatus);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.TOP_LEFT);

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setCenter(layout);

        Scene scene = new Scene(root, 1000, 600);
        primaryStage.setTitle("Billing Details");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}