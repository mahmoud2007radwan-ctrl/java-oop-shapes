// Rectangle IS-A Shape (inheritance)
public class Rectangle extends Shape {

    // Attributes
    private double width;
    private double height;

    // Constructor
    public Rectangle(String color, double width, double height) {
        super("Rectangle", color);
        setWidth(width);
        setHeight(height);
    }

    // Getters and Setters
    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be greater than 0");
        }
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be greater than 0");
        }
        this.height = height;
    }

    // Override parent methods
    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Width = " + width + ", Height = " + height);
    }
}
