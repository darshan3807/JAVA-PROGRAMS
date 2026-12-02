abstract class Shape{
//Abstract Method 
abstract double CalculateArea();

}

class Rectangle extends Shape{
    double length;
    double width;

    Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    @Override
    double CalculateArea(){
        return length * width;
    }

}

class Circle extends Shape{
    double radius;

    Circle(double radius){
        this.radius = radius;
    }

    @Override
    double CalculateArea(){
        return 3.14 * radius * radius;
    }

}

class Triangle extends Shape {

    double base;
    double height;

    Triangle(double base, double height){
        this.base = base;
        this.height = height;
    }

    @Override
    double CalculateArea(){
        return 0.5 * base * height;
    }
}

class Square extends Shape {

    double side;

    Square(double side){
        this.side = side;
    }

    @Override
    double CalculateArea(){
        return side*side;
    }
}

class AreaCalculator {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(5, 10);
        System.out.println("Area of Rectangle: " + rectangle.CalculateArea());

        Shape circle = new Circle(7);
        System.out.println("Area of Circle: " + circle.CalculateArea());

        Shape triangle = new Triangle(4, 6);
        System.out.println("Area of Triangle: " + triangle.CalculateArea());

        Shape square = new Square(8);
        System.out.println("Area of Square: " + square.CalculateArea());
    }
}
