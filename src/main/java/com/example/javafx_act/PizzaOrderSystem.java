package com.example.javafx_act;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class PizzaOrderSystem extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(PizzaOrderSystem.class.getResource("pizza.fxml"));
        Scene scene = new Scene(loader.load(), 400,340);
        stage.setTitle("Pizza Order System");
        stage.setScene(scene);
        stage.show();
    }
}
