 class Shape {

    double calculateArea() {
        System.out.println("Area of Shape");
        return 0;
    }
}

class Circle extends Shape {

    double radius;

    Circle(double r) {
        radius = r;
    }

    @Override
    double calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Circle Area: " + area);
        return area;
    }
}

class Rectangle extends Shape {   

    double length, breadth;

    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    @Override
    double calculateArea() {
        double area = length * breadth;
        System.out.println("Rectangle Area: " + area);
        return area;
    }
}

class Triangle extends Shape {

    double base, height;

    Triangle(double b, double h) {
        base = b;
        height = h;
    }

    @Override
    double calculateArea() {
        double area = 0.5 * base * height;
        System.out.println("Triangle Area: " + area);
        return area;
    }
}

class AreaCalculator {

    public static void main(String[] args) {

        Shape s;

        s = new Circle(7);
        double circleArea = s.calculateArea();

        s = new Rectangle(10, 5);
        double rectangleArea = s.calculateArea();

        s = new Triangle(8, 6);
        double triangleArea = s.calculateArea();

        if (circleArea > rectangleArea && circleArea > triangleArea) {

            System.out.println("Circle is the shape with the largest area: " + circleArea);

        } else if (rectangleArea > circleArea && rectangleArea > triangleArea) {

            System.out.println("Rectangle is the shape with the largest area: " + rectangleArea);

        } else {

            System.out.println("Triangle is the shape with the largest area: " + triangleArea);
        }
    }
}