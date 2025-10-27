package dental.clinic.management.system;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ServicesDetails {

    private Scene scene;

    public ServicesDetails(Stage stage, Services.Service service) {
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

        // Spacer and back to services button
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button backToServicesButton = new Button("Back to Services");
        backToServicesButton.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-color: white; -fx-border-radius: 5; -fx-padding: 5 10;");
        backToServicesButton.setOnMouseEntered(e -> backToServicesButton.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-text-fill: white; -fx-font-size: 14px; -fx-border-color: white; -fx-border-radius: 5; -fx-padding: 5 10;"));
        backToServicesButton.setOnMouseExited(e -> backToServicesButton.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-color: white; -fx-border-radius: 5; -fx-padding: 5 10;"));
        backToServicesButton.setOnAction(e -> {
            Services servicesList = new Services(stage);
            stage.setScene(servicesList.getScene());
        });

        topBar.getChildren().addAll(logoTitle, spacer, backToServicesButton);
        HBox.setMargin(clinicTitle, new Insets(0, 0, 0, 20));

        // ==================== MAIN CONTENT ====================
        HBox contentContainer = new HBox(20);
        contentContainer.setPadding(new Insets(20));
        contentContainer.setAlignment(Pos.CENTER); // Center the content horizontally

        // White container for service info
        VBox mainContent = new VBox(20);
        mainContent.setPadding(new Insets(20));
        mainContent.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 10;");
        mainContent.setAlignment(Pos.TOP_CENTER); // Center content vertically

        // Service header section
        HBox serviceHeader = new HBox(20);
        serviceHeader.setAlignment(Pos.CENTER_LEFT);

        // Service icon placeholder
        StackPane iconPlaceholder = new StackPane();
        iconPlaceholder.setStyle("-fx-background-color: #2a4a7a; -fx-background-radius: 50;");
        iconPlaceholder.setMinSize(100, 100);
        iconPlaceholder.setMaxSize(100, 100);

        Label serviceInitial = new Label(service.getName().substring(0, 1));
        serviceInitial.setStyle("-fx-text-fill: white; -fx-font-size: 36px; -fx-font-weight: bold;");
        iconPlaceholder.getChildren().add(serviceInitial);

        // Service name section
        VBox nameBox = new VBox(5);
        Label serviceName = new Label(service.getName());
        serviceName.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #1e3a5f;");

        Label serviceCategory = new Label(service.getCategory() + " Service");
        serviceCategory.setStyle("-fx-text-fill: #666; -fx-font-size: 14px;");

        nameBox.getChildren().addAll(serviceName, serviceCategory);

        // Spacer to push name to the left
        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        serviceHeader.getChildren().addAll(iconPlaceholder, nameBox, headerSpacer);

        // Service details section
        GridPane detailsGrid = new GridPane();
        detailsGrid.setHgap(20);
        detailsGrid.setVgap(15);
        detailsGrid.setPadding(new Insets(20));
        detailsGrid.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        addDetailRow(detailsGrid, 0, "Service ID:", service.getId());
        addDetailRow(detailsGrid, 1, "Category:", service.getCategory());
        addDetailRow(detailsGrid, 2, "Price:", service.getPrice());
        addDetailRow(detailsGrid, 3, "Duration:", service.getDuration());
        addDetailRow(detailsGrid, 4, "Description:", "Professional " + service.getName().toLowerCase() + " service"); // Example data
        addDetailRow(detailsGrid, 5, "Requirements:", "No special requirements needed"); // Example data

        // Add components to main content
        mainContent.getChildren().addAll(serviceHeader, detailsGrid);

        // Set layout
        contentContainer.getChildren().add(mainContent);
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

    public Scene getScene() {
        return scene;
    }
}