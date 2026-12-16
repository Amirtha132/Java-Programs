//7.Shape area Calculator
import java.util.*;
abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeCalculator {
    public static void main(String[] args) {

        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(5));
        shapes.add(new Rectangle(10, 5));
        shapes.add(new Triangle(8, 6));

        double maxArea = 0;
        Shape largest = null;

        System.out.println("Shape Areas:");

        for (Shape s : shapes) {
            double a = s.area();

            System.out.println(s.name + " Area: " + a);

            if (a > maxArea) {
                maxArea = a;
                largest = s;
            }
        }

        System.out.println("\nLargest Shape: " + largest.name);
        System.out.println("Largest Area: " + maxArea);
    }
}
