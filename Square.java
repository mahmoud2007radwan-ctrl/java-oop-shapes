// Square IS-A Rectangle (multilevel inheritance: Shape -> Rectangle -> Square)
public class Square extends Rectangle {

    // Constructor
    public Square(String color, double side) {
        super(color, side, side);
        setName("Square");
    }

    // Getter and Setter
    public double getSide() {
        return getWidth();
    }

    public void setSide(double side) {
        setWidth(side);
        setHeight(side);
    }

    // area and perimeter are inherited from Rectangle

    @Override
    public void displayInfo() {
        System.out.println("Shape: " + getName() + " | Color: " + getColor());
        System.out.printf("Area = %.2f%n", getArea());
        System.out.printf("Perimeter = %.2f%n", getPerimeter());
        System.out.println("Side = " + getSide());
    }
}
