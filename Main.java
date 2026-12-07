import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

// Main class - the program starts here
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Shape> shapes = new ArrayList<>(); // one list holds all shape types (polymorphism)
        int choice;

        System.out.println("===== Geometry Calculator =====");

        do {
            System.out.println();
            System.out.println("1. Circle");
            System.out.println("2. Rectangle");
            System.out.println("3. Square");
            System.out.println("4. Triangle");
            System.out.println("5. Show all shapes");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = -1;

            try {
                choice = input.nextInt();
                switch (choice) {
                    case 1: {
                        System.out.print("Color: ");
                        String color = input.next();
                        System.out.print("Radius: ");
                        double radius = input.nextDouble();
                        Circle circle = new Circle(color, radius);
                        shapes.add(circle);
                        circle.displayInfo();
                        break;
                    }
                    case 2: {
                        System.out.print("Color: ");
                        String color = input.next();
                        System.out.print("Width: ");
                        double width = input.nextDouble();
                        System.out.print("Height: ");
                        double height = input.nextDouble();
                        Rectangle rectangle = new Rectangle(color, width, height);
                        shapes.add(rectangle);
                        rectangle.displayInfo();
                        break;
                    }
                    case 3: {
                        System.out.print("Color: ");
                        String color = input.next();
                        System.out.print("Side: ");
                        double side = input.nextDouble();
                        Square square = new Square(color, side);
                        shapes.add(square);
                        square.displayInfo();
                        break;
                    }
                    case 4: {
                        System.out.print("Color: ");
                        String color = input.next();
                        System.out.print("Side A: ");
                        double a = input.nextDouble();
                        System.out.print("Side B: ");
                        double b = input.nextDouble();
                        System.out.print("Side C: ");
                        double c = input.nextDouble();
                        Triangle triangle = new Triangle(color, a, b, c);
                        shapes.add(triangle);
                        triangle.displayInfo();
                        break;
                    }
                    case 5: {
                        if (shapes.isEmpty()) {
                            System.out.println("No shapes added yet.");
                        } else {
                            double totalArea = 0;
                            for (Shape shape : shapes) {
                                System.out.println("-------------------");
                                shape.displayInfo(); // each shape runs its own version
                                totalArea += shape.getArea();
                            }
                            System.out.println("-------------------");
                            System.out.printf("Total area of all shapes = %.2f%n", totalArea);
                        }
                        break;
                    }
                    case 0:
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice, try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: please enter a number.");
                input.nextLine(); // clear the wrong input
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);

        input.close();
    }
}
