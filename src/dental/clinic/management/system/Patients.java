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

public class Patients {

    private Stage window;
    private Scene scene;
    private TableView<Patient> table;
    private boolean isSidebarVisible = false;
    private VBox sidebar;

    public Patients(Stage primaryStage) {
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

       // In the createUI() method, replace the navItems section with this:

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
        Label contentTitle = new Label("Patient Management");
        contentTitle.setStyle("-fx-font-size: 24px; -fx-text-fill: #333333;");

        // Search and action buttons container
        HBox searchActionBox = new HBox();
        searchActionBox.setAlignment(Pos.CENTER_LEFT);
        
        // Search components (left-aligned)
        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        
        TextField searchField = new TextField();
        searchField.setPromptText("Search patients...");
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
        
        Button addPatientBtn = new Button("+ Add Patient");
        addPatientBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        addPatientBtn.setOnMouseEntered(e -> addPatientBtn.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        addPatientBtn.setOnMouseExited(e -> addPatientBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        
        addPatientBtn.setOnAction(e -> {
    AddPatient addPatientScreen = new AddPatient(window);
    window.setScene(addPatientScreen.getScene());
});
        
        actionBox.getChildren().addAll(filterBtn, addPatientBtn);
        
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
        TableColumn<Patient, String> idCol = new TableColumn<>("PATIENT ID");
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
        
        TableColumn<Patient, String> nameCol = new TableColumn<>("NAME");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setStyle(headerStyle);
        nameCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(cellStyle);
            }
        });
        
        TableColumn<Patient, String> genderCol = new TableColumn<>("GENDER");
        genderCol.setCellValueFactory(new PropertyValueFactory<>("gender"));
        genderCol.setStyle(headerStyle);
        genderCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(centerCellStyle);
            }
        });
        
        TableColumn<Patient, String> birthDateCol = new TableColumn<>("BIRTH DATE");
        birthDateCol.setCellValueFactory(new PropertyValueFactory<>("birthDate"));
        birthDateCol.setStyle(headerStyle);
        birthDateCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(centerCellStyle);
            }
        });
        
        TableColumn<Patient, String> contactCol = new TableColumn<>("CONTACT");
        contactCol.setCellValueFactory(new PropertyValueFactory<>("contact"));
        contactCol.setStyle(headerStyle);
        contactCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(cellStyle);
            }
        });
        
        TableColumn<Patient, Void> actionCol = new TableColumn<>("ACTIONS");
        actionCol.setStyle(headerStyle);
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button viewBtn = new Button("View");
            private final Button deleteBtn = new Button("Delete");
            private final HBox pane = new HBox(5, viewBtn,  deleteBtn);
            
            {
                pane.setAlignment(Pos.CENTER);
                
                viewBtn.setStyle("-fx-background-color: #1e3a5f, linear-gradient(#2a4a7a, #1e3a5f); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;");
                viewBtn.setOnMouseEntered(e -> viewBtn.setStyle("-fx-background-color: #2a4a7a, linear-gradient(#3a5a8a, #2a4a7a); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));
                viewBtn.setOnMouseExited(e -> viewBtn.setStyle("-fx-background-color: #1e3a5f, linear-gradient(#2a4a7a, #1e3a5f); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));
                
                deleteBtn.setStyle("-fx-background-color: #ef4444, linear-gradient(#f87171, #ef4444); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;");
                deleteBtn.setOnMouseEntered(e -> deleteBtn.setStyle("-fx-background-color: #dc2626, linear-gradient(#ef4444, #dc2626); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));
                deleteBtn.setOnMouseExited(e -> deleteBtn.setStyle("-fx-background-color: #ef4444, linear-gradient(#f87171, #ef4444); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));

                viewBtn.setOnAction(e -> {
                    Patient patient = getTableView().getItems().get(getIndex());
                    PatientProfile profileScreen = new PatientProfile(window, patient);
                    window.setScene(profileScreen.getScene());
                });
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(centerCellStyle);
                setGraphic(empty ? null : pane);
            }
        });
        
        table.getColumns().addAll(idCol, nameCol, genderCol, birthDateCol, contactCol, actionCol);
        
        // Alternate row coloring
        table.setRowFactory(tv -> new TableRow<Patient>() {
            @Override
            protected void updateItem(Patient item, boolean empty) {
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
        ObservableList<Patient> patients = FXCollections.observableArrayList(
            new Patient("12345", "John Marcel", "Male", "01/15/1985", "555-1234"),
            new Patient("67890", "Jansen Sipagan", "Male", "05/22/1990", "555-5678"),
            new Patient("54321", "Dana De Clarin", "Female", "11/03/1978", "555-9012"),
            new Patient("54322", "Tifann", "Female", "07/19/1995", "555-3456")
        );
        table.setItems(patients);
    }

    private void toggleSidebar() {
        TranslateTransition transition = new TranslateTransition(Duration.millis(250), sidebar);
        transition.setToX(isSidebarVisible ? -300 : 0);
        transition.play();
        isSidebarVisible = !isSidebarVisible;
    }

    private void goToHomepage() {
        Homepage homepagePage = new Homepage();
        homepagePage.start(window);
    }

    private void goToMyAccount() {
        MyAccount myAccountPage = new MyAccount();
        try {
            myAccountPage.start(new Stage());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public Scene getScene() {
        return scene;
    }

    public static class Patient {
        private final String id;
        private final String name;
        private final String gender;
        private final String birthDate;
        private final String contact;

        public Patient(String id, String name, String gender, String birthDate, String contact) {
            this.id = id;
            this.name = name;
            this.gender = gender;
            this.birthDate = birthDate;
            this.contact = contact;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public String getGender() { return gender; }
        public String getBirthDate() { return birthDate; }
        public String getContact() { return contact; }
    }
}