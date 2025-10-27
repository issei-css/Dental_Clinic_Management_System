package dental.clinic.management.system;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AddDentist {
    private Stage window;
    private Scene scene;

    public AddDentist(Stage primaryStage) {
        this.window = primaryStage;
        createUI();
    }

    private void createUI() {
        BorderPane mainContainer = new BorderPane();
        mainContainer.setStyle("-fx-background-color: #b8d2de;");

        // Top bar
        HBox topBar = new HBox();
        topBar.setStyle("-fx-background-color: #1e3a5f; -fx-padding: 15;");
        topBar.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Add New Dentist");
        title.setStyle("-fx-font-size: 24px; -fx-text-fill: white;");
        topBar.getChildren().add(title);

        // Form container
        VBox formContainer = new VBox(20);
        formContainer.setPadding(new Insets(30));
        formContainer.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        formContainer.setMaxWidth(600);
        formContainer.setAlignment(Pos.TOP_CENTER);

        GridPane form = new GridPane();
        form.setHgap(20);
        form.setVgap(15);
        form.setPadding(new Insets(20));

        // Form fields
        Label idLabel = new Label("Dentist ID:");
        TextField idField = new TextField();
        idField.setPromptText("e.g., D001");

        Label nameLabel = new Label("Full Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("e.g., Dr. John Smith");

        Label specializationLabel = new Label("Specialization:");
        ComboBox<String> specializationCombo = new ComboBox<>();
        specializationCombo.getItems().addAll(
            "General Dentist", "Orthodontist", "Periodontist", 
            "Endodontist", "Pedodontist", "Oral Surgeon"
        );
        specializationCombo.setPromptText("Select specialization");

        Label contactLabel = new Label("Contact Number:");
        TextField contactField = new TextField();
        contactField.setPromptText("e.g., 555-1234");

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setPromptText("e.g., john.smith@clinic.com");

        // Add fields to form
        form.add(idLabel, 0, 0);
        form.add(idField, 1, 0);
        form.add(nameLabel, 0, 1);
        form.add(nameField, 1, 1);
        form.add(specializationLabel, 0, 2);
        form.add(specializationCombo, 1, 2);
        form.add(contactLabel, 0, 3);
        form.add(contactField, 1, 3);
        form.add(emailLabel, 0, 4);
        form.add(emailField, 1, 4);

        // Buttons
        HBox buttonBox = new HBox(20);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button saveBtn = new Button("Save");
        saveBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        saveBtn.setOnMouseEntered(e -> saveBtn.setStyle("-fx-background-color: #2a4a7a; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        saveBtn.setOnMouseExited(e -> saveBtn.setStyle("-fx-background-color: #1e3a5f; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        
        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;");
        cancelBtn.setOnMouseEntered(e -> cancelBtn.setStyle("-fx-background-color: #dc2626; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));
        cancelBtn.setOnMouseExited(e -> cancelBtn.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 5; -fx-padding: 8 15;"));

        buttonBox.getChildren().addAll(saveBtn, cancelBtn);

        formContainer.getChildren().addAll(form, buttonBox);

        // Set layout
        mainContainer.setTop(topBar);
        mainContainer.setCenter(formContainer);
        BorderPane.setMargin(formContainer, new Insets(20));

        scene = new Scene(mainContainer, 1200, 800);

        // Button actions
        saveBtn.setOnAction(e -> {
            if (validateFields(idField, nameField, specializationCombo, contactField, emailField)) {
                // Create new dentist and add to database
                Dentists.Dentist newDentist = new Dentists.Dentist(
                    idField.getText(),
                    nameField.getText(),
                    specializationCombo.getValue(),
                    contactField.getText(),
                    emailField.getText()
                );
                
                // Here you would typically save to database
                // For now, just go back to dentists list
                Dentists dentistsPage = new Dentists(window);
                window.setScene(dentistsPage.getScene());
            }
        });

        cancelBtn.setOnAction(e -> {
            Dentists dentistsPage = new Dentists(window);
            window.setScene(dentistsPage.getScene());
        });
    }

    private boolean validateFields(TextField id, TextField name, ComboBox<String> specialization, 
                                 TextField contact, TextField email) {
        if (id.getText().isEmpty() || name.getText().isEmpty() || specialization.getValue() == null 
            || contact.getText().isEmpty() || email.getText().isEmpty()) {
            showAlert("Validation Error", "Please fill in all fields");
            return false;
        }
        return true;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public Scene getScene() {
        return scene;
    }
}