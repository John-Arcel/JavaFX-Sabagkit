package com.example.javafx_act;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SimpleCalculator extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(SimpleCalculator.class.getResource("simpleCalculator.fxml"));
        Scene scene = new Scene(loader.load(), 500, 300);
        stage.setTitle("Simple Calculator");
        stage.setScene(scene);
        stage.show();
    }
}
