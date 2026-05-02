// 4. Create a class Vehicle with private fields brand and speed, then create a subclass Car that adds fuelType and display vehicle details using encapsulation.

class Vehicle {
    private String brand;
    private double speed;

    Vehicle(String brand, double speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public String getBrand() {
        return brand;
    }

    public double getSpeed() {
        return speed;
    }

    public void setBrand(String brand) {
        if (brand != null && !brand.isEmpty()) {
            this.brand = brand;
        } else {
            System.out.println("Brand Name Can't Be Empty...");
        }
    }

    public void setSpeed(double speed) {
        if (speed >= 0) {
            this.speed = speed;
        } else {
            System.out.println("Enter a valid speed value.");
        }
    }
}

class Car extends Vehicle {
    private String fuelType;

    Car(String brand, double speed, String fuelType) {
        super(brand, speed);
        this.fuelType = fuelType;
    }

    public void setFuelType(String ft) {
        if (ft != null && !ft.isEmpty()) {
            this.fuelType = ft;
        } else {
            System.out.println("Fuel Type Can't Be Blank");
        }
    }

    public String getFuelType() {
        return fuelType;
    }

    public void display() {
        System.out.println("---------- Car Details ----------");
        System.out.println("Brand Name: " + getBrand());
        System.out.println("Speed: " + getSpeed());
        System.out.println("Fuel Type: " + getFuelType());
    }
}

public class Main {
    public static void main(String[] args) {
        Car c1 = new Car("BMW", 140.5, "Petrol");
        Car c2 = new Car("Audi", 120.5, "Diesel");

        c1.display();
        c2.display();
    }
}
