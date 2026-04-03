package com.example.javafx_act;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;

public class NumberCounterController {
    @FXML private Label countLabel;
    @FXML private Button decreaseButton;
    @FXML private Button increaseButton;

    private int count = 0;


    @FXML
    public void initialize() {
        // Set internal IDs (optional if using fx:id)
        countLabel.setId("countLabel");
        decreaseButton.setId("decreaseButton");
        increaseButton.setId("increaseButton");
    }

    public void onCLickDecreaseButton(ActionEvent actionEvent) {
        count--;
        countLabel.setText(String.valueOf(count));
    }


    public void onCLickIncreaseButton(ActionEvent actionEvent) {
        count++;
        countLabel.setText(String.valueOf(count));
    }
}
