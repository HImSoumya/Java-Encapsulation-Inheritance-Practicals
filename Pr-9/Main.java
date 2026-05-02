// 9. Create a class Mobile with private fields brand and price, then create a subclass Smartphone that adds ram and storage and display specifications using encapsulation.
class Mobile {
    private String brand;
    private double price;

    Mobile(String brand, double price) {
        setBrand(brand);
        setPrice(price);
    }

    public void setBrand(String brand) {
        if (brand != null && !brand.isEmpty()) {
            this.brand = brand;
        }
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }
}

class Smartphone extends Mobile {
    private int ram;
    private int storage;

    Smartphone(String brand, double price, int ram, int storage) {
        super(brand, price);
        setRam(ram);
        setStorage(storage);
    }

    public void setRam(int ram) {
        if (ram > 0) {
            this.ram = ram;
        }
    }

    public void setStorage(int storage) {
        if (storage > 0) {
            this.storage = storage;
        }
    }

    public int getRam() {
        return ram;
    }

    public int getStorage() {
        return storage;
    }

    public void display() {
        System.out.println("---------- Smartphone Details ----------");
        System.out.println("Brand: " + getBrand());
        System.out.println("Price: " + getPrice());
        System.out.println("RAM: " + getRam() + " GB");
        System.out.println("Storage: " + getStorage() + " GB");
    }
}

public class Main {
    public static void main(String[] args) {
        Smartphone s = new Smartphone("Samsung", 45000, 8, 128);
        s.display();
    }
}