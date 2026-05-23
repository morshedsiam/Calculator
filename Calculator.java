package calculator;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Calculator extends Application {

    private TextField display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewInput = true;

    @Override
    public void start(Stage primaryStage) {
        display = new TextField("0");
        display.setEditable(false);
        display.setStyle("-fx-font-size: 24px; -fx-alignment: center-right;");
        display.setPrefHeight(50);

        GridPane buttonGrid = new GridPane();
        buttonGrid.setHgap(10);
        buttonGrid.setVgap(10);

        String[] buttonLabels = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        int index = 0;
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                String label = buttonLabels[index];
                Button btn = new Button(label);
                btn.setPrefSize(60, 50);
                btn.setStyle("-fx-font-size: 18px;");
                btn.setOnAction(e -> handleButtonClick(label));
                buttonGrid.add(btn, col, row);
                index++;
            }
        }

        VBox root = new VBox(15, display, buttonGrid);
        root.setStyle("-fx-padding: 20px;");

        Scene scene = new Scene(root, 300, 350);
        primaryStage.setTitle("Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void handleButtonClick(String value) {
        if (value.equals("C")) {
            display.setText("0");
            firstNumber = 0;
            operator = "";
            startNewInput = true;
        } else if (value.equals("=")) {
            calculateResult();
        } else if (value.equals("+") || value.equals("-") || value.equals("*") || value.equals("/")) {
            firstNumber = Double.parseDouble(display.getText());
            operator = value;
            startNewInput = true;
        } else {
            if (startNewInput) {
                display.setText(value);
                startNewInput = false;
            } else {
                display.setText(display.getText() + value);
            }
        }
    }

    private void calculateResult() {
        double secondNumber = Double.parseDouble(display.getText());
        double result = 0;

        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "/":
                if (secondNumber != 0) {
                    result = firstNumber / secondNumber;
                } else {
                    display.setText("Error");
                    startNewInput = true;
                    operator = "";
                    return;
                }
                break;
            default:
                return;
        }

        if (result == (long) result) {
            display.setText(String.valueOf((long) result));
        } else {
            display.setText(String.valueOf(result));
        }
        startNewInput = true;
        operator = "";
    }

    public static void main(String[] args) {
        launch(args);
    }
}