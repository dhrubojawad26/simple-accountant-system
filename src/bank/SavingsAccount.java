package bank;


public class SavingsAccount extends Account {

    private static final double MINIMUM_BALANCE = 500;

    public SavingsAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    
    
    public boolean withdraw(double amount) {
        if (getBalance() - amount >= MINIMUM_BALANCE) {
            setBalance(getBalance() - amount);
            return true;
        }
        return false;
    }

    
    public String getType() {
        return "Savings";
    }
}
