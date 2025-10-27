package dental.clinic.management.system;

import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Homepage extends Application {

    private boolean isSidebarVisible = false;
    private VBox sidebar;

    public static void main(String[] args) {
        launch(args);

    }

    @Override
    public void start(Stage window) {
        // Main container with the new color scheme
        BorderPane mainContainer = new BorderPane();
        mainContainer.setStyle("-fx-background-color: #b8d2de;"); // Light blue background

        // ==================== SIDEBAR ====================
        sidebar = new VBox(20);
        sidebar.setStyle("-fx-background-color: #2a4a7a; -fx-padding: 20; -fx-background-radius: 10; "); // Modern color
        sidebar.setPrefWidth(250);
        sidebar.setTranslateX(-300); // hide at start

        // Profile section
        ImageView profilePic = new ImageView(new Image(
                "https://cdn-icons-png.flaticon.com/512/3135/3135715.png", 80, 80, true, true));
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
            try {
                homepagePage.start(window);
            } catch (Exception ex) {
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
        topBar.setStyle("-fx-background-color: #1e3a5f; -fx-padding: 15;"); // Dark blue top bar
        topBar.setAlignment(Pos.CENTER_LEFT);

        // Hamburger menu
        Label hamburger = new Label("☰");
        hamburger.setStyle("-fx-font-size: 26px; -fx-text-fill: white; -fx-cursor: hand;");
        hamburger.setOnMouseClicked(e -> toggleSidebar());

        System.out.println("Image path: " + getClass().getResource("/ClinicLogo.png"));
        // Logo Icon (Dental Icon)
        // Using a direct file path for the image in the same package
        ImageView logoIcon = new ImageView(new Image("file:src/dental/clinic/management/system/ClinicLogo.png"));
        logoIcon.setFitHeight(30);
        logoIcon.setFitWidth(30);

        // Clinic title
        Label clinicTitle = new Label("ToothHaven Dental Clinic");
        clinicTitle.setFont(Font.font("Poppins", FontWeight.BOLD, 24));
        clinicTitle.setStyle("-fx-text-fill: white;");

        HBox logoTitle = new HBox(10, logoIcon, clinicTitle);
        logoTitle.setAlignment(Pos.CENTER_LEFT);

        // Spacer and user info
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Logout button
        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: white;");

        topBar.getChildren().addAll(hamburger, logoTitle, spacer, logoutBtn);
        HBox.setMargin(clinicTitle, new Insets(0, 0, 0, 20));

        // ==================== MAIN CONTENT ====================
        VBox mainContent = new VBox(20);
        mainContent.setPadding(new Insets(20));
        mainContent.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 10;");

        // Dashboard title
        Label dashboardTitle = new Label("Dashboard Overview");
        dashboardTitle.setStyle("-fx-font-size: 24px; -fx-text-fill: #333333;");

        // Stats cards
        HBox statsContainer = new HBox(20);
        statsContainer.setAlignment(Pos.CENTER);

        String[] statTitles = {"Total Patients", "Total Appointments", "Completed Treatments", "Total Revenue"};
        String[] statValues = {"125", "42", "87", "$12,450"};

        for (int i = 0; i < statTitles.length; i++) {
            VBox statCard = new VBox(10);
            statCard.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-padding: 20;");
            statCard.setAlignment(Pos.CENTER);
            statCard.setPrefWidth(200);

            Label title = new Label(statTitles[i]);
            title.setStyle("-fx-font-size: 14px; -fx-text-fill: #333333;");

            Label value = new Label(statValues[i]);
            value.setStyle("-fx-font-size: 24px; -fx-text-fill: #1e3a5f; -fx-font-weight: bold;");

            statCard.getChildren().addAll(title, value);
            statsContainer.getChildren().add(statCard);
        }

        // Quick access buttons
        Label quickAccessTitle = new Label("Quick Access");
        quickAccessTitle.setStyle("-fx-font-size: 20px; -fx-text-fill: #333333;");

        GridPane quickAccessGrid = new GridPane();
        quickAccessGrid.setAlignment(Pos.CENTER);
        quickAccessGrid.setHgap(20);
        quickAccessGrid.setVgap(20);
        quickAccessGrid.setPadding(new Insets(20));

        String[] btnNames = {"Patients", "Dentists", "Appointments", "Services", "Treatment Plans", "Billing", "Reports"};
        for (int i = 0; i < btnNames.length; i++) {
            Button b = new Button(btnNames[i]);
            b.setPrefSize(180, 60);
            b.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 10;");
            b.setOnMouseEntered(e -> b.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 10;"));
            b.setOnMouseExited(e -> b.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 10;"));

            quickAccessGrid.add(b, i % 4, i / 4);

            // Preserve existing navigation functionality
            if (btnNames[i].equals("Patients")) {
                b.setOnAction(e -> {
                    Patients patientsPage = new Patients(window);
                    window.setScene(patientsPage.getScene());
                });
            }
            if (btnNames[i].equals("Appointments")) {
                b.setOnAction(e -> {
                    Appointments appointmentsPage = new Appointments();
                    try {
                        appointmentsPage.start(window);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });
            }
            if (btnNames[i].equals("Billing")) {
                b.setOnAction(e -> {
                    Billing billingPage = new Billing();
                    try {
                        billingPage.start(window);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });
            }
            if (btnNames[i].equals("Reports")) {
                b.setOnAction(e -> {
                    Reports reportsPage = new Reports(window);
                    try {
                        reportsPage.start(window);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });
            }
            if (btnNames[i].equals("Dentists")) {
                b.setOnAction(e -> {
                    Dentists dentistsPage = new Dentists(window);  // Navigate to Dentists page
                    window.setScene(dentistsPage.getScene());
                });
            }
            if (btnNames[i].equals("Services")) {
                b.setOnAction(e -> {
                    Services servicesPage = new Services(window);
                    window.setScene(servicesPage.getScene());
                });
            }
            if (btnNames[i].equals("Treatment Plans")) {
                b.setOnAction(e -> {
                    TreatmentPlans treatmentsPage = new TreatmentPlans(window);
                    window.setScene(treatmentsPage.getScene());
                });
            }

        }

        // Calendar section
        VBox calendarSection = new VBox(10);
        calendarSection.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-padding: 20;");

        Label calendarTitle = new Label("Upcoming Appointments");
        calendarTitle.setStyle("-fx-font-size: 18px; -fx-text-fill: #333333;");

        // Placeholder for calendar content
        Label calendarPlaceholder = new Label("Calendar view will be implemented here");
        calendarPlaceholder.setStyle("-fx-text-fill: #666666;");

        calendarSection.getChildren().addAll(calendarTitle, calendarPlaceholder);

        // Add all content to main area
        mainContent.getChildren().addAll(dashboardTitle, statsContainer, quickAccessTitle, quickAccessGrid, calendarSection);
        mainContainer.setTop(topBar);
        mainContainer.setCenter(mainContent);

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

        // Scene setup
        Scene mainScene = new Scene(root, 1200, 800);
        window.setTitle("Dental Clinic Management System");
        window.setScene(mainScene);
        window.setResizable(true);
        window.show();
    }

    // Toggle sidebar animation
    private void toggleSidebar() {
        TranslateTransition transition = new TranslateTransition(Duration.millis(250), sidebar);
        transition.setToX(isSidebarVisible ? -300 : 0);
        transition.play();
        isSidebarVisible = !isSidebarVisible;
    }

}