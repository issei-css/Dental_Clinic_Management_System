/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edp_project;

import javafx.scene.control.Button;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class jvfx_reveiew extends Application {
    public void start(Stage primaryStage){
        Label label = new Label("Hello World");
        Scene scene = new Scene(label, 300,200);
        primaryStage.setScene(scene);
        primaryStage.setTitle("JavaFX App");
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
