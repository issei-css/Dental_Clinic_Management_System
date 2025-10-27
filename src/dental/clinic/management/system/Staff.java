package dental.clinic.management.system;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Staff extends Application {

    private TableView<Dentist> table;

    @Override
    public void start(Stage stage) {
        // Main container
        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: #f8fafc;");

        // Top navigation bar
        HBox topBar = createTopBar(stage);
        
        // Content area
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        content.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        // Title and buttons
        HBox titleBox = new HBox();
        titleBox.setAlignment(Pos.CENTER_LEFT);
        
        Label title = new Label("Staff Management");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#0f172a"));
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Button filterBtn = createActionButton("Filter", "#e2e8f0", "#0f172a");
        Button addStaffBtn = createActionButton("+ Add Staff", "#0ea5e9", "white");
        
        titleBox.getChildren().addAll(title, spacer, filterBtn, addStaffBtn);
        
        // Table setup
        setupTable();
        
        // Add components to content
        content.getChildren().addAll(titleBox, table);
        
        // Set layout
        mainLayout.setTop(topBar);
        mainLayout.setCenter(content);
        BorderPane.setMargin(content, new Insets(20));
        
        Scene scene = new Scene(mainLayout, 1000, 600);
        stage.setScene(scene);
        stage.setTitle("Dental Clinic - Staff Management");
        stage.show();
    }

    private HBox createTopBar(Stage stage) {
        HBox topBar = new HBox();
        topBar.setStyle("-fx-background-color: #0ea5e9; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 0, 2, 0, 2);");
        topBar.setPadding(new Insets(15, 30, 15, 30));
        topBar.setAlignment(Pos.CENTER_LEFT);
        
        Label title = new Label("ToothHaven Dental Clinic");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        // Navigation buttons
        Button homeBtn = createNavButton("Home");
        Button accountBtn = createNavButton("My Account");
        Button settingsBtn = createNavButton("Settings");
        
        homeBtn.setOnAction(e -> {
            Homepage homepagePage = new Homepage();
            try {
                homepagePage.start(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        
        accountBtn.setOnAction(e -> {
            MyAccount myAccountPage = new MyAccount();
            try {
                myAccountPage.start(new Stage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        
        topBar.getChildren().addAll(title, spacer, homeBtn, accountBtn, settingsBtn);
        return topBar;
    }

    private Button createNavButton(String text) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-weight: bold;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-text-fill: white; -fx-font-weight: bold;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-weight: bold;"));
        return btn;
    }

    private Button createActionButton(String text, String bgColor, String textColor) {
        Button btn = new Button(text);
        btn.setStyle(String.format(
            "-fx-background-color: %s; -fx-text-fill: %s; -fx-font-weight: bold; " +
            "-fx-font-size: 14; -fx-padding: 8 16 8 16; -fx-background-radius: 5;",
            bgColor, textColor
        ));
        btn.setOnMouseEntered(e -> btn.setStyle(String.format(
            "-fx-background-color: %s; -fx-text-fill: %s; -fx-font-weight: bold; " +
            "-fx-font-size: 14; -fx-padding: 8 16 8 16; -fx-background-radius: 5; -fx-cursor: hand;",
            darkenColor(bgColor), textColor
        )));
        btn.setOnMouseExited(e -> btn.setStyle(String.format(
            "-fx-background-color: %s; -fx-text-fill: %s; -fx-font-weight: bold; " +
            "-fx-font-size: 14; -fx-padding: 8 16 8 16; -fx-background-radius: 5;",
            bgColor, textColor
        )));
        return btn;
    }

    private String darkenColor(String hexColor) {
        if (hexColor.equals("#0ea5e9")) return "#0284c7";
        if (hexColor.equals("#e2e8f0")) return "#cbd5e1";
        return hexColor;
    }

    private void setupTable() {
        table = new TableView<>();
        table.setStyle("-fx-background-color: white; -fx-border-radius: 10;");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        // Columns
        TableColumn<Dentist, String> idCol = new TableColumn<>("Staff ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setStyle("-fx-alignment: CENTER;");
        
        TableColumn<Dentist, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        
        TableColumn<Dentist, Void> actionCol = new TableColumn<>("Actions");
        actionCol.setStyle("-fx-alignment: CENTER;");
        
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button viewBtn = createTableButton("View", "#0ea5e9");
            private final Button deleteBtn = createTableButton("Delete", "#ef4444");
            private final HBox pane = new HBox(10, viewBtn, deleteBtn);
            
            {
                pane.setAlignment(Pos.CENTER);
                viewBtn.setOnAction(e -> {
                    StaffProfile staffProfilePage = new StaffProfile();
                    try {
                        staffProfilePage.start(new Stage());
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
        
        table.getColumns().addAll(idCol, nameCol, actionCol);
        
        // Sample data
        ObservableList<Dentist> staffList = FXCollections.observableArrayList(
            new Dentist("D001", "Dr. Smith Johnson"),
            new Dentist("D002", "Dr. Emily Davis"),
            new Dentist("D003", "Dr. Michael Brown")
        );
        table.setItems(staffList);
    }

    private Button createTableButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle(String.format(
            "-fx-background-color: %s; -fx-text-fill: white; -fx-font-weight: bold; " +
            "-fx-font-size: 12; -fx-padding: 5 10 5 10; -fx-background-radius: 5;",
            color
        ));
        btn.setOnMouseEntered(e -> btn.setStyle(String.format(
            "-fx-background-color: %s; -fx-text-fill: white; -fx-font-weight: bold; " +
            "-fx-font-size: 12; -fx-padding: 5 10 5 10; -fx-background-radius: 5; -fx-cursor: hand;",
            darkenColor(color)
        )));
        btn.setOnMouseExited(e -> btn.setStyle(String.format(
            "-fx-background-color: %s; -fx-text-fill: white; -fx-font-weight: bold; " +
            "-fx-font-size: 12; -fx-padding: 5 10 5 10; -fx-background-radius: 5;",
            color
        )));
        return btn;
    }

    public static class Dentist {
        private final String id;
        private final String name;

        public Dentist(String id, String name) {
            this.id = id;
            this.name = name;
        }

        public String getId() { return id; }
        public String getName() { return name; }
    }

    public static void main(String[] args) {
        launch(args);
    }
}