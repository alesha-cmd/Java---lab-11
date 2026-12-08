package geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class MyCircle extends Shape2D {
    public MyCircle(double x, double y, double width, double height, Color color) {
        super(x, y, width, height, color);
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(color);
        // Для круга ширина и высота одинаковые, рисуем овал с равными сторонами
        gc.fillOval(x, y, width, height);
    }
}