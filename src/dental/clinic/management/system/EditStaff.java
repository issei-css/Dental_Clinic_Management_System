package dental.clinic.management.system;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class EditStaff extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Header
        Label headerLabel = new Label("Edit Dentist");
        headerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        headerLabel.setStyle("-fx-text-fill: white;");
        HBox headerBox = new HBox(headerLabel);
        headerBox.setStyle("-fx-background-color: #94BBD6;");
        headerBox.setPadding(new Insets(15));
        headerBox.setAlignment(Pos.CENTER_LEFT);

        // Section Title
        Label sectionLabel = new Label("Dentist Details");
        sectionLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        sectionLabel.setStyle("-fx-text-fill: #0A4B7B;");

        // Form Fields
        Label specializationLabel = new Label("Specialization");
        TextField specializationField = new TextField();
        Label contactLabel = new Label("Contact No.");
        TextField contactField = new TextField();
        Label emailLabel = new Label("Email");
        TextField emailField = new TextField();

        specializationLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        contactLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        emailLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        specializationLabel.setStyle("-fx-text-fill: #7DA3C2;");
        contactLabel.setStyle("-fx-text-fill: #7DA3C2;");
        emailLabel.setStyle("-fx-text-fill: #7DA3C2;");

        VBox formBox = new VBox(10,
                specializationLabel, specializationField,
                contactLabel, contactField,
                emailLabel, emailField
        );
        formBox.setPadding(new Insets(20));
        formBox.setStyle("-fx-background-color: #EDF3F9; -fx-background-radius: 15;");
        formBox.setMaxWidth(400);

        // Buttons
        Button clearButton = new Button("Clear");
        Button submitButton = new Button("Submit");
        clearButton.setStyle("-fx-background-color: #94BBD6; -fx-text-fill: white;");
        submitButton.setStyle("-fx-background-color: #94BBD6; -fx-text-fill: white;");
        
        // Clear the form fields when "Clear" is clicked
        clearButton.setOnAction(e -> {
            specializationField.clear();
            contactField.clear();
            emailField.clear();
        });

        // Submit button action: Navigate back to StaffProfile page
        submitButton.setOnAction(e -> {
            // Here you can add the logic to save or process the updated dentist data.

            // After that, navigate back to the StaffProfile page:
            StaffProfile staffProfilePage = new StaffProfile(); // Create an instance of the StaffProfile page
            try {
                staffProfilePage.start(primaryStage);  // Navigate to the StaffProfile page using the same stage
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox buttonBox = new HBox(10, clearButton, submitButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.setPadding(new Insets(10));

        // Layout
        VBox layout = new VBox(10, headerBox, sectionLabel, formBox, buttonBox);
        layout.setPadding(new Insets(20));

        Scene scene = new Scene(layout, 1000, 600);
        primaryStage.setTitle("Edit Dentist");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}