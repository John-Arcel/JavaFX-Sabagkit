package com.example.javafx_act;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;


public class SimpleCalculatorController {
    @FXML private TextField tfNumber1;
    @FXML private TextField tfNumber2;
    @FXML private ComboBox<String> cbOperations;
    @FXML private Label lbResult;

    @FXML
    public void initialize(){


        String[] op = {"+", "-", "*", "/"};
        cbOperations.getItems().addAll(op);
        cbOperations.setValue("+");
    }


    public void onClickCalculate(ActionEvent actionEvent) {
        String n1 = tfNumber1.getText();
        String n2 = tfNumber2.getText();
        String op = cbOperations.getValue();
        int total = 0;

        try {
            int num1 = Integer.parseInt(n1);
            int num2 = Integer.parseInt(n2);

            switch (op) {
                case "+": total = num1 + num2; break;
                case "-": total = num1 - num2; break;
                case "*": total = num1 * num2; break;
                case "/":
                    if (num2 == 0) {
                        lbResult.setText("Cannot divide by zero");
                        return;
                    }
                    total = num1 / num2;
                    break;
            }
            lbResult.setText(String.valueOf(total));
        } catch (NumberFormatException e) {
            lbResult.setText("Invalid input");
        }
    }
}
