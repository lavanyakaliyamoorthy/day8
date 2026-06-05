package day8;

public class Vehicle {

    private String brand;

    static String showroom = "ABC Motors";

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public void display() {
        System.out.println("Vehicle Brand : " + brand);
    }
}

class Car extends Vehicle {

    private String model;

    public Car(String brand, String model) {
        super(brand);
        this.model = model;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Model : " + model);
    }
}

public class Main {
    public static void main(String[] args) {

        Vehicle v = new Car("Hyundai", "Creta");

        v.display();
        System.out.println("Showroom : " + Vehicle.showroom);
    }
}
    

