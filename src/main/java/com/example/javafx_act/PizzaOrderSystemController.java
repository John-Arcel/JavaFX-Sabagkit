package com.example.javafx_act;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;

import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.fxml.FXML;

public class PizzaOrderSystemController {

    @FXML private ChoiceBox<String> pizzaSizeChoice;
    @FXML private ChoiceBox<String> pizzaToppingChoice;
    @FXML private ChoiceBox<String> extraCheeseChoice;
    @FXML private Button calculateButton;
    @FXML private Label totalLabel;

    public void initialize (){
        pizzaSizeChoice.setId("pizzaSizeChoice");
        pizzaToppingChoice.setId("pizzaToppingsChoice");
        extraCheeseChoice.setId("extraCheeseChoice");
        calculateButton.setId("calculateButton");
        totalLabel.setId("totalLabel");

        String[] sizes = {"Small" , "Medium" , "Large"};
        String[] toppings = {"Mushrooms", "Pepperoni", "Onions"};
        String[] hasCheese = {"Yes", "No"};

        pizzaSizeChoice.getItems().addAll(sizes);
        pizzaToppingChoice.getItems().addAll(toppings);
        extraCheeseChoice.getItems().addAll(hasCheese);

        pizzaSizeChoice.setValue("Small");
        pizzaToppingChoice.setValue("Mushrooms");
        extraCheeseChoice.setValue("No");

    }


    public void onClickCalculate(ActionEvent actionEvent) {
        int price = 0;
        String size = pizzaSizeChoice.getValue();
        String toppings = pizzaToppingChoice.getValue();
        String hasCheese = extraCheeseChoice.getValue();

        switch (size) {
            case "Small":
                price += 10;
                break;
            case "Medium":
                price += 15;
                break;
            case "Large":
                price += 20;
                break;
        }

        // for toppings
        price += 2;

        if(hasCheese.equals("Yes"))
            price += 3;

        totalLabel.setText(String.valueOf(price));

    }
}
