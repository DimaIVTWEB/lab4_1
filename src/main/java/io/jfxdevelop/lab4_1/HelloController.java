package io.jfxdevelop.lab4_1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {

    @FXML
    private Label welcomeText;

    private boolean isDefault = true; // Переменная для отслеживания текущего состояния

    @FXML
    protected void onHelloButtonClick() {
        if (isDefault) {
            // Меняем на новый стиль
            welcomeText.setText("Welcome to JavaFX Application!");
            welcomeText.setStyle(
                    "-fx-font-family: 'Arial Black'; " +
                            "-fx-font-size: 30px; " +
                            "-fx-font-weight: bold; " +
                            "-fx-text-fill: #ff5722; " +
                            "-fx-effect: dropshadow(gaussian, #000000, 5, 0.5, 0, 0);"
            );
            isDefault = false; // Устанавливаем флаг, что стиль изменился
        } else {
            // Возвращаем исходный стиль
            welcomeText.setText("Hello World!");
            welcomeText.setStyle(
                    "-fx-font-family: 'Segoe UI'; " +
                            "-fx-font-size: 24px; " +
                            "-fx-text-fill: #0066cc;"
            );
            isDefault = true; // Устанавливаем флаг, что стиль вернулся к исходному
        }
    }
}