package day8;
public class account {

    private double balance;

    static String bankName = "SBI";

    public account(double balance) {
        this.balance = balance;
    }

    public double calculateInterest() {
        return balance * 0.04;
    }

    public double getBalance() {
        return balance;
    }
}

class SavingsAccount extends account {

    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 0.06;
    }
}

public class Main {
    public static void main(String[] args) {

        account acc = new SavingsAccount(100000);

        System.out.println("Bank : " + account.bankName);
        System.out.println("Interest : " + acc.calculateInterest());
    }
}
