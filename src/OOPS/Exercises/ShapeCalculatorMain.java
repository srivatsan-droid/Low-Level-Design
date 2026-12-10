package OOPS.Exercises;

import java.util.ArrayList;
import java.util.List;

abstract class Shape {
    private final String name;

    protected Shape(String name) {
        this.name = name;
    }
    public abstract double area();
    public abstract double perimeter();

    public String describe() {
        return String.format(java.util.Locale.US,
                "Shape: %s, Area: %.2f, Perimeter: %.2f", name, area(), perimeter());
    }
}
class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    private final double width;
    private final double height;

    Rectangle(double width, double height) {
        super("Rectangle");
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }
}
class ShapeCalculator {
    private final List<Shape> shapes = new ArrayList<>();

    public ShapeCalculator() {
    }

    public int addCircle(double radius) {
        shapes.add(new Circle(radius));
        return shapes.size() - 1;
    }

    public int addRectangle(double width, double height) {
        shapes.add(new Rectangle(width, height));
        return shapes.size() - 1;
    }

    public double area(int index) {
        return shapes.get(index).area();
    }

    public double perimeter(int index) {
        return shapes.get(index).perimeter();
    }

    public String describe(int index) {
        return shapes.get(index).describe();
    }

    public double totalArea() {
        double sum = 0;
        for (Shape shape : shapes) {
            sum += shape.area();
        }
        return sum;
    }
}
public class ShapeCalculatorMain {
    public static void main(String[] args) {
        ShapeCalculator obj = new ShapeCalculator();
        double radius = 45.0;
        double width = 2.0;
        double height = 4.0;
        int param_1 = obj.addCircle(radius);
        int param_2 = obj.addRectangle(width, height);
        double param_3 = obj.area(1);
        double param_4 = obj.perimeter(1);
        String param_5 = obj.describe(1);
        double param_6 = obj.totalArea();
        System.out.println(param_1);
        System.out.println(param_2);
        System.out.println(param_3);
        System.out.println(param_4);
        System.out.println(param_5);
        System.out.println(param_6);
    }
}
