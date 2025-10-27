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

public class AppointmentDetails {

    private Scene scene;

    public AppointmentDetails(Stage stage, Appointments.Appointment appointment) {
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
        
        // Spacer and back to appointments button
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button backToAppointmentsButton = new Button("Back to Appointments");
        backToAppointmentsButton.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-color: white; -fx-border-radius: 5; -fx-padding: 5 10;");
        backToAppointmentsButton.setOnMouseEntered(e -> backToAppointmentsButton.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-text-fill: white; -fx-font-size: 14px; -fx-border-color: white; -fx-border-radius: 5; -fx-padding: 5 10;"));
        backToAppointmentsButton.setOnMouseExited(e -> backToAppointmentsButton.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-color: white; -fx-border-radius: 5; -fx-padding: 5 10;"));
        backToAppointmentsButton.setOnAction(e -> {
            Appointments appointmentsPage = new Appointments();
            try {
                appointmentsPage.start(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        
        topBar.getChildren().addAll(logoTitle, spacer, backToAppointmentsButton);
        HBox.setMargin(clinicTitle, new Insets(0, 0, 0, 20));

        // ==================== MAIN CONTENT ====================
        HBox contentContainer = new HBox(20);
        contentContainer.setPadding(new Insets(20));
        contentContainer.setAlignment(Pos.CENTER); // Center the content horizontally
        
        // White container for appointment info
        VBox mainContent = new VBox(20);
        mainContent.setPadding(new Insets(20));
        mainContent.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 10;");
        mainContent.setAlignment(Pos.TOP_CENTER); // Center content vertically

        // Appointment header section
        HBox appointmentHeader = new HBox(20);
        appointmentHeader.setAlignment(Pos.CENTER_LEFT);
        
        // Appointment icon placeholder
        StackPane iconPlaceholder = new StackPane();
        iconPlaceholder.setStyle("-fx-background-color: #2a4a7a; -fx-background-radius: 50;");
        iconPlaceholder.setMinSize(100, 100);
        iconPlaceholder.setMaxSize(100, 100);
        
        Label initials = new Label("A");
        initials.setStyle("-fx-text-fill: white; -fx-font-size: 36px; -fx-font-weight: bold;");
        iconPlaceholder.getChildren().add(initials);
        
        // Appointment title and status
        VBox titleBox = new VBox(5);
        Label appointmentTitle = new Label("Appointment #" + appointment.getId());
        appointmentTitle.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #1e3a5f;");
        
        Label statusLabel = new Label(appointment.getStatus());
        statusLabel.setStyle(getStatusStyle(appointment.getStatus()));
        
        titleBox.getChildren().addAll(appointmentTitle, statusLabel);
        
        // Edit button
        Button editButton = new Button("Edit Appointment");
        editButton.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        editButton.setOnMouseEntered(e -> editButton.setStyle("-fx-background-color: #3a5a8a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        editButton.setOnMouseExited(e -> editButton.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        
        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);
        
        appointmentHeader.getChildren().addAll(iconPlaceholder, titleBox, headerSpacer, editButton);

        // Appointment details section
        GridPane detailsGrid = new GridPane();
        detailsGrid.setHgap(20);
        detailsGrid.setVgap(15);
        detailsGrid.setPadding(new Insets(20));
        detailsGrid.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        
        addDetailRow(detailsGrid, 0, "Patient:", appointment.getPatient());
        addDetailRow(detailsGrid, 1, "Date:", appointment.getDate());
        addDetailRow(detailsGrid, 2, "Time:", appointment.getTime());
        addDetailRow(detailsGrid, 3, "Status:", appointment.getStatus());
        addDetailRow(detailsGrid, 4, "Dentist:", "Dr. Smith"); // Assuming you'll add dentist info
        addDetailRow(detailsGrid, 5, "Service:", "Dental Checkup"); // Assuming service info
        addDetailRow(detailsGrid, 6, "Notes:", "Patient requested morning appointment if possible"); // Sample notes

        // Add components to main content
        mainContent.getChildren().addAll(appointmentHeader, detailsGrid);
        
        // Create vertical button panel
        VBox buttonPanel = new VBox(20);
        buttonPanel.setAlignment(Pos.CENTER); // Center buttons vertically
        buttonPanel.setPadding(new Insets(20));
        buttonPanel.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 10;");
        
        Button confirmBtn = createActionButton("Confirm Appointment", "#84C1F0");
        Button cancelBtn = createActionButton("Cancel Appointment", "#0D5481");
        Button rescheduleBtn = createActionButton("Reschedule", "#3A7BA6");
        
        // Set button sizes - increased height and width
        confirmBtn.setPrefSize(220, 100);
        cancelBtn.setPrefSize(220, 100);
        rescheduleBtn.setPrefSize(220, 100);
        
        // Make buttons fill available width
        confirmBtn.setMaxWidth(Double.MAX_VALUE);
        cancelBtn.setMaxWidth(Double.MAX_VALUE);
        rescheduleBtn.setMaxWidth(Double.MAX_VALUE);
        
        confirmBtn.setOnAction(e -> {
            // Implement confirm appointment functionality
            System.out.println("Confirming appointment: " + appointment.getId());
        });
        
        cancelBtn.setOnAction(e -> {
            // Implement cancel appointment functionality
            System.out.println("Canceling appointment: " + appointment.getId());
        });
        
        rescheduleBtn.setOnAction(e -> {
            // Implement reschedule functionality
            System.out.println("Rescheduling appointment: " + appointment.getId());
        });
        
        buttonPanel.getChildren().addAll(confirmBtn, cancelBtn, rescheduleBtn);
        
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
                    "-fx-font-size: 18px; " +
                    "-fx-font-weight: bold; " +
                    "-fx-background-radius: 10; " +
                    "-fx-padding: 20px;");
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

    private String getStatusStyle(String status) {
        switch(status.toLowerCase()) {
            case "confirmed":
                return "-fx-text-fill: #2ecc71; -fx-font-size: 14px; -fx-font-weight: bold;";
            case "cancelled":
                return "-fx-text-fill: #e74c3c; -fx-font-size: 14px; -fx-font-weight: bold;";
            case "pending":
                return "-fx-text-fill: #f39c12; -fx-font-size: 14px; -fx-font-weight: bold;";
            default:
                return "-fx-text-fill: #1e3a5f; -fx-font-size: 14px; -fx-font-weight: bold;";
        }
    }

    public Scene getScene() {
        return scene;
    }
}