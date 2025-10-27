package dental.clinic.management.system;

import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class AddPatient {
    private Stage window;
    private Scene scene;
    private boolean isSidebarVisible = false;
    private VBox sidebar;

    public AddPatient(Stage primaryStage) {
        this.window = primaryStage;
        createUI();
    }

    private void createUI() {
        // Main container with the same color scheme as homepage
        BorderPane mainContainer = new BorderPane();
        mainContainer.setStyle("-fx-background-color: #b8d2de;");

        // ==================== SIDEBAR ====================
        sidebar = new VBox(20);
        sidebar.setStyle("-fx-background-color: #2a4a7a; -fx-padding: 20; -fx-background-radius: 10;");
        sidebar.setPrefWidth(250);
        sidebar.setTranslateX(-300); // hide at start

        // Profile section
        Label nameLabel = new Label("Welcome, Admin!");
        nameLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-padding: 10 0 0 0;");

        // Sidebar navigation items (same as Patients.java)
        Label dashboardLabel = new Label("Dashboard");
        Label patientsLabel = new Label("Patients");
        Label dentistsLabel = new Label("Dentists");
        Label appointmentsLabel = new Label("Appointments");
        Label servicesLabel = new Label("Services");
        Label treatmentLabel = new Label("Treatment Plans");
        Label billingsLabel = new Label("Billing");
        Label reportsLabel = new Label("Reports");
        Label logoutLabel = new Label("Log Out");

        VBox navItems = new VBox(10);
        navItems.setAlignment(Pos.CENTER_LEFT);
        navItems.getChildren().addAll(
                dashboardLabel, patientsLabel, dentistsLabel, 
                appointmentsLabel, servicesLabel, treatmentLabel,
                billingsLabel, reportsLabel, logoutLabel
        );

        // Style for navigation items
        navItems.getChildren().forEach(node -> {
            Label label = (Label) node;
            label.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 8 0 8 15;");
            label.setMaxWidth(Double.MAX_VALUE);
            label.setOnMouseEntered(e -> label.setStyle("-fx-text-fill: #c7f2e8; -fx-font-size: 14px; -fx-padding: 8 0 8 15;"));
            label.setOnMouseExited(e -> label.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 8 0 8 15;"));
        });

        // Add navigation actions (same as Patients.java)
        dashboardLabel.setOnMouseClicked(e -> {
            Homepage homepagePage = new Homepage();
            try {
                homepagePage.start(window);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        patientsLabel.setOnMouseClicked(e -> {
            Patients patientsPage = new Patients(window);
            window.setScene(patientsPage.getScene());
        });

        // Add other navigation actions here...

        sidebar.getChildren().addAll(nameLabel, navItems);

        // ==================== TOP BAR ====================
        HBox topBar = new HBox();
        topBar.setStyle("-fx-background-color: #1e3a5f; -fx-padding: 15;");
        topBar.setAlignment(Pos.CENTER_LEFT);

        // Hamburger menu
        Label hamburger = new Label("☰");
        hamburger.setStyle("-fx-font-size: 26px; -fx-text-fill: white; -fx-cursor: hand;");
        hamburger.setOnMouseClicked(e -> toggleSidebar());
        
        // Logo and title
        ImageView logoIcon = new ImageView(new Image("file:src/dental/clinic/management/system/ClinicLogo.png"));
        logoIcon.setFitHeight(30);
        logoIcon.setFitWidth(30);
        
        Label clinicTitle = new Label("ToothHaven Dental Clinic");
        clinicTitle.setFont(Font.font("Poppins", FontWeight.BOLD, 24));
        clinicTitle.setStyle("-fx-text-fill: white;");

        HBox logoTitle = new HBox(10, logoIcon, clinicTitle);
        logoTitle.setAlignment(Pos.CENTER_LEFT);
        
        // Spacer and logout button
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: white;");
        
        topBar.getChildren().addAll(hamburger, logoTitle, spacer, logoutBtn);
        HBox.setMargin(clinicTitle, new Insets(0, 0, 0, 20));

        // ==================== MAIN CONTENT ====================
        VBox mainContent = new VBox(20);
        mainContent.setPadding(new Insets(20));
        mainContent.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 10;");

        // Title
        Label contentTitle = new Label("Add New Patient");
        contentTitle.setStyle("-fx-font-size: 24px; -fx-text-fill: #333333;");

        // Form fields
        GridPane form = new GridPane();
        form.setVgap(15);
        form.setHgap(15);
        form.setPadding(new Insets(20));

        // Add form fields
        form.add(new Label("Patient ID:"), 0, 0);
        TextField idField = new TextField();
        form.add(idField, 1, 0);

        form.add(new Label("Full Name:"), 0, 1);
        TextField nameField = new TextField();
        form.add(nameField, 1, 1);

        form.add(new Label("Gender:"), 0, 2);
        ComboBox<String> genderCombo = new ComboBox<>();
        genderCombo.getItems().addAll("Male", "Female", "Other");
        form.add(genderCombo, 1, 2);

        form.add(new Label("Birth Date:"), 0, 3);
        DatePicker birthDatePicker = new DatePicker();
        form.add(birthDatePicker, 1, 3);

        form.add(new Label("Contact Number:"), 0, 4);
        TextField contactField = new TextField();
        form.add(contactField, 1, 4);

        form.add(new Label("Address:"), 0, 5);
        TextField addressField = new TextField();
        form.add(addressField, 1, 5);

        // Buttons
        HBox buttons = new HBox(15);
        buttons.setAlignment(Pos.CENTER_RIGHT);
        
        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        cancelBtn.setOnAction(e -> {
            Patients patientsPage = new Patients(window);
            window.setScene(patientsPage.getScene());
        });
        
        Button saveBtn = new Button("Save");
        saveBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        saveBtn.setOnAction(e -> {
            // Save logic here
            // After saving, return to patients list
            Patients patientsPage = new Patients(window);
            window.setScene(patientsPage.getScene());
        });
        
        buttons.getChildren().addAll(cancelBtn, saveBtn);
        
        mainContent.getChildren().addAll(contentTitle, form, buttons);
        
        // Set layout
        mainContainer.setTop(topBar);
        mainContainer.setCenter(mainContent);
        BorderPane.setMargin(mainContent, new Insets(20));
        
        // ==================== ROOT LAYOUT ====================
        AnchorPane root = new AnchorPane();
        root.getChildren().addAll(mainContainer, sidebar);

        // Position sidebar and main content
        AnchorPane.setTopAnchor(sidebar, 0.0);
        AnchorPane.setBottomAnchor(sidebar, 0.0);
        AnchorPane.setLeftAnchor(sidebar, 0.0);

        AnchorPane.setTopAnchor(mainContainer, 0.0);
        AnchorPane.setBottomAnchor(mainContainer, 0.0);
        AnchorPane.setLeftAnchor(mainContainer, 0.0);
        AnchorPane.setRightAnchor(mainContainer, 0.0);

        // Click outside sidebar to close
        root.addEventHandler(MouseEvent.MOUSE_PRESSED, e -> {
            if (isSidebarVisible && !sidebar.getBoundsInParent().contains(e.getX(), e.getY())) {
                toggleSidebar();
            }
        });

        scene = new Scene(root, 1200, 800);
    }

    private void toggleSidebar() {
        TranslateTransition transition = new TranslateTransition(Duration.millis(250), sidebar);
        transition.setToX(isSidebarVisible ? -300 : 0);
        transition.play();
        isSidebarVisible = !isSidebarVisible;
    }

    public Scene getScene() {
        return scene;
    }
}