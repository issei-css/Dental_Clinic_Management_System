package dental.clinic.management.system;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AddAppointment extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Title
        Label titleLabel = new Label("Add Appointment");
        titleLabel.setFont(Font.font("Arial", 20));
        titleLabel.setStyle("-fx-text-fill: white;");
        StackPane titlePane = new StackPane(titleLabel);
        titlePane.setStyle("-fx-background-color: #94b6d2;");
        titlePane.setPadding(new Insets(10));

        // Form Labels and Inputs
        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(20));
        formGrid.setHgap(10);
        formGrid.setVgap(15);
        formGrid.setStyle("-fx-background-color: #e9f0f7; -fx-background-radius: 10;");

        Label patientLabel = new Label("Patient");
        Label dentistLabel = new Label("Dentist");
        Label dateLabel = new Label("Date");
        Label timeLabel = new Label("Time");
        Label statusLabel = new Label("Status");

        TextField patientField = new TextField();
        TextField dentistField = new TextField();
        DatePicker datePicker = new DatePicker();
        TextField timeField = new TextField();
        ComboBox<String> statusCombo = new ComboBox<>();
        statusCombo.getItems().addAll("Scheduled", "Completed", "Cancelled");

        Font labelFont = Font.font("Arial", 14);
        patientLabel.setFont(labelFont);
        dentistLabel.setFont(labelFont);
        dateLabel.setFont(labelFont);
        timeLabel.setFont(labelFont);
        statusLabel.setFont(labelFont);

        formGrid.add(patientLabel, 0, 0);
        formGrid.add(patientField, 1, 0);
        formGrid.add(dentistLabel, 0, 1);
        formGrid.add(dentistField, 1, 1);
        formGrid.add(dateLabel, 0, 2);
        formGrid.add(datePicker, 1, 2);
        formGrid.add(timeLabel, 0, 3);
        formGrid.add(timeField, 1, 3);
        formGrid.add(statusLabel, 0, 4);
        formGrid.add(statusCombo, 1, 4);

        // Buttons
        Button clearButton = new Button("Clear");
        Button submitButton = new Button("Submit");

        clearButton.setStyle("-fx-background-color: #e3ebf3; -fx-text-fill: #4a90e2;");
        submitButton.setStyle("-fx-background-color: #d6e7f5; -fx-text-fill: #4a90e2;");

        HBox buttonBox = new HBox(10, clearButton, submitButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.setPadding(new Insets(10, 0, 0, 0));

        VBox formContainer = new VBox(10, formGrid, buttonBox);
        formContainer.setPadding(new Insets(20));

        VBox root = new VBox(titlePane, formContainer);
        Scene scene = new Scene(root, 1000, 600);

        // Submit Button Action - Redirect to Appointments
        submitButton.setOnAction(e -> {
            Appointments appointments = new Appointments();
            try {
                Stage newStage = new Stage();
                appointments.start(newStage);
                primaryStage.close(); // Close current window
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        primaryStage.setTitle("Appointment Scheduler");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}