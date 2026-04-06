class Shapes {
    double area;

    // Constructor for Circle
    Shapes(double radius) {
        area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }

    // Constructor for Rectangle
    Shapes(double length, double breadth) {
        area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }

    // Method Overloading - Square
    void calculateArea(int side) {
        area = side * side;
        System.out.println("Area of Square: " + area);
    }

    // Method Overloading - Triangle
    void calculateArea(double base, double height) {
        area = 0.5 * base * height;
        System.out.println("Area of Triangle: " + area);
    }
}

class ShapeDemo {
    public static void main(String[] args) {
        // Constructor Overloading
        Shapes circle = new Shapes(5);         // Circle
        Shapes rectangle = new Shapes(4, 6);   // Rectangle

        // Method Overloading
        Shapes obj = new Shapes(1); // dummy object
        obj.calculateArea(4);       // Square
        obj.calculateArea(5.0, 3.0); // Triangle
    }
}