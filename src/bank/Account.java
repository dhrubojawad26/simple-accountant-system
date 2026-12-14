package bank;


public abstract class Account {

    private String accountNumber;
    private String holderName;
    private double balance;

    public Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance = balance + amount;
    }

    
    public abstract boolean withdraw(double amount);

    public abstract String getType();

    public String getDetails() {
        return getType() + " | " + accountNumber + " | " + holderName
                + " | Balance: " + String.format("%,.2f", balance);
    }
}