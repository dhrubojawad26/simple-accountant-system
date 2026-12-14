package bank;


public class CurrentAccount extends Account {

    private static final double OVERDRAFT_LIMIT = 1000;

    public CurrentAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    
   
    public boolean withdraw(double amount) {
        if (getBalance() - amount >= -OVERDRAFT_LIMIT) {
            setBalance(getBalance() - amount);
            return true;
        }
        return false;
    }

    
    public String getType() {
        return "Current";
    }
}
