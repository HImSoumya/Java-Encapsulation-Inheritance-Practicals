// 2. Create a class BankAccount with private fields accountNumber and balance, provide methods deposit() and withdraw(), then create a subclass SavingsAccount that adds interestRate and calculates interest.
class BankAccount{
    private int accountNumber;
    private double balance;

    BankAccount(){
        accountNumber = 0;
        balance = 0;
    }

    public int getAccountNo(){
        return accountNumber;
    }

    public double getBalance(){
        return balance;
    }

    public void setAccountNo(int accNo){
        if(accNo != 0){
            this.accountNumber = accNo;
        }
        else{
            System.out.println("Try again later...");
        }
    }

    public void setBalance(int amount){
        if(amount >= 0){
            this.balance = amount;
        }
        else{
            System.out.println("Invalid Amount...Try Again Later...");
        }
    }

    public void withdraw(double amount){
        if(amount <= balance){
            this.balance -= amount;
        }
        else{
            System.out.println("Insufficient Fund...");
        }
    }

    public void deposite(double amount){
        if(amount > 0){
            this.balance += amount;
        }
        else{
            System.out.println("Invalid amount...Please try again later...");
        }
    }

}

class SavingAccount extends BankAccount{
    private double interestRate;

    SavingAccount(){
        interestRate = 0;
    }

    public void setInterestRate(double ir){
        if(ir > 0){
            this.interestRate = ir;
        }
        else{
            System.out.println("Invalid Input...");
        }
    }

    public double getInterestRate(){
        return interestRate;
    }

    public void calculateInterest(){
        double interestAmount = super.getBalance()*(interestRate/100);
        System.out.println("-------- Balance After Calculating Interest --------");
        System.out.println("Calculated Interest Amount: "+interestAmount);
        System.out.println("Updated Balance: "+( super.getBalance() + interestAmount) );
    }
}

public class Main {
    public static void main(String[] args) {
        SavingAccount cust1 = new SavingAccount();
        cust1.setAccountNo(123456);
        cust1.setBalance(5000);
        cust1.setInterestRate(5.0);

        cust1.calculateInterest();
    }
}