package dental.clinic.management.system;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class EditPatient {

    private Scene scene;

    public EditPatient(Stage stage, Patients.Patient patient) {
        // Main container with the same color scheme as other pages
        BorderPane mainContainer = new BorderPane();
        mainContainer.setStyle("-fx-background-color: #b8d2de;");

        // ==================== TOP BAR ====================
        HBox topBar = new HBox();
        topBar.setStyle("-fx-background-color: #1e3a5f; -fx-padding: 15;");
        topBar.setAlignment(Pos.CENTER_LEFT);

        
        // Logo and title
        ImageView logoIcon = new ImageView(new Image("file:src/dental/clinic/management/system/ClinicLogo.png"));
        logoIcon.setFitHeight(30);
        logoIcon.setFitWidth(30);
        
        Label clinicTitle = new Label("ToothHaven Dental Clinic");
        clinicTitle.setFont(Font.font("Poppins", FontWeight.BOLD, 24));
        clinicTitle.setStyle("-fx-text-fill: white;");

        HBox logoTitle = new HBox(10, logoIcon, clinicTitle);
        logoTitle.setAlignment(Pos.CENTER_LEFT);
        
        // Spacer and back to profile button
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button backToProfileButton = new Button("Back to Profile");
        backToProfileButton.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-color: white; -fx-border-radius: 5; -fx-padding: 5 10;");
        backToProfileButton.setOnMouseEntered(e -> backToProfileButton.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-text-fill: white; -fx-font-size: 14px; -fx-border-color: white; -fx-border-radius: 5; -fx-padding: 5 10;"));
        backToProfileButton.setOnMouseExited(e -> backToProfileButton.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-color: white; -fx-border-radius: 5; -fx-padding: 5 10;"));
        backToProfileButton.setOnAction(e -> {
            PatientProfile patientProfile = new PatientProfile(stage, patient);
            stage.setScene(patientProfile.getScene());
        });
        
        topBar.getChildren().addAll( logoTitle, spacer, backToProfileButton);
        HBox.setMargin(clinicTitle, new Insets(0, 0, 0, 20));

        // ==================== MAIN CONTENT ====================
        // Form container
        VBox formContainer = new VBox(20);
        formContainer.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 10;");
        formContainer.setPadding(new Insets(30));
        formContainer.setMaxWidth(1000); // Increased width
        formContainer.setAlignment(Pos.TOP_CENTER);

        // Page title
        Label pageTitle = new Label("Edit Patient Profile");
        pageTitle.setStyle("-fx-font-size: 24px; -fx-text-fill: #1e3a5f; -fx-font-weight: bold;");

        // Form grid
        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(20));
        formGrid.setHgap(20);
        formGrid.setVgap(15);
        formGrid.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        // Add form fields with consistent styling
        addFormRow(formGrid, 0, "Full Name:", createStyledTextField(patient.getName()));
        addFormRow(formGrid, 1, "Date of Birth:", createStyledTextField("January 1, 1990"));
        addFormRow(formGrid, 2, "Gender:", createStyledTextField("Male"));
        addFormRow(formGrid, 3, "Contact Number:", createStyledTextField("+123 456 7890"));
        addFormRow(formGrid, 4, "Email Address:", createStyledTextField("johnmarcel@example.com"));
        addFormRow(formGrid, 5, "Address:", createStyledTextField("123 Dental Street, Toothville"));

        // Form buttons
        HBox buttonBox = new HBox(20);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));

        Button cancelButton = createActionButton("Cancel", "#a3a3a3");
        Button saveButton = createActionButton("Save Changes", "#1e3a5f");

        cancelButton.setOnAction(e -> {
            PatientProfile patientProfile = new PatientProfile(stage, patient);
            stage.setScene(patientProfile.getScene());
        });

        saveButton.setOnAction(e -> {
            // Save logic would go here
            PatientProfile patientProfile = new PatientProfile(stage, patient);
            stage.setScene(patientProfile.getScene());
        });

        buttonBox.getChildren().addAll(cancelButton, saveButton);

        // Assemble form container
        formContainer.getChildren().addAll(pageTitle, formGrid, buttonBox);
        
        // Center the form container in the main container
        StackPane centerContainer = new StackPane();
        centerContainer.setPadding(new Insets(20));
        centerContainer.getChildren().add(formContainer);
        
        // Set layout
        mainContainer.setTop(topBar);
        mainContainer.setCenter(centerContainer);

        scene = new Scene(mainContainer, 1200, 800);
    }

    private TextField createStyledTextField(String text) {
        TextField field = new TextField(text);
        field.setFont(Font.font("Poppins", 14));
        field.setStyle(
            "-fx-background-color: #ffffff; " +
            "-fx-border-color: #b8d2de; " +
            "-fx-border-radius: 5; " +
            "-fx-padding: 8 12; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 3, 0, 0, 0);"
        );
        field.setPrefHeight(35);
        return field;
    }

    private void addFormRow(GridPane grid, int rowIndex, String labelText, TextField field) {
        Label label = new Label(labelText);
        label.setFont(Font.font("Poppins", FontWeight.SEMI_BOLD, 14));
        label.setStyle("-fx-text-fill: #1e3a5f;");
        
        grid.add(label, 0, rowIndex);
        grid.add(field, 1, rowIndex);
        GridPane.setHgrow(field, Priority.ALWAYS);
    }

    private Button createActionButton(String text, String color) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Poppins", FontWeight.BOLD, 14));
        btn.setStyle(
            "-fx-background-color: " + color + "; " +
            "-fx-text-fill: white; " +
            "-fx-background-radius: 5; " +
            "-fx-padding: 8 20; " +
            "-fx-cursor: hand;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: derive(" + color + ", 20%); " +
            "-fx-text-fill: white; " +
            "-fx-background-radius: 5; " +
            "-fx-padding: 8 20;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: " + color + "; " +
            "-fx-text-fill: white; " +
            "-fx-background-radius: 5; " +
            "-fx-padding: 8 20;"
        ));
        return btn;
    }

    public Scene getScene() {
        return scene;
    }
}