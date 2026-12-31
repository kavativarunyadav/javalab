
package labprograms;

abstract class Shape {

    public abstract double area();

    @Override
    public String toString() {
        return String.format("Area = %.2f", area());
    }
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle, " + super.toString();
    }
}

class Rectangle extends Shape {

    double width, height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public String toString() {
        return "Rectangle, " + super.toString();
    }
}

class Triangle extends Shape {

    double a, b, c;

    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s-a) * (s-b) * (s-c));
    }

    @Override
    public String toString() {
        return "Triangle, " + super.toString();
    }
}

public class ShapeDemo {

    public static void main(String[] args) {

        Shape[] shapes = {
                new Circle(5),
                new Rectangle(4, 6),
                new Triangle(3, 4, 5)
        };

        double total = 0;

        for (Shape shape : shapes) {
            System.out.println(shape);
            total += shape.area();
        }

        System.out.printf("Total Area = %.2f%n", total);
    }
}
