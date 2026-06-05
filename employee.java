package day8;

public class Employee {

    private String name;
    private double salary;

    static String companyName = "TCS";

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double calculateSalary() {
        return salary;
    }
}

class Manager extends Employee {

    public Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + 10000;
    }
}

public class Main {
    public static void main(String[] args) {

        Employee emp = new Manager ("Ravi", 50000);

        System.out.println("Company : " + Employee.companyName);
        System.out.println("Salary : " + emp.calculateSalary());
    }
}
    
