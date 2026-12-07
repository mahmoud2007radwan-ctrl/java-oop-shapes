// Parent class (abstract) - every shape inherits from it
public abstract class Shape {

    // Attributes
    private String name;
    private String color;

    // Constructor
    public Shape(String name, String color) {
        this.name = name;
        this.color = color;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // Abstract methods - each child class must write its own version
    public abstract double getArea();

    public abstract double getPerimeter();

    // Common method for all shapes
    public void displayInfo() {
        System.out.println("Shape: " + name + " | Color: " + color);
        System.out.printf("Area = %.2f%n", getArea());
        System.out.printf("Perimeter = %.2f%n", getPerimeter());
    }
}
