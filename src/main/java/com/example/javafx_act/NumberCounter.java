package com.example.javafx_act;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class NumberCounter extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader loader = new FXMLLoader(NumberCounter.class.getResource("counter.fxml"));
        Scene scene =  new Scene(loader.load(), 320, 240);
        primaryStage.setTitle("Number Counter");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
