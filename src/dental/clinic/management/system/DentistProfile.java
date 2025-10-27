package dental.clinic.management.system;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class DentistProfile {

    private Scene scene;

    public DentistProfile(Stage stage, Dentists.Dentist dentist) {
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
        
        // Spacer and back to dentists button
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button backToDentistsButton = new Button("Back to Dentists");
        backToDentistsButton.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-color: white; -fx-border-radius: 5; -fx-padding: 5 10;");
        backToDentistsButton.setOnMouseEntered(e -> backToDentistsButton.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-text-fill: white; -fx-font-size: 14px; -fx-border-color: white; -fx-border-radius: 5; -fx-padding: 5 10;"));
        backToDentistsButton.setOnMouseExited(e -> backToDentistsButton.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-color: white; -fx-border-radius: 5; -fx-padding: 5 10;"));
        backToDentistsButton.setOnAction(e -> {
            Dentists dentistsList = new Dentists(stage);
            stage.setScene(dentistsList.getScene());
        });
        
        topBar.getChildren().addAll(logoTitle, spacer, backToDentistsButton);
        HBox.setMargin(clinicTitle, new Insets(0, 0, 0, 20));

        // ==================== MAIN CONTENT ====================
        HBox contentContainer = new HBox(20);
        contentContainer.setPadding(new Insets(20));
        contentContainer.setAlignment(Pos.CENTER); // Center the content horizontally
        
        // White container for dentist info
        VBox mainContent = new VBox(20);
        mainContent.setPadding(new Insets(20));
        mainContent.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 10;");
        mainContent.setAlignment(Pos.TOP_CENTER); // Center content vertically

        // Dentist header section
        HBox dentistHeader = new HBox(20);
        dentistHeader.setAlignment(Pos.CENTER_LEFT);
        
        // Dentist avatar placeholder
        StackPane avatarPlaceholder = new StackPane();
        avatarPlaceholder.setStyle("-fx-background-color: #2a4a7a; -fx-background-radius: 50;");
        avatarPlaceholder.setMinSize(100, 100);
        avatarPlaceholder.setMaxSize(100, 100);
        
        Label initials = new Label(dentist.getName().substring(0, 1));
        initials.setStyle("-fx-text-fill: white; -fx-font-size: 36px; -fx-font-weight: bold;");
        avatarPlaceholder.getChildren().add(initials);
        
        // Dentist name and edit button
        VBox nameBox = new VBox(5);
        Label dentistName = new Label(dentist.getName());
        dentistName.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #1e3a5f;");
        
        Label dentistSubtitle = new Label(dentist.getSpecialization());
        dentistSubtitle.setStyle("-fx-text-fill: #666; -fx-font-size: 14px;");
        
        nameBox.getChildren().addAll(dentistName, dentistSubtitle);
        
        // Edit button
        Button editButton = new Button("Edit Profile");
        editButton.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        editButton.setOnMouseEntered(e -> editButton.setStyle("-fx-background-color: #3a5a8a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        editButton.setOnMouseExited(e -> editButton.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        editButton.setOnAction(e -> {
            // Implement edit functionality here
            System.out.println("Editing dentist: " + dentist.getName());
        });
        
        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);
        
        dentistHeader.getChildren().addAll(avatarPlaceholder, nameBox, headerSpacer, editButton);

        // Dentist details section
        GridPane detailsGrid = new GridPane();
        detailsGrid.setHgap(20);
        detailsGrid.setVgap(15);
        detailsGrid.setPadding(new Insets(20));
        detailsGrid.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        
        addDetailRow(detailsGrid, 0, "Dentist ID:", dentist.getId());
        addDetailRow(detailsGrid, 1, "Specialization:", dentist.getSpecialization());
        addDetailRow(detailsGrid, 2, "Contact Number:", dentist.getContact());
        addDetailRow(detailsGrid, 3, "Email Address:", dentist.getEmail());
        addDetailRow(detailsGrid, 4, "Years of Experience:", "10 years"); // Example data
        addDetailRow(detailsGrid, 5, "Education:", "DDS, University of Dental Sciences"); // Example data

        // Add components to main content
        mainContent.getChildren().addAll(dentistHeader, detailsGrid);
        
        // Create vertical button panel
        VBox buttonPanel = new VBox(20);
        buttonPanel.setAlignment(Pos.CENTER); // Center buttons vertically
        buttonPanel.setPadding(new Insets(20));
        buttonPanel.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 10;");
        
        Button scheduleBtn = createActionButton("Schedule", "#84C1F0");
        Button patientsBtn = createActionButton("My Patients", "#0D5481");
        Button availabilityBtn = createActionButton("Availability", "#3A7BA6");
        
        // Set button sizes - increased height and width
        scheduleBtn.setPrefSize(220, 100); // Increased size
        patientsBtn.setPrefSize(220, 100); // Increased size
        availabilityBtn.setPrefSize(220, 100); // Increased size
        
        // Make buttons fill available width
        scheduleBtn.setMaxWidth(Double.MAX_VALUE);
        patientsBtn.setMaxWidth(Double.MAX_VALUE);
        availabilityBtn.setMaxWidth(Double.MAX_VALUE);
        
        scheduleBtn.setOnAction(e -> {
            // Implement schedule view
            System.out.println("Viewing schedule for " + dentist.getName());
        });
        
        patientsBtn.setOnAction(e -> {
            // Implement patients view
            System.out.println("Viewing patients for " + dentist.getName());
        });
        
        availabilityBtn.setOnAction(e -> {
            // Implement availability management
            System.out.println("Managing availability for " + dentist.getName());
        });
        
        buttonPanel.getChildren().addAll(scheduleBtn, patientsBtn, availabilityBtn);
        
        // Add both containers to the main content area
        contentContainer.getChildren().addAll(mainContent, buttonPanel);
        
        // Set layout
        mainContainer.setTop(topBar);
        mainContainer.setCenter(contentContainer);
        BorderPane.setMargin(contentContainer, new Insets(20));
        
        scene = new Scene(mainContainer, 1200, 800);
    }

    private void addDetailRow(GridPane grid, int row, String label, String value) {
        Label keyLabel = new Label(label);
        keyLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #1e3a5f;");
        
        Label valueLabel = new Label(value);
        valueLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #333;");
        
        grid.add(keyLabel, 0, row);
        grid.add(valueLabel, 1, row);
    }

    private Button createActionButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: " + color + "; " +
                    "-fx-text-fill: white; " +
                    "-fx-font-size: 18px; " +  // Increased font size
                    "-fx-font-weight: bold; " +
                    "-fx-background-radius: 10; " +
                    "-fx-padding: 20px;");      // Increased padding
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: derive(" + color + ", -20%); " +
                                              "-fx-text-fill: white; " +
                                              "-fx-font-size: 18px; " +
                                              "-fx-font-weight: bold; " +
                                              "-fx-background-radius: 10; " +
                                              "-fx-padding: 20px;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color + "; " +
                                             "-fx-text-fill: white; " +
                                             "-fx-font-size: 18px; " +
                                             "-fx-font-weight: bold; " +
                                             "-fx-background-radius: 10; " +
                                             "-fx-padding: 20px;"));
        return btn;
    }

    public Scene getScene() {
        return scene;
    }
}