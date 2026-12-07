// Triangle IS-A Shape (inheritance)
public class Triangle extends Shape {

    // Attributes (the three sides)
    private double sideA;
    private double sideB;
    private double sideC;

    // Constructor
    public Triangle(String color, double sideA, double sideB, double sideC) {
        super("Triangle", color);
        setSides(sideA, sideB, sideC);
    }

    // Getters
    public double getSideA() {
        return sideA;
    }

    public double getSideB() {
        return sideB;
    }

    public double getSideC() {
        return sideC;
    }

    // Setter (the sides are checked together, because they must form a valid triangle)
    public void setSides(double sideA, double sideB, double sideC) {
        if (sideA <= 0 || sideB <= 0 || sideC <= 0) {
            throw new IllegalArgumentException("All sides must be greater than 0");
        }
        if (sideA + sideB <= sideC || sideA + sideC <= sideB || sideB + sideC <= sideA) {
            throw new IllegalArgumentException("These sides cannot form a triangle");
        }
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    // Override parent methods
    @Override
    public double getArea() {
        // Heron's formula
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double getPerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Sides = " + sideA + ", " + sideB + ", " + sideC);
    }
}
