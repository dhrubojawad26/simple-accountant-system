package bank;

import java.util.ArrayList;

public class Bank {

   
    private ArrayList<Account> accounts = new ArrayList<>();

    public boolean addAccount(Account account) {
        if (findAccount(account.getAccountNumber()) != null) {
            return false;   
        }
        accounts.add(account);
        return true;
    }

    public Account findAccount(String accountNumber) {
        for (Account a : accounts) {
            if (a.getAccountNumber().equalsIgnoreCase(accountNumber)) {
                return a;
            }
        }
        return null;
    }

    public ArrayList<Account> getAllAccounts() {
        return accounts;
    }
}
