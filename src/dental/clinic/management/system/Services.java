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

public class Services {

    private Stage window;
    private Scene scene;
    private TableView<Service> table;
    private boolean isSidebarVisible = false;
    private VBox sidebar;

    public Services(Stage primaryStage) {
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
                if (!label.equals(servicesLabel)) {
                    label.setStyle("-fx-text-fill: #c7f2e8; -fx-font-size: 14px; -fx-padding: 8 0 8 15;");
                }
            });
            label.setOnMouseExited(e -> {
                if (!label.equals(servicesLabel)) {
                    label.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 8 0 8 15;");
                }
            });
        });

        // Highlight current page
        servicesLabel.setStyle("-fx-text-fill: #c7f2e8; -fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 8 0 8 15;");
       
        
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
        Label contentTitle = new Label("Dental Services");
        contentTitle.setStyle("-fx-font-size: 24px; -fx-text-fill: #333333;");

        // Search and action buttons container
        HBox searchActionBox = new HBox();
        searchActionBox.setAlignment(Pos.CENTER_LEFT);
        
        // Search components (left-aligned)
        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        
        TextField searchField = new TextField();
        searchField.setPromptText("Search services...");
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
        
        Button addServiceBtn = new Button("+ Add Service");
        addServiceBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        addServiceBtn.setOnMouseEntered(e -> addServiceBtn.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        addServiceBtn.setOnMouseExited(e -> addServiceBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        
        actionBox.getChildren().addAll(filterBtn, addServiceBtn);
        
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
        
        // Columns for services
        TableColumn<Service, String> idCol = new TableColumn<>("SERVICE ID");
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
        
        TableColumn<Service, String> nameCol = new TableColumn<>("SERVICE NAME");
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
        
        TableColumn<Service, String> categoryCol = new TableColumn<>("CATEGORY");
        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        categoryCol.setStyle(headerStyle);
        categoryCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(cellStyle);
            }
        });
        
        TableColumn<Service, String> priceCol = new TableColumn<>("PRICE");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceCol.setStyle(headerStyle);
        priceCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(centerCellStyle);
            }
        });
        
        TableColumn<Service, String> durationCol = new TableColumn<>("DURATION");
        durationCol.setCellValueFactory(new PropertyValueFactory<>("duration"));
        durationCol.setStyle(headerStyle);
        durationCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setStyle(centerCellStyle);
            }
        });
        
        TableColumn<Service, Void> actionCol = new TableColumn<>("ACTIONS");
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
               
                editBtn.setOnAction(e -> {
                    Service service = getTableView().getItems().get(getIndex());
                    ServicesDetails serviceDetails = new ServicesDetails(window, service);
                    window.setScene(serviceDetails.getScene());
                });
                deleteBtn.setStyle("-fx-background-color: #ef4444, linear-gradient(#f87171, #ef4444); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;");
                deleteBtn.setOnMouseEntered(e -> deleteBtn.setStyle("-fx-background-color: #dc2626, linear-gradient(#ef4444, #dc2626); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));
                deleteBtn.setOnMouseExited(e -> deleteBtn.setStyle("-fx-background-color: #ef4444, linear-gradient(#f87171, #ef4444); -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 5; -fx-padding: 5 10;"));
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(centerCellStyle);
                setGraphic(empty ? null : pane);
            }
        });
        
        table.getColumns().addAll(idCol, nameCol, categoryCol, priceCol, durationCol, actionCol);
        
        // Alternate row coloring
        table.setRowFactory(tv -> new TableRow<Service>() {
            @Override
            protected void updateItem(Service item, boolean empty) {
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
        
        // Sample data for dental services
        ObservableList<Service> services = FXCollections.observableArrayList(
            new Service("S001", "Dental Checkup", "Preventive", "PHP 500", "30 mins"),
            new Service("S002", "Teeth Cleaning", "Preventive", "PHP 1,500", "45 mins"),
            new Service("S003", "Tooth Extraction", "Surgical", "PHP 2,500", "1 hour"),
            new Service("S004", "Root Canal", "Restorative", "PHP 8,000", "1.5 hours"),
            new Service("S005", "Dental Filling", "Restorative", "PHP 1,800", "45 mins"),
            new Service("S006", "Teeth Whitening", "Cosmetic", "PHP 5,000", "1 hour"),
            new Service("S007", "Dental Crown", "Restorative", "PHP 6,500", "1 hour"),
            new Service("S008", "Dental Implant", "Surgical", "PHP 25,000", "2 hours")
        );
        table.setItems(services);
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

    public static class Service {
        private final String id;
        private final String name;
        private final String category;
        private final String price;
        private final String duration;

        public Service(String id, String name, String category, String price, String duration) {
            this.id = id;
            this.name = name;
            this.category = category;
            this.price = price;
            this.duration = duration;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public String getCategory() { return category; }
        public String getPrice() { return price; }
        public String getDuration() { return duration; }
    }
}