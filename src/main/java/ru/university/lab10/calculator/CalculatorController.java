package ru.university.lab10.calculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

public class CalculatorController {
    @FXML private TextField display;

    private double currentResult = 0;
    private String pendingOperator = "";
    private boolean startNewNumber = true;

    @FXML
    public void initialize() {
        // Обработка нажатий на клавиатуре
        display.addEventFilter(KeyEvent.KEY_TYPED, event -> {
            String character = event.getCharacter();

            if (character.matches("[0-9.]")) {
                if (startNewNumber) {
                    display.setText(character.equals(".") ? "0." : character);
                    startNewNumber = false;
                } else {
                    // Защита от двух точек в одном числе
                    if (character.equals(".") && display.getText().contains(".")) {
                        event.consume();
                        return;
                    }
                    display.setText(display.getText() + character);
                }
                event.consume();

            } else if (character.matches("[+\\-*/]")) {
                processOperator(character);
                event.consume();

            } else if (character.equals("\r") || character.equals("\n")) { // Enter
                processEquals();
                event.consume();

            } else {
                event.consume(); // Запрещаем любые другие символы
            }
        });
    }

    @FXML
    private void onNumber(ActionEvent event) {
        String digit = ((Button) event.getSource()).getText();
        if (startNewNumber) {
            display.setText(digit);
            startNewNumber = false;
        } else {
            if (digit.equals(".") && display.getText().contains(".")) return;
            display.setText(display.getText() + digit);
        }
    }

    @FXML
    private void onOperator(ActionEvent event) {
        processOperator(((Button) event.getSource()).getText());
    }

    private void processOperator(String op) {
        if (!startNewNumber) {
            calculate();
        }
        pendingOperator = op;
        startNewNumber = true;
    }

    @FXML
    private void onEquals(ActionEvent event) {
        processEquals();
    }

    private void processEquals() {
        // ИСПРАВЛЕНИЕ: Если есть оператор, считаем (даже если второе число не введено, оно возьмется из экрана)
        if (!pendingOperator.isEmpty()) {
            calculate();
            pendingOperator = "";
            startNewNumber = true;
        }
    }

    @FXML
    private void onClear(ActionEvent event) {
        display.setText("0");
        currentResult = 0;
        pendingOperator = "";
        startNewNumber = true;
    }

    private void calculate() {
        try {
            double currentNumber = Double.parseDouble(display.getText());

            // ИСПРАВЛЕНИЕ: Если оператора еще нет, просто запоминаем первое число
            if (pendingOperator.isEmpty()) {
                currentResult = currentNumber;
            } else {
                switch (pendingOperator) {
                    case "+": currentResult += currentNumber; break;
                    case "-": currentResult -= currentNumber; break;
                    case "*": currentResult *= currentNumber; break;
                    case "/":
                        if (currentNumber == 0) {
                            display.setText("Ошибка (деление на 0)");
                            startNewNumber = true;
                            pendingOperator = "";
                            return;
                        }
                        currentResult /= currentNumber;
                        break;
                }
            }

            // Убираем лишние нули после запятой, если число целое
            if (currentResult == (long) currentResult) {
                display.setText(String.valueOf((long) currentResult));
            } else {
                display.setText(String.valueOf(currentResult));
            }
        } catch (NumberFormatException e) {
            display.setText("Ошибка");
            startNewNumber = true;
        }
    }
}