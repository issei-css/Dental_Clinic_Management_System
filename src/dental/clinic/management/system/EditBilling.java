package dental.clinic.management.system;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class EditBilling {
    private Stage window;
    private Scene scene;
    private Billing.BillingRecord record;

    public EditBilling(Stage primaryStage, Billing.BillingRecord record) {
        this.window = primaryStage;
        this.record = record;
        createUI();
    }

    private void createUI() {
        BorderPane mainContainer = new BorderPane();
        mainContainer.setStyle("-fx-background-color: #b8d2de;");

        // Top bar
        HBox topBar = new HBox();
        topBar.setStyle("-fx-background-color: #1e3a5f; -fx-padding: 15;");
        topBar.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Edit Billing Record");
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
        Label idLabel = new Label("Billing ID:");
        TextField idField = new TextField(record.getId());
        idField.setDisable(true);

        Label patientLabel = new Label("Patient:");
        ComboBox<String> patientCombo = new ComboBox<>();
        patientCombo.getItems().addAll("John Marcel", "Jansen Sipagan", "Dana De Clarin");
        patientCombo.setValue(record.getPatient());

        Label amountLabel = new Label("Amount:");
        TextField amountField = new TextField(record.getAmount());

        Label dateLabel = new Label("Date:");
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("Select date");
        // Parse the date string and set it (implementation depends on your date format)

        Label statusLabel = new Label("Status:");
        ComboBox<String> statusCombo = new ComboBox<>();
        statusCombo.getItems().addAll("Paid", "Unpaid");
        statusCombo.setValue(record.getStatus());

        // Add fields to form
        form.add(idLabel, 0, 0);
        form.add(idField, 1, 0);
        form.add(patientLabel, 0, 1);
        form.add(patientCombo, 1, 1);
        form.add(amountLabel, 0, 2);
        form.add(amountField, 1, 2);
        form.add(dateLabel, 0, 3);
        form.add(datePicker, 1, 3);
        form.add(statusLabel, 0, 4);
        form.add(statusCombo, 1, 4);

        // Buttons
        HBox buttonBox = new HBox(20);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button saveBtn = new Button("Save Changes");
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
            if (validateFields(patientCombo, amountField, datePicker, statusCombo)) {
                // Update billing record
                record = new Billing.BillingRecord(
                    idField.getText(),
                    patientCombo.getValue(),
                    amountField.getText(),
                    datePicker.getValue().toString(),
                    statusCombo.getValue()
                );
                
                // Here you would typically save to database
                // For now, just go back to billing list
                Billing billingPage = new Billing();
                billingPage.start(window);
            }
        });

        cancelBtn.setOnAction(e -> {
            Billing billingPage = new Billing();
            billingPage.start(window);
        });
    }

    private boolean validateFields(ComboBox<String> patient, TextField amount, 
                                 DatePicker date, ComboBox<String> status) {
        if (patient.getValue() == null || amount.getText().isEmpty() 
            || date.getValue() == null || status.getValue() == null) {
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