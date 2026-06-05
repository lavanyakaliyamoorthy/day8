package day8;

public class shape {

    public double area() {
        return 0;
    }
}

class Circle extends shape {

    private double radius;

    static final double PI = 3.14159;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return PI * radius * radius;
    }
}

public class Main {
    public static void main(String[] args) {

        shape s = new Circle(5);

        System.out.println("Area = " + s.area());
    }
}

