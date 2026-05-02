// 8. Create a class Shape with private dimensions, then create subclasses Circle and Rectangle and override method to calculate area using encapsulation.


class Shape {
    private double dim1;
    private double dim2;

    Shape(double dim1, double dim2) {
        setDim1(dim1);
        setDim2(dim2);
    }

    public void setDim1(double dim1) {
        if (dim1 > 0) {
            this.dim1 = dim1;
        }
    }

    public void setDim2(double dim2) {
        if (dim2 > 0) {
            this.dim2 = dim2;
        }
    }

    public double getDim1() {
        return dim1;
    }

    public double getDim2() {
        return dim2;
    }

    public double calculateArea() {
        return 0;
    }
}

class Circle extends Shape {

    Circle(double radius) {
        super(radius, 0);
    }

    @Override
    public double calculateArea() {
        return Math.PI * getDim1() * getDim1();
    }
}

class Rectangle extends Shape {

    Rectangle(double length, double width) {
        super(length, width);
    }

    @Override
    public double calculateArea() {
        return getDim1() * getDim2();
    }
}

public class Main {
    public static void main(String[] args) {
        Circle c = new Circle(5);
        Rectangle r = new Rectangle(10, 5);

        System.out.println("Circle Area: " + c.calculateArea());
        System.out.println("Rectangle Area: " + r.calculateArea());
    }
}
