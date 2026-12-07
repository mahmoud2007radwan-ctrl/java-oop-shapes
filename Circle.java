// Circle IS-A Shape (inheritance)
public class Circle extends Shape {

    // Attribute
    private double radius;

    // Constructor
    public Circle(String color, double radius) {
        super("Circle", color);   // call the parent constructor
        setRadius(radius);
    }

    // Getter and Setter
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be greater than 0");
        }
        this.radius = radius;
    }

    // Override parent methods
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Radius = " + radius);
    }
}
