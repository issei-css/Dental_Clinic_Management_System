package dental.clinic.management.system;

import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.FileWriter;
import java.io.IOException;

public class Reports extends Application {

    private Stage window;
    private Scene scene;
    private boolean isSidebarVisible = false;
    private VBox sidebar;
    private TableView<Report> table;

    public Reports(Stage primaryStage) {
        this.window = primaryStage;
    }

    @Override
    public void start(Stage primaryStage) {
        this.window = primaryStage;
        createUI();
        window.setScene(scene);
        window.setTitle("Reports Dashboard");
        window.show();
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

        // Sidebar navigation items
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

        dashboardLabel.setOnMouseClicked(e -> {
            Homepage homepagePage = new Homepage();
            try{
                homepagePage.start(window);
            }catch (Exception ex){
                    ex.printStackTrace();
            }
        });

        patientsLabel.setOnMouseClicked(e -> {
            Patients patientsPage = new Patients(window);
            window.setScene(patientsPage.getScene());
        });

        dentistsLabel.setOnMouseClicked(e -> {
            Dentists dentistsPage = new Dentists(window);
            window.setScene(dentistsPage.getScene());
        });

        appointmentsLabel.setOnMouseClicked(e -> {
            Appointments appointmentsPage = new Appointments();
            try {
                appointmentsPage.start(window);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        billingsLabel.setOnMouseClicked(e -> {
            Billing billingPage = new Billing();
            try {
                billingPage.start(window);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        
        servicesLabel.setOnMouseClicked(e -> {
            Services servicesPage = new Services(window);
            window.setScene(servicesPage.getScene());
        });

        reportsLabel.setOnMouseClicked(e -> {
            Reports reportsPage = new Reports(window);
            try {
                reportsPage.start(window);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        treatmentLabel.setOnMouseClicked(e -> {
            TreatmentPlans treatmentsPage = new TreatmentPlans(window);
            window.setScene(treatmentsPage.getScene());
        });

        logoutLabel.setOnMouseClicked(e -> {
            Login loginPage = new Login();
            try {
                loginPage.start(window);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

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
        Label contentTitle = new Label("Reports Dashboard");
        contentTitle.setStyle("-fx-font-size: 24px; -fx-text-fill: #333333;");

        // Search and filter controls
        HBox controlsBox = new HBox(20);
        controlsBox.setAlignment(Pos.CENTER_LEFT);
        
        // Search field
        TextField searchField = new TextField();
        searchField.setPromptText("Search reports...");
        searchField.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 5; -fx-padding: 8;");
        searchField.setPrefWidth(300);
        
        Button searchBtn = new Button("Search");
        searchBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        searchBtn.setOnMouseEntered(e -> searchBtn.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        searchBtn.setOnMouseExited(e -> searchBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        
        // Date range picker
        Label dateRangeLabel = new Label("Date Range:");
        dateRangeLabel.setStyle("-fx-text-fill: #333333; -fx-font-weight: bold;");
        
        DatePicker startDatePicker = new DatePicker();
        startDatePicker.setPromptText("Start Date");
        
        Label toLabel = new Label("to");
        toLabel.setStyle("-fx-text-fill: #333333;");
        
        DatePicker endDatePicker = new DatePicker();
        endDatePicker.setPromptText("End Date");
        
        Button generateBtn = new Button("Generate Report");
        generateBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        generateBtn.setOnMouseEntered(e -> generateBtn.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        generateBtn.setOnMouseExited(e -> generateBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        
        HBox searchBox = new HBox(10, searchField, searchBtn);
        HBox dateRangeBox = new HBox(10, dateRangeLabel, startDatePicker, toLabel, endDatePicker, generateBtn);
        
        controlsBox.getChildren().addAll(searchBox, dateRangeBox);
        HBox.setHgrow(controlsBox, Priority.ALWAYS);

        // Report type selector
        ComboBox<String> reportTypeCombo = new ComboBox<>();
        reportTypeCombo.getItems().addAll(
            "Appointments Report",
            "Financial Report",
            "Patient Statistics",
            "Treatment Reports",
            "Inventory Reports"
        );
        reportTypeCombo.setPromptText("Select Report Type");
        reportTypeCombo.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 5;");

        // Setup table for displaying reports
        setupReportTable();

        // Report summary cards
        VBox salesCard = createReportCard("Total Revenue", "PHP 500,000", "#84C1F0");
        VBox appointmentsCard = createReportCard("Appointments", "120", "#0D5481");
        VBox patientsCard = createReportCard("New Patients", "25", "#84C1F0");
        VBox treatmentsCard = createReportCard("Treatments", "85", "#0D5481");

        HBox summaryCards = new HBox(20, salesCard, appointmentsCard, patientsCard, treatmentsCard);
        summaryCards.setAlignment(Pos.CENTER);

        // Add components to content
        VBox contentBox = new VBox(20, contentTitle, reportTypeCombo, controlsBox, summaryCards, table);
        mainContent.getChildren().add(contentBox);
        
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

    private void setupReportTable() {
        table = new TableView<>();
        table.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 0);");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Enhanced header styling with gradient background
        String headerStyle = "-fx-background-color: linear-gradient(to bottom, #3a5a8a, #2a4a7a); "
                + "-fx-text-fill: white; "
                + "-fx-font-size: 14px; "
                + "-fx-font-weight: bold; "
                + "-fx-alignment: CENTER; "
                + "-fx-border-color: transparent transparent #1e3a5f transparent;";

        // Cell styling
        String cellStyle = "-fx-border-color: transparent transparent #e2e8f0 transparent; -fx-padding: 12 8;";
        String centerCellStyle = cellStyle + " -fx-alignment: CENTER;";

        // Force style application
        table.setStyle("-fx-table-header-border-color: transparent;");
        Platform.runLater(() -> {
            table.lookupAll(".column-header").forEach(node -> 
                node.setStyle(headerStyle)
            );
        });

        // Columns for report data
        TableColumn<Report, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        dateCol.setStyle(headerStyle);
        dateCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(centerCellStyle);
            }
        });

        TableColumn<Report, String> typeCol = new TableColumn<>("Report Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeCol.setStyle(headerStyle);
        typeCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(cellStyle);
            }
        });

        TableColumn<Report, String> detailsCol = new TableColumn<>("Details");
        detailsCol.setCellValueFactory(new PropertyValueFactory<>("details"));
        detailsCol.setStyle(headerStyle);
        detailsCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(cellStyle);
            }
        });

        TableColumn<Report, String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        amountCol.setStyle(headerStyle);
        amountCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(centerCellStyle);
            }
        });

        TableColumn<Report, Void> actionCol = new TableColumn<>("Actions");
        actionCol.setStyle(headerStyle);
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button viewBtn = new Button("View");
            private final Button exportBtn = new Button("Export");
            private final HBox pane = new HBox(5, viewBtn, exportBtn);
            
            {
                pane.setAlignment(Pos.CENTER);
                
                viewBtn.setStyle("-fx-background-color: #1e3a5f, linear-gradient(#2a4a7a, #1e3a5f); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;");
                viewBtn.setOnMouseEntered(e -> viewBtn.setStyle("-fx-background-color: #2a4a7a, linear-gradient(#3a5a8a, #2a4a7a); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));
                viewBtn.setOnMouseExited(e -> viewBtn.setStyle("-fx-background-color: #1e3a5f, linear-gradient(#2a4a7a, #1e3a5f); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));
                
                exportBtn.setStyle("-fx-background-color: #1e3a5f, linear-gradient(#2a4a7a, #1e3a5f); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;");
                exportBtn.setOnMouseEntered(e -> exportBtn.setStyle("-fx-background-color: #2a4a7a, linear-gradient(#3a5a8a, #2a4a7a); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));
                exportBtn.setOnMouseExited(e -> exportBtn.setStyle("-fx-background-color: #1e3a5f, linear-gradient(#2a4a7a, #1e3a5f); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));
                
                // Add functionality to view button
                viewBtn.setOnAction(event -> {
                    Report report = getTableView().getItems().get(getIndex());
                    viewReportDetails(report);
                });
                
                // Add functionality to export button
                exportBtn.setOnAction(event -> {
                    Report report = getTableView().getItems().get(getIndex());
                    exportReportToCSV(report);
                });
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(centerCellStyle);
                setGraphic(empty ? null : pane);
            }
        });

        table.getColumns().addAll(dateCol, typeCol, detailsCol, amountCol, actionCol);

        // Sample report data
        ObservableList<Report> reports = FXCollections.observableArrayList(
            new Report("2023-05-15", "Financial", "Daily Revenue", "PHP 25,000"),
            new Report("2023-05-15", "Appointments", "Completed Appointments", "15"),
            new Report("2023-05-14", "Financial", "Daily Revenue", "PHP 18,500"),
            new Report("2023-05-14", "Patients", "New Patients Registered", "3"),
            new Report("2023-05-13", "Financial", "Daily Revenue", "PHP 22,300"),
            new Report("2023-05-13", "Inventory", "Supplies Used", "15 items")
        );
        table.setItems(reports);
    }

    private void viewReportDetails(Report report) {
        // Create a dialog to show report details
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Report Details");
        dialog.setHeaderText("Detailed View of Report");

        // Set the button types
        dialog.getDialogPane().getButtonTypes().add(ButtonType.OK);

        // Create content for the dialog
        VBox content = new VBox(10);
        content.setPadding(new Insets(20));
        
        Label dateLabel = new Label("Date: " + report.getDate());
        Label typeLabel = new Label("Type: " + report.getType());
        Label detailsLabel = new Label("Details: " + report.getDetails());
        Label amountLabel = new Label("Amount: " + report.getAmount());
        
        // Style the labels
        String labelStyle = "-fx-font-size: 14px; -fx-text-fill: #333333;";
        dateLabel.setStyle(labelStyle);
        typeLabel.setStyle(labelStyle);
        detailsLabel.setStyle(labelStyle);
        amountLabel.setStyle(labelStyle);
        
        content.getChildren().addAll(dateLabel, typeLabel, detailsLabel, amountLabel);
        
        // Add chart or additional visualization based on report type
        if (report.getType().equals("Financial")) {
            // Add a simple bar chart or other visualization
            Label chartLabel = new Label("[Financial Chart Visualization]");
            chartLabel.setStyle("-fx-font-style: italic; -fx-text-fill: #666666;");
            content.getChildren().add(chartLabel);
        } else if (report.getType().equals("Appointments")) {
            // Add appointment statistics
            Label statsLabel = new Label("[Appointment Statistics]");
            statsLabel.setStyle("-fx-font-style: italic; -fx-text-fill: #666666;");
            content.getChildren().add(statsLabel);
        }
        
        dialog.getDialogPane().setContent(content);
        dialog.showAndWait();
    }

    private void exportReportToCSV(Report report) {
        // Create a file chooser
        javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
        fileChooser.setTitle("Export Report");
        fileChooser.setInitialFileName("report_" + report.getDate() + ".csv");
        fileChooser.getExtensionFilters().add(
            new javafx.stage.FileChooser.ExtensionFilter("CSV Files", "*.csv")
        );
        
        // Show save dialog
        java.io.File file = fileChooser.showSaveDialog(window);
        
        if (file != null) {
            try (FileWriter writer = new FileWriter(file)) {
                // Write CSV header
                writer.write("Date,Type,Details,Amount\n");
                
                // Write report data
                writer.write(String.format("\"%s\",\"%s\",\"%s\",\"%s\"",
                    report.getDate(),
                    report.getType(),
                    report.getDetails(),
                    report.getAmount()
                ));
                
                // Show success message
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Export Successful");
                alert.setHeaderText(null);
                alert.setContentText("Report exported successfully to:\n" + file.getAbsolutePath());
                alert.showAndWait();
                
            } catch (IOException e) {
                // Show error message
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Export Error");
                alert.setHeaderText(null);
                alert.setContentText("Failed to export report: " + e.getMessage());
                alert.showAndWait();
            }
        }
    }

    private VBox createReportCard(String title, String content, String color) {
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titleLabel.setTextFill(Color.WHITE);
        titleLabel.setStyle("-fx-background-color: derive(" + color + ", -30%); -fx-padding: 10;");
        titleLabel.setMaxWidth(Double.MAX_VALUE);
        titleLabel.setAlignment(Pos.CENTER);

        Label contentLabel = new Label(content);
        contentLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        contentLabel.setTextFill(Color.web("#1C1C1C"));
        VBox.setMargin(contentLabel, new Insets(20, 0, 0, 0));
        contentLabel.setAlignment(Pos.CENTER);

        VBox box = new VBox(titleLabel, contentLabel);
        box.setStyle("-fx-background-color: " + color + "; -fx-padding: 10; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 0);");
        box.setPrefSize(180, 120);
        return box;
    }

    private void toggleSidebar() {
        TranslateTransition transition = new TranslateTransition(Duration.millis(250), sidebar);
        transition.setToX(isSidebarVisible ? -300 : 0);
        transition.play();
        isSidebarVisible = !isSidebarVisible;
    }

    public static class Report {
        private final String date;
        private final String type;
        private final String details;
        private final String amount;

        public Report(String date, String type, String details, String amount) {
            this.date = date;
            this.type = type;
            this.details = details;
            this.amount = amount;
        }

        public String getDate() { return date; }
        public String getType() { return type; }
        public String getDetails() { return details; }
        public String getAmount() { return amount; }
    }

    public static void main(String[] args) {
        launch(args);
    }
}