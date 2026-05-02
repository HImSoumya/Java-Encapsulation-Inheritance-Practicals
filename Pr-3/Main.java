// 3. Create a class Employee with private fields name and salary, then create subclasses Manager with bonus and Developer with overtimePay, and calculate total salary using encapsulation.

class Employee {
    private String name;
    private double salary;

    Employee() {
        this.name = "N/A";
        this.salary = 0.0;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Name Can't Be Blank...");
        }
    }

    public void setSalary(double amount) {
        if (amount > 0) {
            this.salary = amount;
        } else {
            System.out.println("Please Enter a Valid Value for Salary...");
        }
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

class Manager extends Employee {
    private double bonus;

    Manager(String name, double salary, double bonus) {
        super.setName(name);
        super.setSalary(salary);
        this.bonus = bonus;
    }

    public void calculateTotalSalary() {
        double totalSalary = getSalary() + bonus;
        System.out.println("Total Salary of Manager: " + totalSalary);
    }
}

class Developer extends Employee {
    private double overtimePay;

    Developer(String name, double salary, double overtimePay) {
        super.setName(name);
        super.setSalary(salary);
        this.overtimePay = overtimePay;
    }

    public void calculateTotalSalary() {
        double totalSalary = getSalary() + overtimePay;
        System.out.println("Total Salary of Developer: " + totalSalary);
    }
}

public class Main {
    public static void main(String[] args) {
        Manager m = new Manager("Soumya RB", 55000.0, 10000);
        Developer d = new Developer("Amreet Singh", 25000.0, 1000);

        System.out.println("Manager Name: " + m.getName());
        m.calculateTotalSalary();

        System.out.println("Developer Name: " + d.getName());
        d.calculateTotalSalary();
    }
}