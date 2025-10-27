package dental.clinic.management.system;

import javafx.animation.TranslateTransition;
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
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class TreatmentPlans {

    private Stage window;
    private Scene scene;
    private TableView<Treatment> table;
    private boolean isSidebarVisible = false;
    private VBox sidebar;

    public TreatmentPlans(Stage primaryStage) {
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
            label.setOnMouseEntered(e -> {
                if (!label.equals(treatmentLabel)) {
                    label.setStyle("-fx-text-fill: #c7f2e8; -fx-font-size: 14px; -fx-padding: 8 0 8 15;");
                }
            });
            label.setOnMouseExited(e -> {
                if (!label.equals(treatmentLabel)) {
                    label.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 8 0 8 15;");
                }
            });
        });

        // Highlight current page
        treatmentLabel.setStyle("-fx-text-fill: #c7f2e8; -fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 8 0 8 15;");
       
      
            dashboardLabel.setOnMouseClicked(e -> {
            Homepage homepagePage = new Homepage();
            try{
                homepagePage.start(window);
            }catch (Exception ex){
                    ex.printStackTrace();
            }
            });

            patientsLabel.setOnMouseClicked(e -> {
            // Redirect to Patients page
                Patients patientsPage = new Patients(window);  // Assuming you have a Patients class
                window.setScene(patientsPage.getScene());
            });

            dentistsLabel.setOnMouseClicked(e -> {
                Dentists dentistsPage = new Dentists(window);  // Navigate to Dentists page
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
        // Add functionality for logout (e.g., go back to login page)
        Login loginPage = new Login();  // Assuming you have a Login page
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
        Label contentTitle = new Label("Treatment Plan Management");
        contentTitle.setStyle("-fx-font-size: 24px; -fx-text-fill: #333333;");

        // Search and action buttons container
        HBox searchActionBox = new HBox();
        searchActionBox.setAlignment(Pos.CENTER_LEFT);
        
        // Search components (left-aligned)
        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        
        TextField searchField = new TextField();
        searchField.setPromptText("Search treatments...");
        searchField.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 5; -fx-padding: 8;");
        searchField.setPrefWidth(300);
        
        Button searchBtn = new Button("Search");
        searchBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        searchBtn.setOnMouseEntered(e -> searchBtn.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        searchBtn.setOnMouseExited(e -> searchBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        
        searchBox.getChildren().addAll(searchField, searchBtn);
        
        // Action buttons (right-aligned)
        HBox actionBox = new HBox(10);
        actionBox.setAlignment(Pos.CENTER_RIGHT);
        HBox.setHgrow(actionBox, Priority.ALWAYS);
        
        Button filterBtn = new Button("Filter");
        filterBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        filterBtn.setOnMouseEntered(e -> filterBtn.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        filterBtn.setOnMouseExited(e -> filterBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        
        Button addTreatmentBtn = new Button("+ Add Treatment");
        addTreatmentBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        addTreatmentBtn.setOnMouseEntered(e -> addTreatmentBtn.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        addTreatmentBtn.setOnMouseExited(e -> addTreatmentBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        
        actionBox.getChildren().addAll(filterBtn, addTreatmentBtn);
        
        // Add components to search-action box
        searchActionBox.getChildren().addAll(searchBox, actionBox);

        // Table setup
        setupTable();
        
        // Add components to content
        mainContent.getChildren().addAll(contentTitle, searchActionBox, table);
        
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

    private void setupTable() {
        table = new TableView<>();
        table.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 0);");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        // Enhanced header styling with gradient background
        String headerStyle = "-fx-background-color: linear-gradient(to bottom, white, white); "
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
                node.setStyle("-fx-background-color: linear-gradient(to bottom, #3a5a8a, #2a4a7a); "
                    + "-fx-text-fill: white; "
                    + "-fx-border-color: transparent transparent #1e3a5f transparent;")
            );
        });
        
        // Columns with improved styling
        TableColumn<Treatment, String> idCol = new TableColumn<>("TREATMENT ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setStyle(headerStyle);
        idCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(centerCellStyle);
            }
        });
        
        TableColumn<Treatment, String> patientCol = new TableColumn<>("PATIENT");
        patientCol.setCellValueFactory(new PropertyValueFactory<>("patient"));
        patientCol.setStyle(headerStyle);
        patientCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(cellStyle);
            }
        });
        
        TableColumn<Treatment, String> dentistCol = new TableColumn<>("DENTIST");
        dentistCol.setCellValueFactory(new PropertyValueFactory<>("dentist"));
        dentistCol.setStyle(headerStyle);
        dentistCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(cellStyle);
            }
        });
        
        TableColumn<Treatment, String> procedureCol = new TableColumn<>("PROCEDURE");
        procedureCol.setCellValueFactory(new PropertyValueFactory<>("procedure"));
        procedureCol.setStyle(headerStyle);
        procedureCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(cellStyle);
            }
        });
        
        TableColumn<Treatment, String> statusCol = new TableColumn<>("STATUS");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setStyle(headerStyle);
        statusCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                if (!empty && item != null) {
                    if (item.equals("Completed")) {
                        setStyle("-fx-text-fill: #10b981; " + centerCellStyle);
                    } else if (item.equals("In Progress")) {
                        setStyle("-fx-text-fill: #f59e0b; " + centerCellStyle);
                    } else {
                        setStyle("-fx-text-fill: #ef4444; " + centerCellStyle);
                    }
                } else {
                    setStyle(centerCellStyle);
                }
            }
        });
        
        TableColumn<Treatment, String> dateCol = new TableColumn<>("DATE");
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
        
        TableColumn<Treatment, Void> actionCol = new TableColumn<>("ACTIONS");
        actionCol.setStyle(headerStyle);
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button editBtn = new Button("Edit");
            private final Button deleteBtn = new Button("Delete");
            private final HBox pane = new HBox(5, editBtn, deleteBtn);
            
            {
                pane.setAlignment(Pos.CENTER);
                
                editBtn.setStyle("-fx-background-color: #1e3a5f, linear-gradient(#2a4a7a, #1e3a5f); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;");
                editBtn.setOnMouseEntered(e -> editBtn.setStyle("-fx-background-color: #2a4a7a, linear-gradient(#3a5a8a, #2a4a7a); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));
                editBtn.setOnMouseExited(e -> editBtn.setStyle("-fx-background-color: #1e3a5f, linear-gradient(#2a4a7a, #1e3a5f); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));
                                
                deleteBtn.setStyle("-fx-background-color: #ef4444, linear-gradient(#f87171, #ef4444); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;");
                deleteBtn.setOnMouseEntered(e -> deleteBtn.setStyle("-fx-background-color: #dc2626, linear-gradient(#ef4444, #dc2626); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));
                deleteBtn.setOnMouseExited(e -> deleteBtn.setStyle("-fx-background-color: #ef4444, linear-gradient(#f87171, #ef4444); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));

                // Add action handlers for the buttons
                editBtn.setOnAction(e -> {
                    Treatment treatment = getTableView().getItems().get(getIndex());
                    showAlert("View Treatment", "Viewing treatment: " + treatment.getId());
                });


                deleteBtn.setOnAction(e -> {
                    Treatment treatment = getTableView().getItems().get(getIndex());
                    boolean confirm = showConfirmation("Delete Treatment", 
                            "Are you sure you want to delete treatment " + treatment.getId() + "?");
                    if (confirm) {
                        table.getItems().remove(treatment);
                        showAlert("Success", "Treatment deleted successfully!");
                    }
                });
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(centerCellStyle);
                setGraphic(empty ? null : pane);
            }
        });
        
        table.getColumns().addAll(idCol, patientCol, dentistCol, procedureCol, statusCol, dateCol, actionCol);
        
        // Alternate row coloring
        table.setRowFactory(tv -> new TableRow<Treatment>() {
            @Override
            protected void updateItem(Treatment item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setStyle("-fx-background-color: transparent;");
                } else {
                    if (getIndex() % 2 == 0) {
                        setStyle("-fx-background-color: white;");
                    } else {
                        setStyle("-fx-background-color: #f8fafc;");
                    }
                }
            }
        });
        
        // Sample data
        ObservableList<Treatment> treatments = FXCollections.observableArrayList(
            new Treatment("T001", "John Marcel", "Dr. Smith", "Root Canal", "Completed", "05/10/2023"),
            new Treatment("T002", "Jansen Sipagan", "Dr. Johnson", "Tooth Extraction", "In Progress", "05/15/2023"),
            new Treatment("T003", "Dana De Clarin", "Dr. Davis", "Dental Implant", "Pending", "05/20/2023"),
            new Treatment("T004", "Tifann", "Dr. Brown", "Teeth Whitening", "Completed", "05/25/2023")
        );
        table.setItems(treatments);
    }

    private void toggleSidebar() {
        TranslateTransition transition = new TranslateTransition(Duration.millis(250), sidebar);
        transition.setToX(isSidebarVisible ? -300 : 0);
        transition.play();
        isSidebarVisible = !isSidebarVisible;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private boolean showConfirmation(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        return alert.showAndWait().get() == ButtonType.OK;
    }

    public Scene getScene() {
        return scene;
    }

    public static class Treatment {
        private final String id;
        private final String patient;
        private final String dentist;
        private final String procedure;
        private final String status;
        private final String date;

        public Treatment(String id, String patient, String dentist, String procedure, String status, String date) {
            this.id = id;
            this.patient = patient;
            this.dentist = dentist;
            this.procedure = procedure;
            this.status = status;
            this.date = date;
        }

        public String getId() { return id; }
        public String getPatient() { return patient; }
        public String getDentist() { return dentist; }
        public String getProcedure() { return procedure; }
        public String getStatus() { return status; }
        public String getDate() { return date; }
    }
}