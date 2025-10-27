package dental.clinic.management.system;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class PatientBilling {

    private Scene scene;

    public PatientBilling(Stage stage, Patients.Patient patient) {
        stage.setTitle("Billing");

        // Header bar with title
        Label headerLabel = new Label("Billing");
        headerLabel.setFont(new Font("Arial", 24));
        headerLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: white;");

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
            PatientProfile patientProfile = new PatientProfile(stage, patient);
            stage.setScene(patientProfile.getScene());
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox headerBar = new HBox(headerLabel, spacer, backButton);
        headerBar.setAlignment(Pos.CENTER_LEFT);
        headerBar.setPadding(new Insets(15));
        headerBar.setStyle("-fx-background-color: #B0C4DE;");

        // Patient name label
        Label patientNameLabel = new Label(patient.getName());
        patientNameLabel.setFont(new Font("Arial", 20));
        patientNameLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #094067;");

        // Layout for patient name and edit button
        HBox nameAndEditBox = new HBox(10, patientNameLabel);
        nameAndEditBox.setAlignment(Pos.CENTER_LEFT);
        nameAndEditBox.setPadding(new Insets(0, 20, 0, 20));

        // Table headers for Billing ID, Amount, and Pay button
        Label billingIdCol = createHeaderLabel("Billing ID");
        Label amountCol = createHeaderLabel("Amount");
        Label spacerCol = createHeaderLabel("     "); // spacer
        Label payCol = createHeaderLabel("Pay");

        HBox tableHeader = new HBox(50);
        tableHeader.setAlignment(Pos.CENTER);
        tableHeader.setPadding(new Insets(10));
        tableHeader.setStyle("-fx-background-color: #edf2f7;");
        
        tableHeader.getChildren().addAll(
            wrapHeaderCell(billingIdCol),
            wrapHeaderCell(amountCol),
            wrapHeaderCell(spacerCol),
            wrapHeaderCell(payCol)
        );

        // Paid section
        VBox pastPaymentsBox = new VBox();
        pastPaymentsBox.setAlignment(Pos.TOP_CENTER);
        pastPaymentsBox.setPadding(new Insets(20));
        pastPaymentsBox.setStyle("-fx-background-color: #003C45; -fx-background-radius: 15;");
        
        Label pastPaymentsLabel = new Label("Paid");
        pastPaymentsLabel.setFont(new Font("Arial", 16));
        pastPaymentsLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: white;");
        pastPaymentsBox.getChildren().add(pastPaymentsLabel);
        pastPaymentsBox.setPrefWidth(300);
        pastPaymentsBox.setMinHeight(400);

        // Side-by-side layout
        HBox detailsAndPayments = new HBox(20);
        detailsAndPayments.setAlignment(Pos.TOP_CENTER);
        detailsAndPayments.setPadding(new Insets(20));

        VBox leftSection = new VBox(20, nameAndEditBox, tableHeader);
        leftSection.setAlignment(Pos.TOP_CENTER);
        leftSection.setPadding(new Insets(20));
        
        detailsAndPayments.getChildren().addAll(leftSection, pastPaymentsBox);

        VBox mainLayout = new VBox(20, headerBar, detailsAndPayments);
        mainLayout.setAlignment(Pos.TOP_CENTER);
        mainLayout.setPadding(new Insets(20));

        scene = new Scene(mainLayout, 1000, 600);
    }

    public Scene getScene() {
        return scene;
    }

    // Create header labels for table
    private Label createHeaderLabel(String text) {
        Label label = new Label(text);
        label.setFont(new Font("Arial", 16));
        label.setStyle("-fx-text-fill: #094067; -fx-font-weight: bold;");
        label.setMaxWidth(Double.MAX_VALUE); // Stretchable width
        label.setAlignment(Pos.CENTER);
        return label;
    }

    // Wrap header labels in a VBox for spacing and alignment
    private VBox wrapHeaderCell(Label label) {
        VBox box = new VBox(label);
        box.setAlignment(Pos.CENTER);
        VBox.setVgrow(label, Priority.ALWAYS);
        box.setMinWidth(100); // Set minimum width for even columns
        return box;
    }
}