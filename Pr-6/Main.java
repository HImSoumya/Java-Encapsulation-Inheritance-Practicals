// 6. Create a class Product with private fields name and price, then create a subclass DiscountedProduct that applies discount on price and calculate final price using encapsulation.
class Product {
    private String name;
    private double price;

    Product(String name, double price) {
        setName(name);
        setPrice(price);
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Product Name Can't Be Blank...");
        }
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Invalid Price Value...");
        }
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class DiscountedProduct extends Product {
    private double discount;

    DiscountedProduct(String name, double price, double discount) {
        super(name, price);
        setDiscount(discount);
    }

    public void setDiscount(double discount) {
        if (discount > 0 && discount <= 100) {
            this.discount = discount;
        } else {
            System.out.println("Invalid Discount Value...");
        }
    }

    public double getDiscount() {
        return discount;
    }

    public double calculateFinalPrice() {
        double discountAmount = getPrice() * (discount / 100);
        return getPrice() - discountAmount;
    }
}

public class Main {
    public static void main(String[] args) {
        DiscountedProduct dp1 = new DiscountedProduct("Lenovo Laptop V1", 35000.5, 20);
        DiscountedProduct dp2 = new DiscountedProduct("IPhone 17 Pro", 55000.5, 5);

        System.out.println("Product: " + dp1.getName());
        System.out.println("Final Price: " + dp1.calculateFinalPrice());

        System.out.println();

        System.out.println("Product: " + dp2.getName());
        System.out.println("Final Price: " + dp2.calculateFinalPrice());
    }
}