package geometry2d;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
public abstract class Shape2D {
    protected double x;
    protected double y;
    protected double width;
    protected double height;
    protected Color color;

    public Shape2D(double x, double y, double width, double height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    // Абстрактный метод для отрисовки
    public abstract void draw(GraphicsContext gc);

    // Проверка, попал ли клик мыши в фигуру (для перетаскивания)
    public boolean contains(double mouseX, double mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    // Геттеры и сеттеры (нужны контроллеру)
    public double getX() { return x; }
    public void setX(double x) { this.x = x; }

    public double getY() { return y; }
    public void setY(double y) { this.y = y; }

    public Color getColor() { return color; }
    public void setColor(Color color) { this.color = color; }
}