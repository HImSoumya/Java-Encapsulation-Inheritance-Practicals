// 10. Create a class Account with private field balance, restrict direct access using encapsulation, then create a subclass CurrentAccount with overdraft facility and implement secure transaction methods.

class Account {
    private double balance;

    Account(double balanace) {
        setBalance(balanace);
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Enter a valid balance amount...");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void deposite(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println(amount + " Deposited in your account...");
        } else {
            System.out.println("Invalid Deposite Amount...");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            this.balance -= amount;
            System.out.println(amount + " Debited in your account...");
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }
}

class CurrentAccount extends Account {
    private double overdraftLimit;

    CurrentAccount(double balance, double overdraftLimit) {
        super(balance);
        setOverdraftLimit(overdraftLimit);
    }

    public void setOverdraftLimit(double amount) {
        if (amount > 0) {
            this.overdraftLimit = amount;
        }
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= (getBalance() + getOverdraftLimit())) {
            double finalBalance = getBalance() - amount;
            setBalance(finalBalance);
            System.out.println(amount + " Debited From Your Account....");
        } else {
            System.out.println("Overdraft limit exceeded or invalid amount");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        CurrentAccount c1 = new CurrentAccount(5000,2000); 

        c1.deposite(2000);
        c1.withdraw(4000); 

        c1.withdraw(10000); 

        c1.deposite(500);

        System.out.println("Final Balance: "+c1.getBalance());
    }
}