package ru.university.lab10.shapes;

import geometry2d.MyCircle;
import geometry2d.MyRectangle;
import geometry2d.Shape2D;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ShapesController {
    @FXML private Pane canvasPane;
    @FXML private Canvas canvas;

    // Список фигур. Чем позже в списке — тем "выше" фигура (ближе к нам)
    private final List<Shape2D> shapes = new ArrayList<>();

    private Shape2D draggedShape = null;
    private double dragOffsetX, dragOffsetY;
    private final Random random = new Random();

    @FXML
    public void initialize() {
        // Привязываем размер холста к размеру панели
        canvas.widthProperty().bind(canvasPane.widthProperty());
        canvas.heightProperty().bind(canvasPane.heightProperty());

        // Перерисовываем при изменении размера окна
        canvas.widthProperty().addListener(observable -> redraw());
        canvas.heightProperty().addListener(observable -> redraw());

        // Обработчики мыши
        canvas.setOnMousePressed(this::onMousePressed);
        canvas.setOnMouseDragged(this::onMouseDragged);
        canvas.setOnMouseReleased(this::onMouseReleased);
    }

    @FXML
    public void addRectangle(ActionEvent event) {
        double w = 40 + random.nextInt(60);
        double h = 40 + random.nextInt(60);
        double x = random.nextDouble() * (canvas.getWidth() - w);
        double y = random.nextDouble() * (canvas.getHeight() - h);
        Color color = Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble());

        shapes.add(new MyRectangle(x, y, w, h, color));
        redraw();
    }

    @FXML
    public void addCircle(ActionEvent event) {
        double size = 40 + random.nextInt(60);
        double x = random.nextDouble() * (canvas.getWidth() - size);
        double y = random.nextDouble() * (canvas.getHeight() - size);
        Color color = Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble());

        shapes.add(new MyCircle(x, y, size, size, color));
        redraw();
    }

    private void onMousePressed(MouseEvent event) {
        // Идем с конца списка (с верхних фигур)
        for (int i = shapes.size() - 1; i >= 0; i--) {
            Shape2D shape = shapes.get(i);

            if (shape.contains(event.getX(), event.getY())) {
                if (event.getButton() == MouseButton.PRIMARY) {
                    // ЛКМ: Берем фигуру и выносим наверх (в конец списка)
                    draggedShape = shape;
                    dragOffsetX = event.getX() - shape.getX();
                    dragOffsetY = event.getY() - shape.getY();

                    shapes.remove(i);
                    shapes.add(shape); // Теперь она отрисуется последней (поверх остальных)

                    redraw();
                    break;
                } else if (event.getButton() == MouseButton.SECONDARY) {
                    // ПКМ: Меняем цвет
                    shape.setColor(Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble()));
                    redraw();
                    break;
                }
            }
        }
    }

    private void onMouseDragged(MouseEvent event) {
        if (draggedShape != null) {
            // Двигаем фигуру за курсором
            draggedShape.setX(event.getX() - dragOffsetX);
            draggedShape.setY(event.getY() - dragOffsetY);
            redraw();
        }
    }

    private void onMouseReleased(MouseEvent event) {
        draggedShape = null;
    }

    private void redraw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        // Очищаем холст
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        // Рисуем все фигуры по очереди
        for (Shape2D shape : shapes) {
            shape.draw(gc);
        }
    }
}