// 12. Create a class Payment with private fields amount and transactionId, provide secure getters and setters, then create subclasses CreditCardPayment with cardNumber and UPIPayment with upiId, and override processPayment() to demonstrate runtime polymorphism.

class Payment {
    private double amount;
    private String transactionId;

    Payment(double amount, String transactionId) {
        setAmount(amount);
        setTransactionId(transactionId);
    }

    public void setAmount(double amount) {
        if (amount > 0) {
            this.amount = amount;
        }
    }

    public void setTransactionId(String transactionId) {
        if (transactionId != null && !transactionId.isEmpty()) {
            this.transactionId = transactionId;
        }
    }

    public double getAmount() {
        return amount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void processPayment() {
        System.out.println("Processing payment...");
    }
}

class CreditCardPayment extends Payment {
    private String cardNumber;

    CreditCardPayment(double amount, String transactionId, String cardNumber) {
        super(amount, transactionId);
        setCardNumber(cardNumber);
    }

    public void setCardNumber(String cardNumber) {
        if (cardNumber != null && !cardNumber.isEmpty()) {
            this.cardNumber = cardNumber;
        }
    }

    public String getCardNumber() {
        return cardNumber;
    }

    @Override
    public void processPayment() {
        System.out.println("Payment of " + getAmount() + " done using Credit Card");
        System.out.println("Transaction ID: " + getTransactionId());
    }
}

class UPIPayment extends Payment {
    private String upiId;

    UPIPayment(double amount, String transactionId, String upiId) {
        super(amount, transactionId);
        setUpiId(upiId);
    }

    public void setUpiId(String upiId) {
        if (upiId != null && !upiId.isEmpty()) {
            this.upiId = upiId;
        }
    }

    public String getUpiId() {
        return upiId;
    }

    @Override
    public void processPayment() {
        System.out.println("Payment of " + getAmount() + " done using UPI");
        System.out.println("Transaction ID: " + getTransactionId());
    }
}

public class Main {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment(2000, "TXN123", "1234-5678-9012");
        Payment p2 = new UPIPayment(1500, "TXN456", "user@upi");

        p1.processPayment();
        System.out.println();
        p2.processPayment();
    }
}