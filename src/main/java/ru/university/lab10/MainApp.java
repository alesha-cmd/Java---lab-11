package ru.university.lab10;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        TabPane tabPane = new TabPane();

        // Вкладка 1: Калькулятор
        FXMLLoader calcLoader = new FXMLLoader(getClass().getResource("/ru/university/lab10/calculator.fxml"));
        Tab calcTab = new Tab("Калькулятор", calcLoader.load());
        calcTab.setClosable(false);

        // Вкладка 2: Геометрические фигуры
        FXMLLoader shapesLoader = new FXMLLoader(getClass().getResource("/ru/university/lab10/shapes.fxml"));
        Tab shapesTab = new Tab("Фигуры", shapesLoader.load());
        shapesTab.setClosable(false);

        tabPane.getTabs().addAll(calcTab, shapesTab);

        Scene scene = new Scene(tabPane, 800, 600);
        stage.setTitle("Лабораторная работа №10");
        stage.setMinWidth(500);
        stage.setMinHeight(400);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}